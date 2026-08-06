package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef

/**
 * Named/automatic mythic path features - the fixed abilities each path grants at a specific
 * tier (Archmage Arcana's 3 sub-choices, True Archmage, and the equivalent entries for the
 * other five paths as they're authored). Numeric per-tier bonuses that aren't named features
 * (like Archmage's flat +3 HP/tier) live on MythicPathDef.bonusHitPointsPerTier instead.
 */
object MythicPathFeatures {
    val all = listOf(
        // Archmage
        ClassFeatureDef(
            id = "archmage_arcana_arcane_surge",
            name = "Arcane Surge",
            description = "As a swift action, you can expend one use of mythic power to cast any one arcane spell without expending a prepared spell or spell slot. If you prepare spells, this spell must be one you prepared today (even if you have already cast it); if you're a spontaneous caster, this spell must be one of your spells known. If the spell requires a saving throw, any non-mythic creatures affected by the spell roll twice and take the lower result. If you must attempt a caster level check for the spell to overcome a creature's spell resistance, you can roll your caster level check twice (adding your tier to each) and take the higher result. You can't add a metamagic feat to a spell you cast using this ability.",
        ),
        ClassFeatureDef(
            id = "archmage_arcana_mage_strike",
            name = "Mage Strike",
            description = "As a swift action, you can expend one use of mythic power to make one melee attack, in addition to any other attacks you make this round. If you expend one arcane spell that you've prepared or arcane spell slot that you have available, you gain a bonus on the attack roll equal to double the spell's or slot's level, and the attack deals an additional 2d6 points of energy damage (your choice of acid, cold, electricity, or fire) per level of the spell or slot expended. The normal damage from this attack bypasses all damage reduction, but the energy damage is still affected by resistances and immunities.",
        ),
        ClassFeatureDef(
            id = "archmage_arcana_wild_arcana",
            name = "Wild Arcana",
            description = "As a swift action, you can expend one use of mythic power to cast any one arcane spell without expending a prepared spell or spell slot. The spell must be on one of your arcane class spell lists and must be of a level that you can cast with that arcane spellcasting class. You don't need to have the spell prepared, nor does it need to be on your list of spells known. When casting a spell in this way, you treat your caster level as 2 levels higher for the purpose of any effect dependent on level. You can apply any metamagic feats you know to this spell, but its total adjusted level can't be greater than that of the highest-level arcane spell you can cast from that spellcasting class.",
        ),
        ClassFeatureDef(
            id = "archmage_true_archmage",
            name = "True Archmage",
            description = "At 10th tier, whenever you cast an arcane spell that targets one or more non-mythic creatures, each of those creatures must roll any saving throws against the spell twice and take the lower result. You gain spell resistance equal to 15 + your highest arcane caster level, but only against arcane spells. Once per round when your spell resistance protects you from a spell cast by an enemy mythic creature, you regain one use of mythic power.",
        ),
        // Champion
        ClassFeatureDef(
            id = "champion_strike_distant_barrage",
            name = "Distant Barrage",
            description = "As a swift action, you can expend one use of mythic power to make a ranged attack at your highest attack bonus, in addition to any other attacks you make this round. Ignore the target's cover and concealment other than total cover, and add your tier to the attack roll. Damage from this attack bypasses all damage reduction.",
        ),
        ClassFeatureDef(
            id = "champion_strike_fleet_charge",
            name = "Fleet Charge",
            description = "As a swift action, you can expend one use of mythic power to move up to your speed. At any point during this movement, you can make a single melee or ranged attack at your highest attack bonus, adding your tier to the attack roll, in addition to any other attacks you make this round. Damage from this attack bypasses all damage reduction.",
        ),
        ClassFeatureDef(
            id = "champion_strike_sudden_attack",
            name = "Sudden Attack",
            description = "As a swift action, you can expend one use of mythic power to make a melee attack at your highest attack bonus, in addition to any other attacks you make this round. Roll twice and take the better result, adding your tier to the attack roll. Damage from this attack bypasses all damage reduction.",
        ),
        ClassFeatureDef(
            id = "champion_legendary_champion",
            name = "Legendary Champion",
            description = "At 10th tier, whenever you make an attack roll against a non-mythic foe and miss, you may immediately roll again, taking the second roll even if it's lower. Once per round when you roll a natural 20 on an attack roll, you regain one use of mythic power.",
        ),
        // Guardian
        ClassFeatureDef(
            id = "guardian_call_absorb_blow",
            name = "Absorb Blow",
            description = "As an immediate action, whenever you take hit point damage from a single source, you can expend one use of mythic power to reduce that damage by 5 per tier (minimum 0). For every 10 points of damage this prevents, for 1 minute you gain DR 1/epic and 5 points of resistance against acid, cold, electricity, fire, and sonic, stacking with any other DR/resistances you have.",
        ),
        ClassFeatureDef(
            id = "guardian_call_beasts_fury",
            name = "Beast's Fury",
            description = "As a swift action, you can expend one use of mythic power to imbue your animal companion, cohort, eidolon, familiar, or bonded mount with mythic power; as an immediate action, it can move up to its speed and make a natural weapon attack, rolling twice and taking the higher result, bypassing all damage reduction. This is in addition to its normal actions that turn.",
        ),
        ClassFeatureDef(
            id = "guardian_call_sudden_block",
            name = "Sudden Block",
            description = "As an immediate action, you can expend one use of mythic power to hinder a melee attack made against you or an adjacent ally, adding your tier to the AC against that attack and forcing the attacker to roll twice and take the lower result. Once the attack resolves, you or your ally can make one melee attack against the creature, bypassing all damage reduction.",
        ),
        ClassFeatureDef(
            id = "guardian_true_defender",
            name = "True Defender",
            description = "At 10th tier, whenever you take damage from a melee or ranged attack scored by a non-mythic creature, the damage is halved, applied after all other damage reductions. Once per round, when an enemy scores a critical hit against you, you regain one use of mythic power.",
        ),
        // Hierophant
        ClassFeatureDef(
            id = "hierophant_surge_beasts_fury",
            name = "Beast's Fury",
            description = "As a swift action, you can expend one use of mythic power to imbue your animal companion, cohort, eidolon, familiar, or bonded mount with mythic power; as an immediate action, it can move up to its speed and make a natural weapon attack, rolling twice and taking the higher result, bypassing all damage reduction. This is in addition to its normal actions that turn.",
        ),
        ClassFeatureDef(
            id = "hierophant_surge_inspired_spell",
            name = "Inspired Spell",
            description = "You can expend one use of mythic power to cast any one divine spell (from your divine, domain, or mystery spell list, of a level you can cast), treating your caster level as 2 levels higher, without expending a prepared spell or spell slot. You can apply metamagic feats you know, but the total spell slot level must be one you can normally cast.",
        ),
        ClassFeatureDef(
            id = "hierophant_surge_recalled_blessing",
            name = "Recalled Blessing",
            description = "You can expend one use of mythic power to cast any one divine spell you have prepared or known without expending a prepared spell or spell slot (no metamagic allowed). If the spell requires a saving throw, non-mythic creatures roll twice and take the lower result; if it heals damage or requires a caster level check to cure an affliction, roll twice and take the higher result.",
        ),
        ClassFeatureDef(
            id = "hierophant_divine_vessel",
            name = "Divine Vessel",
            description = "At 10th tier, whenever you cast a spell that targets non-mythic creatures, they must roll any saving throws twice and take the lower result. Whenever you're healed of hit point damage by a spell or effect, you're healed for the maximum possible amount. You also gain DR 10/epic. Once per round when you take more than 20 points of damage (after DR), you regain one use of mythic power.",
        ),
        // Marshal
        ClassFeatureDef(
            id = "marshal_order_advance",
            name = "Advance",
            description = "As a swift action, you can expend one use of mythic power to let you and each ally within 30 feet take either a single move action or a 5-foot step, as long as they're able to act. This doesn't count toward the creature's normal actions that turn.",
        ),
        ClassFeatureDef(
            id = "marshal_order_decisive_strike",
            name = "Decisive Strike",
            description = "As a swift action, you can expend one use of mythic power to give one ally within 30 feet an immediate melee or ranged attack on your turn, adding your tier as a bonus on the attack roll. Damage bypasses all damage reduction, and this attack doesn't count toward the ally's actions on its turn.",
        ),
        ClassFeatureDef(
            id = "marshal_order_rally",
            name = "Rally",
            description = "As a swift action, you can expend one use of mythic power to let you and each ally within 30 feet reroll any one d20 roll after it's made, before the start of your next turn, taking the result of the reroll even if lower.",
        ),
        ClassFeatureDef(
            id = "marshal_visionary_commander",
            name = "Visionary Commander",
            description = "At 10th tier, whenever you or an ally within 30 feet rolls an initiative check, roll twice and take either result. If the first round of combat is a surprise round, you and allies within 30 feet at the start of combat can take a full round's worth of actions instead of just a move or standard action. Once per round, when you or an ally within 30 feet scores a critical hit against a mythic creature, you regain one use of mythic power.",
        ),
        // Trickster
        ClassFeatureDef(
            id = "trickster_attack_deadly_throw",
            name = "Deadly Throw",
            description = "As a swift action, you can expend one use of mythic power to draw a thrown weapon or alchemical item and make a ranged attack with it without provoking attacks of opportunity, rolling twice and taking the higher result, adding your tier to the roll. If the attack misses, the item lands adjacent to the target regardless of range.",
        ),
        ClassFeatureDef(
            id = "trickster_attack_fleet_charge",
            name = "Fleet Charge",
            description = "As a swift action, you can expend one use of mythic power to move up to your speed. At any point during this movement, you can make a single melee or ranged attack at your highest attack bonus, adding your tier to the attack roll. This is in addition to any other attacks you make this round. Damage from this attack bypasses all damage reduction.",
        ),
        ClassFeatureDef(
            id = "trickster_attack_surprise_strike",
            name = "Surprise Strike",
            description = "As a swift action, you can expend one use of mythic power to make a melee or ranged attack against a target within 30 feet, in addition to any other attacks you make this round. The target is considered flat-footed regardless of any abilities it has, and you add your tier to the attack roll. Damage from this attack bypasses damage reduction.",
        ),
        ClassFeatureDef(
            id = "trickster_supreme_trickster",
            name = "Supreme Trickster",
            description = "At 10th tier, whenever you make an attack roll against a non-mythic foe, that foe is treated as flat-footed, even if it has abilities that would normally prevent that. Once per round when you roll a natural 20 on an opposed skill check against a mythic foe, you regain one use of mythic power.",
        ),
    )
}

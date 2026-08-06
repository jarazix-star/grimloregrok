package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/**
 * Pathfinder Campaign Setting: Mythic Realms (Paizo, 2013), Chapter 1 "Founts of Mythic Power"
 * (p. 4-17) - the only player-facing chapter in this campaign-setting book. Six Golarion sites
 * (the Cenotaph, Doorway to the Red Star, the Mana Wells, the Mordant Spire, the Star Towers,
 * the Starstone) each unlock a handful of extra path-ability picks for a mythic character who
 * claims power there. Chapters 2-3 (Places of Myth, Characters) are GM-facing location/NPC
 * material, same exclusion as Mythic Adventures' own GM-only chapters - not pulled here.
 *
 * The book gates these behind narrative fount-of-origin, which Grimlore's character model has
 * no field for (there's no in-app mythic tier/path picker UI yet at all - see CONTENT_WORKFLOW.md).
 * Rather than invent unused model plumbing for a gate nothing enforces, these are modeled as
 * ordinary tier/path-restricted MythicPowerDef entries like every other path ability, with the
 * fount context kept in the description for flavor.
 */
object MythicRealmsFountPowers {
    private fun power(
        id: String,
        name: String,
        description: String,
        minTier: Int = 1,
        restrictedToPaths: Set<String> = emptySet(),
    ) = MythicPowerDef(
        id = "mythic_realms_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = restrictedToPaths,
    )

    val all = listOf(
        // The Cenotaph
        power(
            "necromantic_mastery", "Necromantic Mastery",
            "(Cenotaph) When casting a necromancy spell, you can expend one use of mythic power as a free action to increase its caster level by your tier (minimum 2).",
            restrictedToPaths = setOf("archmage"),
        ),
        power(
            "mind_to_mindlessness", "Mind to Mindlessness",
            "(Cenotaph) As a standard action, you can expend one use of mythic power to target a single non-mythic intelligent undead creature within 60 feet with a blast of necromantic energy (or expend an additional use to target a mythic creature). The target can attempt a Will save (DC = 10 + half your tier + the higher of your Charisma or Wisdom modifier); if it fails, its Intelligence score drops to —, leaving it mindless for a number of rounds equal to your tier, with a new save each round to overcome the effect.",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "defy_death", "Defy Death",
            "(Cenotaph) As an immediate action, you can expend one use of mythic power to gain a +5 bonus on a single saving throw made to resist energy drain, a death effect, or a negative level becoming permanent. You can select this path ability multiple times: a second time grants a +10 bonus instead, and a third time lets you instead expend one use of mythic power to automatically succeed at such a saving throw.",
            minTier = 3,
        ),
        // Doorway to the Red Star
        power(
            "akitonian_physiology", "Akitonian Physiology",
            "(Doorway to the Red Star) You permanently reshape your body in imitation of the alien species of Akiton, permanently gaining the benefits of one alchemist discovery: chameleon, preserve organs, tumor familiar, or vestigial arm (your alchemist level for this ability equals your tier plus your alchemist level). You can select this path ability multiple times, each time gaining a new mutation; each time beyond the first, your mythic power pool is permanently reduced by 1 and you take a cumulative -1 penalty on Charisma checks and Charisma-based skill checks with animals, fey, and humanoids.",
        ),
        power(
            "telepathic_mindlink", "Telepathic Mindlink",
            "(Doorway to the Red Star) You can expend one use of mythic power to cast sending or telepathic bond with a caster level equal to double your tier. If you take this path ability twice, you gain a permanent telepathic bond with one other creature, changeable via a 1-hour ritual.",
            minTier = 3,
        ),
        power(
            "waters_of_contemplation", "Waters of Contemplation",
            "(Doorway to the Red Star) You can meditate for 1 hour and expend one use of mythic power to transmute a magical potion into a cognatogen usable only by you (effective alchemist level equal to your tier plus your alchemist level; greater at 6th tier, grand at 9th). Expending one additional use of mythic power grants the benefit of tongues for as long as the cognatogen lasts.",
            minTier = 3,
        ),
        // The Mana Wells
        power(
            "dampen_magic", "Dampen Magic",
            "(Mana Wells) As a swift action, you can expend one use of mythic power to halve the remaining duration of a spell or spell-like ability affecting you (minimum 1 round), even when otherwise denied actions as long as you're conscious. You can do this multiple times against the same effect.",
        ),
        power(
            "reactive_ward", "Reactive Ward",
            "(Mana Wells) As an immediate action before rolling a saving throw against a spell, you can expend one use of mythic power to attempt a Spellcraft check instead (natural 1 fails, natural 20 succeeds). If you succeed against a spell that has a reduced effect on a successful save, it instead has no effect on you. Requires the ability to use verbal or somatic components.",
            restrictedToPaths = setOf("archmage"),
        ),
        power(
            "spellscarred", "Spellscarred",
            "(Mana Wells) When targeted by or in the area of a spell or spell-like ability that allows spell resistance, you can call on your mythic power to gain SR equal to 11 + your character level + your tier against that effect alone. If it fails to bypass your SR, expend one use of mythic power; otherwise the ability is free. No action required, but you must be aware of the effect, able to act, have at least one use of mythic power, and not be flat-footed.",
            minTier = 3,
        ),
        // The Mordant Spire
        power(
            "touched_by_the_depths", "Touched by the Depths",
            "(Mordant Spire) You gain the hold breath ability. As a standard action, you can expend one use of mythic power to gain a swim speed equal to your land speed, the ability to breathe water (without hindering breathing air), and tremorsense out to 30 feet that only functions underwater, for 10 minutes per tier.",
        ),
        power(
            "voice_of_the_spire", "Voice of the Spire",
            "(Mordant Spire) A voice only you can hear warns you of peril. If unaware at the start of a surprise round, you can expend one use of mythic power to act in it; expending two uses instead lets you take both a standard and a move action (or a full-round action) in that surprise round. Doesn't prevent you from being flat-footed before you've acted.",
        ),
        power(
            "corner_of_the_eyes", "Corner of the Eyes",
            "(Mordant Spire) As a standard action, you can expend one use of mythic power to gain the benefits of arcane sight (without glowing eyes) for up to 1 minute per tier, though you're staggered from the focus required for as long as you maintain it (the staggered condition can't be removed while maintaining the effect, but you can stop focusing as a free action).",
            minTier = 3,
            restrictedToPaths = setOf("marshal"),
        ),
        // Star Towers
        power(
            "worlds_heart", "World's Heart",
            "(Star Towers) While touching the ground, you gain a bonus on Strength checks and to your CMD equal to half your tier (minimum +1). As a swift action while touching the ground, you can expend one use of mythic power to remove the exhausted or fatigued condition and gain a bonus on attack and weapon damage rolls equal to half your tier (minimum +1) for 1 round.",
            restrictedToPaths = setOf("guardian"),
        ),
        power(
            "seal_of_the_star_tower", "Seal of the Star Tower",
            "(Star Towers) As a standard action, you can expend one use of mythic power to make a melee touch attack that, on a hit, prevents the target (whose tier can't exceed your own) from using spells, spell-like abilities, or supernatural abilities requiring actions, for 1 round. Expending two additional uses extends this to 2 rounds. You can only affect a given creature with this ability once per 24 hours.",
        ),
        power(
            "shadows_embrace", "Shadow's Embrace",
            "(Star Towers) As an immediate action, you can expend one use of mythic power to become both corporeal and incorporeal for 1 round, instantly shifting between the two as an immediate action during that round (becoming corporeal inside a solid object expels you and deals 5d6 damage). You can expend one additional use each round as a free action to extend the effect by 1 round.",
            minTier = 3,
            restrictedToPaths = setOf("guardian"),
        ),
        // The Starstone
        power(
            "divine_patron", "Divine Patron",
            "(Starstone) When you encounter a creature that serves your sworn deity, treat its attitude as one step better; when you cast divine spells on yourself or another creature who serves your deity, treat your caster level as 2 higher. Your deity also grants a modified version of one of your 3rd-tier hierophant path abilities plus a bonus path ability from another path, both determined by the deity - see the mythic_realms_divine_patron_<deity> entries.",
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_abadar", "Divine Patron (Abadar)",
            "(Starstone) Requires Divine Patron. Your Divine Metamastery can expend one additional use of mythic power to increase a metamagic feat's spell slot level increase by 1 (maximum +5 if taken multiple times) - e.g. two uses of mythic power to pick a feat that increases slot level by 2. Bonus path ability: Assured Skill (marshal).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_asmodeus", "Divine Patron (Asmodeus)",
            "(Starstone) Requires Divine Patron. You recognize outsiders of an alignment within one step of your own, even magically disguised or polymorphed. Bonus path ability: Eldritch Breach (archmage).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_calistria", "Divine Patron (Calistria)",
            "(Starstone) Requires Divine Patron. Whenever you turn a spell (via Domain Immunity), you can reflect it back at the original caster or any other creature within 15 feet. Bonus path ability: Treacherous Critical (trickster).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_cayden_cailean", "Divine Patron (Cayden Cailean)",
            "(Starstone) Requires Divine Patron. Whenever targeted by a spell you're immune to, you can expend one use of mythic power to either turn the spell or heal 1d6 hit points per level of the spell. Bonus path ability: Assured Drinker (trickster).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_desna", "Divine Patron (Desna)",
            "(Starstone) Requires Divine Patron. Every time you prepare spells, roll 1d4 and gain one bonus spell slot of a level equal to the result (maximum the highest level you can cast). At 6th tier, you can select this ability again to roll 2d4 instead. Bonus path ability: Impossible Speed (champion).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_erastil", "Divine Patron (Erastil)",
            "(Starstone) Requires Divine Patron. Your companion can also select Ability Focus, Improved Natural Armor, Improved Natural Attack, or Multiattack as a bonus feat. Bonus path ability: Limitless Range (champion).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_gorum", "Divine Patron (Gorum)",
            "(Starstone) Requires Divine Patron. Any greatsword you wield gains the keen weapon special ability (or, if already keen, its critical multiplier increases to ×3 instead). Bonus path ability: Blowback (champion).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_gozreh", "Divine Patron (Gozreh)",
            "(Starstone) Requires Divine Patron. You can also use your animal-influencing ability on creatures of the plant and vermin types. Bonus path ability: Raise Animal (guardian).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_iomedae", "Divine Patron (Iomedae)",
            "(Starstone) Requires Divine Patron. You can either extend the duration of your Enduring Blessing effect or immediately cast the same spell on a second adjacent creature; taking this ability a second time lets you affect three creatures. Bonus path ability: Crusader (champion).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_irori", "Divine Patron (Irori)",
            "(Starstone) Requires Divine Patron. You're treated as though you'd taken Divine Metamastery an additional time. Bonus path ability: Adamantine Mind (guardian).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_lamashtu", "Divine Patron (Lamashtu)",
            "(Starstone) Requires Divine Patron. You can perform a coup de grace to kill your own blessed companion and regain 1d3 uses of mythic power; this also applies to a new companion when your class ability grants one. Bonus path ability: Menacing Presence (marshal).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_nethys", "Divine Patron (Nethys)",
            "(Starstone) Requires Divine Patron. You can select Arcane Knowledge at 3rd tier instead of 6th (sorcerer/wizard spell list only, and only once before 6th tier). Bonus path ability: Energy Conversion (archmage).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_norgorber", "Divine Patron (Norgorber)",
            "(Starstone) Requires Divine Patron. Your Hurling Vengeance ability can affect a dagger or short sword; when you damage a creature with a ranged attack using it, you can expend one use of mythic power to cast poison on the target as a spell-like ability. Bonus path ability: Shadow Stealth (trickster).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_pharasma", "Divine Patron (Pharasma)",
            "(Starstone) Requires Divine Patron. You can select a third domain (granted by any deity) via Domain Immunity, and are immune to its harmful effects. Bonus path ability: Flash of Omniscience (archmage).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_rovagug", "Divine Patron (Rovagug)",
            "(Starstone) Requires Divine Patron. Any greataxe you wield gains the vicious weapon special ability (or, if already vicious, deals an additional 1d6 damage to the target). Bonus path ability: Flash of Rage (champion).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_sarenrae", "Divine Patron (Sarenrae)",
            "(Starstone) Requires Divine Patron. You're treated as though you'd taken Life Current an additional time. Bonus path ability: Sacrificial Shield (guardian).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_shelyn", "Divine Patron (Shelyn)",
            "(Starstone) Requires Divine Patron. Select a single spell with a duration of 1 minute per level; your Enduring Blessing can change that spell's duration to 24 hours. Bonus path ability: Inspiring Surge (marshal).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_torag", "Divine Patron (Torag)",
            "(Starstone) Requires Divine Patron. Whenever you score a critical hit with a warhammer (ranged or melee), you can make an additional immediate-action attack against a different target within 10 feet of the creature you just critically hit. Bonus path ability: Immovable (guardian).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_urgathoa", "Divine Patron (Urgathoa)",
            "(Starstone) Requires Divine Patron. After rolling damage for a spell or class ability that deals damage with negative energy, you can deal a portion of that damage (at least 10 points must go to the first target) to other adjacent targets as well. Bonus path ability: Control the Mindless (trickster).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
        power(
            "divine_patron_zon_kuthon", "Divine Patron (Zon-Kuthon)",
            "(Starstone) Requires Divine Patron. You can expend one use of channel energy to bestow any condition your Hand of Mercy ability can remove. Bonus path ability: Painful Gambit (marshal).",
            minTier = 3,
            restrictedToPaths = setOf("hierophant"),
        ),
    )
}

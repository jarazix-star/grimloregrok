package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef
import com.grimlore.app.model.MythicPathDef
import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Hero's Handbook (Legendary Games, 2015), Chapter 1 - Path of the Living Saint. */
object MythicHeroHandbookLivingSaintPath {
    val pathDef = MythicPathDef(
        id = "living_saint",
        name = "Living Saint",
        tierFeaturesByTier = mapOf(
            3 to listOf("living_saint_forsaken", "living_saint_temptations"),
            6 to listOf("living_saint_sainthood"),
            10 to listOf("living_saint_divine_vessel"),
        ),
        bonusHitPointsPerTier = 4,
    )

    val features = listOf(
        ClassFeatureDef(
            id = "living_saint_fate_aura_of_divine_favor",
            name = "Fate's Blessing: Aura of Divine Favor",
            description = "You can expend one use of mythic power to create a 20-ft. radius aura of divine favor around your person for one hour per mythic tier. The aura affects all allies in range and grants them the benefits of the divine favor spell, cast at your caster level and with a maximum luck bonus of +6. Allies remain affected only while in range.",
        ),
        ClassFeatureDef(
            id = "living_saint_fate_spontaneous_metamagic",
            name = "Fate's Blessing: Spontaneous Metamagic",
            description = "You can expend one use of mythic power to spontaneously apply a metamagic feat of your choice to a spell you cast, whether you cast the mythic version or not. This spell must be one that you prepared for the day or be from your list of spells known (if you cast spells spontaneously). You need not possess the metamagic feat you wish to apply. For each use of mythic power expended, application of the feat increases the spell slot of the spell by one less than the metamagic feat normally would. If you do not expend enough mythic power to reduce the slot increase to zero, application of the metamagic feat fails. If the spell targets a single creature and allows a saving throw, the target must roll twice and take the worse result.",
        ),
        ClassFeatureDef(
            id = "living_saint_fate_generate_spell",
            name = "Fate's Blessing: Generate Spell",
            description = "Once per day, you can expend one use of mythic power to cast any one divine spell, regardless of whether you know it or have it prepared. This spell must be on one of your divine spell lists and must be no greater than one level higher than spells you can normally cast using that divine spellcasting class. When you cast a spell using this ability, treat your caster level as the minimal level required to cast the spell or two levels higher than your current level (whichever is greater). You cannot apply any metamagic feats to a generated spell.",
        ),
        ClassFeatureDef(
            id = "living_saint_forsaken",
            name = "Forsaken",
            description = "At 3rd tier, your connection to your god ends. You lose all spells and class features as if you were an ex-cleric (or ex-druid, including your animal companion if applicable). However, you need not atone. The pantheon immediately reinstates everything except your domain spells, domain powers, and animal companion. Until you are no longer forsaken, each day you may choose any two domains (or one domain if you are a druid) and gain the corresponding domain spells and powers for that day (you may not select your original domains even if they also belong to another deity). Only indifferent, friendly, and helpful gods grant you domain access. You add +1 to the DC of domain spells and powers from helpful deities (stacks with Spell Focus) and take a -1 penalty on saves against domain spells and powers granted to an enemy spellcaster by a deity hostile toward you.",
        ),
        ClassFeatureDef(
            id = "living_saint_temptations",
            name = "Temptations",
            description = "You gain one temptation spell slot per spell level, even for spell levels you cannot yet cast. Each day any god (most often a hostile god) may prepare a spell in some, none, or all of those slots for you. The GM chooses these temptation spells and may apply metamagic feats to them without raising their slot level. The GM may make you aware of the temptation spell names immediately or during a dire circumstance just in time to cast one, and must also tell you the granting god's name. If the spell has a verbal component, you must voice aloud the god's name when casting. Each time you cast a temptation spell from a hostile or unfriendly god, you lose favor with all helpful and friendly gods.",
        ),
        ClassFeatureDef(
            id = "living_saint_sainthood",
            name = "Sainthood",
            description = "Any deity to whom you have ever prayed may champion or oppose your sainthood. At a tier of the GM's choosing (typically 6th), after completing a major trial and in accordance with the campaign's storyline, you achieve sainthood. If you become a traditional saint by pledging yourself to a single helpful god, you are no longer forsaken and lose access to all other gods' domains. If you are a cleric, you may choose any three domains of your chosen god; druids gain two domains or one domain plus an animal companion. Once sainted, your mythic path only increases in difficulty as mythic servants of rejected and opposing deities seek to foil, discredit, or destroy you.",
        ),
        ClassFeatureDef(
            id = "living_saint_divine_vessel",
            name = "Divine Vessel",
            description = "At 10th tier, whenever you cast a spell that affects one or more non-mythic creatures or objects, those creatures or objects must roll any saving throws associated with the spell twice and take the worse result. In addition, whenever you are healed of hit point damage by a spell or effect, you are healed for the maximum possible amount. You also gain DR 10/epic. Once per round when an enemy inflicts more than 20 hit points of damage on you (after damage reduction), you regain one use of mythic power. Damage inflicted by your allies does not count toward this ability.",
        ),
    )


    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_hh_living_saint_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("living_saint"),
    )

    val powers = listOf(
        power("displaced_pain", "Displaced Pain",
            "You may expend one use of mythic power as a standard action to gain DR 3/ epic or DR 5/epic for 1 hr. per tier. Electing the latter causes nearby plants to wither and blacken and the critically infirm to weaken and die as nature and non-combatants within a 10-ft. radius share the damage you ignore. This DR does not stack with any other form of DR."),
        power("divine_blessing", "Divine Blessing",
            "Whenever you cast a divine spell, you and your allies also receive the benefits of the bless spell, as if you cast that also."),
        power("faith_s_reach", "Faith’s Reach",
            "Whenever you cast a divine spell with a range of touch, you can instead cast the spell with a range of 15 ft. If the spell requires a melee touch attack, it instead requires a ranged touch attack. If you deliver a touch spell in this way, you receive a –2 penalty to your ranged touch attack."),
        power("mythic_companion", "Mythic Companion",
            "Your animal companion can call upon mythic power (as the base mythic ability) a number of times per day equal to your tier. This mythic power can be used only to add to a d20 roll, and uses the same type of die you use for your mythic power."),
        power("piercing_domain", "Piercing Domain",
            "You add +1 per tier to the DC of saving throws made against spells you cast from your domain spell slots. You also add +1 per tier to your caster level checks to overcome a target’s spell resistance when you cast a spell from a domain spell slot. These bonuses stack with Spell Focus and Spell Penetration feats."),
        power("spontaneous_domain", "Spontaneous Domain",
            "You may spontaneously convert a non-domain spell into a domain spell of the same level (or lower) in the same way a cleric can spontaneously convert spells to cure or inflict spells."),
        power("sustained_by_faith", "Sustained by Faith",
            "If you spend at least 1 hr. of prayer or meditation, you require no food, water, or sleep for 24 hrs. This time can be the same time you use to prepare spells. You must still rest 8 hrs. to regain spells but you are not subject to fatigue or exhaustion due to a lack of sleep. Additionally, once per day you may expend one use of mythic power as a full-round action to refresh yourself as if you had rested for 8 hrs. for the purposes of regaining spells and healing heal hp and ability damage, including to your animal companion if you have one. If you are forsaken and have not achieved sainthood, you regain domain spell for that day. Also, you may summon a new animal companion, but only if the first has perished."),
        power("deliverance", "Deliverance",
            "Whenever you would die as the result of a failed save, you may expend one use of mythic power to automatically succeed on that save.", minTier = 3),
        power("divine_weapon", "Divine Weapon",
            "You may sacrifice a spell to attack a long-range target with a force weapon. The weapon takes the shape of the favorite weapon of the deity whose domain spells you most recently selected. The attack requires a ranged touch attack and deals 4d6 hp damage, plus 1d6 hp damage per level of the sacrificed spell. The weapon determines whether the damage is slashing, bludgeoning, etc.", minTier = 3),
        power("domain_deflection", "Domain Deflection",
            "You are immune to any harmful effects of spells granted by any of your current domains, even those of levels you are not yet able to cast. If you are targeted by any of these spells you may, as an immediate action, expend one use of mythic power to deflect the spell back to its caster as if with spell turning.", minTier = 3),
        power("domain_siphon", "Domain Siphon",
            "If another spellcaster casts a spell from one of your current domains, you may, as a free action, expend one use of mythic power to immediately transfer that spell effect to yourself, as if you were the target of the spell, even if the spell had a range of personal. If you do, the spell does not affect the original targets. The spellcaster must be within medium range (100 ft. + 10 ft./level).", minTier = 3),
        power("durable_companion", "Durable Companion",
            "Your animal companion (or any replacement) gains DR 5/epic. This ability can be taken a second time at 6th tier or higher and a third time at 9th tier or higher. Each additional time it is taken, the DR increases by 5, to a maximum of DR 15/epic.", minTier = 3),
        // Note (2026-08-04): source PDF (Hero's Handbook p.48) interposes an unrelated
        // "Changing Deity Attitudes" GM-advice sidebar in the middle of this ability's column,
        // which the original extraction glued in here; trimmed as it isn't a mechanical ability.
        // A short enumeration of companion types (familiar/mount/eidolon) inside the "(or ...)"
        // parenthetical was lost behind that sidebar box and could not be recovered from the
        // extracted text; left as "(or any replacement)" which is still complete and accurate.
        power("power_current", "Power Current",
            "Whenever you cast a cure or inflict spell or use a class feature that uses positive or negative energy (such as channel energy), treat any natural 1s on the dice you rolled as 2s. This applies only to dice rolled to heal or deal damage. This ability can be selected up to four times. Each additional time it is selected, the range of natural results increased to the next highest result goes up by one (for example, selecting this twice treats any natural 1s or 2s as if they were 3s).", minTier = 3),
        power("spell_slot_accretion", "Spell Slot Accretion",
            "You may sacrifice two spell slots of the same level to gain one spell slot of the next level. You may repeat this process as often as desired. Thus you could sacrifice four 2nd-level spell slots to gain two 3rd-level slots and then sacrifice those two 3rd-level slots to gain a single 4th-level slot. Any gained slot must be of a spell level you can cast.", minTier = 3),
        power("blessed_sanctuary", "Blessed Sanctuary",
            "An aura of protection surrounds you. You and all allies within a 10-ft. radius of you gain the effect of the sanctuary spell. Furthermore, as a free action, you can elect to take up to half of the hp damage that would otherwise be dealt to a creature in your aura, as if you had cast shield other on that creature. Any damage you receive as a result of shielding another creature is taken as nonlethal rather than lethal damage.", minTier = 6),
        power("endless_power", "Endless Power",
            "You gain the ability to cast spells without expending your power. If you are capable of casting divine spells of 5th level or higher, whenever you cast a 1st-level divine spell, it is either not expended (if you prepare spells) or doesn’t use up a spell slot (if you casts spells spontaneously). You can select this ability more than once. Each time you do, the level of divine spells you can cast without expending the spell or using up the spell slot increases by one, to a maximum of 3rd level.", minTier = 6),
        power("greater_planar_ally", "Greater Planar Ally",
            "Once per day, you may call a greater planar ally (as the spell) or three lesser planar allies (as the spell). The allies refuse to perform any task exceeding 1 hr. per tier. The allies do not require a return favor, but may request one. You may only select this path ability if you have achieved sainthood.", minTier = 6),
        power("sudden_death", "Sudden Death",
            "Any time you confirm a critical hit on an enemy of your deity, that enemy must make a Fortitude save (DC 10 + half your divine class level + your mythic tier + your Wisdom modifier) or die instantly. This is a death effect.", minTier = 6),
    )
}

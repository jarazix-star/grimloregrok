package com.grimlore.app.content

import com.grimlore.app.model.MythicPowerDef
import com.grimlore.app.model.Prerequisite

/** Mythic Adventures Chapter 1, Hierophant path abilities (p. 32-37). Divine Surge (the
 * one-time 1st-tier choice among Beast's Fury/Inspired Spell/Recalled Blessing) and Divine
 * Vessel (fixed 10th-tier capstone) live in MythicPathFeatures.kt instead of here. */
object MythicHierophantPowers {
    private fun power(id: String, name: String, description: String, minTier: Int = 1) = MythicPowerDef(
        id = "mythic_hierophant_$id",
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasMythicTier(minTier)),
        restrictedToPaths = setOf("hierophant"),
    )

    val all = listOf(
        power(
            "alter_channel", "Alter Channel",
            "If you're in the area of an opponent's channel energy ability and the energy type is the opposite of yours, as an immediate action you can expend one use of mythic power to transform the opponent's channeled energy to the opposite type, changing either its targets (undead or living) or whether it heals or harms (but not both). Altered channeled energy heals or deals half the normal amount. You must have the channel energy ability to select this ability.",
        ),
        power(
            "bleed_holy_power", "Bleed Holy Power",
            "If you channel positive energy, when an undead creature damages you with a melee attack, you can expend one use of channeled energy as an immediate action to channel energy affecting undead around you, or focus it solely on the attacking creature (treating yourself as 4 levels higher in the granting class for that use).",
        ),
        power(
            "channel_shockwave", "Channel Shockwave",
            "You can expend one use of channel energy whenever you score a critical hit against a creature of an alignment opposite your own, adding your channel energy damage to the critical hit's damage (of the same type, positive or negative, affecting the target regardless of living/undead). The target can attempt a Will save against your channel energy DC to halve this bonus damage.",
        ),
        power(
            "contingent_channel_energy", "Contingent Channel Energy",
            "You can simultaneously expend one use of mythic power and one use of channel energy to delay it so it triggers under a condition you dictate, occurring instantaneously when that condition occurs. You can have only one use waiting at a time; it expires after 1 day per tier if untriggered, and this use of channel energy can't be regained until it triggers or expires.",
        ),
        power(
            "divine_countenance", "Divine Countenance",
            "Whenever you encounter a creature whose alignment is within one step of yours, treat its attitude as one step better. If the creature's starting attitude is helpful, you gain a +5 bonus on Diplomacy or Intimidate checks to make requests of it.",
        ),
        power(
            "divine_guardian", "Divine Guardian",
            "As a full-round action, you can expend one use of mythic power to summon one extraplanar creature as if using summon monster or summon nature's ally, with the summoning spell's level equal to half your tier (or your full tier if you expend two uses instead), using your character level as caster level. Only one such summoned creature can exist at a time.",
        ),
        power(
            "eldritch_breach", "Eldritch Breach",
            "You are adept at breaching magical defenses and overcoming resistance to your magic. When attempting a caster level check to dispel an effect, overcome spell resistance, or otherwise determine whether your magic affects a target, roll twice and take the higher result.",
        ),
        power(
            "empathic_healing", "Empathic Healing",
            "You can expend one use of mythic power to transfer up to 10 points of damage per tier from a touched ally to yourself, healing the target and damaging you (bypassing damage reduction). Alternatively, expend two uses to transfer an ongoing disease or poison from a touched ally to yourself; if you're immune, this destroys the affliction.",
        ),
        power(
            "enhance_magic_items", "Enhance Magic Items",
            "Add half your tier to the caster level of potions, scrolls, staves, and wands you use. When using a staff or wand, you may activate the item by expending one use of mythic power instead of one of the item's charges.",
        ),
        power(
            "faiths_reach", "Faith's Reach",
            "Whenever you cast a divine spell with a range of touch, you can instead cast it with a range of 30 feet. If it normally requires a melee touch attack, it instead requires a ranged touch attack.",
        ),
        power(
            "flexible_counterspell", "Flexible Counterspell",
            "As an immediate action, you can expend one use of mythic power to attempt to counter a spell. You must identify the spell with a Spellcraft check (DC 15 + spell level); if correct, you can expend a spell or spell slot of a level equal to or higher than the spell being cast to counter it.",
        ),
        power(
            "heathen_slayer", "Heathen Slayer",
            "Pick one deity as your religious rival. You gain a +2 bonus on weapon attack/damage rolls against its followers and a +2 bonus on Bluff, Knowledge, Perception, Sense Motive, and Survival checks against them (+4 at 6th tier). You can select this ability multiple times, each time choosing an additional rival deity.",
        ),
        power(
            "instrument_of_faith", "Instrument of Faith",
            "You gain DR 15/- against attacks made with your deity's favored weapon. You can expend one use of mythic power as a standard action to attempt a disarm or sunder combat maneuver check against each opponent within 60 feet wielding your deity's favored weapon, using your caster level in place of BAB plus your tier.",
        ),
        power(
            "inverted_spontaneous_casting", "Inverted Spontaneous Casting",
            "If you can spontaneously cast cure or inflict spells, you gain the ability to spontaneously cast the opposite type, using a spell slot at least 1 level higher than the spell you want to cast.",
        ),
        power(
            "mighty_summons", "Mighty Summons",
            "Each creature you conjure with a summon spell gains DR 5/epic for the duration. If the spell summons more than one creature, you summon one additional creature of the same type; if it summons just one, you can expend one use of mythic power to give it the agile or savage mythic simple template for the duration.",
        ),
        power(
            "mythic_companion", "Mythic Companion",
            "Select one animal companion, cohort, eidolon, familiar, or bonded mount. That creature can use the surge ability a number of times per day equal to your tier, using the same bonus die type as you.",
        ),
        power(
            "mythic_domain", "Mythic Domain",
            "When determining the effects of your domain's granted powers (or an oracle's revelations), you're considered 4 levels higher. Once per day, you can expend one use of mythic power as a standard action to regain the use of all your domain granted powers (or revelations) as if you had rested for 8 hours. You must have the domain or mystery class feature to select this ability.",
        ),
        power(
            "mythic_wild_shape", "Mythic Wild Shape",
            "Choose one form you can take using wild shape; using wild shape to take this form doesn't count against your daily uses. You can select this ability multiple times, each time choosing another form. You must have the wild shape class feature to select this ability.",
        ),
        power(
            "overflowing_grace", "Overflowing Grace",
            "When you heal a creature with positive energy and it is at full hit points (whether already there or healed to it), it gains a +1 sacred bonus (or profane, if negative energy healing undead) on attack rolls, skill checks, ability checks, and saving throws for 1 minute.",
        ),
        power(
            "pack_wild_shape", "Pack Wild Shape",
            "When you use the wild shape class feature, you can expend one use of mythic power to select a number of willing allies equal to your tier who take the same animal form as you, dividing the duration evenly (rounded down) among yourself and the affected allies. You must have the wild shape class feature to select this ability.",
        ),
        power(
            "plantbringer", "Plantbringer",
            "All plants within a 1-mile radius grow at double their normal rate and don't suffer from diseases or maladies. Allied plant creatures within 30 feet gain fast healing equal to your tier. If you use plant shape or wild shape to become a plant, you gain this fast healing too.",
        ),
        power(
            "relentless_healing", "Relentless Healing",
            "If a creature has died within 1 round, as a free action you can expend one use of mythic power to apply healing magic (from a spell, effect, or magic item) to that creature, potentially returning it to life. Alternatively, expend two uses on a dead creature that could magically heal itself to trigger its most powerful prepared healing magic.",
        ),
        power(
            "sustained_by_faith", "Sustained by Faith",
            "You require no food, water, or sleep. If you have abilities that require rest to regain, you can instead regain them once per day with 1 hour of uninterrupted meditation. At 3rd tier or higher, you can expend one use of mythic power to also not need to breathe for 24 hours.",
        ),
        power(
            "symbol_of_the_holy", "Symbol of the Holy",
            "As a standard action, you can create a wooden holy symbol dedicated to your deity that fades after 1 hour if it leaves your possession. Using it as a divine focus lets you skip other material components unless they cost more than 50 gp per tier.",
        ),
        power(
            "tongue_of_the_land", "Tongue of the Land",
            "Animals, elementals, fey, and plants magically understand you when you speak Druidic, as if using speak with animals or tongues. You can address all creature types present at once or just one type at a time.",
        ),
        power(
            "water_of_life", "Water of Life",
            "Any potions you consume have the maximum effect, as if created with the Maximize Spell feat. You can quickly create a temporary potion by casting a valid Brew Potion spell (of level no higher than your tier) into a pint of water; if not consumed, it reverts to water after 1 hour per tier.",
        ),
        power(
            "abundant_healing", "Abundant Healing",
            "When you use a spell or class ability to heal a creature's hit point damage, you can apply excess healing (beyond the target's full hit points) to adjacent allies in turn, continuing until no injured allies are adjacent or the excess runs out.",
            minTier = 3,
        ),
        power(
            "alignment_insight", "Alignment Insight",
            "You can automatically detect the alignment of any outsider you can see (unless magically disguised or polymorphed), and any creature you see casting a divine spell (also learning its deity, if any). Whenever you cast a spell that treats creatures differently based on alignment, you may treat creatures of one particular alignment as one step away from that alignment.",
            minTier = 3,
        ),
        power(
            "animal_friend", "Animal Friend",
            "If you have wild empathy, you can use it as a free action once per round. Otherwise you can attempt Diplomacy checks (with a -8 penalty) to improve animal attitudes as if they were intelligent. Add your tier to wild empathy or Diplomacy checks used to influence animals.",
            minTier = 3,
        ),
        power(
            "blessed_companion", "Blessed Companion",
            "Select one animal companion, eidolon, familiar, or bonded mount; it gains DR 5/epic. This can be taken a second time at 6th tier or higher and a third time at 9th tier or higher, each time increasing the DR by 5.",
            minTier = 3,
        ),
        power(
            "divine_metamastery", "Divine Metamastery",
            "As a swift action, you can expend one use of mythic power and pick a metamagic feat you know that increases a spell's slot level by 0 or 1. For the next 10 rounds, you can apply it to any divine spell you cast without increasing the slot used or casting time. You can select this ability more than once, each time raising the maximum slot-level increase by 1 (to a max of 4).",
            minTier = 3,
        ),
        power(
            "divine_potency", "Divine Potency",
            "Choose one of your divine spellcasting classes. You gain four bonus 1st-level divine spell slots for that class. You can select this ability more than once; if you choose the same class again, you gain four bonus 2nd-level slots, then 3rd-level, and so on.",
            minTier = 3,
        ),
        power(
            "domain_immunity", "Domain Immunity",
            "You don't take damage or suffer harmful effects from spells on your domain spell list (or an oracle mystery's bonus spells), even ones you can't yet cast. If targeted by one, you can expend one use of mythic power to turn it back as if using spell turning. You must have the domain or mystery class feature to select this ability.",
            minTier = 3,
        ),
        power(
            "enduring_blessing", "Enduring Blessing",
            "Whenever you cast a spell with a duration of 10 minutes per level or longer on one willing target, you can change its duration to 24 hours (other duration conditions still apply). A creature can be subject to only one such spell at a time. Selecting this ability a second time at 6th tier extends it to spells with durations of 1 minute per level or longer.",
            minTier = 3,
        ),
        power(
            "hand_of_mercy", "Hand of Mercy",
            "If you have the channel energy ability, you can touch a creature and expend one use of channel energy to remove one of: dazed, fatigued, shaken, sickened, or staggered. At 6th tier, also cursed/exhausted/frightened/nauseated; at 9th tier, also blinded/deafened/paralyzed/stunned.",
            minTier = 3,
        ),
        power(
            "hurling_vengeance", "Hurling Vengeance",
            "Whenever wielding your deity's favored weapon or a paladin bonded weapon, you can throw it as if it had the returning and throwing weapon special abilities (retaining bonded abilities). Expending one use of mythic power as part of a full attack makes the weapon return immediately after each throw instead of before your next turn.",
            minTier = 3,
        ),
        power(
            "life_current", "Life Current",
            "When casting a cure/inflict spell or using a class feature using positive/negative energy, treat natural 1s rolled to heal or damage as 2s. You can select this ability up to four times, each time treating one more low number (2s as 3s, then 3s as 4s, then 4s as 5s) as the next higher value.",
            minTier = 3,
        ),
        power(
            "arcane_knowledge", "Arcane Knowledge",
            "Choose three 1st-level spells from the sorcerer/wizard spell list or three from the bard spell list; add them to your prepared list. You can select this ability up to three times, each time choosing three more spells and raising the max spell level by 1 (to 2nd, then 3rd). You must be a cleric or druid to select this ability.",
            minTier = 6,
        ),
        power(
            "conduit_of_divine_will", "Conduit of Divine Will",
            "As a standard action, you can expend one use of mythic power to use channel energy, use lay on hands, or cast any spell from your domain spell lists (of a level you could normally prepare). Doing so also grants spell resistance equal to 10 + your tier and a +4 sacred (or profane) bonus to AC for a number of rounds equal to your tier.",
            minTier = 6,
        ),
        power(
            "overcome_curse", "Overcome Curse",
            "You are immune to curse effects, including cursed magic items (though items with useful and cursed dual functions still work normally minus the curse). If you're an oracle, you can ignore your curse's negative effects.",
            minTier = 6,
        ),
        power(
            "servant_of_balance", "Servant of Balance",
            "Whenever a critical hit is confirmed against you, the attack deals normal damage instead of critical damage. Other effects that trigger only on a confirmed critical hit still affect you normally.",
            minTier = 6,
        ),
        power(
            "undying_healer", "Undying Healer",
            "Whenever you fall unconscious, a ghostly image of you manifests and can fly up to 30 feet on your turn each round to use lay on hands, channel energy to heal, or cast a conjuration (healing) spell you could cast (consuming the ability as normal). This image lasts a number of rounds equal to your tier and ends if you die or regain consciousness.",
            minTier = 6,
        ),
    )
}

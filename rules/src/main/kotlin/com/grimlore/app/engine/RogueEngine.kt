package com.grimlore.app.engine

import com.grimlore.app.content.RogueTalents
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Core Rogue numeric progressions that are situational rather than unconditional sheet totals. */
object RogueEngine {
    private val trapSenseFeature = Regex("rogue_trap_sense_[1-6]")

    fun trapfindingBonus(
        featureIds: Collection<String>,
        coreRogueLevel: Int,
        unchainedRogueLevel: Int,
    ): Int {
        val hasTrapfinding = featureIds.any {
            it == "rogue_trapfinding" || it == "rogue_unchained_trapfinding"
        }
        return if (hasTrapfinding) {
            (maxOf(coreRogueLevel, unchainedRogueLevel) / 2).coerceAtLeast(1)
        } else {
            0
        }
    }

    fun trapSenseBonus(featureIds: Collection<String>): Int =
        featureIds.count { trapSenseFeature.matches(it) }

    fun masterStrikeSaveDc(rogueLevel: Int, intelligenceModifier: Int): Int =
        10 + rogueLevel / 2 + intelligenceModifier

    fun hasImprovedEvasion(selectedOptionIds: Set<String>): Boolean =
        "rogue_advanced_talent_improved_evasion" in selectedOptionIds

    fun talentAction(
        id: String,
        rogueLevel: Int,
        intelligenceModifier: Int,
        sneakAttackDice: Int,
    ): ClassOptionActionSummary {
        val option = RogueTalents.all.firstOrNull { it.id == id }
        val category = if (id.startsWith("rogue_advanced_talent_")) "Advanced Rogue Talent" else "Rogue Talent"
        fun action(
            action: String,
            resourceId: String? = null,
            resourceCost: Int = if (resourceId == null) 0 else 1,
            damage: String? = null,
            saveDc: Int? = null,
            effect: String,
        ) = ClassOptionActionSummary(
            id = id,
            category = category,
            name = option?.name ?: id,
            action = action,
            resourceId = resourceId,
            resourceCost = resourceCost,
            damage = damage,
            saveDc = saveDc,
            effect = effect,
        )
        return when (id) {
            "rogue_talent_bleeding_attack" -> action(
                "With sneak attack",
                damage = "$sneakAttackDice bleed/round",
                effect = "Living target bleeds at the start of its turns; DC 15 Heal or any HP healing stops it. Does not stack with itself and bypasses DR.",
            )
            "rogue_talent_combat_trick" -> action("Build choice", effect = "Gain one qualifying combat feat. This talent may be selected multiple times.")
            "rogue_talent_fast_stealth" -> action("Passive", effect = "Move at full speed while using Stealth without the normal penalty.")
            "rogue_talent_finesse_rogue" -> action("Passive", effect = "Gain Weapon Finesse as a bonus feat.")
            "rogue_talent_ledge_walker" -> action("Passive", effect = "Use Acrobatics at full speed on narrow surfaces without penalty and do not become flat-footed while doing so.")
            "rogue_talent_major_magic" -> action(
                "Spell-like ability",
                resourceId = "rogue_major_magic",
                saveDc = 11 + intelligenceModifier,
                effect = "Chosen 1st-level sorcerer/wizard spell; 2/day; caster level $rogueLevel.",
            )
            "rogue_talent_minor_magic" -> action(
                "Spell-like ability",
                resourceId = "rogue_minor_magic",
                saveDc = 10 + intelligenceModifier,
                effect = "Chosen 0-level sorcerer/wizard spell; 3/day; caster level $rogueLevel.",
            )
            "rogue_talent_quick_disable" -> action("With Disable Device", effect = "Disable a trap in half the normal time, minimum 1 round.")
            "rogue_talent_resiliency" -> action(
                "Immediate when brought below 0 HP",
                resourceId = "rogue_resiliency",
                damage = "$rogueLevel temporary HP",
                effect = "Temporary HP last 1 minute and can prevent death; losing them can leave the rogue dying normally.",
            )
            "rogue_talent_rogue_crawl" -> action("While prone", effect = "Move at half speed, provoking normally; cannot take a 5-foot step while crawling.")
            "rogue_talent_slow_reactions" -> action("With sneak attack", effect = "Damaged opponent cannot make attacks of opportunity for 1 round.")
            "rogue_talent_stand_up" -> action("Free", effect = "Stand from prone as a free action; this still provokes while threatened.")
            "rogue_talent_surprise_attack" -> action("During surprise round", effect = "Opponents are flat-footed to the rogue even after they act.")
            "rogue_talent_trap_spotter" -> action("Automatic within 10 feet", effect = "GM secretly rolls an immediate Perception check to notice each nearby trap.")
            "rogue_talent_weapon_training" -> action("Build choice", effect = "Gain Weapon Focus with one chosen weapon as a bonus feat.")
            "rogue_advanced_talent_crippling_strike" -> action("With sneak attack", damage = "2 Strength damage", effect = "Every opponent damaged by sneak attack also takes the ability damage.")
            "rogue_advanced_talent_defensive_roll" -> action(
                "Reactive to qualifying combat blow",
                resourceId = "rogue_defensive_roll",
                effect = "Once/day when combat damage would reduce you to 0 or fewer HP, Reflex DC equals damage dealt; success halves damage. Requires awareness and Dexterity to AC; evasion does not apply.",
            )
            "rogue_advanced_talent_dispelling_attack" -> action(
                "With sneak attack",
                effect = "Targeted dispel against the target's lowest-level active spell; dispel check 1d20+$rogueLevel.",
            )
            "rogue_advanced_talent_feat" -> action("Build choice", effect = "Gain any feat for which the rogue qualifies. This talent may be selected multiple times.")
            "rogue_advanced_talent_improved_evasion" -> action("Passive", effect = "No Reflex-save damage on success and half on failure; no benefit while helpless.")
            "rogue_advanced_talent_opportunist" -> action("Attack of opportunity trigger", effect = "Once/round, make an AoO against a foe just damaged in melee by another character; counts against normal AoOs.")
            "rogue_advanced_talent_skill_mastery" -> action("Build choice / passive", effect = "Choose ${(3 + intelligenceModifier).coerceAtLeast(1)} skills; take 10 with them despite stress or distraction. This talent may be selected multiple times.")
            "rogue_advanced_talent_slippery_mind" -> action("1 round after failed enchantment save", effect = "Retry the same saving throw once at the same DC.")
            else -> action("Talent", effect = option?.description ?: "Selected rogue talent.")
        }
    }

    fun masterStrikeAction(
        rogueLevel: Int,
        abilityModifier: Int,
        unchained: Boolean = false,
    ): ClassOptionActionSummary =
        ClassOptionActionSummary(
            id = if (unchained) "rogue_unchained_master_strike" else "rogue_master_strike",
            category = "Rogue",
            name = "Master Strike",
            action = "With sneak attack",
            saveDc = masterStrikeSaveDc(rogueLevel, abilityModifier),
            effect = "Choose sleep 1d4 hours, paralysis 2d6 rounds, or death. Fortitude negates; a targeted creature is immune for 24 hours, and sneak-attack-immune creatures are immune.",
        )

    fun modifiers(
        featureIds: Collection<String>,
        coreRogueLevel: Int,
        unchainedRogueLevel: Int,
    ): List<StatModifier> = buildList {
        val trapfinding = trapfindingBonus(featureIds, coreRogueLevel, unchainedRogueLevel)
        if (trapfinding > 0) {
            add(StatModifier(StatTarget.SKILL, trapfinding, "perception", condition = ModifierCondition.AGAINST_TRAPS))
            add(StatModifier(StatTarget.SKILL, trapfinding, "disable_device", condition = ModifierCondition.AGAINST_TRAPS))
        }
        val trapSense = trapSenseBonus(featureIds)
        if (trapSense > 0) {
            add(StatModifier(StatTarget.SAVE_REFLEX, trapSense, condition = ModifierCondition.AGAINST_TRAPS))
            add(
                StatModifier(
                    StatTarget.ARMOR_CLASS,
                    trapSense,
                    bonusType = BonusType.DODGE,
                    condition = ModifierCondition.AGAINST_TRAPS,
                ),
            )
            add(
                StatModifier(
                    StatTarget.TOUCH_ARMOR_CLASS,
                    trapSense,
                    bonusType = BonusType.DODGE,
                    condition = ModifierCondition.AGAINST_TRAPS,
                ),
            )
        }
    }
}

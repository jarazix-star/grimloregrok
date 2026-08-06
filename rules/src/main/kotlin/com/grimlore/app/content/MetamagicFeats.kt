package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object MetamagicFeats {
    val apocalypticSpellMetamagic = FeatDef(
        id = "metamagic_apocalyptic_spell_metamagic",
        name = "Apocalyptic Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can alter a spell with an area of effect and a duration of instantaneous to become an apocalyptic spell.",
    )
    val aquaticSpellMetamagic = FeatDef(
        id = "metamagic_aquatic_spell_metamagic",
        name = "Aquatic Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "An aquatic spell functions normally underwater and requires no caster level check to cast, even if it has the fire descriptor . In addition, the spell can be cast from the surface into water and still be effective. Level Increase : +1 (an aquatic spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val authoritativeSpellMetamagic = FeatDef(
        id = "metamagic_authoritative_spell_metamagic",
        name = "Authoritative Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can alter any spell that targets a single creature to become an authoritative spell. When you cast an authoritative spell, choose one of the following activities to prohibit: move closer to you, move away from you, make a melee weapon attack, make a ranged weapon attack, cast an offensive spell, or cast a non-offensive spell.",
    )
    val benthicSpellMetamagic = FeatDef(
        id = "metamagic_benthic_spell_metamagic",
        name = "Benthic Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can modify a spell that deals acid, cold, electricity, or fire damage to deal damage through high-pressure water instead. The spell gains the water descriptor, and you can either replace the spell’s normal damage with bludgeoning damage or split the spell’s damage so that half is bludgeoning and half is of its normal type. Creatures with damage reduction apply their damage reduction to bludgeoning damage from a benthic spell, but the spell counts as bludgeoning and magic for the purposes of bypassing damage reduction .",
    )
    val blissfulSpellMetamagic = FeatDef(
        id = "metamagic_blissful_spell_metamagic",
        name = "Blissful Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can alter any spell that targets a single creature to become a blissful spell, although the exact effects of the metamagic vary depending on whether the spell is beneficial or offensive. A creature successfully hit by an offensive blissful spell (if the spell requires an attack roll ) or that fails its saving throw against an offensive blissful spell takes a –2 penalty on attack rolls and weapon damage rolls for 1 round. A beneficial blissful spell instead grants affected creatures a +2 morale bonus on skill checks and saving throws for 1 round in addition to its normal effects.",
    )
    val bouncingSpellMetamagic = FeatDef(
        id = "metamagic_bouncing_spell_metamagic",
        name = "Bouncing Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Whenever a bouncing spell targeting a single creature has no effect on its intended target (whether due to spell resistance or a successful saving throw ) you may, as a swift action , redirect it to target another eligible creature within range. The redirected spell behaves in all ways as if its new target were the original target for the spell. Spells that affect a target in any way (including a lesser effect from a successful saving throw ) may not be redirected in this manner. Level Increase : +1 (a bouncing spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val brackishSpellMetamagic = FeatDef(
        id = "metamagic_brackish_spell_metamagic",
        name = "Brackish Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "This feat can be applied only to spells with the water descriptor. You can modify the spell to surround you with a thin sheath of brackish salt water in addition to the spell’s normal effect. You gain DR /piercing equal to the spell’s level for 1 round after you finish casting the spell.",
    )
    val briskSpellMetamagic = FeatDef(
        id = "metamagic_brisk_spell_metamagic",
        name = "Brisk Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Dex 13+. You can alter spells that grant a creature a movement type it doesn’t normally have to increase the speed for that movement type by 10 feet. Level Increase : +0 (a brisk spell uses a spell slot equal to the spell’s normal spell level.)",
    )
    val burningSpellMetamagic = FeatDef(
        id = "metamagic_burning_spell_metamagic",
        name = "Burning Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "The acid or fire effects of the affected spell adhere to the creature, causing more damage the next round. When a creature takes acid or fire damage from the affected spell, that creature takes damage equal to 2x the spell’s actual level at the start of its next turn. The damage is acid or fire, as determined by the spell’s descriptor. If a burning spell has both the fire and acid descriptor, the caster chooses what kind of damage is dealt by the burning spell effect. Level Increase : +2 (a burning spell uses up a slot two levels higher than the spell’s actual level.)",
    )
    val centeredSpellMetamagic = FeatDef(
        id = "metamagic_centered_spell_metamagic",
        name = "Centered Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 3),
        ),
        benefit = "Prerequisite: Spellcraft 3 ranks. You can center the area of a spell with an area effect and duration of instantaneous on you, and exclude yourself from the effects of the spell. Your familiar (if any) is also excluded from the effect, provided that it is in your square and at least one size category smaller than you.",
    )
    val cherryBlossomSpellMetamagic = FeatDef(
        id = "metamagic_cherry_blossom_spell_metamagic",
        name = "Cherry Blossom Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When a living creature takes damage from the affected spell, that creature also takes 2 points of damage to Strength , Dexterity , and Constitution or 2 points of damage to Intelligence , Wisdom , and Charisma (your choice). If the spell does not normally allow a save, the target can attempt a Fortitude save to negate the effect. Ageless or immortal creatures are immune to this effect. This is a magical aging effect, but it does not alter the creature’s true age—it merely simulates the effects of old age on the flesh or the reversion to a more infantile mental age. A cherry blossom spell uses up a slot 3 levels higher than the spell’s actual level. Spells that don’t deal damage don’t benefit from this feat.",
    )
    val coaxingSpellMetamagic = FeatDef(
        id = "metamagic_coaxing_spell_metamagic",
        name = "Coaxing Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_dungeoneering", 6),
        ),
        benefit = "Prerequisite: Spell Focus ( enchantment ), Knowledge (dungeoneering) 6 ranks. This feat only works with mind-affecting effects. A coaxing spell affects mindless oozes and vermin as if they weren’t mindless, but has no effect on other creature types. Level Increase : +2 (a coaxing spell uses a spell slot 2 levels higher than the spell’s actual level.)",
    )
    val concussiveSpellMetamagic = FeatDef(
        id = "metamagic_concussive_spell_metamagic",
        name = "Concussive Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "With sonic damage comes a concussive wave of energy that rattles creatures affected by the spell. A concussive spell causes creatures that take damage from a spell that has the sonic descriptor to take a –2 penalty on attack rolls , saving throws , skill checks, and ability checks for a number of rounds equal to the actual spell level of the spell. A concussive spell only affects spells with the sonic descriptor. Level Increase : +2 (a concussive spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val conditionalSpellMetamagic = FeatDef(
        id = "metamagic_conditional_spell_metamagic",
        name = "Conditional Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A conditional spell is subject to the rules laid out in the spell conditional favor . Metamagic Adjustment : +1 (a conditional spell takes up a spell slot 1 level higher than normal.)",
    )
    val consecrateSpellMetamagic = FeatDef(
        id = "metamagic_consecrate_spell_metamagic",
        name = "Consecrate Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Aasimar , able to prepare or cast consecrate . A consecrated spell is treated as a maximized spell against evil creatures and creatures with the evil subtype. Against all other creatures, this feat does not modify the spell in any way (for example, a consecrated fireball acts as a normal fireball against neutral or good creatures). This feat does not stack with Maximize Spell . Level Increase : +2 (a consecrated spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val contagiousSpellMetamagic = FeatDef(
        id = "metamagic_contagious_spell_metamagic",
        name = "Contagious Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can apply Contagious Spell only to targeted spells that are harmful to their target and don’t have a range of personal; a contagious spell never spreads to someone who would benefit from being the target of the spell. Benefit(s) : A caster level check to dispel or remove a contagious spell that fails by 5 or more causes it to spread from the original target to the creature that attempted to remove it. The spell spreads to the new target regardless of its normal range or any special targeting requirement like a melee or ranged touch attack . The spell is treated as if you had just cast it on the new target. The new target receives a saving throw or the benefit of spell resistance (if applicable) if the spell normally allows it. Level Increase : +2 (an contagious spell uses up a spell slot 2 levels higher than the spell’s actual level.) A contagious spell can be identified normally as it is being cast with a successful Spellcraft check.",
    )
    val contingentSpellMetamagic = FeatDef(
        id = "metamagic_contingent_spell_metamagic",
        name = "Contingent Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Ability to cast cure spells (a cure spell is any spell with “cure” in its name). A contingent spell infuses a target with a dormant healing or restorative spell that can trigger when the target needs it the most. This metamagic feat can be applied to only cure spells; breath of life ; or any harmless spell that can be used to remove ability score damage, ability score drain, or a negative condition or effect (including break enchantment , neutralize poison , and remove disease ). When you cast a contingent spell, you must set a specific trigger that dictates under what circumstances the target is immediately subject to the spell’s effects (for instance, “ When the target dies , breath of life takes effect ”). The contingent spell’s effects can remain dormant within the target for up to 10 minutes per caster level you have. A creature can be infused with only one contingent spell at a time. Metamagic Adjustment : +2 (a contingent spell uses up a spell slot 2 levels higher than the spell’s actual level.)",
    )
    val cryptSpellMetamagic = FeatDef(
        id = "metamagic_crypt_spell_metamagic",
        name = "Crypt Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can enhance any spell that inflicts hit point damage to become a crypt spell. A creature that dies within 1 round of being damaged by a crypt spell is considered to have been killed by a death effect for the purpose of being returned to life. An undead creature damaged by a crypt spell gains the sickened condition for a number of rounds equal to the spell’s original spell level; this duration is halved if the undead creature succeeds at its saving throw against the spell. If the spell does not allow a save, the target can attempt a Will save to negate the sickened effect. A crypt spell gains the death descriptor .",
    )
    val dazingSpellMetamagic = FeatDef(
        id = "metamagic_dazing_spell_metamagic",
        name = "Dazing Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can modify a spell to daze a creature damaged by the spell. When a creature takes damage from this spell, they become dazed for a number of rounds equal to the original level of the spell. If the spell allows a saving throw , a successful save negates the daze effect. If the spell does not allow a save, the target can make a Will save to negate the daze effect. If the spell effect also causes the creature to become dazed , the duration of this metamagic effect is added to the duration of the spell. Level Increase : +3 (a dazing spell uses up a spell slot three levels higher than the spell’s actual level.",
    )
    val delayedSpellMetamagic = FeatDef(
        id = "metamagic_delayed_spell_metamagic",
        name = "Delayed Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A delayed spell can be activated as a standard action anytime within 1 minute per spell level of being cast. Only spells that target one or more squares or grid intersections can be affected by Delayed Spell, and the target (as well as any other variables determined at the time of casting) cannot be changed once the delayed spell is cast. You can have as many delayed spells as you wish at any given time, but only one spell can be triggered in a single standard action . Though a delayed spell does not manifest until it is triggered, it emits a magical aura as normal and can be identified with Knowledge (arcana) as a spell effect in place. Level Increase : +1 (a delayed spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val disruptiveSpellMetamagic = FeatDef(
        id = "metamagic_disruptive_spell_metamagic",
        name = "Disruptive Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Targets affected by a disruptive spell must make concentration checks when using spells or spell-like abilities (DC equals the save DC of the disruptive spell plus the level of the spell being cast) for 1 round. Targets that avoid the spell’s effects avoid this feat’s effect as well. Level Increase : +1 (a disruptive spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val echoingSpellMetamagic = FeatDef(
        id = "metamagic_echoing_spell_metamagic",
        name = "Echoing Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When you cast an echoing spell, it does not disappear entirely from memory, and you can cast it one additional time during that day. No effect that allows you to reprepare or recast a spell can affect the echoed spell. Level Increase : +3 (an echoing spell uses up a spell slot three levels higher than the spell’s actual level.)",
    )
    val eclipsedSpellMetamagic = FeatDef(
        id = "metamagic_eclipsed_spell_metamagic",
        name = "Eclipsed Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Only spells that create areas of light or darkness can be eclipsed spells. If the eclipsed spell creates an area that shines like a torch or raises the light level by one step, you can choose to have the spell lower the illumination level in the affected area by one step, functioning like darkness . If the eclipsed spell creates an area that shines like daylight or raises the light level by two steps, you can choose to have the spell lower the illumination level in the affected area by two steps and create an area of magical darkness , functioning like deeper darkness .",
    )
    val ectoplasmicSpellMetamagic = FeatDef(
        id = "metamagic_ectoplasmic_spell_metamagic",
        name = "Ectoplasmic Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "An ectoplasmic spell has full effect against incorporeal or ethereal creatures. Level Increase : +1 (an ectoplasmic spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val elementalSpellMetamagic = FeatDef(
        id = "metamagic_elemental_spell_metamagic",
        name = "Elemental Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Choose one energy type: acid, cold, electricity, or fire. You may replace a spell’s normal damage with that energy type or split the spell’s damage, so that half is of that energy type and half is of its normal type. Level Increase : +1 (an elemental spell uses up a spell slot one level higher than the spell’s actual level.) You can gain this feat multiple times. Each time you must choose a different energy type.",
    )
    val encouragingSpellMetamagic = FeatDef(
        id = "metamagic_encouraging_spell_metamagic",
        name = "Encouraging Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("diplomacy", 6),
        ),
        benefit = "Prerequisite: Cha 13, Diplomacy 6 ranks. Any morale bonus granted by an encouraging spell is increased by 1. Level Increase : +1 (an encouraging spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val familiarSpellMetamagic = FeatDef(
        id = "metamagic_familiar_spell_metamagic",
        name = "Familiar Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Spellcaster with familiar class feature. You can transfer a prepared spell to your familiar , allowing the familiar to cast that spell at a later time. Variables that rely on caster level function according to your caster level , not your familiar’s Hit Dice , though your familiar’s Intelligence may influence how precisely it can follow your instructions on how to use these spells. If you are a spontaneous caster, you must select a specific spell with which to imbue your familiar ; you cannot imbue your familiar with an open spell slot.",
    )
    val fearsomeSpellMetamagic = FeatDef(
        id = "metamagic_fearsome_spell_metamagic",
        name = "Fearsome Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When a creature takes damage from a fearsome spell, if that creature failed its save against the spell, it becomes shaken for a number of rounds equal to the spell’s original level. If the spell doesn’t allow a save, creatures harmed by it can attempt a Will save (against the same DC the spell would have if it did allow a save) to negate the shaken effect. If the spell effect already causes creatures to become shaken , on a failed save, add the duration of this metamagic effect to the duration of the shaken condition imposed by the spell. A fearsome spell can’t cause a creature to become frightened , even if that creature is already shaken . Level Increase : +2 (a fearsome spell uses up a spell slot 2 levels higher than the spell’s actual level.",
    )
    val flaringSpellMetamagic = FeatDef(
        id = "metamagic_flaring_spell_metamagic",
        name = "Flaring Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "The electricity, fire, or light effects of the affected spell create a flaring that dazzles creatures that take damage from the spell. A flare spell causes a creature that takes fire or electricity damage from the affected spell to become dazzled for a number of rounds equal to the actual level of the spell. A flaring spell only affects spells with a fire, light, or electricity descriptor. Level Increase : +1 (a flaring spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val fleetingSpellMetamagic = FeatDef(
        id = "metamagic_fleeting_spell_metamagic",
        name = "Fleeting Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A fleeting spell’s duration becomes dismissible, if it is not already. You can dismiss your own fleeting spell as a swift action . When you dismiss a fleeting spell, its lingering aura cannot be detected by magic unless the caster succeeds at a caster level check against a DC equal to 11 + your caster level . The DC of dispel checks to counter a fleeting spell is reduced by 2, and once active, dispel magic removes a fleeting spell without a caster level check. A fleeting spell has half its normal duration (with an extended fleeting spell, these duration adjustments cancel out). Only spells with a duration of at least 2 rounds can be made fleeting, and instantaneous or permanent spells cannot be fleeting spells. It is a standard action to dismiss a dismissible spell, and only spells whose Duration entry is marked with a D are dismissible. Level Increase : +0 (a fleeting spell does not use up a higher-level spell slot than the spell’s actual level.",
    )
    val focusedSpellMetamagic = FeatDef(
        id = "metamagic_focused_spell_metamagic",
        name = "Focused Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When casting a spell that affects or targets more than one creature, you can choose one target or creature within the spell effect. That creature’s saving throw DC to resist the spell is increased by +2. You must choose which target to focus the spell on before casting the spell. Level Increase : +1 (a focused spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val furiousSpellMetamagic = FeatDef(
        id = "metamagic_furious_spell_metamagic",
        name = "Furious Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A furious spell that deals hit point damage adds twice the spell’s original level to the amount of damage dealt by the spell. Spells that affect multiple targets deal the extra damage once to each target, regardless of whether the spell deals its damage all at once or in multiple hits (in the latter case, add the extra damage to the first hit against each target). In addition, a furious spell can be cast while the caster is enraged, including during a barbarian rage or while affected by a rage spell. Even a furious spell that requires an emotion component can be cast while enraged. The caster gains a +2 circumstance bonus on concentration checks and caster level checks related to casting a furious spell if she is enraged. Level Increase : +1 (a furious spell uses up a spell slot 1 level higher than the spell’s actual level.",
    )
    val intensifiedSpellMetamagic = FeatDef(
        id = "metamagic_intensified_spell_metamagic",
        name = "Intensified Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "An intensified spell increases the maximum number of damage dice by 5 levels. You must actually have sufficient caster levels to surpass the maximum in order to benefit from this feat. No other variables of the spell are affected, and spells that inflict damage that is not modified by caster level are not affected by this feat. Level Increase : +1 (an intensified spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val intuitiveSpellMetamagic = FeatDef(
        id = "metamagic_intuitive_spell_metamagic",
        name = "Intuitive Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "An intuitive spell can be cast with no thought components . Spells without thought components are not affected. Level Increase : +1 (an intuitive spell uses up a spell slot 1 level higher than the spell’s actual level.",
    )
    val jinxedSpellMetamagic = FeatDef(
        id = "metamagic_jinxed_spell_metamagic",
        name = "Jinxed Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Any two metamagic feats , Halfling Jinx alternate racial trait . Any creature that fails its saving throw against a jinxed spell also suffers the effects of your jinx. This feat has no effect on spells that do not allow a saving throw . If the spell affects an area or multiple creatures, you must select one creature to take the jinx, unless you have the Area Jinx feat; if you have the Area Jinx feat, choose a jinx burst area within the spell’s area or among its targets and apply the jinx to those in the burst that failed their save. Level Increase : +1 (a jinxed spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val latentCurseMetamagic = FeatDef(
        id = "metamagic_latent_curse_metamagic",
        name = "Latent Curse",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can alter a spell with the curse descriptor to target an object rather than a person. Your spell immediately targets the next creature to pick up, handle, or interact with the object as if that creature were the spell’s original target.",
    )
    val lingeringSpellMetamagic = FeatDef(
        id = "metamagic_lingering_spell_metamagic",
        name = "Lingering Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You may cause an instantaneous spell that affects an area to persist until the beginning of your next turn. Those already in the area suffer no additional harm, but other creatures or objects entering the area are subject to its effects. A lingering spell with a visual manifestation obscures vision, providing concealment (20% miss chance) beyond 5 feet and total concealment (50% miss chance) beyond 20 feet. Level Increase : +1 (a lingering spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val logicalSpellMetamagic = FeatDef(
        id = "metamagic_logical_spell_metamagic",
        name = "Logical Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A logical spell can be cast without emotion components . Spells that don’t require emotion components are not affected. Level Increase : +1 (a logical spell uses up a spell slot 1 level higher than the spell’s actual level.",
    )
    val mercifulSpellMetamagic = FeatDef(
        id = "metamagic_merciful_spell_metamagic",
        name = "Merciful Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can alter spells that inflict damage to inflict nonlethal damage instead. Spells that inflict damage of a particular type (such as fire) inflict nonlethal damage of that same type. Level Increase : None (a merciful spell does not use up a higher-level spell slot than the spell’s actual level.)",
    )
    val murkySpellMetamagic = FeatDef(
        id = "metamagic_murky_spell_metamagic",
        name = "Murky Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can apply Murky Spell only to a mist or fog spell that normally doesn’t work underwater, such as cloudkill , fog cloud , mind fog , obscuring mist , or solid fog . When cast underwater, a murky spell clouds the water with sediments, producing roughly the same effects as the normal spell would above water except as follows. Due to the dilution, a murky spell has only one-tenth of the duration of a normal spell (generally 1 minute per level, though mind fog lasts 3 minutes), but this reduction doesn’t affect the duration of secondary effects like mind fog ’s mental penalties. Abilities that see through mist and fog can’t see through a murky spell unless they also specifically see through murky water (like the mistsight universal monster rule). Instead of wind, currents can disperse a murky spell; any current with a speed of at least 10 feet disperses a murky spell in 1 round. A murky spell has no effect above the water. A murky spell uses up a slot the same spell level as the spell’s actual level.",
    )
    val persistentSpellMetamagic = FeatDef(
        id = "metamagic_persistent_spell_metamagic",
        name = "Persistent Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Whenever a creature targeted by a persistent spell or within its area succeeds on its saving throw against the spell, it must make another saving throw against the effect. If a creature fails this second saving throw , it suffers the full effects of the spell, as if it had failed its first saving throw . Level Increase : +2 (a persistent spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val piercingSpellMetamagic = FeatDef(
        id = "metamagic_piercing_spell_metamagic",
        name = "Piercing Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When you cast a piercing spell against a target with spell resistance , it treats the spell resistance of the target as 5 lower than its actual SR. Level Increase : +1 (a piercing spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val reachSpellMetamagic = FeatDef(
        id = "metamagic_reach_spell_metamagic",
        name = "Reach Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can alter a spell with a range of touch, close, or medium to increase its range to a higher range category, using the following order: touch, close, medium, and long. Level Increase : Special. A reach spell uses up a spell slot one level higher than the spell’s actual level for each increase in range category. For example, a spell with a range of touch increased to long range uses up a spell slot three levels higher.",
    )
    val rimeSpellMetamagic = FeatDef(
        id = "metamagic_rime_spell_metamagic",
        name = "Rime Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "The frost of your cold spell clings to the target, impeding it for a short time. A rime spell causes creatures that takes cold damage from the spell to become entangled for a number of rounds equal to the original level of the spell. Level Increase : +1 (a rime spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val scarringSpellMetamagic = FeatDef(
        id = "metamagic_scarring_spell_metamagic",
        name = "Scarring Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When a creature fails a saving throw against a scarring spell, for the next 24 hours that creature takes a —2 penalty on saving throws against emotion and fear effects you create, and a —1 penalty on saving throws against other emotion and fear effects. Penalties from multiple scarring spells don’t stack. This metamagic feat can be applied only to spells with the emotion or fear descriptor . Level Increase : +1 (a scarring spell uses up a spell slot 1 level higher than the spell’s actual level.",
    )
    val scoutingSummonsMetamagic = FeatDef(
        id = "metamagic_scouting_summons_metamagic",
        name = "Scouting Summons",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Spell Focus ( conjuration ), ability to cast magic jar . When casting a conjuration ( summoning ) spell that summons a single creature, you can possess the creature as per magic jar (but with no receptacle necessary). Level Increase : +2 (a scouting summons spell uses up a spell slot 2 levels higher than the spell’s actual level.)",
    )
    val seekingSpellMetamagic = FeatDef(
        id = "metamagic_seeking_spell_metamagic",
        name = "Seeking Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A seeking spell’s range can bend around obstacles to reach the intended target. You can define the route yourself or unambiguously identify a target and allow the spell to determine its own path. However, the spell fails if it would have to travel farther than its maximum range to reach the identified target. A ranged attack roll made to deliver a seeking spell is not subject to cover or concealment . In order to benefit from this feat, the selected spell must have a range greater than touch and target one or more creatures, or it must require the caster to make a ranged touch attack . Level Increase : +2 (a seeking spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val selectiveSpellMetamagic = FeatDef(
        id = "metamagic_selective_spell_metamagic",
        name = "Selective Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 10),
        ),
        benefit = "Prerequisite: Spellcraft 10 ranks. When casting a selective spell with an area effect and a duration of instantaneous, you can choose a number of targets in the area equal to the ability score modifier used to determine bonus spells of the same type ( Charisma for bards , oracles , paladins , sorcerers , and summoners ; Intelligence for witches and wizards ; Wisdom for clerics , druids , inquisitors , and rangers ). These targets are excluded from the effects of your spell. Level Increase : +1 (a selective spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val shadowGraspMetamagic = FeatDef(
        id = "metamagic_shadow_grasp_metamagic",
        name = "Shadow Grasp",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasFeat("metamagic_tenebrous_spell_metamagic"),
            Prerequisite.HasFeat("metamagic_umbral_spell_metamagic"),
        ),
        benefit = "Prerequisite: Tenebrous Spell , Umbral Spell . When you cast a spell with the darkness descriptor that affects an area, creatures in the area are entangled . If the spell allows a saving throw, a successful save negates the entangle effect. If the spell does not normally allow a save, a creature can make a Reflex save (DC = the spell’s DC if it had a saving throw) to negate the effect. If the spell allows spell resistance , failing to overcome a creature’s spell resistance means it is not entangled . An entangled creature remains so as long as it is in the area of the spell and for 1 round after it leaves. A creature that leaves and reenters the area must make a new saving throw to avoid becoming entangled . Creatures that succeed at a save to resist being entangled do not have to make additional saves if they stay within the darkened area. You are never impeded by the effects of your spells modified by this feat. Level Increase : +1 (a shadow grasp spell uses up a slot one level higher than the spell’s actual level.)",
    )
    val sickeningSpellMetamagic = FeatDef(
        id = "metamagic_sickening_spell_metamagic",
        name = "Sickening Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can modify a spell to sicken a creature damaged by the spell. When a creature takes damage from this spell, they become sickened for a number of rounds equal to the original level of the spell. If the spell allows a saving throw , a successful save negates the sickening effect. If the spell does not allow a save, the target can make a Fortitude save to negate the sickening effect. If the spell effect also causes the creature to become sickened , the duration of this metamagic effect is added on to the duration of the spell. Level Increase : +2 (a sickening spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val snuffingSpellMetamagic = FeatDef(
        id = "metamagic_snuffing_spell_metamagic",
        name = "Snuffing Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can modify a spell to extinguish magical and non-magical light sources that the target has. The first time a creature takes damage from or fails a saving throw against a snuffing spell, any non-magical light sources it has are immediately extinguished and you can attempt to dispel any active spells with the light descriptor that are affecting the target as if you had also cast the targeted version of dispel magic . Spells that do not target creatures can’t be snuffing spells.",
    )
    val solarSpellMetamagic = FeatDef(
        id = "metamagic_solar_spell_metamagic",
        name = "Solar Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Spells that do not inflict damage do not benefit from this feat. Benefit(s) : Any spell you cast with the [light] descriptor is fortified with the cleansing energies of the sun. If the spell creates an area of light, all creatures are dazzled for as long as they remain within the spell’s area. Oozes, fungal creatures , creatures from the Shadow Plane , and undead must also succeed at a Will save (DC 10 + the spell level + your Wisdom or Charisma bonus) or take a –2 penalty on attack rolls , damage rolls, saving throws, skill checks, and ability checks for as long as they remain within the spell’s area. If the spell normally dazzles or blinds affected creatures with a duration other than instantaneous or permanent, the duration of that effect is increased by a number of rounds equal to the spell’s original level. Saving throws to remove the effect early still apply and can bypass this increase. Level Increase : +1 (a solar spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val solidShadowsMetamagic = FeatDef(
        id = "metamagic_solid_shadows_metamagic",
        name = "Solid Shadows",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Spell Focus ( illusion ). When casting greater shadow conjuration , greater shadow evocation , shadow conjuration , or shadow evocation (and, at the GM’s discretion, any similar spell with the shadow descriptor that mimics a spell of another school), that spell is 20% more real than normal. Level Increase : +1 (a solid shadows spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val steamSpellMetamagic = FeatDef(
        id = "metamagic_steam_spell_metamagic",
        name = "Steam Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can apply Steam Spell only to a spell with the fire descriptor . A steam spell works underwater without a caster level check, but it requires a caster level check to function above water. A steam spell uses up a slot the same spell level as the spell’s actual level.",
    )
    val studiedSpellMetamagic = FeatDef(
        id = "metamagic_studied_spell_metamagic",
        name = "Studied Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When casting a studied spell, designate one target affected by the spell. Attempt an appropriate Knowledge check based on that target’s creature type as you cast the spell. The DC for this check is equal to 20 + the creature’s CR based on its race and not including any class levels or template (a creature that is defined by class levels has an effective CR of 0 for this ability). If you succeed, your studied spell ignores any energy resistance or damage reduction the target has because of its race as well as any bonuses on saving throws against the spell granted by the target’s race (such as the bonus from a dwarf’s hardy ability or a halfling’s halfling luck ability). Your studied spell doesn’t ignore energy resistance , damage reduction , or saving throw bonuses granted by other spells and effects. If you fail the Knowledge check, the spell still has its normal effects. Level Increase : +2 (a studied spell uses up a spell slot 2 levels higher than the spell’s actual level.)",
    )
    val stygianSpellMetamagic = FeatDef(
        id = "metamagic_stygian_spell_metamagic",
        name = "Stygian Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can enhance any spell with the water descriptor that targets at least one creature to become a Stygian spell. Any creature successfully hit by a Stygian spell (if the spell requires an attack roll ) or that fails its saving throw against a Stygian spell must succeed at a Will save (using the save DC of the original spell) or suffer the fugue lesser madness in addition to the spell’s normal effects. If the attack is a confirmed critical hit or the original saving throw result is a natural 1, the creature must instead succeed at a Will save (again using the same DC) or suffer the amnesia greater madness (Horror Adventures 186). Madness gained this way lasts indefinitely, but can be treated using the normal methods for curing madness. This is a mind-affecting effect, and creatures native to the River Styx are immune to it.",
    )
    val stylizedSpellMetamagic = FeatDef(
        id = "metamagic_stylized_spell_metamagic",
        name = "Stylized Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 5),
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Bluff 5 ranks, Spellcraft 5 ranks. A stylized spell has slightly different verbal and somatic components than normal, and the spell effect appears noticeably different. The Spellcraft DC to identify a stylized spell as it is being cast is 10 higher than normal. Level Increase : +1 (a stylized spell uses up a spell slot 1 level higher than the spell’s actual level.) *Special : When you cast a spell modified by this feat, you can reduce the DC of the Spellcraft or Knowledge (arcana) check to identify the spell by 5 to disguise the spell in one of the following ways. Source PPC:ISI",
    )
    val tenaciousSpellMetamagic = FeatDef(
        id = "metamagic_tenacious_spell_metamagic",
        name = "Tenacious Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Increase the DC of caster level checks to counter or dispel a tenacious spell by 2. If a tenacious spell is dispelled or dismissed, it lasts for 1d4 further rounds (to a maximum of the spell’s normal duration) before ending (this does not occur if antimagic field or a similar spell or effect suppresses or ends the spell’s effect without dispelling or dismissing it). The lingering auras of tenacious spells detectable with detect magic last for twice as long as usual after the spells end. Level Increase : +1 (a tenacious spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val tenebrousSpellMetamagic = FeatDef(
        id = "metamagic_tenebrous_spell_metamagic",
        name = "Tenebrous Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "When you cast a tenebrous spell in darkness or dim light, the spell’s effective caster level and any associated save DCs are increased by 1. Any attempts at dispelling a tenebrous spell in darkness or dim light take a –2 penalty on the dispel check.",
    )
    val thanatopicSpellMetamagic = FeatDef(
        id = "metamagic_thanatopic_spell_metamagic",
        name = "Thanatopic Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 6),
        ),
        benefit = "Prerequisite: Knowledge (religion) 6 ranks, Spell Focus ( necromancy ). A thanatopic spell pierces defenses and immunities that protect against death effects, negative levels , and energy drain , affecting the target as if the protective barrier did not exist. Level Increase : +2 (a thanatopic spell uses up a spell slot two levels higher than the spell’s actual level.) Defenses such as death ward negate death effects, negative levels , and energy drain . Undead are immune to these attacks.",
    )
    val threateningIllusionMetamagic = FeatDef(
        id = "metamagic_threatening_illusion_metamagic",
        name = "Threatening Illusion",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Spell Focus ( illusion ), gnome . You can use this metamagic feat only on illusion (figment) spells. Level Increase : +1 (a threatening illusion takes up a spell slot one level higher than normal.) Illusion spells do not threaten squares.",
    )
    val threnodicSpellMetamagic = FeatDef(
        id = "metamagic_threnodic_spell_metamagic",
        name = "Threnodic Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 6),
        ),
        benefit = "Prerequisite: Knowledge (religion) 6 ranks, Spell Focus ( necromancy ). This feat only works on mind-affecting spells. A threnodic spell affects undead creatures (even mindless undead ) as if they weren’t immune to mind-affecting effects, but has no effect on living creatures. Level Increase : +2 (a threnodic spell uses up a spell slot two level higher than the spell’s actual level.) Undead are immune to mind-affecting effects.",
    )
    val thunderingSpellMetamagic = FeatDef(
        id = "metamagic_thundering_spell_metamagic",
        name = "Thundering Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can modify a spell to deafen a creature damaged by the spell. When a creature takes damage from this spell, it becomes deafened for a number of rounds equal to the original level of the spell. If the spell allows a saving throw , a successful save negates the deafening effect. If the spell does not allow a save, the target can make a Fortitude save to negate the deafening effect. If the spell effect also causes the creature to become deafened , the duration of this metamagic effect is added to the duration of the spell. Level Increase : +2 (a thundering spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val topplingSpellMetamagic = FeatDef(
        id = "metamagic_toppling_spell_metamagic",
        name = "Toppling Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "The impact of your force spell is strong enough to knock the target prone . If the target takes damage, fails its saving throw , or is moved by your force spell, make a trip check against the target, using your caster level plus your casting ability score bonus ( Wisdom for clerics , Intelligence for wizards , and so on). This does not provoke an attack of opportunity . If the check fails, the target cannot attempt to trip you or the force effect in response. Level Increase : +1 (a toppling spell uses up a spell slot one level higher than the spell’s actual level.)",
    )
    val toxicSpellMetamagic = FeatDef(
        id = "metamagic_toxic_spell_metamagic",
        name = "Toxic Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 5),
            Prerequisite.HasClassFeature("alchemist_poison_use"),
        ),
        benefit = "Prerequisite: Craft ( poison ) 5 ranks, ability to cast 2nd-level spells, poison use class feature. You can use 1 dose of contact, ingested, inhaled, or injury poison as an additional material component for a spell you cast. This spell gains the poison descriptor . Select a single creature affected by the spell. If that creature fails its saving throw against the spell, it must also attempt a saving throw against the poison used as a material component. If the target fails the save against the poison , the poison takes effect immediately, ignoring any onset time. The poison uses its save DC (rather than the save DC of the spell), but is modified by any effects that increase the spell’s DC (such as Spell Focus ). This feat works only with spells whose effects can be negated by a successful Fortitude save. Level Increase : +1 (a toxic spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val traumaticSpellMetamagic = FeatDef(
        id = "metamagic_traumatic_spell_metamagic",
        name = "Traumatic Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "A traumatic spell causes lingering memories of pain and suffering in creatures harmed by it. When a creature fails a saving throw against a traumatic spell, the next time it sleeps it must succeed at a Will save with a DC equal to the original spell’s DC or be affected as if by nightmare . Each time the target fails its save, it must save again the following night or be affected by another nightmare, though the save DC decreases by 2 each night after the first. Level Increase : +2 (a traumatic spell uses up a spell slot 2 levels higher than the spell’s actual level.",
    )
    val trickSpellMetamagic = FeatDef(
        id = "metamagic_trick_spell_metamagic",
        name = "Trick Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "Prerequisite: Ability to cast 1st-level spells, chaotic neutral alignment , worshiper of a deity of trickery, lust, and revenge. Only enchantment spells that affect a single target and can be negated with a successful Will save can be trick spells. If the target fails its Will save against a trick spell, in addition to the spell’s normal effects, the target also clumsily hinders itself. Immediately attempt a special combat maneuver check (1d20 + your caster level + your Charisma bonus) to perform a dirty trick combat maneuver against the target. Any feats you have that apply to dirty trick maneuvers (such as Greater Dirty Trick ) also apply to this check. Level Increase : +1 (a trick spell takes up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val tumultuousSpellMetamagic = FeatDef(
        id = "metamagic_tumultuous_spell_metamagic",
        name = "Tumultuous Spell",
        types = setOf(FeatType.METAMAGIC),
        benefit = "You can enhance any spell that targets a single creature to become a tumultuous spell. A creature hit by a tumultuous spell (if the spell requires an attack roll ) or that fails its saving throw against a tumultuous spell immediately moves 1d4×5 feet in a random direction. This movement does not provoke attacks of opportunity . If this movement would force a creature into a solid object or another creature, the movement ends harmlessly just before impact.",
    )
    val umbralSpellMetamagic = FeatDef(
        id = "metamagic_umbral_spell_metamagic",
        name = "Umbral Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasFeat("metamagic_tenebrous_spell_metamagic"),
        ),
        benefit = "Prerequisite: Tenebrous Spell . An umbral spell gains the darkness descriptor . As long as the spell is in effect, the creature or object affected radiates darkness in a 10-foot radius, reducing illumination similar to the effects of the darkness spell. Nonmagical sources of light, such as torches or lanterns, do not increase the light level in this area. Magical light sources only increase the light level in an area affected by an umbral spell if they are of a higher level than the umbral spell’s unmodified spell level. This effect does not stack with itself or with any other effect that creates darkness. Level Increase : +2 (an umbral spell uses up a spell slot two levels higher than the spell’s actual level.)",
    )
    val vastSpellMetamagic = FeatDef(
        id = "metamagic_vast_spell_metamagic",
        name = "Vast Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(3),
        ),
        benefit = "Prerequisite: Caster level 3rd. You can alter a spell that targets a number of creatures no more than 30 feet apart, such as haste . The maximum distance apart of those you target with the spell increases to 60 feet. Level Increase : +1 (a vast spell uses up a spell slot 1 level higher than the spell’s actual level.)",
    )
    val verdantSpellMetamagic = FeatDef(
        id = "metamagic_verdant_spell_metamagic",
        name = "Verdant Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 6),
        ),
        benefit = "Prerequisite: Spell Focus ( enchantment ), Knowledge (nature) 6 ranks. A verdant spell affects plant creatures (even mindless plant creatures) as if they weren’t immune to mind-affecting effects, but it has no effect on other types of creatures. This feat works only on mind-affecting spells. Level Increase : +2 (a verdant spell uses up a spell slot 2 levels higher than the spell’s actual level.) Creatures of the plant type are immune to mind-affecting effects.",
    )
    val yaiMimicSpellMetamagic = FeatDef(
        id = "metamagic_yai_mimic_spell_metamagic",
        name = "Yai-Mimic Spell",
        types = setOf(FeatType.METAMAGIC),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 15),
            Prerequisite.HasFeat("still_spell"),
        ),
        benefit = "Prerequisite: Int 15, Still Spell . You can modify a ray spell to issue from the center of your forehead, where the third eye would be on a yai. This spell doesn’t require somatic components . Level Increase : +3 (a yai-mimic spell uses up a spell slot 3 levels higher than the spell’s actual level.)",
    )

    val all: List<FeatDef> = listOf(
        apocalypticSpellMetamagic, aquaticSpellMetamagic, authoritativeSpellMetamagic, benthicSpellMetamagic, blissfulSpellMetamagic, bouncingSpellMetamagic,
        brackishSpellMetamagic, briskSpellMetamagic, burningSpellMetamagic, centeredSpellMetamagic, cherryBlossomSpellMetamagic, coaxingSpellMetamagic,
        concussiveSpellMetamagic, conditionalSpellMetamagic, consecrateSpellMetamagic, contagiousSpellMetamagic, contingentSpellMetamagic, cryptSpellMetamagic,
        dazingSpellMetamagic, delayedSpellMetamagic, disruptiveSpellMetamagic, echoingSpellMetamagic, eclipsedSpellMetamagic, ectoplasmicSpellMetamagic,
        elementalSpellMetamagic, encouragingSpellMetamagic, familiarSpellMetamagic, fearsomeSpellMetamagic, flaringSpellMetamagic, fleetingSpellMetamagic,
        focusedSpellMetamagic, furiousSpellMetamagic, intensifiedSpellMetamagic, intuitiveSpellMetamagic, jinxedSpellMetamagic, latentCurseMetamagic,
        lingeringSpellMetamagic, logicalSpellMetamagic, mercifulSpellMetamagic, murkySpellMetamagic, persistentSpellMetamagic, piercingSpellMetamagic,
        reachSpellMetamagic, rimeSpellMetamagic, scarringSpellMetamagic, scoutingSummonsMetamagic, seekingSpellMetamagic, selectiveSpellMetamagic,
        shadowGraspMetamagic, sickeningSpellMetamagic, snuffingSpellMetamagic, solarSpellMetamagic, solidShadowsMetamagic, steamSpellMetamagic,
        studiedSpellMetamagic, stygianSpellMetamagic, stylizedSpellMetamagic, tenaciousSpellMetamagic, tenebrousSpellMetamagic, thanatopicSpellMetamagic,
        threateningIllusionMetamagic, threnodicSpellMetamagic, thunderingSpellMetamagic, topplingSpellMetamagic, toxicSpellMetamagic, traumaticSpellMetamagic,
        trickSpellMetamagic, tumultuousSpellMetamagic, umbralSpellMetamagic, vastSpellMetamagic, verdantSpellMetamagic, yaiMimicSpellMetamagic,
    )
}

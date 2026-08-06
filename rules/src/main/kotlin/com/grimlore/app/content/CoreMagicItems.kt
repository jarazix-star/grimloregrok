package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

object CoreMagicItems {
    val anarchic = MagicItemDef(
        id = "anarchic", name = "Anarchic", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate evocation [chaotic]", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, chaos hammer, creator must be chaotic",
        description = "Chaotic-aligned weapon bypassing lawful DR; deals extra 2d6 damage vs. lawful creatures and a permanent negative level to lawful wielders.",
        bonusDamageDice = "2d6 (vs. lawful creatures, on hit)",
    )
    val axiomatic = MagicItemDef(
        id = "axiomatic", name = "Axiomatic", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate evocation [lawful]", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, order's wrath, creator must be lawful",
        description = "Lawful-aligned weapon bypassing chaotic DR; deals extra 2d6 damage vs. chaotic creatures and a permanent negative level to chaotic wielders.",
        bonusDamageDice = "2d6 (vs. chaotic creatures, on hit)",
    )
    val bane = MagicItemDef(
        id = "bane", name = "Bane", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate necromancy", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, summon monster I",
        description = "Weapon's enhancement bonus is +2 better and deals extra 2d6 damage against a designated foe type.",
        bonusDamageDice = "2d6 (vs. designated foe type, on hit)",
    )
    val brilliantEnergy = MagicItemDef(
        id = "brilliant_energy", name = "Brilliant Energy", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 16, auraSchool = "strong transmutation", bonusEquivalent = 4,
        prerequisites = "Craft Magic Arms and Armor, gaseous form, continual flame",
        description = "Weapon becomes light, ignoring nonliving matter and armor/shield AC bonuses; cannot harm undead, constructs, or objects. Melee/thrown/ammunition only.",
    )
    val dancing = MagicItemDef(
        id = "dancing", name = "Dancing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 15, auraSchool = "strong transmutation", bonusEquivalent = 4,
        prerequisites = "Craft Magic Arms and Armor, animate objects",
        description = "As a standard action, the weapon can be loosed to attack on its own for 4 rounds using the loosing creature's base attack bonus.",
    )
    val defending = MagicItemDef(
        id = "defending", name = "Defending", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate abjuration", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, shield or shield of faith",
        description = "Wielder may transfer some or all of the weapon's enhancement bonus to AC as a free action each turn.",
    )
    val disruption = MagicItemDef(
        id = "disruption", name = "Disruption", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 14, auraSchool = "strong conjuration", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, heal",
        description = "Bludgeoning melee weapon; any undead struck must succeed on a DC 14 Will save or be destroyed.",
    )
    val distance = MagicItemDef(
        id = "distance", name = "Distance", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 6, auraSchool = "moderate divination", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, clairaudience/clairvoyance",
        description = "Ranged weapon only; doubles the weapon's range increment.",
    )
    val flaming = MagicItemDef(
        id = "flaming", name = "Flaming", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate evocation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor and flame blade, flame strike, or fireball",
        description = "On command, sheathed in fire dealing an extra 1d6 fire damage on a hit until commanded off.",
        bonusDamageDice = "1d6 fire (on hit)",
    )
    val flamingBurst = MagicItemDef(
        id = "flaming_burst", name = "Flaming Burst", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong evocation", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor and flame blade, flame strike, or fireball",
        description = "As flaming, plus an extra 1d10 fire damage (scaled by critical multiplier) on a critical hit.",
        bonusDamageDice = "1d6 fire (on hit), +1d10 fire (on crit, x weapon's multiplier)",
    )
    val frost = MagicItemDef(
        id = "frost", name = "Frost", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate evocation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, chill metal or ice storm",
        description = "On command, sheathed in cold dealing an extra 1d6 cold damage on a hit until commanded off.",
        bonusDamageDice = "1d6 cold (on hit)",
    )
    val ghostTouch = MagicItemDef(
        id = "ghost_touch", name = "Ghost Touch", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 9, auraSchool = "moderate conjuration", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, plane shift",
        description = "Deals full damage against incorporeal creatures, ignoring their 50% damage reduction from corporeal sources.",
    )
    val holy = MagicItemDef(
        id = "holy", name = "Holy", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate evocation [good]", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, holy smite, creator must be good",
        description = "Good-aligned weapon bypassing evil DR; deals extra 2d6 damage vs. evil creatures and a permanent negative level to evil wielders.",
        bonusDamageDice = "2d6 (vs. evil creatures, on hit)",
    )
    val icyBurst = MagicItemDef(
        id = "icy_burst", name = "Icy Burst", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate evocation", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, chill metal or ice storm",
        description = "As frost, plus an extra 1d10 cold damage (scaled by critical multiplier) on a critical hit.",
        bonusDamageDice = "1d6 cold (on hit), +1d10 cold (on crit, x weapon's multiplier)",
    )
    val keen = MagicItemDef(
        id = "keen", name = "Keen", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate transmutation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, keen edge",
        description = "Doubles the threat range of a piercing or slashing weapon; does not stack with other threat-range-expanding effects.",
    )
    val kiFocus = MagicItemDef(
        id = "ki_focus", name = "Ki Focus", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate transmutation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, creator must be a monk",
        description = "Melee weapon channels the wielder's ki, allowing ki strike, quivering palm, and Stunning Fist to be used through it.",
    )
    val merciful = MagicItemDef(
        id = "merciful", name = "Merciful", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint conjuration", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, cure light wounds",
        description = "Deals an extra 1d6 damage, and all damage dealt is nonlethal; suppressible on command.",
        bonusDamageDice = "1d6 nonlethal (on hit)",
    )
    val mightyCleaving = MagicItemDef(
        id = "mighty_cleaving", name = "Mighty Cleaving", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate evocation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, divine power",
        description = "Melee weapon lets a wielder with Cleave make one additional attack per use of that feat.",
    )
    val returning = MagicItemDef(
        id = "returning", name = "Returning", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, telekinesis",
        description = "Thrown weapon flies back to the thrower's hand just before their next turn.",
    )
    val seeking = MagicItemDef(
        id = "seeking", name = "Seeking", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong divination", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, true seeing",
        description = "Ranged weapon only; negates miss chances such as from concealment on a properly aimed attack.",
    )
    val shock = MagicItemDef(
        id = "shock", name = "Shock", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 8, auraSchool = "moderate evocation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, call lightning or lightning bolt",
        description = "On command, sheathed in electricity dealing an extra 1d6 electricity damage on a hit until commanded off.",
        bonusDamageDice = "1d6 electricity (on hit)",
    )
    val shockingBurst = MagicItemDef(
        id = "shocking_burst", name = "Shocking Burst", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate evocation", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, call lightning or lightning bolt",
        description = "As shock, plus an extra 1d10 electricity damage (scaled by critical multiplier) on a critical hit.",
        bonusDamageDice = "1d6 electricity (on hit), +1d10 electricity (on crit, x weapon's multiplier)",
    )
    val speed = MagicItemDef(
        id = "speed", name = "Speed", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate transmutation", bonusEquivalent = 3,
        prerequisites = "Craft Magic Arms and Armor, haste",
        description = "On a full-attack action, the wielder gets one extra attack at full base attack bonus.",
    )
    val spellStoring = MagicItemDef(
        id = "spell_storing", name = "Spell Storing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 12, auraSchool = "strong evocation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, creator must be a caster of at least 12th level",
        description = "Stores a single targeted spell of up to 3rd level, castable as a free action when the weapon deals damage.",
    )
    val thundering = MagicItemDef(
        id = "thundering", name = "Thundering", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint necromancy", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, blindness/deafness",
        description = "Deals an extra 1d8 sonic damage on a critical hit (scaled by critical multiplier); the target must succeed on a DC 14 Fortitude save or be permanently deafened.",
        bonusDamageDice = "1d8 sonic (on crit, x weapon's multiplier)",
    )
    val throwing = MagicItemDef(
        id = "throwing", name = "Throwing", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 5, auraSchool = "faint transmutation", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, magic stone",
        description = "Melee weapon only; gains a 10-ft. range increment and can be thrown proficiently.",
    )
    val unholy = MagicItemDef(
        id = "unholy", name = "Unholy", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 7, auraSchool = "moderate evocation [evil]", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, unholy blight, creator must be evil",
        description = "Evil-aligned weapon bypassing good DR; deals extra 2d6 damage vs. good creatures and a permanent negative level to good wielders.",
        bonusDamageDice = "2d6 (vs. good creatures, on hit)",
    )
    val vicious = MagicItemDef(
        id = "vicious", name = "Vicious", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 9, auraSchool = "moderate necromancy", bonusEquivalent = 1,
        prerequisites = "Craft Magic Arms and Armor, enervation",
        description = "Melee weapon only; deals an extra 2d6 damage to the target and 1d6 damage to the wielder on a hit.",
        bonusDamageDice = "2d6 (on hit; also deals 1d6 to the wielder)",
    )
    val vorpal = MagicItemDef(
        id = "vorpal", name = "Vorpal", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 18, auraSchool = "strong necromancy and transmutation", bonusEquivalent = 5,
        prerequisites = "Craft Magic Arms and Armor, circle of death, keen edge",
        description = "Slashing melee weapon only; a confirmed critical hit on a natural 20 severs the target's head, usually killing it.",
    )
    val wounding = MagicItemDef(
        id = "wounding", name = "Wounding", category = MagicItemCategory.WEAPON_ABILITY,
        casterLevel = 10, auraSchool = "moderate evocation", bonusEquivalent = 2,
        prerequisites = "Craft Magic Arms and Armor, bleed",
        description = "Deals 1 point of bleed damage per hit, cumulative with multiple hits.",
        bonusDamageDice = "1 bleed (on hit, cumulative)",
    )

    val animated = MagicItemDef(
        id = "animated", name = "Animated", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 12, auraSchool = "strong transmutation", bonusEquivalent = 2, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, animate objects",
        description = "Shield (not tower shield) can be loosed to defend its wielder on its own for 4 rounds, granting its bonuses without occupying a hand.",
    )
    val arrowCatching = MagicItemDef(
        id = "arrow_catching", name = "Arrow Catching", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 8, auraSchool = "moderate abjuration", bonusEquivalent = 1, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, entropic shield",
        description = "Shield gains +1 deflection vs. ranged weapons and diverts nearby ranged attacks aimed at others onto the wearer instead.",
    )
    val arrowDeflection = MagicItemDef(
        id = "arrow_deflection", name = "Arrow Deflection", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint abjuration", bonusEquivalent = 2, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, shield",
        description = "Shield grants the wielder Deflect Arrows, letting them make a DC 20 Reflex save to deflect one ranged attack per round.",
    )
    val bashing = MagicItemDef(
        id = "bashing", name = "Bashing", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 8, auraSchool = "moderate transmutation", bonusEquivalent = 1, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, bull's strength",
        description = "Light or heavy shield deals damage as a weapon two size categories larger and acts as a +1 weapon when bashing.",
    )
    val blinding = MagicItemDef(
        id = "blinding", name = "Blinding", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate evocation", bonusEquivalent = 1, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, searing light",
        description = "Up to twice per day, flashes brilliant light; nearby creatures must succeed on a DC 14 Reflex save or be blinded for 1d4 rounds.",
    )
    val energyResistance = MagicItemDef(
        id = "energy_resistance", name = "Energy Resistance", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 3, auraSchool = "faint abjuration", price = 18000.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, resist energy",
        description = "Absorbs the first 10 points of a chosen energy type's damage per attack. Reuses the " +
            "same Resist Energy toggle effects as the spell (5 energy-type variants, adjustable 10-30) - " +
            "activate the one matching this item's chosen type and set its value to 10.",
        grantedEffectIds = setOf(
            "resist_energy_acid", "resist_energy_cold", "resist_energy_electricity",
            "resist_energy_fire", "resist_energy_sonic",
        ),
    )
    val energyResistanceImproved = MagicItemDef(
        id = "energy_resistance_improved", name = "Energy Resistance, Improved", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 7, auraSchool = "moderate abjuration", price = 42000.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, resist energy",
        description = "As energy resistance, but absorbs the first 20 points of energy damage per attack. " +
            "Reuses the same Resist Energy toggle effects as the spell - activate the matching type and set " +
            "its value to 20.",
        grantedEffectIds = setOf(
            "resist_energy_acid", "resist_energy_cold", "resist_energy_electricity",
            "resist_energy_fire", "resist_energy_sonic",
        ),
    )
    val energyResistanceGreater = MagicItemDef(
        id = "energy_resistance_greater", name = "Energy Resistance, Greater", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 11, auraSchool = "moderate abjuration", price = 66000.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, resist energy",
        description = "As energy resistance, but absorbs the first 30 points of energy damage per attack. " +
            "Reuses the same Resist Energy toggle effects as the spell - activate the matching type and set " +
            "its value to 30.",
        grantedEffectIds = setOf(
            "resist_energy_acid", "resist_energy_cold", "resist_energy_electricity",
            "resist_energy_fire", "resist_energy_sonic",
        ),
    )
    val etherealness = MagicItemDef(
        id = "etherealness", name = "Etherealness", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 13, auraSchool = "strong transmutation", price = 49000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, ethereal jaunt",
        description = "Wearer can become ethereal (as ethereal jaunt) once per day on command, for as long as desired.",
    )
    val fortificationLight = MagicItemDef(
        id = "fortification_light", name = "Fortification, Light", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 13, auraSchool = "strong abjuration", bonusEquivalent = 1, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, limited wish or miracle",
        description = "25% chance to negate a critical hit or sneak attack, rolling normal damage instead.",
    )
    val fortificationModerate = MagicItemDef(
        id = "fortification_moderate", name = "Fortification, Moderate", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 13, auraSchool = "strong abjuration", bonusEquivalent = 3, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, limited wish or miracle",
        description = "50% chance to negate a critical hit or sneak attack, rolling normal damage instead.",
    )
    val fortificationHeavy = MagicItemDef(
        id = "fortification_heavy", name = "Fortification, Heavy", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 13, auraSchool = "strong abjuration", bonusEquivalent = 5, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, limited wish or miracle",
        description = "75% chance to negate a critical hit or sneak attack, rolling normal damage instead.",
    )
    val ghostTouchArmor = MagicItemDef(
        id = "ghost_touch_armor", name = "Ghost Touch (Armor)", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 15, auraSchool = "strong transmutation", bonusEquivalent = 3, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, etherealness",
        description = "Armor's enhancement and armor bonuses count against both corporeal and incorporeal attacks; can be worn by incorporeal creatures.",
    )
    val glamered = MagicItemDef(
        id = "glamered", name = "Glamered", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate illusion", price = 2700.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, disguise self",
        description = "On command, disguises itself as ordinary clothing while retaining all its properties.",
    )
    val invulnerability = MagicItemDef(
        id = "invulnerability", name = "Invulnerability", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 18, auraSchool = "strong abjuration and evocation", bonusEquivalent = 3, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, stoneskin, wish or miracle",
        description = "Grants the wearer damage reduction 5/magic.",
        modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "magic")),
    )
    val reflecting = MagicItemDef(
        id = "reflecting", name = "Reflecting", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 14, auraSchool = "strong abjuration", bonusEquivalent = 5, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, spell turning",
        description = "Once per day, the shield can reflect a spell back at its caster exactly as spell turning.",
    )
    val shadow = MagicItemDef(
        id = "shadow", name = "Shadow", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 5, auraSchool = "faint illusion", price = 3750.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, invisibility, silence",
        description = "Grants a +5 competence bonus on Stealth checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, "stealth", BonusType.COMPETENCE)),
    )
    val shadowImproved = MagicItemDef(
        id = "shadow_improved", name = "Shadow, Improved", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate illusion", price = 15000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, invisibility, silence",
        description = "As shadow, but grants a +10 competence bonus on Stealth checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 10, "stealth", BonusType.COMPETENCE)),
    )
    val shadowGreater = MagicItemDef(
        id = "shadow_greater", name = "Shadow, Greater", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 15, auraSchool = "strong illusion", price = 33750.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, invisibility, silence",
        description = "As shadow, but grants a +15 competence bonus on Stealth checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 15, "stealth", BonusType.COMPETENCE)),
    )
    val slick = MagicItemDef(
        id = "slick", name = "Slick", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 4, auraSchool = "faint conjuration", price = 3750.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, grease",
        description = "Grants a +5 competence bonus on Escape Artist checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, "escape_artist", BonusType.COMPETENCE)),
    )
    val slickImproved = MagicItemDef(
        id = "slick_improved", name = "Slick, Improved", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 15000.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, grease",
        description = "As slick, but grants a +10 competence bonus on Escape Artist checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 10, "escape_artist", BonusType.COMPETENCE)),
    )
    val slickGreater = MagicItemDef(
        id = "slick_greater", name = "Slick, Greater", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 15, auraSchool = "strong conjuration", price = 33750.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, grease",
        description = "As slick, but grants a +15 competence bonus on Escape Artist checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 15, "escape_artist", BonusType.COMPETENCE)),
    )
    val spellResistanceArmor = MagicItemDef(
        id = "spell_resistance_armor", name = "Spell Resistance (Armor)", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 15, auraSchool = "strong abjuration", bonusEquivalent = 2, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, spell resistance",
        description = "Grants the wearer spell resistance of 13, 15, 17, or 19 (higher SR costs +2/+3/+4/+5 bonus equivalent respectively).",
    )
    val undeadControllingArmor = MagicItemDef(
        id = "undead_controlling_armor", name = "Undead Controlling", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 13, auraSchool = "strong necromancy", price = 49000.0, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, control undead",
        description = "Lets the wearer control up to 26 HD of undead per day, as control undead; control lapses at dawn.",
    )
    val wild = MagicItemDef(
        id = "wild", name = "Wild", category = MagicItemCategory.ARMOR_ABILITY,
        casterLevel = 9, auraSchool = "moderate transmutation", bonusEquivalent = 3, slot = "armor or shield",
        prerequisites = "Craft Magic Arms and Armor, baleful polymorph",
        description = "Preserves the wearer's armor bonus while in a wild shape form; the armor is hidden while transformed.",
    )

    val ringOfAnimalFriendship = MagicItemDef(
        id = "ring_of_animal_friendship", name = "Ring of Animal Friendship", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint enchantment", price = 10800.0, slot = "ring",
        prerequisites = "Forge Ring, charm animal",
        description = "On command, affects an animal as charm animal.",
    )
    val ringOfBlinking = MagicItemDef(
        id = "ring_of_blinking", name = "Ring of Blinking", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 27000.0, slot = "ring",
        prerequisites = "Forge Ring, blink",
        description = "On command, makes the wearer blink, as the blink spell.",
    )
    val ringOfChameleonPower = MagicItemDef(
        id = "ring_of_chameleon_power", name = "Ring of Chameleon Power", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint illusion", price = 12700.0, slot = "ring",
        prerequisites = "Forge Ring, disguise self, invisibility",
        description = "+10 competence bonus on Stealth checks; the wearer may also use disguise self at will.",
        // The at-will disguise self isn't modeled, only the flat Stealth bonus.
        modifiers = listOf(StatModifier(StatTarget.SKILL, 10, skillId = "stealth")),
    )
    val ringOfClimbing = MagicItemDef(
        id = "ring_of_climbing", name = "Ring of Climbing", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint transmutation", price = 2500.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 5 ranks in Climb",
        description = "Grants a +5 competence bonus on Climb checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "climb")),
    )
    val ringOfClimbingImproved = MagicItemDef(
        id = "ring_of_climbing_improved", name = "Ring of Climbing, Improved", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint transmutation", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 10 ranks in Climb",
        description = "As ring of climbing, but grants a +10 competence bonus on Climb checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 10, skillId = "climb")),
    )
    val ringOfCounterspells = MagicItemDef(
        id = "ring_of_counterspells", name = "Ring of Counterspells", category = MagicItemCategory.RING,
        casterLevel = 11, auraSchool = "moderate evocation", price = 4000.0, slot = "ring",
        prerequisites = "Forge Ring, imbue with spell ability",
        description = "Stores one spell of 1st through 6th level; automatically counters that spell if cast on the wearer, no action required.",
    )
    val ringOfDjinniCalling = MagicItemDef(
        id = "ring_of_djinni_calling", name = "Ring of Djinni Calling", category = MagicItemCategory.RING,
        casterLevel = 17, auraSchool = "strong conjuration", price = 125000.0, slot = "ring",
        prerequisites = "Forge Ring, gate",
        description = "Calls a specific djinni to serve the wearer for up to 1 hour per day.",
    )
    val ringOfElementalCommand = MagicItemDef(
        id = "ring_of_elemental_command", name = "Ring of Elemental Command", category = MagicItemCategory.RING,
        casterLevel = 15, auraSchool = "strong conjuration", price = 200000.0, slot = "ring",
        prerequisites = "Forge Ring, summon monster VI, all appropriate spells",
        description = "Grants immunity/charm potential over elementals of one type, combat bonuses vs. them, and a set of elemental spell-like abilities (varies by air/earth/fire/water).",
    )
    val ringOfEnergyResistance = MagicItemDef(
        id = "ring_of_energy_resistance", name = "Ring of Energy Resistance", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint or moderate abjuration", price = 12000.0, slot = "ring",
        prerequisites = "Forge Ring, resist energy",
        description = "Grants resistance to one energy type: 10 points (minor, 12,000 gp), 20 (major, 28,000 gp), " +
            "or 30 (greater, 44,000 gp). Reuses the same Resist Energy toggle effects as the spell (5 " +
            "energy-type variants, adjustable 10-30) - activate the one matching this ring's chosen type and " +
            "set its value to match the ring's tier.",
        grantedEffectIds = setOf(
            "resist_energy_acid", "resist_energy_cold", "resist_energy_electricity",
            "resist_energy_fire", "resist_energy_sonic",
        ),
    )
    val ringOfEvasion = MagicItemDef(
        id = "ring_of_evasion", name = "Ring of Evasion", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 25000.0, slot = "ring",
        prerequisites = "Forge Ring, jump",
        description = "Grants the wearer evasion on Reflex saves for half damage.",
    )
    val ringOfFeatherFalling = MagicItemDef(
        id = "ring_of_feather_falling", name = "Ring of Feather Falling", category = MagicItemCategory.RING,
        casterLevel = 1, auraSchool = "faint transmutation", price = 2200.0, slot = "ring",
        prerequisites = "Forge Ring, feather fall",
        description = "Acts as feather fall, activated automatically if the wearer falls more than 5 feet.",
    )
    val ringOfForceShield = MagicItemDef(
        id = "ring_of_force_shield", name = "Ring of Force Shield", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate evocation", price = 8500.0, slot = "ring",
        prerequisites = "Forge Ring, wall of force",
        description = "Generates a wall-of-force heavy shield (+2 AC) with no armor check penalty or arcane spell failure.",
    )
    val ringOfFreedomOfMovement = MagicItemDef(
        id = "ring_of_freedom_of_movement", name = "Ring of Freedom of Movement", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate abjuration", price = 40000.0, slot = "ring",
        prerequisites = "Forge Ring, freedom of movement",
        description = "Grants the continual effect of freedom of movement.",
    )
    val ringOfFriendShield = MagicItemDef(
        id = "ring_of_friend_shield", name = "Ring of Friend Shield", category = MagicItemCategory.RING,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 50000.0, slot = "ring",
        prerequisites = "Forge Ring, shield other",
        description = "Sold as a pair; either wearer can command their ring to cast shield other on the mated wearer at any range.",
    )
    val ringOfInvisibility = MagicItemDef(
        id = "ring_of_invisibility", name = "Ring of Invisibility", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint illusion", price = 20000.0, slot = "ring",
        prerequisites = "Forge Ring, invisibility",
        description = "Grants invisibility, as the spell, on activation.",
    )
    val ringOfJumping = MagicItemDef(
        id = "ring_of_jumping", name = "Ring of Jumping", category = MagicItemCategory.RING,
        casterLevel = 2, auraSchool = "faint transmutation", price = 2500.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 5 ranks in Acrobatics",
        description = "Grants a +5 competence bonus on Acrobatics checks to jump.",
        // Applied as a flat Acrobatics bonus rather than only on jump checks specifically.
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "acrobatics")),
    )
    val ringOfJumpingImproved = MagicItemDef(
        id = "ring_of_jumping_improved", name = "Ring of Jumping, Improved", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 10 ranks in Acrobatics",
        description = "As ring of jumping, but grants a +10 competence bonus on Acrobatics checks to jump.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 10, skillId = "acrobatics")),
    )
    val ringOfMindShielding = MagicItemDef(
        id = "ring_of_mind_shielding", name = "Ring of Mind Shielding", category = MagicItemCategory.RING,
        casterLevel = 3, auraSchool = "faint abjuration", price = 8000.0, slot = "ring",
        prerequisites = "Forge Ring, nondetection",
        description = "Grants continual immunity to detect thoughts, discern lies, and alignment-detecting magic.",
    )
    val ringOfProtection = MagicItemDef(
        id = "ring_of_protection", name = "Ring of Protection", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint abjuration", price = 2000.0, slot = "ring",
        prerequisites = "Forge Ring, shield of faith, caster level at least three times the ring's bonus",
        description = "+1 to +5 deflection bonus to AC (price scales from 2,000 gp at +1 to 50,000 gp at +5).",
        // Only the +1 (baseline, listed price) variant is modeled - see MagicItemDef.modifiers.
        // Deflection applies to touch AC and isn't lost while flat-footed, unlike armor/dodge.
        bonusEquivalent = 1,
        modifiers = listOf(
            StatModifier(StatTarget.ARMOR_CLASS, 1),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1),
            StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1),
        ),
    )
    val ringOfTheRam = MagicItemDef(
        id = "ring_of_the_ram", name = "Ring of the Ram", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 8600.0, slot = "ring",
        prerequisites = "Forge Ring, bull's strength, telekinesis",
        description = "Expends charges to deal 1d6-3d6 force damage at range and bull rush the target; can also force open doors.",
    )
    val ringOfRegeneration = MagicItemDef(
        id = "ring_of_regeneration", name = "Ring of Regeneration", category = MagicItemCategory.RING,
        casterLevel = 15, auraSchool = "strong conjuration", price = 90000.0, slot = "ring",
        prerequisites = "Forge Ring, regenerate",
        description = "Heals 1 hp and 1 nonlethal damage per round, grants immunity to bleed, and regrows lost body parts while worn.",
    )
    val ringOfShootingStars = MagicItemDef(
        id = "ring_of_shooting_stars", name = "Ring of Shooting Stars", category = MagicItemCategory.RING,
        casterLevel = 12, auraSchool = "strong evocation", price = 50000.0, slot = "ring",
        prerequisites = "Forge Ring, faerie fire, fireball, light, lightning bolt",
        description = "Grants dancing lights, light, ball lightning, and shooting stars at night outdoors, or faerie fire and spark shower indoors/underground.",
    )
    val ringOfSpellStoringMinor = MagicItemDef(
        id = "ring_of_spell_storing_minor", name = "Ring of Spell Storing, Minor", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint evocation", price = 18000.0, slot = "ring",
        prerequisites = "Forge Ring, imbue with spell ability",
        description = "Stores up to 3 levels of spells the wearer can cast freely, with no components or arcane spell failure.",
    )
    val ringOfSpellStoring = MagicItemDef(
        id = "ring_of_spell_storing", name = "Ring of Spell Storing", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate evocation", price = 50000.0, slot = "ring",
        prerequisites = "Forge Ring, imbue with spell ability",
        description = "As minor ring of spell storing, but holds up to 5 levels of spells.",
    )
    val ringOfSpellStoringMajor = MagicItemDef(
        id = "ring_of_spell_storing_major", name = "Ring of Spell Storing, Major", category = MagicItemCategory.RING,
        casterLevel = 17, auraSchool = "strong evocation", price = 200000.0, slot = "ring",
        prerequisites = "Forge Ring, imbue with spell ability",
        description = "As minor ring of spell storing, but holds up to 10 levels of spells.",
    )
    val ringOfSpellTurning = MagicItemDef(
        id = "ring_of_spell_turning", name = "Ring of Spell Turning", category = MagicItemCategory.RING,
        casterLevel = 13, auraSchool = "strong abjuration", price = 100000.0, slot = "ring",
        prerequisites = "Forge Ring, spell turning",
        description = "Up to three times per day, reflects the next nine levels of spells cast at the wearer, as spell turning.",
    )
    val ringOfSustenance = MagicItemDef(
        id = "ring_of_sustenance", name = "Ring of Sustenance", category = MagicItemCategory.RING,
        casterLevel = 5, auraSchool = "faint conjuration", price = 2500.0, slot = "ring",
        prerequisites = "Forge Ring, create food and water",
        description = "Sustains the wearer and reduces needed sleep to 2 hours for full rest benefit, after a week of attunement.",
    )
    val ringOfSwimming = MagicItemDef(
        id = "ring_of_swimming", name = "Ring of Swimming", category = MagicItemCategory.RING,
        casterLevel = 2, auraSchool = "faint transmutation", price = 2500.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 5 ranks in Swim",
        description = "Grants a +5 competence bonus on Swim checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "swim")),
    )
    val ringOfSwimmingImproved = MagicItemDef(
        id = "ring_of_swimming_improved", name = "Ring of Swimming, Improved", category = MagicItemCategory.RING,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 10000.0, slot = "ring",
        prerequisites = "Forge Ring, creator must have 10 ranks in Swim",
        description = "As ring of swimming, but grants a +10 competence bonus on Swim checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 10, skillId = "swim")),
    )
    val ringOfTelekinesis = MagicItemDef(
        id = "ring_of_telekinesis", name = "Ring of Telekinesis", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 75000.0, slot = "ring",
        prerequisites = "Forge Ring, telekinesis",
        description = "Allows the wearer to use telekinesis on command.",
    )
    val ringOfThreeWishes = MagicItemDef(
        id = "ring_of_three_wishes", name = "Ring of Three Wishes", category = MagicItemCategory.RING,
        casterLevel = 20, auraSchool = "strong universal or evocation", price = 120000.0, slot = "ring",
        prerequisites = "Forge Ring, wish or miracle",
        description = "Set with three rubies, each storing a wish spell activated by the ring; disappears when used.",
    )
    val ringOfWaterWalking = MagicItemDef(
        id = "ring_of_water_walking", name = "Ring of Water Walking", category = MagicItemCategory.RING,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 15000.0, slot = "ring",
        prerequisites = "Forge Ring, water walk",
        description = "Grants the continual effect of water walk.",
    )
    val ringOfWizardry = MagicItemDef(
        id = "ring_of_wizardry", name = "Ring of Wizardry", category = MagicItemCategory.RING,
        casterLevel = 11, auraSchool = "moderate or strong (no school)", price = 20000.0, slot = "ring",
        prerequisites = "Forge Ring, limited wish",
        description = "Doubles the wearer's arcane spells per day of one specific spell level (I=1st through IV=4th; price 20,000-100,000 gp).",
    )
    val ringOfXRayVision = MagicItemDef(
        id = "ring_of_xray_vision", name = "Ring of X-Ray Vision", category = MagicItemCategory.RING,
        casterLevel = 6, auraSchool = "moderate divination", price = 25000.0, slot = "ring",
        prerequisites = "Forge Ring, true seeing",
        description = "On command, lets the wearer see through solid matter to a 20-ft. range, at the cost of Constitution damage from extended use.",
    )

    val metamagicRodEmpower = MagicItemDef(
        id = "metamagic_rod_empower", name = "Metamagic Rod, Empower", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 32500.0, slot = "none",
        prerequisites = "Craft Rod, Empower Spell",
        description = "Casts up to three spells per day empowered as though using Empower Spell (lesser 9,000 gp for 6th-or-lower, greater 73,000 gp for 9th).",
    )
    val metamagicRodEnlarge = MagicItemDef(
        id = "metamagic_rod_enlarge", name = "Metamagic Rod, Enlarge", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "none",
        prerequisites = "Craft Rod, Enlarge Spell",
        description = "Casts up to three spells per day enlarged as though using Enlarge Spell (lesser 3,000 gp, greater 24,500 gp).",
    )
    val metamagicRodExtend = MagicItemDef(
        id = "metamagic_rod_extend", name = "Metamagic Rod, Extend", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "none",
        prerequisites = "Craft Rod, Extend Spell",
        description = "Casts up to three spells per day extended as though using Extend Spell (lesser 3,000 gp, greater 24,500 gp).",
    )
    val metamagicRodMaximize = MagicItemDef(
        id = "metamagic_rod_maximize", name = "Metamagic Rod, Maximize", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 54000.0, slot = "none",
        prerequisites = "Craft Rod, Maximize Spell",
        description = "Casts up to three spells per day maximized as though using Maximize Spell (lesser 14,000 gp, greater 121,500 gp).",
    )
    val metamagicRodQuicken = MagicItemDef(
        id = "metamagic_rod_quicken", name = "Metamagic Rod, Quicken", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 75500.0, slot = "none",
        prerequisites = "Craft Rod, Quicken Spell",
        description = "Casts up to three spells per day quickened as though using Quicken Spell (lesser 35,000 gp, greater 170,000 gp).",
    )
    val metamagicRodSilent = MagicItemDef(
        id = "metamagic_rod_silent", name = "Metamagic Rod, Silent", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong (no school)", price = 11000.0, slot = "none",
        prerequisites = "Craft Rod, Silent Spell",
        description = "Casts up to three spells per day without verbal components as though using Silent Spell (lesser 3,000 gp, greater 24,500 gp).",
    )
    val rodOfAbsorption = MagicItemDef(
        id = "rod_of_absorption", name = "Rod of Absorption", category = MagicItemCategory.ROD,
        casterLevel = 15, auraSchool = "strong abjuration", price = 50000.0, slot = "none",
        prerequisites = "Craft Rod, spell turning",
        description = "Absorbs single-target spells or rays directed at the wielder (up to 50 spell levels total), which can then power the wielder's own prepared spells.",
    )
    val rodOfAlertness = MagicItemDef(
        id = "rod_of_alertness", name = "Rod of Alertness", category = MagicItemCategory.ROD,
        casterLevel = 11, auraSchool = "moderate abjuration, divination, enchantment, and evocation", price = 85000.0, slot = "none",
        prerequisites = "Craft Rod, alarm, animate objects, detect chaos, detect evil, detect good, detect law, detect magic, discern lies, light, prayer, see invisibility",
        description = "A +1 light mace granting +1 initiative and several detection spell-like abilities, plus once-daily danger-sense, prayer, and animate objects effects.",
    )
    val rodOfCancellation = MagicItemDef(
        id = "rod_of_cancellation", name = "Rod of Cancellation", category = MagicItemCategory.ROD,
        casterLevel = 17, auraSchool = "strong abjuration", price = 11000.0, slot = "none",
        prerequisites = "Craft Rod, mage's disjunction",
        description = "A touch attack drains all magical properties from an item that fails a DC 23 Will save; the rod becomes brittle and unusable after one use.",
    )
    val rodOfEnemyDetection = MagicItemDef(
        id = "rod_of_enemy_detection", name = "Rod of Enemy Detection", category = MagicItemCategory.ROD,
        casterLevel = 10, auraSchool = "moderate divination", price = 23500.0, slot = "none",
        prerequisites = "Craft Rod, true seeing",
        description = "Points toward hostile creatures within 60 ft. (even invisible/hidden ones); can pinpoint the nearest enemy's location up to three times per day.",
    )
    val rodOfFlailing = MagicItemDef(
        id = "rod_of_flailing", name = "Rod of Flailing", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate enchantment", price = 50000.0, slot = "none",
        prerequisites = "Craft Rod, Craft Magic Arms and Armor, bless",
        description = "Transforms into a +3/+3 dire flail on command; once per day grants +4 deflection AC and +4 resistance on saves for 10 minutes.",
    )
    val rodOfFlameExtinguishing = MagicItemDef(
        id = "rod_of_flame_extinguishing", name = "Rod of Flame Extinguishing", category = MagicItemCategory.ROD,
        casterLevel = 12, auraSchool = "strong transmutation", price = 15000.0, slot = "none",
        prerequisites = "Craft Rod, pyrotechnics",
        description = "Extinguishes fires by touch (charges required for larger or magical fires); can deal 6d6 damage to fire-subtype creatures.",
    )
    val rodOfLordlyMight = MagicItemDef(
        id = "rod_of_lordly_might", name = "Rod of Lordly Might", category = MagicItemCategory.ROD,
        casterLevel = 19, auraSchool = "strong enchantment, evocation, necromancy, and transmutation", price = 70000.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Rod, bull's strength, fear, flame blade, hold person, inflict light wounds",
        description = "A multi-function rod: functions as a +2 mace, or transforms into a flaming longsword, battleaxe, or spear; also casts hold person, fear, and a touch-heal/harm once daily, plus a climbing pole and compass.",
    )
    val rodOfMetalAndMineralDetection = MagicItemDef(
        id = "rod_of_metal_and_mineral_detection", name = "Rod of Metal and Mineral Detection", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate divination", price = 10500.0, slot = "none",
        prerequisites = "Craft Rod, locate object",
        description = "Points toward the largest mass of metal or a specified mineral within 30 ft.",
    )
    val rodOfNegation = MagicItemDef(
        id = "rod_of_negation", name = "Rod of Negation", category = MagicItemCategory.ROD,
        casterLevel = 15, auraSchool = "strong varied", price = 37000.0, slot = "none",
        prerequisites = "Craft Rod, dispel magic, and limited wish or miracle",
        description = "Fires a ranged touch ray that functions as greater dispel magic against a single magic item, usable three times per day.",
    )
    val rodOfThePython = MagicItemDef(
        id = "rod_of_the_python", name = "Rod of the Python", category = MagicItemCategory.ROD,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 13000.0, slot = "none",
        prerequisites = "Craft Rod, Craft Magic Arms and Armor, baleful polymorph, creator must be good",
        description = "A +1/+1 quarterstaff that can be thrown down to become an obedient constrictor snake; good-aligned wielders only.",
    )
    val rodOfRulership = MagicItemDef(
        id = "rod_of_rulership", name = "Rod of Rulership", category = MagicItemCategory.ROD,
        casterLevel = 20, auraSchool = "strong enchantment", price = 60000.0, slot = "none",
        prerequisites = "Craft Rod, mass charm monster",
        description = "Commands the obedience of up to 300 HD of creatures within 120 ft. (Will save for Int 12+); usable for 500 total minutes before crumbling.",
    )
    val rodOfSecurity = MagicItemDef(
        id = "rod_of_security", name = "Rod of Security", category = MagicItemCategory.ROD,
        casterLevel = 20, auraSchool = "strong conjuration", price = 61000.0, slot = "none",
        prerequisites = "Craft Rod, gate",
        description = "Transports the wielder and up to 199 others to a safe pocket paradise for a duration based on the number of creatures.",
    )
    val rodOfSplendor = MagicItemDef(
        id = "rod_of_splendor", name = "Rod of Splendor", category = MagicItemCategory.ROD,
        casterLevel = 12, auraSchool = "strong conjuration and transmutation", price = 25000.0, slot = "none",
        prerequisites = "Craft Rod, eagle's splendor, fabricate, major creation",
        description = "Grants +4 enhancement to Charisma while held; once daily creates fine noble garb, and once weekly a lavish pavilion for entertaining.",
    )
    val rodOfThunderAndLightning = MagicItemDef(
        id = "rod_of_thunder_and_lightning", name = "Rod of Thunder and Lightning", category = MagicItemCategory.ROD,
        casterLevel = 9, auraSchool = "moderate evocation", price = 33000.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Rod, lightning bolt, shout",
        description = "A +2 light mace with daily stunning, shocking, thunderclap, and lightning bolt effects, plus a rare combined thunder-and-lightning blast.",
    )
    val rodOfTheViper = MagicItemDef(
        id = "rod_of_the_viper", name = "Rod of the Viper", category = MagicItemCategory.ROD,
        casterLevel = 10, auraSchool = "moderate necromancy", price = 19000.0, slot = "none",
        prerequisites = "Craft Rod, Craft Magic Arms and Armor, poison, creator must be evil",
        description = "A +2 heavy mace whose head becomes a serpent once daily for 10 minutes, poisoning creatures it strikes; evil-aligned wielders only.",
    )
    val rodOfWithering = MagicItemDef(
        id = "rod_of_withering", name = "Rod of Withering", category = MagicItemCategory.ROD,
        casterLevel = 13, auraSchool = "strong necromancy", price = 25000.0, slot = "none",
        prerequisites = "Craft Rod, Craft Magic Arms and Armor, contagion",
        description = "A +1 light mace dealing no hit point damage, instead inflicting 1d4 Strength and 1d4 Constitution damage per touch (permanent drain on a critical).",
    )
    val rodOfWonder = MagicItemDef(
        id = "rod_of_wonder", name = "Rod of Wonder", category = MagicItemCategory.ROD,
        casterLevel = 10, auraSchool = "moderate enchantment", price = 12000.0, slot = "none",
        prerequisites = "Craft Rod",
        description = "Randomly generates one of many unpredictable magical effects each time it is activated.",
    )
    val immovableRod = MagicItemDef(
        id = "immovable_rod", name = "Immovable Rod", category = MagicItemCategory.ROD,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 5000.0, slot = "none",
        prerequisites = "Craft Rod, levitate",
        description = "Becomes fixed in place at the push of a button, supporting up to 8,000 lbs.",
    )

    val staffOfAbjuration = MagicItemDef(
        id = "staff_of_abjuration", name = "Staff of Abjuration", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong abjuration", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, dismissal, dispel magic, lesser globe of invulnerability, repulsion, resist energy, shield",
        description = "Casts dispel magic, resist energy, or shield (1 charge each); dismissal or lesser globe of invulnerability (2 charges); or repulsion (3 charges).",
    )
    val staffOfCharming = MagicItemDef(
        id = "staff_of_charming", name = "Staff of Charming", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate enchantment", price = 17600.0, slot = "none",
        prerequisites = "Craft Staff, charm person, charm monster",
        description = "Casts charm person (1 charge) or charm monster (2 charges).",
    )
    val staffOfConjuration = MagicItemDef(
        id = "staff_of_conjuration", name = "Staff of Conjuration", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong conjuration", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, cloudkill, minor creation, stinking cloud, summon monster VI, summon swarm, unseen servant",
        description = "Casts stinking cloud, summon swarm, or unseen servant (1 charge); cloudkill or minor creation (2 charges); or summon monster VI (3 charges).",
    )
    val staffOfDefense = MagicItemDef(
        id = "staff_of_defense", name = "Staff of Defense", category = MagicItemCategory.STAFF,
        casterLevel = 15, auraSchool = "strong abjuration", price = 62000.0, slot = "none",
        prerequisites = "Craft Staff, shield, shield of faith, shield of law, shield other, creator must be lawful",
        description = "Casts shield, shield of faith, or shield other (1 charge each); or shield of law (3 charges).",
    )
    val staffOfEarthAndStone = MagicItemDef(
        id = "staff_of_earth_and_stone", name = "Staff of Earth and Stone", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 85800.0, slot = "none",
        prerequisites = "Craft Staff, move earth, passwall",
        description = "Casts move earth or passwall (1 charge each).",
    )
    val staffOfDivination = MagicItemDef(
        id = "staff_of_divination", name = "Staff of Divination", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong divination", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, detect secret doors, locate creature, locate object, prying eyes, tongues, true seeing",
        description = "Casts detect secret doors, locate object, or tongues (1 charge); locate creature or prying eyes (2 charges); or true seeing (3 charges).",
    )
    val staffOfEnchantment = MagicItemDef(
        id = "staff_of_enchantment", name = "Staff of Enchantment", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong enchantment", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, crushing despair, hideous laughter, mass suggestion, mind fog, sleep, suggestion",
        description = "Casts hideous laughter, sleep, or suggestion (1 charge); crushing despair or mind fog (2 charges); or mass suggestion (3 charges).",
    )
    val staffOfEvocation = MagicItemDef(
        id = "staff_of_evocation", name = "Staff of Evocation", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong evocation", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, chain lightning, fireball, ice storm, magic missile, shatter, wall of force",
        description = "Casts fireball, magic missile, or shatter (1 charge); ice storm or wall of force (2 charges); or chain lightning (3 charges).",
    )
    val staffOfFire = MagicItemDef(
        id = "staff_of_fire", name = "Staff of Fire", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate evocation", price = 18950.0, slot = "none",
        prerequisites = "Craft Staff, burning hands, fireball, wall of fire",
        description = "Casts burning hands (1 charge), fireball (2 charges), or wall of fire (3 charges).",
    )
    val staffOfFrost = MagicItemDef(
        id = "staff_of_frost", name = "Staff of Frost", category = MagicItemCategory.STAFF,
        casterLevel = 10, auraSchool = "moderate evocation", price = 41400.0, slot = "none",
        prerequisites = "Craft Staff, cone of cold, ice storm, wall of ice",
        description = "Casts ice storm (1 charge), wall of ice (2 charges), or cone of cold (3 charges).",
    )
    val staffOfHealing = MagicItemDef(
        id = "staff_of_healing", name = "Staff of Healing", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate conjuration", price = 29600.0, slot = "none",
        prerequisites = "Craft Staff, cure serious wounds, lesser restoration, remove blindness/deafness, remove disease",
        description = "Casts cure serious wounds or lesser restoration (1 charge); remove blindness/deafness (2 charges); or remove disease (3 charges).",
    )
    val staffOfIllumination = MagicItemDef(
        id = "staff_of_illumination", name = "Staff of Illumination", category = MagicItemCategory.STAFF,
        casterLevel = 15, auraSchool = "strong evocation", price = 51500.0, slot = "none",
        prerequisites = "Craft Staff, dancing lights, daylight, flare, sunburst",
        description = "Casts dancing lights or flare (1 charge); daylight (2 charges); or sunburst (3 charges).",
    )
    val staffOfIllusion = MagicItemDef(
        id = "staff_of_illusion", name = "Staff of Illusion", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong illusion", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, disguise self, major image, mirror image, mislead, persistent image, rainbow pattern",
        description = "Casts disguise self, major image, or mirror image (1 charge); persistent image or rainbow pattern (2 charges); or mislead (3 charges).",
    )
    val staffOfLife = MagicItemDef(
        id = "staff_of_life", name = "Staff of Life", category = MagicItemCategory.STAFF,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 109400.0, slot = "none",
        prerequisites = "Craft Staff, heal, raise dead",
        description = "Casts heal (1 charge) or raise dead (5 charges).",
    )
    val staffOfNecromancy = MagicItemDef(
        id = "staff_of_necromancy", name = "Staff of Necromancy", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong necromancy", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, cause fear, circle of death, enervation, ghoul touch, halt undead, waves of fatigue",
        description = "Casts cause fear, ghoul touch, or halt undead (1 charge); enervation or waves of fatigue (2 charges); or circle of death (3 charges).",
    )
    val staffOfPassage = MagicItemDef(
        id = "staff_of_passage", name = "Staff of Passage", category = MagicItemCategory.STAFF,
        casterLevel = 17, auraSchool = "strong varied", price = 206900.0, slot = "none",
        prerequisites = "Craft Staff, astral projection, dimension door, greater teleport, passwall, phase door",
        description = "Casts dimension door or passwall (1 charge); or greater teleport, phase door, or astral projection (2 charges).",
    )
    val staffOfPower = MagicItemDef(
        id = "staff_of_power", name = "Staff of Power", category = MagicItemCategory.STAFF,
        casterLevel = 15, auraSchool = "strong varied", price = 235000.0, slot = "none",
        prerequisites = "Craft Staff, Craft Magic Arms and Armor, cone of cold, continual flame, heightened fireball, globe of invulnerability, hold monster, levitate, heightened lightning bolt, magic missile, heightened ray of enfeeblement, wall of force",
        description = "A +2 quarterstaff granting +2 luck to AC/saves, casting many offensive/defensive spells, with a devastating retributive strike when broken.",
    )
    val staffOfSizeAlteration = MagicItemDef(
        id = "staff_of_size_alteration", name = "Staff of Size Alteration", category = MagicItemCategory.STAFF,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 26150.0, slot = "none",
        prerequisites = "Craft Staff, enlarge person, mass enlarge person, mass reduce person, reduce person, shrink item",
        description = "Casts enlarge person or reduce person (1 charge); shrink item (2 charges); or mass enlarge/reduce person (3 charges).",
    )
    val staffOfSwarmingInsects = MagicItemDef(
        id = "staff_of_swarming_insects", name = "Staff of Swarming Insects", category = MagicItemCategory.STAFF,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 22800.0, slot = "none",
        prerequisites = "Craft Staff, insect plague, summon swarm",
        description = "Casts summon swarm (1 charge) or insect plague (3 charges).",
    )
    val staffOfTransmutation = MagicItemDef(
        id = "staff_of_transmutation", name = "Staff of Transmutation", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong transmutation", price = 82000.0, slot = "none",
        prerequisites = "Craft Staff, alter self, baleful polymorph, blink, disintegrate, expeditious retreat, polymorph",
        description = "Casts alter self, blink, or expeditious retreat (1 charge); baleful polymorph or polymorph (2 charges); or disintegrate (3 charges).",
    )
    val staffOfTheWoodlands = MagicItemDef(
        id = "staff_of_the_woodlands", name = "Staff of the Woodlands", category = MagicItemCategory.STAFF,
        casterLevel = 13, auraSchool = "strong varied", price = 100400.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, Craft Staff, animate plants, barkskin, charm animal, pass without trace, speak with animals, summon nature's ally VI, wall of thorns",
        description = "A +2 quarterstaff casting pass without trace at will, plus charm animal, speak with animals, barkskin, summon nature's ally VI, wall of thorns, and animate plants for charges.",
    )

    val amuletOfMightyFists = MagicItemDef(
        id = "amulet_of_mighty_fists", name = "Amulet of Mighty Fists", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 4000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, greater magic fang, creator's caster level at least three times the amulet's bonus",
        description = "+1 to +5 enhancement bonus on unarmed/natural weapon attack and damage rolls; can instead grant melee weapon special abilities.",
    )
    val amuletOfNaturalArmor = MagicItemDef(
        id = "amulet_of_natural_armor", name = "Amulet of Natural Armor", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 2000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, barkskin, creator's caster level at least three times the amulet's bonus",
        description = "+1 to +5 enhancement bonus to natural armor.",
        // Only the +1 (baseline) variant is modeled. Natural armor doesn't apply to touch AC,
        // but isn't lost while flat-footed.
        bonusEquivalent = 1,
        modifiers = listOf(
            StatModifier(StatTarget.ARMOR_CLASS, 1),
            StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1),
        ),
    )
    val amuletOfThePlanes = MagicItemDef(
        id = "amulet_of_the_planes", name = "Amulet of the Planes", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration", price = 120000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, plane shift",
        description = "Allows plane shift; requires a DC 15 Intelligence check or the wearer is instead sent to a random location or plane.",
    )
    val amuletOfProofAgainstDetectionAndLocation = MagicItemDef(
        id = "amulet_of_proof_against_detection_and_location", name = "Amulet of Proof against Detection and Location", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 35000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, nondetection",
        description = "Protects the wearer from scrying and magical location as nondetection.",
    )
    val apparatusOfTheCrab = MagicItemDef(
        id = "apparatus_of_the_crab", name = "Apparatus of the Crab", category = MagicItemCategory.WONDROUS,
        casterLevel = 19, auraSchool = "strong evocation and transmutation", price = 90000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects, continual flame, creator must have 8 ranks in Knowledge (engineering)",
        description = "A sealed iron barrel that transforms into a giant lobster-like submersible vehicle with pincer attacks, operated by two occupants.",
    )
    val bagOfHolding = MagicItemDef(
        id = "bag_of_holding", name = "Bag of Holding", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 2500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, secret chest",
        description = "Opens into a nondimensional space holding far more than its outside size suggests, at a fixed weight (four size tiers, Type I-IV).",
    )
    val bagOfTricks = MagicItemDef(
        id = "bag_of_tricks", name = "Bag of Tricks", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint or moderate conjuration", price = 3400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon nature's ally II, III, or V",
        description = "Produces a random obedient animal when a fuzzy ball is tossed from the bag (gray/rust/tan versions summon different animal tiers).",
    )
    val beadOfForce = MagicItemDef(
        id = "bead_of_force", name = "Bead of Force", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 3000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, resilient sphere",
        description = "Thrown bead deals 5d6 force damage on impact, then traps a creature in a resilient sphere for 10 minutes; single-use.",
    )
    val beltOfDwarvenkind = MagicItemDef(
        id = "belt_of_dwarvenkind", name = "Belt of Dwarvenkind", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong divination", price = 14900.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, tongues, creator must be a dwarf",
        description = "Grants bonuses to Charisma checks with dwarves/gnomes/halflings, Dwarven language, and (for non-dwarves) darkvision, stonecunning, +2 Con, and resistance vs. poison/spells.",
    )
    val beltOfGiantStrength = MagicItemDef(
        id = "belt_of_giant_strength", name = "Belt of Giant Strength", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bull's strength",
        description = "+2, +4, or +6 enhancement bonus to Strength.",
        // Only the +2 (baseline) variant is modeled.
        bonusEquivalent = 2,
        modifiers = listOf(StatModifier(StatTarget.ABILITY_STR, 2)),
    )
    val beltOfIncredibleDexterity = MagicItemDef(
        id = "belt_of_incredible_dexterity", name = "Belt of Incredible Dexterity", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "+2, +4, or +6 enhancement bonus to Dexterity.",
        // Only the +2 (baseline) variant is modeled.
        bonusEquivalent = 2,
        modifiers = listOf(StatModifier(StatTarget.ABILITY_DEX, 2)),
    )
    val beltOfMightyConstitution = MagicItemDef(
        id = "belt_of_mighty_constitution", name = "Belt of Mighty Constitution", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance",
        description = "+2, +4, or +6 enhancement bonus to Constitution.",
        // Only the +2 (baseline) variant is modeled.
        bonusEquivalent = 2,
        modifiers = listOf(StatModifier(StatTarget.ABILITY_CON, 2)),
    )
    val beltOfPhysicalMight = MagicItemDef(
        id = "belt_of_physical_might", name = "Belt of Physical Might", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong transmutation", price = 10000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance, bull's strength, and/or cat's grace",
        description = "+2, +4, or +6 enhancement bonus to two chosen physical ability scores.",
    )
    val beltOfPhysicalPerfection = MagicItemDef(
        id = "belt_of_physical_perfection", name = "Belt of Physical Perfection", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong transmutation", price = 16000.0, slot = "belt",
        prerequisites = "Craft Wondrous Item, bear's endurance, bull's strength, cat's grace",
        description = "+2, +4, or +6 enhancement bonus to all three physical ability scores.",
        // Only the +2 (baseline) variant is modeled, same pattern as the single-ability belts/headbands.
        bonusEquivalent = 2,
        modifiers = listOf(
            StatModifier(StatTarget.ABILITY_STR, 2),
            StatModifier(StatTarget.ABILITY_DEX, 2),
            StatModifier(StatTarget.ABILITY_CON, 2),
        ),
    )
    val blessedBook = MagicItemDef(
        id = "blessed_book", name = "Blessed Book", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 12500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, secret page",
        description = "A durable 1,000-page spellbook that a wizard can fill with spells without paying the usual material cost.",
    )
    val boatFolding = MagicItemDef(
        id = "boat_folding", name = "Boat, Folding", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 7200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fabricate, creator must have 2 ranks in Craft (ships)",
        description = "A small box that unfolds on command into a 10-ft. boat or a 24-ft. ship.",
    )
    val bootsOfElvenkind = MagicItemDef(
        id = "boots_of_elvenkind", name = "Boots of Elvenkind", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 2500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, creator must be an elf",
        description = "+5 competence bonus on Acrobatics checks.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "acrobatics")),
    )
    val bootsOfLevitation = MagicItemDef(
        id = "boots_of_levitation", name = "Boots of Levitation", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 7500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, levitate",
        description = "On command, lets the wearer levitate as the spell.",
    )
    val bootsOfSpeed = MagicItemDef(
        id = "boots_of_speed", name = "Boots of Speed", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 12000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, haste",
        description = "As a free action, grants the effect of haste for up to 10 rounds per day.",
    )
    val bootsOfStridingAndSpringing = MagicItemDef(
        id = "boots_of_striding_and_springing", name = "Boots of Striding and Springing", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 5500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, longstrider, creator must have 5 ranks in Acrobatics",
        description = "+10 ft. enhancement to base land speed, and +5 competence bonus on Acrobatics checks to jump.",
        modifiers = listOf(
            StatModifier(StatTarget.SPEED, 10),
            StatModifier(StatTarget.SKILL, 5, skillId = "acrobatics"),
        ),
    )
    val bootsOfTeleportation = MagicItemDef(
        id = "boots_of_teleportation", name = "Boots of Teleportation", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 49000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, teleport",
        description = "Lets the wearer teleport up to three times per day, as the spell.",
    )
    val bootsOfTheWinterlands = MagicItemDef(
        id = "boots_of_the_winterlands", name = "Boots of the Winterlands", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration and transmutation", price = 2500.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, cat's grace, endure elements, pass without trace",
        description = "Lets the wearer move over snow/ice at normal speed leaving no tracks and grants warmth as endure elements.",
    )
    val bootsWinged = MagicItemDef(
        id = "boots_winged", name = "Boots, Winged", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 16000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, fly",
        description = "On command, sprout wings letting the wearer fly (as fly) up to three times per day for 5 minutes each.",
    )
    val bottleOfAir = MagicItemDef(
        id = "bottle_of_air", name = "Bottle of Air", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 7250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, water breathing or similar",
        description = "Continually renews breathable air within itself when taken into an airless environment.",
    )

    val braceletOfFriends = MagicItemDef(
        id = "bracelet_of_friends", name = "Bracelet of Friends", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration", price = 19000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, refuge",
        description = "A charm bracelet with four charms, each keyed to summon a designated willing person to the wearer's side; each charm is single-use.",
    )
    val bracersOfArcheryGreater = MagicItemDef(
        id = "bracers_of_archery_greater", name = "Bracers of Archery, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 25000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, crafter proficient with a longbow or shortbow",
        description = "Grants proficiency with any bow (not crossbows), plus +2 competence on attack rolls and +1 on damage if already proficient.",
    )
    val bracersOfArcheryLesser = MagicItemDef(
        id = "bracers_of_archery_lesser", name = "Bracers of Archery, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 5000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, crafter proficient with a longbow or shortbow",
        description = "As greater bracers of archery, but only +1 competence bonus on attack rolls and no damage bonus.",
    )
    val bracersOfArmor = MagicItemDef(
        id = "bracers_of_armor", name = "Bracers of Armor", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 1000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, mage armor, creator's caster level at least twice the bonus",
        description = "+1 to +8 armor bonus via a field of force (does not stack with worn armor); can instead carry armor special abilities.",
        // Only the +1 (baseline) variant is modeled. An armor bonus doesn't apply to touch AC,
        // but isn't lost while flat-footed. Stacking with worn armor's own bonus isn't enforced -
        // see EffectDef's doc comment on bonus-type stacking not being modeled project-wide.
        bonusEquivalent = 1,
        modifiers = listOf(
            StatModifier(StatTarget.ARMOR_CLASS, 1),
            StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1),
        ),
    )
    val broochOfShielding = MagicItemDef(
        id = "brooch_of_shielding", name = "Brooch of Shielding", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 1500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, shield",
        description = "Absorbs up to 101 points of damage from magic missiles before it melts and becomes useless.",
    )
    val broomOfFlying = MagicItemDef(
        id = "broom_of_flying", name = "Broom of Flying", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 17000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, overland flight, permanency",
        description = "Flies as overland flight up to 9 hours/day; carries 200 lb. at 40 ft. or 400 lb. at 30 ft.; can fly to its owner unmanned.",
    )
    val candleOfInvocation = MagicItemDef(
        id = "candle_of_invocation", name = "Candle of Invocation", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong conjuration", price = 8400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, gate, creator must be same alignment as candle created",
        description = "Burning grants a +2 morale bonus to same-alignment characters nearby, boosts a matching cleric's effective level for spellcasting, and can be consumed to cast gate.",
    )
    val candleOfTruth = MagicItemDef(
        id = "candle_of_truth", name = "Candle of Truth", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 2500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, zone of truth",
        description = "Burning creates a zone of truth (Will DC 13 negates) in a 5-ft. radius for up to 1 hour.",
    )
    val capeOfTheMountebank = MagicItemDef(
        id = "cape_of_the_mountebank", name = "Cape of the Mountebank", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 10800.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, dimension door",
        description = "Once per day casts dimension door, leaving a cloud of smoke at both departure and arrival points.",
    )
    val carpetOfFlying = MagicItemDef(
        id = "carpet_of_flying", name = "Carpet of Flying", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, overland flight",
        description = "Flies as overland flight of unlimited duration; three sizes carrying 200/400/800 lb. at 40 ft. (30 ft. if overloaded).",
    )
    val chimeOfInterruption = MagicItemDef(
        id = "chime_of_interruption", name = "Chime of Interruption", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 16800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, shout",
        description = "When struck, resonates for 3 minutes, blocking verbal-component spellcasting within 30 ft. unless a DC 15 + spell level concentration check succeeds.",
    )
    val chimeOfOpening = MagicItemDef(
        id = "chime_of_opening", name = "Chime of Opening", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 3000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, knock",
        description = "Struck to open locks, lids, and bindings at range via a caster level check; usable 10 times before it cracks.",
    )
    val circletOfPersuasion = MagicItemDef(
        id = "circlet_of_persuasion", name = "Circlet of Persuasion", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 4500.0, slot = "head",
        prerequisites = "Craft Wondrous Item, eagle's splendor",
        description = "+3 competence bonus on Charisma-based checks.",
        // Applied to every Charisma-keyed skill individually, since there's no generic
        // "ability-keyed skill group" target.
        modifiers = listOf(
            StatModifier(StatTarget.SKILL, 3, skillId = "bluff"),
            StatModifier(StatTarget.SKILL, 3, skillId = "diplomacy"),
            StatModifier(StatTarget.SKILL, 3, skillId = "disguise"),
            StatModifier(StatTarget.SKILL, 3, skillId = "handle_animal"),
            StatModifier(StatTarget.SKILL, 3, skillId = "intimidate"),
            StatModifier(StatTarget.SKILL, 3, skillId = "perform"),
            StatModifier(StatTarget.SKILL, 3, skillId = "use_magic_device"),
        ),
    )
    val cloakOfArachnida = MagicItemDef(
        id = "cloak_of_arachnida", name = "Cloak of Arachnida", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate conjuration and transmutation", price = 14000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, spider climb, web",
        description = "Grants spider climb, immunity to webs (moving through them at half speed), once/day web, and +2 luck bonus vs. spider poison.",
    )
    val cloakOfTheBat = MagicItemDef(
        id = "cloak_of_the_bat", name = "Cloak of the Bat", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 26000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape III, fly",
        description = "+5 competence on Stealth, and up to 7 minutes/day of flight (as fly) or polymorph into a bat, usable only in darkness.",
    )
    val cloakOfDisplacementMajor = MagicItemDef(
        id = "cloak_of_displacement_major", name = "Cloak of Displacement, Major", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate illusion", price = 50000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, Extend Spell, displacement",
        description = "On command, grants the full displacement effect for up to 15 rounds/day.",
    )
    val cloakOfDisplacementMinor = MagicItemDef(
        id = "cloak_of_displacement_minor", name = "Cloak of Displacement, Minor", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 24000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, blur",
        description = "Continually grants a 20% miss chance on attacks against the wearer, as blur.",
    )
    val cloakOfElvenkind = MagicItemDef(
        id = "cloak_of_elvenkind", name = "Cloak of Elvenkind", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 2500.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, invisibility, creator must be an elf",
        description = "+5 competence bonus on Stealth checks when hooded.",
        // Modeled as always-on rather than conditional on the hood being up.
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "stealth")),
    )
    val cloakOfEtherealness = MagicItemDef(
        id = "cloak_of_etherealness", name = "Cloak of Etherealness", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 55000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, ethereal jaunt",
        description = "On command, makes the wearer ethereal (as ethereal jaunt) for up to 10 minutes/day in 1-minute increments.",
    )
    val cloakOfTheMantaRay = MagicItemDef(
        id = "cloak_of_the_manta_ray", name = "Cloak of the Manta Ray", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 7200.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, beast shape II, water breathing",
        description = "In salt water, transforms the wearer into manta ray form: +3 natural armor, water breathing, 60 ft. swim speed, and a tail-spine attack.",
    )
    val cloakOfResistance = MagicItemDef(
        id = "cloak_of_resistance", name = "Cloak of Resistance", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 1000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, resistance, creator's caster level at least three times the bonus",
        description = "+1 to +5 resistance bonus on all saving throws.",
        // Only the +1 (baseline) variant is modeled.
        bonusEquivalent = 1,
        modifiers = listOf(
            StatModifier(StatTarget.SAVE_FORTITUDE, 1),
            StatModifier(StatTarget.SAVE_REFLEX, 1),
            StatModifier(StatTarget.SAVE_WILL, 1),
        ),
    )
    val crownOfBlastingMinor = MagicItemDef(
        id = "crown_of_blasting_minor", name = "Crown of Blasting, Minor", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 6480.0, slot = "head",
        prerequisites = "Craft Wondrous Item, searing light",
        description = "Once per day projects a blast of searing light dealing 3d8 damage.",
    )
    val crownOfBlastingMajor = MagicItemDef(
        id = "crown_of_blasting_major", name = "Crown of Blasting, Major", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation", price = 23760.0, slot = "head",
        prerequisites = "Craft Wondrous Item, Maximize Spell, searing light",
        description = "Once per day projects a maximized blast of searing light dealing 40 damage.",
    )
    val crystalBall = MagicItemDef(
        id = "crystal_ball", name = "Crystal Ball", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 42000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, scrying (plus any additional spells for upgraded variants)",
        description = "Scries at will (as scrying, Will DC 16 negates, DC drops 1 per extra use/day); variants add see invisibility (50,000 gp), detect thoughts (51,000 gp), telepathy (70,000 gp), or true seeing (80,000 gp).",
    )
    val cubeOfForce = MagicItemDef(
        id = "cube_of_force", name = "Cube of Force", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 62000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, wall of force",
        description = "Generates a mobile 10-ft. cube of wall of force around the wielder in a chosen mode; has 36 charges/day, consumed per minute of use.",
    )

    val cubeOfFrostResistance = MagicItemDef(
        id = "cube_of_frost_resistance", name = "Cube of Frost Resistance", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 27000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, protection from energy",
        description = "Creates a 10-ft. warmth field absorbing cold damage; collapses if it absorbs over 50 points in a round, destroyed if over 100 in 10 rounds.",
    )
    val cubicGate = MagicItemDef(
        id = "cubic_gate", name = "Cubic Gate", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 164000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, plane shift",
        description = "A carnelian cube with six sides keyed to different planes; each side opens a gate or, pressed twice, teleports the user there.",
    )
    val darkskull = MagicItemDef(
        id = "darkskull", name = "Darkskull", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate evocation [evil]", price = 60000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, unhallow, creator must be evil",
        description = "An ebony skull that projects a permanent unhallow effect with a single fixed tied spell.",
    )
    val decanterOfEndlessWater = MagicItemDef(
        id = "decanter_of_endless_water", name = "Decanter of Endless Water", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 9000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, control water",
        description = "Pours fresh or salt water on command as a stream, fountain, or damaging pressurized geyser.",
    )
    val deckOfIllusions = MagicItemDef(
        id = "deck_of_illusions", name = "Deck of Illusions", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate illusion", price = 8100.0, slot = "none",
        prerequisites = "Craft Wondrous Item, major image",
        description = "A 34-card deck; drawing and throwing a card creates a major image of a specific creature that obeys the drawer until dispelled.",
    )
    val dimensionalShackles = MagicItemDef(
        id = "dimensional_shackles", name = "Dimensional Shackles", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate abjuration", price = 28000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, dimensional anchor",
        description = "Cold iron shackles that apply dimensional anchor (no save) to whoever is bound; DC 30 to break or slip free.",
    )
    val drumsOfPanic = MagicItemDef(
        id = "drums_of_panic", name = "Drums of Panic", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate necromancy", price = 30000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fear",
        description = "A pair of drums that, sounded together once per day, affects creatures within 120 ft. as fear (Will DC 16 partial).",
    )
    val dustOfAppearance = MagicItemDef(
        id = "dust_of_appearance", name = "Dust of Appearance", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 1800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, glitterdust",
        description = "Thrown dust reveals invisible creatures/figments in a 10-ft. radius for 5 minutes, as faerie fire, imposing a -30 Stealth penalty.",
    )
    val dustOfDisappearance = MagicItemDef(
        id = "dust_of_disappearance", name = "Dust of Disappearance", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate illusion", price = 3500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, greater invisibility",
        description = "Renders a touched creature or object greater invisible for 2d6 rounds, undetectable even by see invisibility.",
    )
    val dustOfDryness = MagicItemDef(
        id = "dust_of_dryness", name = "Dust of Dryness", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 850.0, slot = "none",
        prerequisites = "Craft Wondrous Item, control water",
        description = "Thrown into water, removes up to 100 gallons into a pellet that releases the water when broken; deals 5d6 damage to water elementals (DC 18 Fort or destroyed).",
    )
    val dustOfIllusion = MagicItemDef(
        id = "dust_of_illusion", name = "Dust of Illusion", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate illusion", price = 1200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, disguise self",
        description = "Sprinkled on a creature, applies a disguise self glamer for 2 hours (DC 11 Reflex negates if unwilling).",
    )
    val dustOfTracelessness = MagicItemDef(
        id = "dust_of_tracelessness", name = "Dust of Tracelessness", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, pass without trace",
        description = "Conceals passage: erases tracks along a trail for up to 250 ft., or ages a 100-sq.-ft. room's dust instantly.",
    )

    val efficientQuiver = MagicItemDef(
        id = "efficient_quiver", name = "Efficient Quiver", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 1800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, secret chest",
        description = "A quiver with three nondimensional compartments holding up to 60 arrow-sized, 18 javelin-sized, or 6 bow-sized items, retrievable instantly.",
    )
    val efreetiBottle = MagicItemDef(
        id = "efreeti_bottle", name = "Efreeti Bottle", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong conjuration", price = 145000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, planar binding",
        description = "Opened once per day, releases an imprisoned efreeti that serves for 10 minutes/day (80% chance), attacks insanely (10%), or grants three wishes then vanishes forever (10%).",
    )
    val elementalGem = MagicItemDef(
        id = "elemental_gem", name = "Elemental Gem", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 2250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon monster V or summon nature's ally V",
        description = "Crushing the gem summons a Large elemental of the matching element (air, earth, fire, or water) under the breaker's control.",
    )
    val elixirOfFireBreath = MagicItemDef(
        id = "elixir_of_fire_breath", name = "Elixir of Fire Breath", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate evocation", price = 1100.0, slot = "none",
        prerequisites = "Craft Wondrous Item, scorching ray",
        description = "Grants three fire breath uses within 1 hour dealing 4d6 fire damage each (DC 13 Reflex half) to a target within 25 ft.",
    )
    val elixirOfHiding = MagicItemDef(
        id = "elixir_of_hiding", name = "Elixir of Hiding", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, invisibility",
        description = "+10 competence bonus on Stealth checks for 1 hour.",
    )
    val elixirOfLove = MagicItemDef(
        id = "elixir_of_love", name = "Elixir of Love", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint enchantment", price = 150.0, slot = "none",
        prerequisites = "Craft Wondrous Item, charm person",
        description = "Enraptures the drinker with the first Medium-or-smaller humanoid seen, as charm person (Will DC 14 negates), for 1d3 hours.",
    )
    val elixirOfSwimming = MagicItemDef(
        id = "elixir_of_swimming", name = "Elixir of Swimming", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint transmutation", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must have 5 ranks in Swim",
        description = "+10 competence bonus on Swim checks for 1 hour.",
    )
    val elixirOfTruth = MagicItemDef(
        id = "elixir_of_truth", name = "Elixir of Truth", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, zone of truth",
        description = "Forces the drinker to answer truthfully for 10 minutes (Will DC 13 negates, or DC 13 per question to avoid answering).",
    )
    val elixirOfTumbling = MagicItemDef(
        id = "elixir_of_tumbling", name = "Elixir of Tumbling", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, cat's grace",
        description = "+10 competence bonus on Acrobatics checks for 1 hour.",
    )
    val elixirOfVision = MagicItemDef(
        id = "elixir_of_vision", name = "Elixir of Vision", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint divination", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "+10 competence bonus on Perception checks for 1 hour.",
    )
    val eversmokingBottle = MagicItemDef(
        id = "eversmoking_bottle", name = "Eversmoking Bottle", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 5400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, pyrotechnics",
        description = "Unstoppered, pours out obscuring smoke that spreads to a 100-ft. radius until the bottle is resealed with a command word.",
    )
    val eyesOfCharming = MagicItemDef(
        id = "eyes_of_charming", name = "Eyes of Charming", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 56000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, Heighten Spell, charm person",
        description = "Lets the wearer cast charm person via gaze (one target/round, DC 16 Will negates); both lenses must be worn.",
    )
    val eyesOfDoom = MagicItemDef(
        id = "eyes_of_doom", name = "Eyes of Doom", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate necromancy", price = 25000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, doom, deathwatch, fear",
        description = "Gaze attack casting doom (DC 11 Will), plus continual deathwatch and a once/week fear gaze (DC 16 Will partial).",
    )
    val eyesOfTheEagle = MagicItemDef(
        id = "eyes_of_the_eagle", name = "Eyes of the Eagle", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 2500.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance",
        description = "+5 competence bonus on Perception checks; wearing only one lens stuns the wearer for 1 round.",
        // The single-lens stun drawback isn't modeled - assumes the normal both-lenses case.
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, "perception", BonusType.COMPETENCE)),
    )
    val featherToken = MagicItemDef(
        id = "feather_token", name = "Feather Token", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong conjuration", price = 50.0, slot = "none",
        prerequisites = "Craft Wondrous Item, major creation",
        description = "Single-use feather with a specific power: anchor, bird (message courier), fan (wind for ships), swan boat, tree, or whip (a dancing whip weapon); price varies 50-500 gp by type.",
    )
    val gauntletOfRust = MagicItemDef(
        id = "gauntlet_of_rust", name = "Gauntlet of Rust", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 11500.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, rusting grasp",
        description = "Once per day applies rusting grasp to an object; also protects the wearer and gear from all rust, including rust monsters.",
    )
    val gemOfBrightness = MagicItemDef(
        id = "gem_of_brightness", name = "Gem of Brightness", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 13000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, daylight",
        description = "50 charges powering hooded-lantern light (free), a blinding ray (1 charge, DC 14 Fort or blinded 1d4 rounds), or a 30-ft. blinding cone (5 charges).",
    )
    val gemOfSeeing = MagicItemDef(
        id = "gem_of_seeing", name = "Gem of Seeing", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 75000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "Gazing through it grants true seeing for up to 30 minutes/day in 5-minute increments.",
    )
    val glovesOfArrowSnaring = MagicItemDef(
        id = "gloves_of_arrow_snaring", name = "Gloves of Arrow Snaring", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 4000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, Snatch Arrows",
        description = "Twice per day, grants the effect of Snatch Arrows even without meeting its prerequisites.",
    )
    val figurinesOfWondrousPowerBronzeGriffon = MagicItemDef(
        id = "figurines_of_wondrous_power_bronze_griffon", name = "Figurine of Wondrous Power: Bronze Griffon", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Becomes a griffon under its owner's command; usable twice/week for up to 6 hours.",
    )
    val figurinesOfWondrousPowerEbonyFly = MagicItemDef(
        id = "figurines_of_wondrous_power_ebony_fly", name = "Figurine of Wondrous Power: Ebony Fly", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Becomes a pony-sized pegasus-statted flier (no attacks); usable three times/week for up to 12 hours.",
    )
    val figurinesOfWondrousPowerGoldenLions = MagicItemDef(
        id = "figurines_of_wondrous_power_golden_lions", name = "Figurine of Wondrous Power: Golden Lions", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 8250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "A pair of figurines that become adult male lions; usable once/day for up to 1 hour each.",
    )
    val figurinesOfWondrousPowerIvoryGoats = MagicItemDef(
        id = "figurines_of_wondrous_power_ivory_goats", name = "Figurine of Wondrous Power: Ivory Goats", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 10500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Three goat statuettes: Traveling (heavy-horse mount, 1 day/week), Travail (nightmare-statted horned brute, 1 use/month), and Terror (mount with weaponized horns and a fear aura, 1 use/2 weeks).",
    )
    val figurinesOfWondrousPowerMarbleElephant = MagicItemDef(
        id = "figurines_of_wondrous_power_marble_elephant", name = "Figurine of Wondrous Power: Marble Elephant", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 8500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Becomes a true elephant serving as mount, beast of burden, or combatant; usable four times/month for up to 24 hours.",
    )
    val figurinesOfWondrousPowerObsidianSteed = MagicItemDef(
        id = "figurines_of_wondrous_power_obsidian_steed", name = "Figurine of Wondrous Power: Obsidian Steed", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration and transmutation", price = 28500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects, etherealness, fly, plane shift",
        description = "Becomes a heavy-horse mount that can fly, plane shift, and turn ethereal at will; usable once/week for 24 hours.",
    )
    val figurinesOfWondrousPowerOnyxDog = MagicItemDef(
        id = "figurines_of_wondrous_power_onyx_dog", name = "Figurine of Wondrous Power: Onyx Dog", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 7750.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Becomes an intelligent riding dog with scent, darkvision, and see invisibility, obeying only its owner; usable once/week for 6 hours.",
    )
    val figurinesOfWondrousPowerSerpentineOwl = MagicItemDef(
        id = "figurines_of_wondrous_power_serpentine_owl", name = "Figurine of Wondrous Power: Serpentine Owl", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 4550.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Becomes a horned owl or giant owl that telepathically reports what it sees/hears; usable once/day for up to 8 hours, giant form limited to three total uses.",
    )
    val figurinesOfWondrousPowerSilverRaven = MagicItemDef(
        id = "figurines_of_wondrous_power_silver_raven", name = "Figurine of Wondrous Power: Silver Raven", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate enchantment and transmutation", price = 1900.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animal messenger, animate objects",
        description = "Becomes a hardness-10 metal raven that can deliver messages as animal messenger; usable up to 24 hours/week.",
    )

    val gloveOfStoring = MagicItemDef(
        id = "glove_of_storing", name = "Glove of Storing", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 10000.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, shrink item",
        description = "On command, stores one held item (up to 20 lb.) in the glove as a free action, retrievable with a snap of the fingers; uses the entire hands slot.",
    )
    val glovesOfSwimmingAndClimbing = MagicItemDef(
        id = "gloves_of_swimming_and_climbing", name = "Gloves of Swimming and Climbing", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 6250.0, slot = "hands",
        prerequisites = "Craft Wondrous Item, bull's strength, cat's grace",
        description = "+5 competence bonus on Swim and Climb checks.",
        modifiers = listOf(
            StatModifier(StatTarget.SKILL, 5, "swim", BonusType.COMPETENCE),
            StatModifier(StatTarget.SKILL, 5, "climb", BonusType.COMPETENCE),
        ),
    )
    val gogglesOfMinuteSeeing = MagicItemDef(
        id = "goggles_of_minute_seeing", name = "Goggles of Minute Seeing", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint divination", price = 2500.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "+5 competence bonus on Disable Device checks by granting acute close-range vision.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "disable_device")),
    )
    val gogglesOfNight = MagicItemDef(
        id = "goggles_of_night", name = "Goggles of Night", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 12000.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, darkvision",
        description = "Grants 60-ft. darkvision while worn.",
    )
    val golemManual = MagicItemDef(
        id = "golem_manual", name = "Golem Manual", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "varies", price = 8000.0, slot = "none",
        prerequisites = "Craft Construct, caster of a specific level, plus the golem's prerequisite spells",
        description = "Grants Craft Construct use and a competence/caster-level bonus for building a specific golem (clay, flesh, iron, stone, or stone guardian); consumed when the golem is finished.",
    )
    val handOfGlory = MagicItemDef(
        id = "hand_of_glory", name = "Hand of Glory", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint varied", price = 8000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, animate dead, daylight, see invisibility",
        description = "A mummified hand worn as a necklace; lets the wearer use daylight and see invisibility once/day each, and wear a ring (benefiting as if worn) without counting against the two-ring limit.",
    )
    val handOfTheMage = MagicItemDef(
        id = "hand_of_the_mage", name = "Hand of the Mage", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint transmutation", price = 900.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, mage hand",
        description = "A mummified elf hand worn as a necklace that lets the wearer use mage hand at will.",
    )
    val handyHaversack = MagicItemDef(
        id = "handy_haversack", name = "Handy Haversack", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, secret chest",
        description = "A backpack with two 2-cu.-ft. side pouches and an 8-cu.-ft. main compartment, always weighing 5 lb.; retrieving any item is a move action with no attack of opportunity.",
    )
    val harpOfCharming = MagicItemDef(
        id = "harp_of_charming", name = "Harp of Charming", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 7500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, suggestion",
        description = "Played to work a suggestion (Will DC 14 negates) into the music once per 10 minutes via a DC 14 Perform check.",
    )
    val hatOfDisguise = MagicItemDef(
        id = "hat_of_disguise", name = "Hat of Disguise", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint illusion", price = 1800.0, slot = "head",
        prerequisites = "Craft Wondrous Item, disguise self",
        description = "Lets the wearer alter their appearance as disguise self, taking the form of any headwear.",
    )
    val headbandOfAlluringCharisma = MagicItemDef(
        id = "headband_of_alluring_charisma", name = "Headband of Alluring Charisma", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, eagle's splendor",
        description = "+2, +4, or +6 enhancement bonus to Charisma.",
        // Only the +2 (baseline) variant is modeled.
        bonusEquivalent = 2,
        modifiers = listOf(StatModifier(StatTarget.ABILITY_CHA, 2)),
    )
    val headbandOfInspiredWisdom = MagicItemDef(
        id = "headband_of_inspired_wisdom", name = "Headband of Inspired Wisdom", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, owl's wisdom",
        description = "+2, +4, or +6 enhancement bonus to Wisdom.",
        // Only the +2 (baseline) variant is modeled.
        bonusEquivalent = 2,
        modifiers = listOf(StatModifier(StatTarget.ABILITY_WIS, 2)),
    )
    val headbandOfMentalProwess = MagicItemDef(
        id = "headband_of_mental_prowess", name = "Headband of Mental Prowess", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong transmutation", price = 10000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, eagle's splendor, fox's cunning, and/or owl's wisdom",
        description = "+2, +4, or +6 enhancement bonus to two chosen mental ability scores, fixed at creation.",
    )
    val headbandOfMentalSuperiority = MagicItemDef(
        id = "headband_of_mental_superiority", name = "Headband of Mental Superiority", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong transmutation", price = 16000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, eagle's splendor, fox's cunning, owl's wisdom",
        description = "+2, +4, or +6 enhancement bonus to all three mental ability scores, plus skill ranks as a headband of vast intelligence.",
        // Only the +2 (baseline) ability bonuses are modeled; the bonus skill ranks (see
        // headband_of_vast_intelligence) aren't, same "player choice, unresolved" pattern.
        bonusEquivalent = 2,
        modifiers = listOf(
            StatModifier(StatTarget.ABILITY_INT, 2),
            StatModifier(StatTarget.ABILITY_WIS, 2),
            StatModifier(StatTarget.ABILITY_CHA, 2),
        ),
    )
    val headbandOfVastIntelligence = MagicItemDef(
        id = "headband_of_vast_intelligence", name = "Headband of Vast Intelligence", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 4000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, fox's cunning",
        description = "+2, +4, or +6 enhancement bonus to Intelligence, plus skill ranks (equal to Hit Dice) in one skill per +2 of bonus, chosen at creation.",
        // Only the +2 Intelligence (baseline) variant is modeled; the bonus skill ranks aren't.
        bonusEquivalent = 2,
        modifiers = listOf(StatModifier(StatTarget.ABILITY_INT, 2)),
    )
    val helmOfBrilliance = MagicItemDef(
        id = "helm_of_brilliance", name = "Helm of Brilliance", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong varied", price = 125000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, detect undead, fireball, flame blade, daylight, prismatic spray, protection from energy, wall of fire",
        description = "Set with 100 gems each usable once for prismatic spray, wall of fire, fireball, or daylight; also damages nearby undead, grants weapons flaming, and gives fire resistance 30 until depleted.",
    )
    val helmOfComprehendLanguagesAndReadMagic = MagicItemDef(
        id = "helm_of_comprehend_languages_and_read_magic", name = "Helm of Comprehend Languages and Read Magic", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint divination", price = 5200.0, slot = "head",
        prerequisites = "Craft Wondrous Item, comprehend languages, read magic",
        description = "Grants understanding of any spoken language and any written text or magical writing, plus +5 competence on related Linguistics checks.",
    )
    val helmOfTelepathy = MagicItemDef(
        id = "helm_of_telepathy", name = "Helm of Telepathy", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination and enchantment", price = 27000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, detect thoughts, suggestion",
        description = "Grants at-will detect thoughts with two-way telepathic messaging, and once/day suggestion (Will DC 14 negates) via telepathy.",
    )
    val helmOfTeleportation = MagicItemDef(
        id = "helm_of_teleportation", name = "Helm of Teleportation", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 73500.0, slot = "head",
        prerequisites = "Craft Wondrous Item, teleport",
        description = "Lets the wearer teleport three times per day, as the spell.",
    )
    val helmOfUnderwaterAction = MagicItemDef(
        id = "helm_of_underwater_action", name = "Helm of Underwater Action", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 24000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, water breathing",
        description = "Grants 5x normal underwater vision range, and on command a 30-ft. swim speed with a breathable air globe around the head.",
    )
    val hornOfBlasting = MagicItemDef(
        id = "horn_of_blasting", name = "Horn of Blasting", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, shout",
        description = "Played to deal 5d6 sonic damage in a 40-ft. cone and deafen for 2d6 rounds (DC 16 Fort half/negates); extra uses in a day risk a cumulative 20% chance of exploding for 10d6 damage to the user.",
    )
    val hornOfBlastingGreater = MagicItemDef(
        id = "horn_of_blasting_greater", name = "Horn of Blasting, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong evocation", price = 70000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, greater shout",
        description = "As horn of blasting, but 10d6 sonic damage plus 1 round stunned and 4d6 rounds deafened (DC 19 Fort half/negates).",
    )

    val hornOfFog = MagicItemDef(
        id = "horn_of_fog", name = "Horn of Fog", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, obscuring mist",
        description = "Blown to generate a spreading, travelling fog cloud (as obscuring mist) that dissipates after 3 minutes.",
    )
    val hornOfGoodnessEvil = MagicItemDef(
        id = "horn_of_goodness_evil", name = "Horn of Goodness/Evil", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate abjuration", price = 6500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, magic circle against good, magic circle against evil",
        description = "Once per day, blown to produce a 1-hour magic circle against evil (if good owner) or against good (if evil owner); powerless for neutral owners.",
    )
    val hornOfValhalla = MagicItemDef(
        id = "horn_of_valhalla", name = "Horn of Valhalla", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 25000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, summon monster VI",
        description = "Blown once per week to summon construct barbarians to fight for the owner (silver/brass/bronze/iron variants, each with a prerequisite); using one without meeting its prerequisite turns the summoned barbarians hostile.",
    )
    val horseshoesOfSpeed = MagicItemDef(
        id = "horseshoes_of_speed", name = "Horseshoes of Speed", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 3000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, haste",
        description = "A set of four shoes granting a mount +30 ft. enhancement bonus to base land speed; all four must be worn.",
    )
    val horseshoesOfAZephyr = MagicItemDef(
        id = "horseshoes_of_a_zephyr", name = "Horseshoes of a Zephyr", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 6000.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, levitate",
        description = "A set of four shoes letting a mount travel a few inches above any surface, crossing unstable terrain and leaving no tracks; all four must be worn.",
    )
    val incenseOfMeditation = MagicItemDef(
        id = "incense_of_meditation", name = "Incense of Meditation", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 4900.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Maximize Spell, bless",
        description = "Burned during 8 hours of prayer, lets a divine caster prepare all spells as though Maximized (at their normal level), lasting 24 hours.",
    )
    val instantFortress = MagicItemDef(
        id = "instant_fortress", name = "Instant Fortress", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 55000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, mage's magnificent mansion",
        description = "A cube that grows in 1 round into a 20-ft. square, 30-ft. tall tower (100 hp, hardness 20) with a door that opens only for its owner; anyone caught in the expansion takes 10d10 damage (DC 19 Reflex half).",
    )
    val iounStoneClearSpindle = MagicItemDef(
        id = "ioun_stone_clear_spindle", name = "Ioun Stone: Clear Spindle", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone orbiting the owner's head that sustains the owner without food or water.",
    )
    val iounStoneDustyRosePrism = MagicItemDef(
        id = "ioun_stone_dusty_rose_prism", name = "Ioun Stone: Dusty Rose Prism", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +1 insight bonus to AC.",
        // Insight AC applies to touch and isn't lost while flat-footed, unlike armor/dodge.
        modifiers = listOf(
            StatModifier(StatTarget.ARMOR_CLASS, 1),
            StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1),
            StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, 1),
        ),
    )
    val iounStoneDeepRedSphere = MagicItemDef(
        id = "ioun_stone_deep_red_sphere", name = "Ioun Stone: Deep Red Sphere", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +2 enhancement bonus to Dexterity.",
        modifiers = listOf(StatModifier(StatTarget.ABILITY_DEX, 2)),
    )
    val iounStoneIncandescentBlueSphere = MagicItemDef(
        id = "ioun_stone_incandescent_blue_sphere", name = "Ioun Stone: Incandescent Blue Sphere", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +2 enhancement bonus to Wisdom.",
        modifiers = listOf(StatModifier(StatTarget.ABILITY_WIS, 2)),
    )
    val iounStonePaleBlueRhomboid = MagicItemDef(
        id = "ioun_stone_pale_blue_rhomboid", name = "Ioun Stone: Pale Blue Rhomboid", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +2 enhancement bonus to Strength.",
        modifiers = listOf(StatModifier(StatTarget.ABILITY_STR, 2)),
    )
    val iounStonePinkRhomboid = MagicItemDef(
        id = "ioun_stone_pink_rhomboid", name = "Ioun Stone: Pink Rhomboid", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +2 enhancement bonus to Constitution.",
        modifiers = listOf(StatModifier(StatTarget.ABILITY_CON, 2)),
    )
    val iounStonePinkAndGreenSphere = MagicItemDef(
        id = "ioun_stone_pink_and_green_sphere", name = "Ioun Stone: Pink and Green Sphere", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +2 enhancement bonus to Charisma.",
        modifiers = listOf(StatModifier(StatTarget.ABILITY_CHA, 2)),
    )
    val iounStoneScarletAndBlueSphere = MagicItemDef(
        id = "ioun_stone_scarlet_and_blue_sphere", name = "Ioun Stone: Scarlet and Blue Sphere", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +2 enhancement bonus to Intelligence, plus skill ranks in one skill as a +2 headband of vast intelligence.",
        // Only the Intelligence bonus is modeled; the bonus skill ranks aren't.
        modifiers = listOf(StatModifier(StatTarget.ABILITY_INT, 2)),
    )
    val iounStoneDarkBlueRhomboid = MagicItemDef(
        id = "ioun_stone_dark_blue_rhomboid", name = "Ioun Stone: Dark Blue Rhomboid", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting the Alertness feat.",
    )
    val iounStoneIridescentSpindle = MagicItemDef(
        id = "ioun_stone_iridescent_spindle", name = "Ioun Stone: Iridescent Spindle", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 18000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone that sustains the owner without air.",
    )
    val iounStonePaleLavenderEllipsoid = MagicItemDef(
        id = "ioun_stone_pale_lavender_ellipsoid", name = "Ioun Stone: Pale Lavender Ellipsoid", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone that absorbs spells of 4th level or lower (as rod of absorption via readied action) until it has absorbed 20 spell levels, then burns out.",
    )
    val iounStonePearlyWhiteSpindle = MagicItemDef(
        id = "ioun_stone_pearly_white_spindle", name = "Ioun Stone: Pearly White Spindle", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone that regenerates 1 point of damage per 10 minutes of use, as a ring of regeneration.",
    )
    val iounStonePaleGreenPrism = MagicItemDef(
        id = "ioun_stone_pale_green_prism", name = "Ioun Stone: Pale Green Prism", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 30000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +1 competence bonus on attack rolls, saves, skill checks, and ability checks.",
        // Skill checks and ability checks aren't modeled - there's no generic "every skill" or
        // "ability check" target, only attack rolls and the three saves.
        modifiers = listOf(
            StatModifier(StatTarget.ATTACK, 1),
            StatModifier(StatTarget.SAVE_FORTITUDE, 1),
            StatModifier(StatTarget.SAVE_REFLEX, 1),
            StatModifier(StatTarget.SAVE_WILL, 1),
        ),
    )
    val iounStoneOrangePrism = MagicItemDef(
        id = "ioun_stone_orange_prism", name = "Ioun Stone: Orange Prism", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 30000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone granting +1 caster level.",
    )
    val iounStoneVibrantPurplePrism = MagicItemDef(
        id = "ioun_stone_vibrant_purple_prism", name = "Ioun Stone: Vibrant Purple Prism", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 36000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone that stores three levels of spells, as a ring of spell storing, usable by anyone.",
    )
    val iounStoneLavenderAndGreenEllipsoid = MagicItemDef(
        id = "ioun_stone_lavender_and_green_ellipsoid", name = "Ioun Stone: Lavender and Green Ellipsoid", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong varied", price = 40000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be 12th level",
        description = "A floating stone that absorbs spells of 8th level or lower (as rod of absorption via readied action) until it has absorbed 50 spell levels, then burns out.",
    )
    val ironBandsOfBinding = MagicItemDef(
        id = "iron_bands_of_binding", name = "Iron Bands of Binding", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong evocation", price = 26000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, grasping hand",
        description = "Hurled at a Large or smaller target (ranged touch), the bands expand and bind it as if pinned until the command word is spoken; DC 30 to break or escape; usable once/day.",
    )
    val ironFlask = MagicItemDef(
        id = "iron_flask", name = "Iron Flask", category = MagicItemCategory.WONDROUS,
        casterLevel = 20, auraSchool = "strong conjuration", price = 170000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, trap the soul",
        description = "Once per day, forces an outsider within 60 ft. into the flask (DC 19 Will negates); the trapped creature can be compelled to serve for 1 hour when freed with the command word.",
    )
    val lanternOfRevealing = MagicItemDef(
        id = "lantern_of_revealing", name = "Lantern of Revealing", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 30000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, invisibility purge",
        description = "A hooded lantern that, while lit, reveals invisible creatures and objects within 25 ft., as invisibility purge.",
    )

    val lensOfDetection = MagicItemDef(
        id = "lens_of_detection", name = "Lens of Detection", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate divination", price = 3500.0, slot = "eyes",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "+5 competence bonus on Perception checks and +5 competence bonus on Survival checks made to track.",
        modifiers = listOf(
            StatModifier(StatTarget.SKILL, 5, skillId = "perception"),
            StatModifier(StatTarget.SKILL, 5, skillId = "survival"),
        ),
    )
    val lyreOfBuilding = MagicItemDef(
        id = "lyre_of_building", name = "Lyre of Building", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 13000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fabricate",
        description = "Once per day negates attacks against inanimate construction within 300 ft. for 30 minutes; once per week magically constructs buildings/tunnels equal to 100 laborers for 3 days over 30 minutes of play.",
    )
    val mantleOfFaith = MagicItemDef(
        id = "mantle_of_faith", name = "Mantle of Faith", category = MagicItemCategory.WONDROUS,
        casterLevel = 20, auraSchool = "strong abjuration [good]", price = 76000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, stoneskin",
        description = "Grants damage reduction 5/evil.",
    )
    val mantleOfSpellResistance = MagicItemDef(
        id = "mantle_of_spell_resistance", name = "Mantle of Spell Resistance", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 90000.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, spell resistance",
        description = "Grants spell resistance 21.",
    )
    val manualOfBodilyHealth = MagicItemDef(
        id = "manual_of_bodily_health", name = "Manual of Bodily Health", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation (if miracle is used)", price = 27500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, wish or miracle",
        description = "Reading over 48 hours (min. 6 days) grants an inherent +1 to +5 bonus to Constitution, then becomes a mundane book; price scales 27,500-137,500 gp with the bonus.",
    )
    val manualOfGainfulExercise = MagicItemDef(
        id = "manual_of_gainful_exercise", name = "Manual of Gainful Exercise", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation (if miracle is used)", price = 27500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, wish or miracle",
        description = "Reading over 48 hours (min. 6 days) grants an inherent +1 to +5 bonus to Strength, then becomes a mundane book; price scales 27,500-137,500 gp with the bonus.",
    )
    val manualOfQuicknessOfAction = MagicItemDef(
        id = "manual_of_quickness_of_action", name = "Manual of Quickness of Action", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation (if miracle is used)", price = 27500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, wish or miracle",
        description = "Reading over 48 hours (min. 6 days) grants an inherent +1 to +5 bonus to Dexterity, then becomes a mundane book; price scales 27,500-137,500 gp with the bonus.",
    )
    val marvelousPigments = MagicItemDef(
        id = "marvelous_pigments", name = "Marvelous Pigments", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, major creation",
        description = "Paint depicting an object (DC 15 Craft, 10 minutes) instantly creates a real, mundane version of it up to 2,000 gp value / 1,000 cu. ft.",
    )
    val maskOfTheSkull = MagicItemDef(
        id = "mask_of_the_skull", name = "Mask of the Skull", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy and transmutation", price = 22000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, animate objects, finger of death, fly",
        description = "Once per day, flies up to 50 ft. to touch-attack a target with the wearer's BAB, dealing finger of death (DC 20 Fort negates for 3d6+13 instead).",
    )
    val mattockOfTheTitans = MagicItemDef(
        id = "mattock_of_the_titans", name = "Mattock of the Titans", category = MagicItemCategory.WONDROUS,
        casterLevel = 16, auraSchool = "strong transmutation", price = 23348.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, move earth",
        description = "A Huge-usable digging tool that tumbles a 10-ft. cube of earth per 10 minutes or smashes rock hourly; as a weapon, a Gargantuan +3 adamantine warhammer (4d6 base damage).",
    )
    val maulOfTheTitans = MagicItemDef(
        id = "maul_of_the_titans", name = "Maul of the Titans", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation", price = 25305.0, slot = "none",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, clenched fist",
        description = "An 8-ft. mallet acting as a +3 greatclub dealing triple damage to objects; requires Str 18 or a -4 attack penalty.",
    )
    val medallionOfThoughts = MagicItemDef(
        id = "medallion_of_thoughts", name = "Medallion of Thoughts", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 12000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, detect thoughts",
        description = "Grants use of detect thoughts.",
    )
    val mirrorOfLifeTrapping = MagicItemDef(
        id = "mirror_of_life_trapping", name = "Mirror of Life Trapping", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong abjuration", price = 200000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, imprisonment",
        description = "A 4-ft. mirror with 15 extradimensional cells; a living creature seeing its reflection within 30 ft. must save (DC 23 Will) or be trapped inside until freed by command word.",
    )
    val mirrorOfOpposition = MagicItemDef(
        id = "mirror_of_opposition", name = "Mirror of Opposition", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong necromancy", price = 92000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, clone",
        description = "Activated, creates a hostile duplicate of any creature that sees its reflection, up to four times per day; the duplicate vanishes with its gear when either combatant is defeated.",
    )
    val necklaceOfAdaptation = MagicItemDef(
        id = "necklace_of_adaptation", name = "Necklace of Adaptation", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 9000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, alter self",
        description = "Grants immunity to harmful vapors/gases and inhaled poisons, and lets the wearer breathe underwater, in a vacuum, or anywhere.",
    )
    val necklaceOfFireballs = MagicItemDef(
        id = "necklace_of_fireballs", name = "Necklace of Fireballs", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 1650.0, slot = "neck (does not take up slot)",
        prerequisites = "Craft Wondrous Item, fireball",
        description = "A string of beads, each single-use, that can be thrown to detonate as a fireball of a fixed die count; sold in types I-VII with increasing bead count/damage, priced 1,650-8,700 gp.",
    )

    val orbOfStorms = MagicItemDef(
        id = "orb_of_storms", name = "Orb of Storms", category = MagicItemCategory.WONDROUS,
        casterLevel = 18, auraSchool = "strong varied", price = 48000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, control weather, endure elements, storm of vengeance",
        description = "Once/day casts control weather, once/month conjures storm of vengeance; the possessor is continually protected by endure elements.",
    )
    val pearlOfPower = MagicItemDef(
        id = "pearl_of_power", name = "Pearl of Power", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong transmutation", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, creator must be able to cast spells of the recalled level",
        description = "Once per day recalls one prepared-and-cast spell of a fixed level (1st-9th), or two spells of different levels 6th or lower for the dual-recall version; priced 1,000-81,000 gp by level.",
    )
    val pearlOfTheSirines = MagicItemDef(
        id = "pearl_of_the_sirines", name = "Pearl of the Sirines", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration and transmutation", price = 15300.0, slot = "none",
        prerequisites = "Craft Wondrous Item, freedom of movement, water breathing",
        description = "Held, grants water breathing, a 60-ft. swim speed, and unhindered spellcasting/action underwater.",
    )
    val periaptOfHealth = MagicItemDef(
        id = "periapt_of_health", name = "Periapt of Health", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 7500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, remove disease",
        description = "Grants immunity to disease, including supernatural diseases.",
    )
    val periaptOfProofAgainstPoison = MagicItemDef(
        id = "periapt_of_proof_against_poison", name = "Periapt of Proof against Poison", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 27000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, neutralize poison",
        description = "Grants immunity to poison (active poisons at the time of donning still run their course).",
    )
    val periaptOfWoundClosure = MagicItemDef(
        id = "periapt_of_wound_closure", name = "Periapt of Wound Closure", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 15000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, heal",
        description = "Auto-stabilizes the wearer below 0 hp, doubles natural healing, and negates bleed hit point damage.",
    )
    val phylacteryOfFaithfulness = MagicItemDef(
        id = "phylactery_of_faithfulness", name = "Phylactery of Faithfulness", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint divination", price = 1000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, detect chaos, detect evil, detect good, detect law",
        description = "Warns the wearer in advance of any action or item that would adversely affect their alignment or standing with their deity.",
    )
    val phylacteryOfNegativeChanneling = MagicItemDef(
        id = "phylactery_of_negative_channeling", name = "Phylactery of Negative Channeling", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate necromancy [evil]", price = 11000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, creator must be a 10th-level cleric",
        description = "Increases negative channeled energy damage to living creatures (and undead healing) by +2d6.",
    )
    val phylacteryOfPositiveChanneling = MagicItemDef(
        id = "phylactery_of_positive_channeling", name = "Phylactery of Positive Channeling", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate necromancy [good]", price = 11000.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, creator must be a 10th-level cleric",
        description = "Increases positive channeled energy damage to undead (and living healing) by +2d6.",
    )
    val pipesOfHaunting = MagicItemDef(
        id = "pipes_of_haunting", name = "Pipes of Haunting", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint necromancy", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, scare",
        description = "Played (DC 15 Perform) to frighten listeners within 30 ft. under 6 HD (DC 13 Will negates) for 4 rounds; usable twice/day.",
    )
    val pipesOfTheSewers = MagicItemDef(
        id = "pipes_of_the_sewers", name = "Pipes of the Sewers", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint conjuration", price = 1150.0, slot = "none",
        prerequisites = "Craft Wondrous Item, charm animal, summon nature's ally I, wild empathy ability",
        description = "Played to attract and command 1d3 rat swarms within 400 ft. via a Perform check that rises with repeated use.",
    )
    val pipesOfSounding = MagicItemDef(
        id = "pipes_of_sounding", name = "Pipes of Sounding", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint illusion", price = 1800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, ghost sound",
        description = "Played to create figment sounds, as ghost sound.",
    )
    val portableHole = MagicItemDef(
        id = "portable_hole", name = "Portable Hole", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong conjuration", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, plane shift",
        description = "A foldable cloth circle that opens into a 6-ft.-wide, 10-ft.-deep extradimensional space holding roughly 10 minutes of air; interacting with a bag of holding destroys both and opens a rift to the Astral Plane.",
    )
    val restorativeOintment = MagicItemDef(
        id = "restorative_ointment", name = "Restorative Ointment", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, cure light wounds, neutralize poison, remove disease",
        description = "A jar of 5 applications; each detoxifies poison or cures disease (+5 bonus) or heals 1d8+5 damage as cure light wounds.",
    )
    val ringGates = MagicItemDef(
        id = "ring_gates", name = "Ring Gates", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong conjuration", price = 40000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, plane shift",
        description = "A pair of large iron rings (must be on the same plane within 100 miles) that instantly transport anything passed through one ring out the other.",
    )

    val robeOfTheArchmagi = MagicItemDef(
        id = "robe_of_the_archmagi", name = "Robe of the Archmagi", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong varied", price = 75000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, antimagic field, mage armor or shield of faith, creator must be of the same alignment as the robe",
        description = "For a matching-alignment arcane caster: +5 armor bonus, SR 18, +4 resistance on saves, and +2 on caster level checks to beat SR; a mismatched wearer instead takes 2-3 permanent negative levels while worn.",
    )
    val robeOfBlending = MagicItemDef(
        id = "robe_of_blending", name = "Robe of Blending", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 8400.0, slot = "body",
        prerequisites = "Craft Wondrous Item, alter self, tongues",
        description = "Once per day, assumes the form of another humanoid (as alter self) for 1 hour, gaining that race's basic language.",
    )
    val robeOfBones = MagicItemDef(
        id = "robe_of_bones", name = "Robe of Bones", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate necromancy [evil]", price = 2400.0, slot = "body",
        prerequisites = "Craft Wondrous Item, animate dead",
        description = "Adorned with 12 embroidered figures (two each of six undead types); detaching one (1/round) creates an actual uncontrolled skeleton or zombie.",
    )
    val robeOfEyes = MagicItemDef(
        id = "robe_of_eyes", name = "Robe of Eyes", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate divination", price = 120000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, true seeing",
        description = "Grants all-around vision, 120-ft. darkvision, sight of invisible/ethereal creatures within 120 ft., +10 Perception, and immunity to flanking/flat-footed Dex loss; light or continual flame temporarily blinds it.",
    )
    val robeMonks = MagicItemDef(
        id = "robe_monks", name = "Robe, Monk's", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 13000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, righteous might or transformation",
        description = "Grants monk AC bonus and unarmed damage as if 5 levels higher (or as a 5th-level monk if not a monk), plus an extra stunning attack/day if the wearer has Stunning Fist.",
    )
    val robeOfScintillatingColors = MagicItemDef(
        id = "robe_of_scintillating_colors", name = "Robe of Scintillating Colors", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate illusion", price = 27000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, blur, rainbow pattern",
        description = "On command, creates a 30-ft. gaze effect dazing viewers (DC 16 Will negates) while granting the wearer escalating concealment (10% to 50%) and illuminating a 30-ft. radius; usable up to 10 rounds/day.",
    )
    val robeOfStars = MagicItemDef(
        id = "robe_of_stars", name = "Robe of Stars", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong varied", price = 58000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, magic missile, astral projection or plane shift",
        description = "Lets the wearer travel to the Astral Plane, grants +1 luck bonus on all saves, and provides six embroidered stars usable as +5 shuriken (replenished monthly).",
        // Only the save bonus is modeled; astral travel and the shuriken stars aren't.
        modifiers = listOf(
            StatModifier(StatTarget.SAVE_FORTITUDE, 1),
            StatModifier(StatTarget.SAVE_REFLEX, 1),
            StatModifier(StatTarget.SAVE_WILL, 1),
        ),
    )
    val robeOfUsefulItems = MagicItemDef(
        id = "robe_of_useful_items", name = "Robe of Useful Items", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 7000.0, slot = "body",
        prerequisites = "Craft Wondrous Item, fabricate",
        description = "Adorned with detachable cloth patches (two each of six standard items plus randomly rolled extras) that become real items when detached, one per round.",
    )
    val ropeOfClimbing = MagicItemDef(
        id = "rope_of_climbing", name = "Rope of Climbing", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 3000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate rope",
        description = "A 60-ft. rope (holds 3,000 lb.) that anchors itself on command, moving 10 ft./round; can knot itself to shorten to 50 ft. and lower Climb DC by 10.",
    )
    val ropeOfEntanglement = MagicItemDef(
        id = "rope_of_entanglement", name = "Rope of Entanglement", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong transmutation", price = 21000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects, animate rope or entangle",
        description = "On command, lashes out to entangle a target (DC 20 Strength or Escape Artist to break free); AC 22, 12 hp, hardness 10, DR 5/slashing.",
    )
    val salveOfSlipperiness = MagicItemDef(
        id = "salve_of_slipperiness", name = "Salve of Slipperiness", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate conjuration", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, grease",
        description = "+20 competence bonus on Escape Artist/grapple-escape checks and +10 CMD vs. grapples for 8 hours; also negates webs and, applied to a surface, acts as a long-lasting grease.",
    )

    val scabbardOfKeenEdges = MagicItemDef(
        id = "scabbard_of_keen_edges", name = "Scabbard of Keen Edges", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 16000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, keen edge",
        description = "A resizing scabbard that, up to three times per day, casts keen edge on a blade placed within it.",
    )
    val scarabOfProtection = MagicItemDef(
        id = "scarab_of_protection", name = "Scarab of Protection", category = MagicItemCategory.WONDROUS,
        casterLevel = 18, auraSchool = "strong abjuration and necromancy", price = 38000.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, death ward, spell resistance",
        description = "Grants spell resistance 20 and absorbs up to 12 energy-drain, death, or negative-energy attacks before turning to powder.",
    )
    val scarabGolembane = MagicItemDef(
        id = "scarab_golembane", name = "Scarab, Golembane", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination", price = 2500.0, slot = "neck",
        prerequisites = "Craft Wondrous Item, detect magic, creator must be at least 10th level",
        description = "Detects golems within 60 ft. with concentration, and lets the wearer bypass golem damage reduction in combat.",
    )
    val silversheen = MagicItemDef(
        id = "silversheen", name = "Silversheen", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item",
        description = "A paste applied to a weapon (standard action) that grants it the properties of alchemical silver for 1 hour; one vial coats a melee weapon or 20 units of ammunition.",
    )

    val slippersOfSpiderClimbing = MagicItemDef(
        id = "slippers_of_spider_climbing", name = "Slippers of Spider Climbing", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 4800.0, slot = "feet",
        prerequisites = "Craft Wondrous Item, spider climb",
        description = "Grants a 20-ft. climb speed on vertical or inverted surfaces (not slick ones), usable up to 10 minutes/day.",
    )
    val sovereignGlue = MagicItemDef(
        id = "sovereign_glue", name = "Sovereign Glue", category = MagicItemCategory.WONDROUS,
        casterLevel = 20, auraSchool = "strong transmutation", price = 2400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, make whole",
        description = "A viscous adhesive (sold by the ounce, requires a salve of slipperiness-coated flask) that permanently bonds two surfaces after setting for 1 round; dissolved only by universal solvent.",
    )
    val stoneOfAlarm = MagicItemDef(
        id = "stone_of_alarm", name = "Stone of Alarm", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint abjuration", price = 2700.0, slot = "none",
        prerequisites = "Craft Wondrous Item, alarm",
        description = "Affixed to an object, shrieks for 1 hour (audible a quarter-mile away) if touched by anyone who doesn't speak the command word.",
    )
    val stoneOfGoodLuck = MagicItemDef(
        id = "stone_of_good_luck", name = "Stone of Good Luck (Luckstone)", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, divine favor",
        description = "Grants +1 luck bonus on saving throws, ability checks, and skill checks.",
        // Only the save bonus is modeled - no generic "ability check" or "every skill" target.
        modifiers = listOf(
            StatModifier(StatTarget.SAVE_FORTITUDE, 1),
            StatModifier(StatTarget.SAVE_REFLEX, 1),
            StatModifier(StatTarget.SAVE_WILL, 1),
        ),
    )
    val stoneSalve = MagicItemDef(
        id = "stone_salve", name = "Stone Salve", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong abjuration and transmutation", price = 4000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, stone to flesh, stoneskin",
        description = "An ounce restores a petrified creature to flesh (as stone to flesh) or grants a living creature stoneskin.",
    )
    val strandOfPrayerBeadsLesser = MagicItemDef(
        id = "strand_of_prayer_beads_lesser", name = "Strand of Prayer Beads, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint to moderate (many schools)", price = 9600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, bless, cure serious wounds/remove blindness or deafness/remove disease",
        description = "A string of prayer beads with a bead of blessing (cast bless) and a bead of healing (cast cure serious wounds, remove blindness/deafness, or remove disease), each usable once/day.",
    )
    val strandOfPrayerBeadsStandard = MagicItemDef(
        id = "strand_of_prayer_beads_standard", name = "Strand of Prayer Beads", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate to strong (many schools)", price = 45800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, righteous might, chaos hammer/holy smite/order's wrath/unholy blight, cure serious wounds/remove blindness or deafness/remove disease",
        description = "A string of prayer beads with a bead of healing, a bead of karma (+4 caster level for 10 minutes), and a bead of smiting (chaos hammer, holy smite, order's wrath, or unholy blight), each usable once/day.",
    )
    val strandOfPrayerBeadsGreater = MagicItemDef(
        id = "strand_of_prayer_beads_greater", name = "Strand of Prayer Beads, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong (many schools)", price = 95800.0, slot = "none",
        prerequisites = "Craft Wondrous Item, gate, wind walk, righteous might, cure serious wounds/remove blindness or deafness/remove disease",
        description = "A string of prayer beads with a bead of healing, a bead of karma, a bead of summons (single-use, summons a powerful outsider ally for 1 day), and a bead of wind walking (cast wind walk).",
    )
    val sustainingSpoon = MagicItemDef(
        id = "sustaining_spoon", name = "Sustaining Spoon", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 5400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, create food and water",
        description = "Placed in an empty container, fills it with nourishing gruel enough to feed up to four humans each day.",
    )

    val tomeOfClearThought = MagicItemDef(
        id = "tome_of_clear_thought", name = "Tome of Clear Thought", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation (if miracle is used)", price = 27500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, miracle or wish",
        description = "Reading over 48 hours (min. 6 days) grants an inherent +1 to +5 bonus to Intelligence, then becomes a mundane book; price scales 27,500-137,500 gp with the bonus.",
    )
    val tomeOfLeadershipAndInfluence = MagicItemDef(
        id = "tome_of_leadership_and_influence", name = "Tome of Leadership and Influence", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation (if miracle is used)", price = 27500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, miracle or wish",
        description = "Reading over 48 hours (min. 6 days) grants an inherent +1 to +5 bonus to Charisma, then becomes a mundane book; price scales 27,500-137,500 gp with the bonus.",
    )
    val tomeOfUnderstanding = MagicItemDef(
        id = "tome_of_understanding", name = "Tome of Understanding", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation (if miracle is used)", price = 27500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, miracle or wish",
        description = "Reading over 48 hours (min. 6 days) grants an inherent +1 to +5 bonus to Wisdom, then becomes a mundane book; price scales 27,500-137,500 gp with the bonus.",
    )
    val unguentOfTimelessness = MagicItemDef(
        id = "unguent_of_timelessness", name = "Unguent of Timelessness", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 150.0, slot = "none",
        prerequisites = "Craft Wondrous Item, gentle repose",
        description = "Applied to once-living matter, slows its aging to 1 day per year and grants +1 resistance bonus on saves; one flask coats eight Medium-or-smaller objects.",
    )
    val universalSolvent = MagicItemDef(
        id = "universal_solvent", name = "Universal Solvent", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 50.0, slot = "none",
        prerequisites = "Craft Wondrous Item, acid arrow",
        description = "Dissolves sovereign glue, tanglefoot bags, and other adhesives when applied as a standard action.",
    )
    val vestOfEscape = MagicItemDef(
        id = "vest_of_escape", name = "Vest of Escape", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint conjuration and transmutation", price = 5200.0, slot = "chest",
        prerequisites = "Craft Wondrous Item, knock, grease",
        description = "Hidden lockpicks grant +4 competence on Disable Device checks; also grants +6 competence bonus on Escape Artist checks.",
        modifiers = listOf(
            StatModifier(StatTarget.SKILL, 4, skillId = "disable_device"),
            StatModifier(StatTarget.SKILL, 6, skillId = "escape_artist"),
        ),
    )
    val vestmentDruids = MagicItemDef(
        id = "vestment_druids", name = "Vestment, Druid's", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 3750.0, slot = "body",
        prerequisites = "Craft Wondrous Item, polymorph or wild shape ability",
        description = "Lets a character with wild shape use that ability one additional time per day.",
    )
    val wellOfManyWorlds = MagicItemDef(
        id = "well_of_many_worlds", name = "Well of Many Worlds", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong conjuration", price = 82000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, gate",
        description = "Resembles a portable hole but is a two-way gate to a randomly chosen other world or plane; moving it opens a new random destination.",
    )
    val windFan = MagicItemDef(
        id = "wind_fan", name = "Wind Fan", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 5500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, gust of wind",
        description = "Duplicates gust of wind once per day risk-free; further uses in a day risk a cumulative 20% chance of the fan tearing apart.",
    )
    val wingsOfFlying = MagicItemDef(
        id = "wings_of_flying", name = "Wings of Flying", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 54000.0, slot = "shoulders",
        prerequisites = "Craft Wondrous Item, fly",
        description = "On command, a cloak transforms into wings granting a 60-ft. fly speed (average maneuverability) and +5 competence bonus on Fly checks.",
        // Only the Fly skill bonus is modeled; the granted fly speed isn't (SPEED represents
        // land speed only, and there's no separate fly-speed stat).
        modifiers = listOf(StatModifier(StatTarget.SKILL, 5, skillId = "fly")),
    )

    val amuletOfInescapableLocation = MagicItemDef(
        id = "amulet_of_inescapable_location", name = "Amulet of Inescapable Location", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 0.0, slot = "neck",
        prerequisites = "Cursed variant of amulet of proof against detection and location",
        description = "Appears to protect against scrying and detection, but actually gives the wearer a -10 penalty on all saves against divination spells.",
    )
    val armorOfArrowAttraction = MagicItemDef(
        id = "armor_of_arrow_attraction", name = "Armor of Arrow Attraction", category = MagicItemCategory.CURSED,
        casterLevel = 16, auraSchool = "strong abjuration", price = 0.0, slot = "armor",
        prerequisites = "Cursed variant of +3 full plate",
        description = "Functions as +3 full plate against melee, but attracts ranged attacks, giving the wearer a -15 penalty to AC against ranged weapons.",
    )
    val armorOfRage = MagicItemDef(
        id = "armor_of_rage", name = "Armor of Rage", category = MagicItemCategory.CURSED,
        casterLevel = 16, auraSchool = "strong necromancy", price = 0.0, slot = "armor",
        prerequisites = "Cursed variant of breastplate of command or +1 breastplate",
        description = "Functions as a +1 breastplate but imposes a -4 penalty to Charisma and grants unfriendly creatures within 300 ft. a +1 morale bonus on attacks against the wearer, unnoticed by either side.",
    )
    val bagOfDevouring = MagicItemDef(
        id = "bag_of_devouring", name = "Bag of Devouring", category = MagicItemCategory.CURSED,
        casterLevel = 17, auraSchool = "strong conjuration", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of bag of holding (any type)",
        description = "Detects as a bag of holding, but is a feeding orifice of an extradimensional creature that can grapple and consume creatures reaching inside, destroying their bodies.",
    )
    val bootsOfDancing = MagicItemDef(
        id = "boots_of_dancing", name = "Boots of Dancing", category = MagicItemCategory.CURSED,
        casterLevel = 16, auraSchool = "strong enchantment", price = 0.0, slot = "feet",
        prerequisites = "Cursed variant of various magic boots",
        description = "Functions as another kind of magic boots until melee combat, when it impedes movement as if irresistible dance were cast on the wearer; removable only via remove curse.",
    )
    val bracersOfDefenselessness = MagicItemDef(
        id = "bracers_of_defenselessness", name = "Bracers of Defenselessness", category = MagicItemCategory.CURSED,
        casterLevel = 16, auraSchool = "strong conjuration", price = 0.0, slot = "wrists",
        prerequisites = "Cursed variant of bracers of armor +5",
        description = "Functions as bracers of armor +5 until the wearer is attacked by a foe of CR equal to or greater than her level, after which it instead imposes a -5 penalty to AC; removable only via remove curse.",
    )
    val broomOfAnimatedAttack = MagicItemDef(
        id = "broom_of_animated_attack", name = "Broom of Animated Attack", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of broom of flying",
        description = "Indistinguishable from a broom of flying until used to fly, whereupon it dumps and then attacks the rider with four attacks per round.",
    )
    val crystalHypnosisBall = MagicItemDef(
        id = "crystal_hypnosis_ball", name = "Crystal Hypnosis Ball", category = MagicItemCategory.CURSED,
        casterLevel = 17, auraSchool = "strong divination", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of crystal ball",
        description = "Indistinguishable from a crystal ball, but fascinates the user and implants a telepathic suggestion (DC 19 Will negates), gradually subjugating repeat users to an unseen controller.",
    )
    val dustOfSneezingAndChoking = MagicItemDef(
        id = "dust_of_sneezing_and_choking", name = "Dust of Sneezing and Choking", category = MagicItemCategory.CURSED,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of dust of appearance or dust of tracelessness",
        description = "Resembles dust of appearance, but thrown into a 20-ft. spread it deals 3d6 Constitution damage (DC 15 Fort negates) or stuns for 5d4 rounds on a successful save.",
    )
    val flaskOfCurses = MagicItemDef(
        id = "flask_of_curses", name = "Flask of Curses", category = MagicItemCategory.CURSED,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of decanter of endless water, efreeti bottle, eversmoking bottle, or iron flask",
        description = "When unstoppered, curses all within 30 ft. (DC 17 Will negates) with a -2 penalty on attacks, saves, and skill checks until remove curse is cast.",
    )
    val gauntletsOfFumbling = MagicItemDef(
        id = "gauntlets_of_fumbling", name = "Gauntlets of Fumbling", category = MagicItemCategory.CURSED,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 0.0, slot = "hands",
        prerequisites = "Cursed variant of gauntlet of rust, gloves of arrow snaring, glove of storing, or gloves of swimming and climbing",
        description = "Functions normally until a life-and-death situation, then imposes -2 Dexterity and a 50% chance each round of dropping held items; removable only via remove curse, wish, or miracle.",
    )
    val helmOfOppositeAlignment = MagicItemDef(
        id = "helm_of_opposite_alignment", name = "Helm of Opposite Alignment", category = MagicItemCategory.CURSED,
        casterLevel = 12, auraSchool = "strong transmutation", price = 0.0, slot = "head",
        prerequisites = "Cursed variant of hat of disguise, helm of comprehend languages and read magic, or helm of telepathy",
        description = "Worn, forces a DC 15 Will save or radically inverts the wearer's alignment (mentally and morally); only wish or miracle restores it, and the helm loses its power after one use.",
    )
    val incenseOfObsession = MagicItemDef(
        id = "incense_of_obsession", name = "Incense of Obsession", category = MagicItemCategory.CURSED,
        casterLevel = 6, auraSchool = "moderate enchantment", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of incense of meditation",
        description = "Resembles incense of meditation, but obsesses the meditating user into casting all her spells at every opportunity until they're expended or 24 hours pass.",
    )
    val maceOfBlood = MagicItemDef(
        id = "mace_of_blood", name = "Mace of Blood", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of +3 heavy mace",
        description = "A +3 heavy mace that must be coated in blood daily to retain its bonus, and forces a daily DC 13 Will save or the wielder becomes chaotic evil.",
    )
    val medallionOfThoughtProjection = MagicItemDef(
        id = "medallion_of_thought_projection", name = "Medallion of Thought Projection", category = MagicItemCategory.CURSED,
        casterLevel = 7, auraSchool = "moderate divination", price = 0.0, slot = "neck",
        prerequisites = "Cursed variant of medallion of thoughts",
        description = "Resembles a medallion of thoughts, but only produces plausible illusory thoughts (DC 15 Will to sort out) while secretly broadcasting the wearer's own thoughts and location to nearby creatures.",
    )
    val necklaceOfStrangulation = MagicItemDef(
        id = "necklace_of_strangulation", name = "Necklace of Strangulation", category = MagicItemCategory.CURSED,
        casterLevel = 18, auraSchool = "strong conjuration", price = 0.0, slot = "neck",
        prerequisites = "Cursed variant of necklace of adaptation, necklace of fireballs, or a periapt",
        description = "Tightens immediately when worn, dealing 6 damage/round and remaining clasped even after death; removable only by limited wish, wish, or miracle, or after the body decays to a dry skeleton.",
    )
    val netOfSnaring = MagicItemDef(
        id = "net_of_snaring", name = "Net of Snaring", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of +3 net",
        description = "A +3 net usable only underwater; thrown on land, it instead curves back to target its own thrower.",
    )
    val periaptOfFoulRotting = MagicItemDef(
        id = "periapt_of_foul_rotting", name = "Periapt of Foul Rotting", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 0.0, slot = "neck",
        prerequisites = "Cursed variant of a periapt",
        description = "Kept for more than 24 hours, permanently drains 1 point each of Dexterity, Constitution, and Charisma weekly; cured only by remove curse, cure disease, and a heal/miracle/wish, or by crushing a periapt of health upon the victim.",
    )

    val poisonousCloak = MagicItemDef(
        id = "poisonous_cloak", name = "Poisonous Cloak", category = MagicItemCategory.CURSED,
        casterLevel = 15, auraSchool = "strong abjuration", price = 0.0, slot = "shoulders",
        prerequisites = "Cursed variant of cloak of arachnida, cloak of the bat, cloak of etherealness, cloak of resistance +5, or major cloak of displacement",
        description = "Safe to handle, but donning it deals 4d6 Constitution damage (DC 28 Fort negates); removable only via remove curse, which destroys its magic.",
    )
    val potionOfPoison = MagicItemDef(
        id = "potion_of_poison", name = "Potion of Poison", category = MagicItemCategory.CURSED,
        casterLevel = 12, auraSchool = "strong conjuration", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of any potion",
        description = "A potion whose beneficial effect has been replaced by poison dealing 1d3 Constitution damage per round for 6 rounds (DC 14 Fort negates each round).",
    )
    val robeOfPowerlessness = MagicItemDef(
        id = "robe_of_powerlessness", name = "Robe of Powerlessness", category = MagicItemCategory.CURSED,
        casterLevel = 13, auraSchool = "strong transmutation", price = 0.0, slot = "body",
        prerequisites = "Cursed variant of a magic robe (e.g. robe of the archmagi, robe of eyes)",
        description = "Imposes a -10 penalty to Strength and to the wearer's primary mental ability score on donning; removable easily, but restoring the scores requires remove curse followed by heal.",
    )
    val robeOfVermin = MagicItemDef(
        id = "robe_of_vermin", name = "Robe of Vermin", category = MagicItemCategory.CURSED,
        casterLevel = 13, auraSchool = "strong abjuration", price = 0.0, slot = "body",
        prerequisites = "Cursed variant of a magic robe (e.g. robe of the archmagi, robe of eyes)",
        description = "Functions normally until combat, when magical insect infestation imposes -5 initiative and -2 on attacks, saves, and skill checks, plus a concentration check to cast spells.",
    )
    val ringOfClumsiness = MagicItemDef(
        id = "ring_of_clumsiness", name = "Ring of Clumsiness", category = MagicItemCategory.CURSED,
        casterLevel = 15, auraSchool = "strong transmutation", price = 0.0, slot = "ring",
        prerequisites = "Cursed variant of ring of feather falling",
        description = "Functions as a ring of feather falling, but also imposes a -4 penalty to Dexterity and a 20% arcane spell failure chance on somatic-component spells.",
    )
    val scarabOfDeath = MagicItemDef(
        id = "scarab_of_death", name = "Scarab of Death", category = MagicItemCategory.CURSED,
        casterLevel = 19, auraSchool = "strong abjuration", price = 0.0, slot = "neck",
        prerequisites = "Cursed variant of an amulet, brooch of shielding, golembane scarab, or scarab of protection",
        description = "Held or carried for a short time, transforms into a burrowing beetle that reaches the victim's heart in 1 round, causing death (DC 25 Reflex to tear it away for 3d6 damage instead).",
    )
    val spearCursedBackbiter = MagicItemDef(
        id = "spear_cursed_backbiter", name = "Spear, Cursed Backbiter", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of +2 shortspear or any magic weapon",
        description = "A +2 shortspear that, on a natural 1 attack roll, strikes its wielder instead (doubled damage if thrown).",
    )
    val stoneOfWeight = MagicItemDef(
        id = "stone_of_weight", name = "Stone of Weight (Loadstone)", category = MagicItemCategory.CURSED,
        casterLevel = 5, auraSchool = "faint transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of an ioun stone, stone of alarm, or stone of good luck",
        description = "Halves the possessor's base land speed and reappears on their person if discarded; removable normally only after remove curse is cast.",
    )
    val swordCursedMinus2 = MagicItemDef(
        id = "sword_cursed_minus2", name = "Sword, -2 Cursed", category = MagicItemCategory.CURSED,
        casterLevel = 15, auraSchool = "strong evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of +2 longsword or any magic weapon",
        description = "A longsword imposing a -2 penalty on attack rolls and damage (minimum 1); the wielder is compelled to always draw and fight with it over any other weapon.",
    )
    val swordBerserking = MagicItemDef(
        id = "sword_berserking", name = "Sword, Berserking", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of +2 greatsword or any magic weapon",
        description = "A +2 greatsword that forces the wielder into barbarian rage in battle, attacking the nearest creature until nothing living remains within 30 ft. or the wielder is downed.",
    )
    val vacuousGrimoire = MagicItemDef(
        id = "vacuous_grimoire", name = "Vacuous Grimoire", category = MagicItemCategory.CURSED,
        casterLevel = 20, auraSchool = "strong enchantment", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a manual or tome (e.g. blessed book, manual of bodily health)",
        description = "Reading a single word forces two DC 15 Will saves, draining 1 point each of Intelligence and Charisma, and 2 points of Wisdom, on failures; camouflages itself among other books.",
    )

    val bookOfInfiniteSpells = MagicItemDef(
        id = "book_of_infinite_spells", name = "Book of Infinite Spells", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 18, auraSchool = "strong (all schools)", price = 0.0, slot = "none",
        prerequisites = "Destroyed by casting erase on its current page",
        description = "A 23-30 page tome of random arcane/divine spells; the owner can cast the currently open spell once/day (four/day if on her class list), but each casting risks the page turning forward permanently; non-spellcasters gain a negative level while it's in their possession.",
    )
    val deckOfManyThings = MagicItemDef(
        id = "deck_of_many_things", name = "Deck of Many Things", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong (all schools)", price = 0.0, slot = "none",
        prerequisites = "Destroyed by being lost in a wager to a deity of law unaware of the deck's nature",
        description = "A 22-card deck drawn from after announcing a draw count in advance; each card (Balance, Comet, Donjon, Euryale, the Fates, Flames, Fool, Gem, Idiot, Jester, Key, Knight, Moon, Rogue, Ruin, Skull, Star, Sun, Talons, Throne, Vizier, the Void) triggers a powerful, often wildly swingy, boon or curse.",
    )

    val philosophersStone = MagicItemDef(
        id = "philosophers_stone", name = "Philosopher's Stone", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed by being placed in the heel of a titan's boot for at least 1 week",
        description = "Broken open (DC 20) by a character with 10+ ranks in Craft (alchemy), transmutes up to 5,000 lb. of iron into silver or 1,000 lb. of lead into gold within 24 hours; its quicksilver can also be mixed into a cure potion to create an oil of life acting as true resurrection.",
    )

    val sphereOfAnnihilation = MagicItemDef(
        id = "sphere_of_annihilation", name = "Sphere of Annihilation", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed with a 50% chance by gate cast upon it, or by touching it with a rod of cancellation (both are destroyed in an explosion)",
        description = "A static 2-ft. globe of absolute blackness that instantly destroys any matter it touches; can be mentally steered via a DC 30 control check (1d20 + level + Int modifier) as a move action.",
    )
    val staffOfTheMagi = MagicItemDef(
        id = "staff_of_the_magi", name = "Staff of the Magi", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong (all schools)", price = 0.0, slot = "none",
        prerequisites = "Destroyed by the wielder breaking it for a retributive strike",
        description = "A 50-charge staff granting at-will detect magic/enlarge person/hold portal/light/mage armor/mage hand, charge-costing dispel magic/fireball/ice storm/invisibility/knock/lightning bolt/passwall/pyrotechnics/wall of fire/web/monster summoning IX/plane shift/telekinesis, and SR 23 that can absorb arcane spells into charges (risking explosion if overloaded).",
    )
    val talismanOfPureGood = MagicItemDef(
        id = "talisman_of_pure_good", name = "Talisman of Pure Good", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 18, auraSchool = "strong evocation [good]", price = 0.0, slot = "none",
        prerequisites = "Destroyed by placing it in the mouth of a holy man who died committing a truly heinous act of his own free will",
        description = "A good divine spellcaster can use it (6 charges) to swallow an evil divine spellcaster within 100 ft. into the earth forever; harms neutral and evil divine spellcasters who touch it.",
    )
    val talismanOfTheSphere = MagicItemDef(
        id = "talisman_of_the_sphere", name = "Talisman of the Sphere", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 16, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed by throwing it into a sphere of annihilation",
        description = "Held by an arcane spellcaster, doubles their control check modifier over a sphere of annihilation and halves the frequency of required checks; harms non-arcane-casters who merely hold it.",
    )
    val talismanOfUltimateEvil = MagicItemDef(
        id = "talisman_of_ultimate_evil", name = "Talisman of Ultimate Evil", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 18, auraSchool = "strong evocation [evil]", price = 0.0, slot = "none",
        prerequisites = "Destroyed by being given to the newborn child of a redeemed villain, whereupon it crumbles to dust",
        description = "An evil divine spellcaster can use it (6 charges) to swallow a good divine spellcaster within 100 ft. into the earth forever; harms neutral and good divine spellcasters who touch it.",
    )
    val axeOfTheDwarvishLords = MagicItemDef(
        id = "axe_of_the_dwarvish_lords", name = "Axe of the Dwarvish Lords", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong conjuration and transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed if a goblin ever uses it to behead a dwarven king",
        description = "A +6 keen throwing goblinoid bane dwarven waraxe that doubles a dwarf wielder's darkvision range (and deals 4 Charisma damage to any non-dwarf who grasps it), grants +10 on related Craft checks, and can summon an elder earth elemental once per week.",
    )
    val codexOfTheInfinitePlanes = MagicItemDef(
        id = "codex_of_the_infinite_planes", name = "Codex of the Infinite Planes", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 30, auraSchool = "overwhelming transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed only if one page is torn out and left on each plane in existence (each tear triggers a catastrophe)",
        description = "A 300-lb. tome that annihilates first-time readers (DC 30 Fort) and, over risky days of study (Spellcraft DC 50 to learn a power, Will save vs. insanity each day), grants at-will access to astral projection, banishment, elemental swarm, gate, greater planar ally, greater planar binding, plane shift, and soul bind, with failed activation checks risking catastrophic backlash.",
    )
    val theOrbsOfDragonkind = MagicItemDef(
        id = "the_orbs_of_dragonkind", name = "The Orbs of Dragonkind", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong enchantment", price = 0.0, slot = "none",
        prerequisites = "Destroyed if struck by the breath weapon of a blood relative of the dragon trapped within",
        description = "One of ten orbs (one per chromatic/metallic dragon type) letting the bearer dominate dragons of that type, replace their own AC/saves with the trapped dragon's, use its breath weapon 3/day, and invoke a type-specific power; earns the eternal enmity of all dragonkind.",
    )
    val theShadowstaff = MagicItemDef(
        id = "the_shadowstaff", name = "The Shadowstaff", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong conjuration", price = 0.0, slot = "none",
        prerequisites = "Destroyed by 24 continuous hours of exposure to true sunlight",
        description = "Grants the wielder +4 AC and Reflex (with a -2 penalty on attacks/saves/checks in bright light or absolute darkness), plus summon shadows, summon nightshade, shadow form, and a 10d6 cold shadow bolt.",
    )

    val all: List<MagicItemDef> = listOf(
        anarchic, axiomatic, bane, brilliantEnergy, dancing, defending, disruption, distance,
        flaming, flamingBurst, frost, ghostTouch, holy, icyBurst, keen, kiFocus, merciful,
        mightyCleaving, returning, seeking, shock, shockingBurst, speed, spellStoring,
        thundering, throwing, unholy, vicious, vorpal, wounding,
        animated, arrowCatching, arrowDeflection, bashing, blinding, energyResistance,
        energyResistanceImproved, energyResistanceGreater, etherealness, fortificationLight,
        fortificationModerate, fortificationHeavy, ghostTouchArmor, glamered, invulnerability,
        reflecting, shadow, shadowImproved, shadowGreater, slick, slickImproved, slickGreater,
        spellResistanceArmor, undeadControllingArmor, wild,
        ringOfAnimalFriendship, ringOfBlinking, ringOfChameleonPower, ringOfClimbing,
        ringOfClimbingImproved, ringOfCounterspells, ringOfDjinniCalling, ringOfElementalCommand,
        ringOfEnergyResistance, ringOfEvasion, ringOfFeatherFalling, ringOfForceShield,
        ringOfFreedomOfMovement, ringOfFriendShield, ringOfInvisibility, ringOfJumping,
        ringOfJumpingImproved, ringOfMindShielding, ringOfProtection, ringOfTheRam,
        ringOfRegeneration, ringOfShootingStars, ringOfSpellStoringMinor, ringOfSpellStoring,
        ringOfSpellStoringMajor, ringOfSpellTurning, ringOfSustenance, ringOfSwimming,
        ringOfSwimmingImproved, ringOfTelekinesis, ringOfThreeWishes, ringOfWaterWalking,
        ringOfWizardry, ringOfXRayVision,
        metamagicRodEmpower, metamagicRodEnlarge, metamagicRodExtend, metamagicRodMaximize,
        metamagicRodQuicken, metamagicRodSilent, rodOfAbsorption, rodOfAlertness,
        rodOfCancellation, rodOfEnemyDetection, rodOfFlailing, rodOfFlameExtinguishing,
        rodOfLordlyMight, rodOfMetalAndMineralDetection, rodOfNegation, rodOfThePython,
        rodOfRulership, rodOfSecurity, rodOfSplendor, rodOfThunderAndLightning, rodOfTheViper,
        rodOfWithering, rodOfWonder, immovableRod,
        staffOfAbjuration, staffOfCharming, staffOfConjuration, staffOfDefense,
        staffOfEarthAndStone, staffOfDivination, staffOfEnchantment, staffOfEvocation,
        staffOfFire, staffOfFrost, staffOfHealing, staffOfIllumination, staffOfIllusion,
        staffOfLife, staffOfNecromancy, staffOfPassage, staffOfPower, staffOfSizeAlteration,
        staffOfSwarmingInsects, staffOfTransmutation, staffOfTheWoodlands,
        amuletOfMightyFists, amuletOfNaturalArmor, amuletOfThePlanes,
        amuletOfProofAgainstDetectionAndLocation, apparatusOfTheCrab, bagOfHolding, bagOfTricks,
        beadOfForce, beltOfDwarvenkind, beltOfGiantStrength, beltOfIncredibleDexterity,
        beltOfMightyConstitution, beltOfPhysicalMight, beltOfPhysicalPerfection, blessedBook,
        boatFolding, bootsOfElvenkind, bootsOfLevitation, bootsOfSpeed,
        bootsOfStridingAndSpringing, bootsOfTeleportation, bootsOfTheWinterlands, bootsWinged,
        bottleOfAir, braceletOfFriends, bracersOfArcheryGreater, bracersOfArcheryLesser,
        bracersOfArmor, broochOfShielding, broomOfFlying, candleOfInvocation, candleOfTruth,
        capeOfTheMountebank, carpetOfFlying, chimeOfInterruption, chimeOfOpening,
        circletOfPersuasion, cloakOfArachnida, cloakOfTheBat, cloakOfDisplacementMajor,
        cloakOfDisplacementMinor, cloakOfElvenkind, cloakOfEtherealness, cloakOfTheMantaRay,
        cloakOfResistance, crownOfBlastingMinor, crownOfBlastingMajor, crystalBall, cubeOfForce,
        cubeOfFrostResistance, cubicGate, darkskull, decanterOfEndlessWater, deckOfIllusions,
        dimensionalShackles, drumsOfPanic, dustOfAppearance, dustOfDisappearance, dustOfDryness,
        dustOfIllusion, dustOfTracelessness,
        efficientQuiver, efreetiBottle, elementalGem, elixirOfFireBreath, elixirOfHiding,
        elixirOfLove, elixirOfSwimming, elixirOfTruth, elixirOfTumbling, elixirOfVision,
        eversmokingBottle, eyesOfCharming, eyesOfDoom, eyesOfTheEagle, featherToken,
        figurinesOfWondrousPowerBronzeGriffon, figurinesOfWondrousPowerEbonyFly,
        figurinesOfWondrousPowerGoldenLions, figurinesOfWondrousPowerIvoryGoats,
        figurinesOfWondrousPowerMarbleElephant, figurinesOfWondrousPowerObsidianSteed,
        figurinesOfWondrousPowerOnyxDog, figurinesOfWondrousPowerSerpentineOwl,
        figurinesOfWondrousPowerSilverRaven, gauntletOfRust, gemOfBrightness, gemOfSeeing,
        glovesOfArrowSnaring,
        gloveOfStoring, glovesOfSwimmingAndClimbing, gogglesOfMinuteSeeing, gogglesOfNight,
        golemManual, handOfGlory, handOfTheMage, handyHaversack, harpOfCharming, hatOfDisguise,
        headbandOfAlluringCharisma, headbandOfInspiredWisdom, headbandOfMentalProwess,
        headbandOfMentalSuperiority, headbandOfVastIntelligence, helmOfBrilliance,
        helmOfComprehendLanguagesAndReadMagic, helmOfTelepathy, helmOfTeleportation,
        helmOfUnderwaterAction, hornOfBlasting, hornOfBlastingGreater,
        hornOfFog, hornOfGoodnessEvil, hornOfValhalla, horseshoesOfSpeed, horseshoesOfAZephyr,
        incenseOfMeditation, instantFortress,
        iounStoneClearSpindle, iounStoneDustyRosePrism, iounStoneDeepRedSphere,
        iounStoneIncandescentBlueSphere, iounStonePaleBlueRhomboid, iounStonePinkRhomboid,
        iounStonePinkAndGreenSphere, iounStoneScarletAndBlueSphere, iounStoneDarkBlueRhomboid,
        iounStoneIridescentSpindle, iounStonePaleLavenderEllipsoid, iounStonePearlyWhiteSpindle,
        iounStonePaleGreenPrism, iounStoneOrangePrism, iounStoneVibrantPurplePrism,
        iounStoneLavenderAndGreenEllipsoid,
        ironBandsOfBinding, ironFlask, lanternOfRevealing,
        lensOfDetection, lyreOfBuilding, mantleOfFaith, mantleOfSpellResistance,
        manualOfBodilyHealth, manualOfGainfulExercise, manualOfQuicknessOfAction,
        marvelousPigments, maskOfTheSkull, mattockOfTheTitans, maulOfTheTitans,
        medallionOfThoughts, mirrorOfLifeTrapping, mirrorOfOpposition, necklaceOfAdaptation,
        necklaceOfFireballs,
        orbOfStorms, pearlOfPower, pearlOfTheSirines, periaptOfHealth,
        periaptOfProofAgainstPoison, periaptOfWoundClosure, phylacteryOfFaithfulness,
        phylacteryOfNegativeChanneling, phylacteryOfPositiveChanneling, pipesOfHaunting,
        pipesOfTheSewers, pipesOfSounding, portableHole, restorativeOintment, ringGates,
        robeOfTheArchmagi, robeOfBlending, robeOfBones, robeOfEyes, robeMonks,
        robeOfScintillatingColors, robeOfStars, robeOfUsefulItems, ropeOfClimbing,
        ropeOfEntanglement, salveOfSlipperiness,
        scabbardOfKeenEdges, scarabOfProtection, scarabGolembane, silversheen,
        slippersOfSpiderClimbing, sovereignGlue, stoneOfAlarm, stoneOfGoodLuck, stoneSalve,
        strandOfPrayerBeadsLesser, strandOfPrayerBeadsStandard, strandOfPrayerBeadsGreater,
        sustainingSpoon,
        tomeOfClearThought, tomeOfLeadershipAndInfluence, tomeOfUnderstanding,
        unguentOfTimelessness, universalSolvent, vestOfEscape, vestmentDruids,
        wellOfManyWorlds, windFan, wingsOfFlying,
        amuletOfInescapableLocation, armorOfArrowAttraction, armorOfRage, bagOfDevouring,
        bootsOfDancing, bracersOfDefenselessness, broomOfAnimatedAttack, crystalHypnosisBall,
        dustOfSneezingAndChoking, flaskOfCurses, gauntletsOfFumbling, helmOfOppositeAlignment,
        incenseOfObsession, maceOfBlood, medallionOfThoughtProjection, necklaceOfStrangulation,
        netOfSnaring, periaptOfFoulRotting,
        poisonousCloak, potionOfPoison, robeOfPowerlessness, robeOfVermin, ringOfClumsiness,
        scarabOfDeath, spearCursedBackbiter, stoneOfWeight, swordCursedMinus2, swordBerserking,
        vacuousGrimoire,
        bookOfInfiniteSpells, deckOfManyThings, philosophersStone,
        sphereOfAnnihilation, staffOfTheMagi, talismanOfPureGood, talismanOfTheSphere,
        talismanOfUltimateEvil,
        axeOfTheDwarvishLords, codexOfTheInfinitePlanes, theOrbsOfDragonkind, theShadowstaff,
    )
}

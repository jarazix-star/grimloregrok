package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/**
 * Ultimate Equipment (2nd Printing) Chapter 3, "Specific Magic Armor & Shields" and "Specific
 * Magic Shields" (pages 124-133) - named suits of armor and shields, as opposed to the modular
 * "+N special ability" abilities in [UltimateEquipmentArmorAbilities]/[UltimateEquipmentWeaponAbilities].
 *
 * None of these have a real slot in [MagicItemCategory]; they're modeled as WONDROUS (the closest
 * catch-all) with `slot = "armor"` or `slot = "shield"`, since the enum has no dedicated category
 * for a whole named piece of armor/shield. `prerequisites` still lists the real crafting feat
 * (Craft Magic Arms and Armor) rather than the WONDROUS-typical Craft Wondrous Item, matching the
 * source text.
 *
 * A handful of entries (Adamantine Breastplate, Dragonhide Plate, Dwarven Plate, Elven Chain,
 * Mithral Shirt, Darkwood Buckler, Darkwood Shield, Living Steel Heavy Shield, Mithral Heavy
 * Shield) are nonmagical special-material armor/shields (`CL -` in the source table) rather than
 * true magic items; they use `casterLevel = 0` and `auraSchool = "no aura (nonmagical)"` as
 * sentinels and have no `prerequisites`.
 *
 * "Giant-Hide Armor" is presented in the source as a single entry with six priced variants (one
 * per giant type); each variant is split into its own [MagicItemDef] here since [MagicItemDef]
 * only has one `price` field, matching how the book's own random-treasure table already lists
 * them as six separate roll results with distinct prices.
 *
 * None of these names collide with any existing Core Rulebook magic item or armor/shield entry.
 */
object UltimateEquipmentSpecificArmorAndShields {

    // --- Armor ---

    val adamantineBreastplate = MagicItemDef(
        id = "ue_adamantine_breastplate", name = "Adamantine Breastplate", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 10200.0, slot = "armor",
        description = "Breastplate forged from adamantine, granting the wearer damage reduction 2/—.",
        modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 2, descriptor = "-")),
    )
    val armorOfInsults = MagicItemDef(
        id = "ue_armor_of_insults", name = "Armor of Insults", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 16175.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, confusion",
        description = "+1 studded leather covered in tiny sneering faces. Once per day, the wearer can compel every hostile creature within 60 feet that can see and hear her to attack her for 7 rounds (DC 16 Will negates); a mind-affecting sonic compulsion effect.",
    )
    val bandedMailOfLuck = MagicItemDef(
        id = "ue_banded_mail_of_luck", name = "Banded Mail of Luck", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong enchantment", price = 18900.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, bless",
        description = "+3 banded mail studded with lucky gems. Once per week, the wearer can force a reroll of an attack roll made against her, accepting the second result.",
    )
    val bonelessLeather = MagicItemDef(
        id = "ue_boneless_leather", name = "Boneless Leather", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 12160.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, alter self, creator must have 5 ranks in Acrobatics and Escape Artist",
        description = "+1 leather armor letting the wearer contort freely: +5 on Escape Artist and on Acrobatics checks to reduce falling damage, +5 to CMD, and DR 5/piercing or slashing.",
    )
    val breastplateOfCommand = MagicItemDef(
        id = "ue_breastplate_of_command", name = "Breastplate of Command", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong enchantment", price = 25400.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, mass charm monster",
        description = "+2 breastplate bearing a predator's image. Grants the wearer a +2 competence bonus on Charisma checks and Leadership score, and a +2 resistance bonus on saves against fear to allies within 360 feet; the aura fails if the wearer conceals herself.",
    )
    val breastplateOfVanishing = MagicItemDef(
        id = "ue_breastplate_of_vanishing", name = "Breastplate of Vanishing", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 15200.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, rope trick",
        description = "Battered +1 mithral breastplate that lets the wearer vanish on command into a small extradimensional space within the armor, leaving the breastplate behind; a second command word (or the armor's destruction) returns her, wearing the armor.",
    )
    val buccaneersBreastplate = MagicItemDef(
        id = "ue_buccaneers_breastplate", name = "Buccaneer's Breastplate", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 23850.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, water walk",
        description = "+1 breastplate with wave motifs that grants continuous water walk; a creature donning it underwater rises to the surface at 60 feet per round.",
    )
    val catskinLeather = MagicItemDef(
        id = "ue_catskin_leather", name = "Catskin Leather", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong transmutation", price = 18910.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, cat's grace, feather fall, and limited wish, wish, or miracle",
        description = "Jet-black +1 shadow leather armor with no armor check penalty or max Dexterity limit. Grants a +5 competence bonus on Acrobatics and half damage from falls; if a hit would drop the wearer to negative hit points equal to her Constitution score, the armor is destroyed and she takes only half damage instead.",
    )
    val celestialArmor = MagicItemDef(
        id = "ue_celestial_armor", name = "Celestial Armor", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation [good]", price = 22400.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, fly, creator must be good",
        description = "+3 chainmail so fine it can be worn under clothing (light armor for all purposes, max Dex +8, armor check penalty -2, arcane spell failure 15%). The wearer can use fly on command once per day.",
    )
    val daystarHalfPlate = MagicItemDef(
        id = "ue_daystar_half_plate", name = "Daystar Half-Plate", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation", price = 81250.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, daylight, sunburst",
        description = "+1 half-plate decorated with sun imagery. At will, the wearer can shine as daylight for 10 minutes; once per day she can trigger sunburst centered on herself, to which she is immune.",
    )
    val demonArmor = MagicItemDef(
        id = "ue_demon_armor", name = "Demon Armor", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy [evil]", price = 52260.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, contagion",
        description = "+4 full plate built with clawed vambraces that deal 1d10 damage, strike as +1 weapons, and inflict contagion (DC 14 Fortitude negates). Bestows a permanent negative level on any nonevil wearer for as long as it's worn, immune to restoration while worn.",
    )
    val dragonhidePlate = MagicItemDef(
        id = "ue_dragonhide_plate", name = "Dragonhide Plate", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 3300.0, slot = "armor",
        description = "Masterwork full plate crafted from dragonhide instead of metal so druids can wear it; otherwise identical to masterwork full plate. Dragons of the same type as the hide's source tend to feel enmity toward the wearer.",
    )
    val dwarvenPlate = MagicItemDef(
        id = "ue_dwarven_plate", name = "Dwarven Plate", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 16500.0, slot = "armor",
        description = "Full plate forged from adamantine, granting the wearer damage reduction 3/—.",
        modifiers = listOf(StatModifier(StatTarget.DAMAGE_REDUCTION, 3, descriptor = "-")),
    )
    val elvenChain = MagicItemDef(
        id = "ue_elven_chain", name = "Elven Chain", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 5150.0, slot = "armor",
        description = "Chainmail woven from fine mithral links, treated as light armor for all purposes including proficiency; arcane spell failure 20%, max Dexterity bonus +4, armor check penalty -2.",
    )
    val enchantedEelskin = MagicItemDef(
        id = "ue_enchanted_eelskin", name = "Enchanted Eelskin", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 11160.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, grease, invisibility, touch of the sea (Advanced Player's Guide)",
        description = "+1 slick leather armor that gains the shadow property and grants a 30-foot swim speed and waterbreathing while immersed; underwater during a surprise round the wearer acts with a full round of actions instead of a standard action.",
    )
    val equestrianPlate = MagicItemDef(
        id = "ue_equestrian_plate", name = "Equestrian Plate", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 10650.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, fabricate",
        description = "+2 full plate that, as a move action while the wearer is mounted, splits into +2 banded mail for the wearer and +1 banded mail barding for a mount up to one size larger; a second move action re-merges the pieces. Breaking one half breaks the other.",
    )
    val foldingPlate = MagicItemDef(
        id = "ue_folding_plate", name = "Folding Plate", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 12650.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, instant summons",
        description = "A steel brooch that, on command, unfolds into a complete suit of +1 full plate (and refolds again on the same word); only works if the wearer's armor slot is empty. In brooch form it weighs under a pound and occupies the neck slot.",
    )
    val forsakenBandedMail = MagicItemDef(
        id = "ue_forsaken_banded_mail", name = "Forsaken Banded Mail", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate evocation", price = 25400.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, creator cannot be a divine spellcaster",
        description = "+1 banded mail adorned with defaced holy symbols. The wearer cannot cast divine spells or use deity-granted spell-like/supernatural abilities, but gains SR 19 against divine-origin effects and treats the armor's enhancement bonus as +2 higher against creatures with such abilities.",
    )
    val giantHideArmorOgre = MagicItemDef(
        id = "ue_giant_hide_armor_ogre", name = "Giant-Hide Armor (Ogre)", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 39165.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, giant form I",
        description = "+3 hide armor tanned from an ogre's skin. Once per day on command, the wearer can assume ogre form (as giant form I) for up to 15 minutes. Giants gain a +2 morale bonus on attacks and damage against the wearer, +4 if it's the same giant type.",
    )
    val giantHideArmorHillGiant = MagicItemDef(
        id = "ue_giant_hide_armor_hill_giant", name = "Giant-Hide Armor (Hill Giant)", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 46665.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, giant form I",
        description = "+3 hide armor tanned from a hill giant's skin. Once per day on command, the wearer can assume hill giant form (as giant form I) for up to 15 minutes. Giants gain a +2 morale bonus on attacks and damage against the wearer, +4 if it's the same giant type.",
    )
    val giantHideArmorStoneFireFrostGiant = MagicItemDef(
        id = "ue_giant_hide_armor_stone_fire_frost_giant", name = "Giant-Hide Armor (Stone, Fire, or Frost Giant)", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 54165.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, giant form I",
        description = "+3 hide armor tanned from a stone, fire, or frost giant's skin. Once per day on command, the wearer can assume the matching giant form (as giant form I) for up to 15 minutes. Giants gain a +2 morale bonus on attacks and damage against the wearer, +4 if it's the same giant type.",
    )
    val giantHideArmorTroll = MagicItemDef(
        id = "ue_giant_hide_armor_troll", name = "Giant-Hide Armor (Troll)", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 59165.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, giant form I",
        description = "+3 hide armor tanned from a troll's skin. Once per day on command, the wearer can assume troll form (as giant form I) for up to 15 minutes. Giants gain a +2 morale bonus on attacks and damage against the wearer, +4 if it's the same giant type.",
    )
    val giantHideArmorCloudGiant = MagicItemDef(
        id = "ue_giant_hide_armor_cloud_giant", name = "Giant-Hide Armor (Cloud Giant)", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 69165.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, giant form II",
        description = "+3 hide armor tanned from a cloud giant's skin. Once per day on command, the wearer can assume cloud giant form (as giant form II) for up to 15 minutes. Giants gain a +2 morale bonus on attacks and damage against the wearer, +4 if it's the same giant type.",
    )
    val giantHideArmorStormGiant = MagicItemDef(
        id = "ue_giant_hide_armor_storm_giant", name = "Giant-Hide Armor (Storm Giant)", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 76665.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, giant form II",
        description = "+3 hide armor tanned from a storm giant's skin. Once per day on command, the wearer can assume storm giant form (as giant form II) for up to 15 minutes. Giants gain a +2 morale bonus on attacks and damage against the wearer, +4 if it's the same giant type.",
    )
    val hamatulaHide = MagicItemDef(
        id = "ue_hamatula_hide", name = "Hamatula Hide", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 44215.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, polymorph, resist fire",
        description = "+2 spiked hide armor flayed from a barbed devil, weighing half normal. While the wearer rages, its spikes elongate, granting fire resistance 10 and dealing 1d8+6 piercing damage to any non-reach melee attacker; damage-boosting spells against evil outsiders affect her too. Barbarians with fiend totem rage powers gain extra benefits (lesser: +1 profane AC while raging; fiend totem: barb damage becomes 2d8+6; greater: fire resistance 20).",
    )
    val invincibleArmor = MagicItemDef(
        id = "ue_invincible_armor", name = "Invincible Armor", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong abjuration", price = 137650.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, fabricate, make whole, resist energy, and limited wish or miracle",
        description = "Shape-shifting armor that always protects as +2 impervious moderate fortification full plate. As an immediate action the wearer can switch it between three forms, each granting DR 10 against two of the three physical damage types. Also grants resistance 5 to acid, cold, electricity, fire, and sonic, and is itself immune to those energy types.",
    )
    val mailOfMalevolence = MagicItemDef(
        id = "ue_mail_of_malevolence", name = "Mail of Malevolence", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 61300.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, righteous might, spell resistance",
        description = "Ragged mail that functions as ordinary chainmail unless worn by a creature with at least a moderate evil aura, in which case it becomes +2 unrighteous chainmail without the negative-level penalty to good wearers. The wearer gains SR 21 against good-descriptor spells and heals whenever she channels negative energy to harm the living.",
    )
    val mistmail = MagicItemDef(
        id = "ue_mistmail", name = "Mistmail", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 2250.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, obscuring mist",
        description = "+1 chain shirt patterned like clouds. Once per day on command, it becomes thick fog around the wearer for 3 minutes, granting 20% concealment and moving with her; it re-solidifies if dispersed, destroyed, or on command.",
    )
    val mithralFullPlateOfSpeed = MagicItemDef(
        id = "ue_mithral_full_plate_of_speed", name = "Mithral Full Plate of Speed", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 26500.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, haste",
        description = "+1 mithral full plate (arcane spell failure 25%, max Dex +3, armor check penalty -3, treated as medium armor but requiring heavy-armor proficiency). As a free action the wearer can activate haste on herself for up to 10 rounds per day, usable in non-consecutive rounds.",
    )
    val mithralShirt = MagicItemDef(
        id = "ue_mithral_shirt", name = "Mithral Shirt", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 1100.0, slot = "armor",
        description = "Chain shirt woven from very fine mithral, treated as light armor. Arcane spell failure 10%, max Dexterity bonus +6, no armor check penalty.",
    )
    val morlockHide = MagicItemDef(
        id = "ue_morlock_hide", name = "Morlock Hide", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate illusion and transmutation", price = 8910.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, alter self, invisibility",
        description = "+1 shadow leather armor that illusorily disguises the wearer as an eyeless, scarred horror (similar to glamered) while also hunching her posture and lengthening her limbs: +2 circumstance bonus on Acrobatics, Climb, and Escape Artist, and she can squeeze through narrow spaces at full speed with no AC or attack penalty.",
    )
    val murderersBlackcloth = MagicItemDef(
        id = "ue_murderers_blackcloth", name = "Murderer's Blackcloth", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 12405.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, bleed, invisibility, silence",
        description = "Silk +1 shadow padded armor stitched with blood-red thread. Worn by a rogue with the bleed talent, it increases her sneak attack bleed damage by +1.",
    )
    val otyughHide = MagicItemDef(
        id = "ue_otyugh_hide", name = "Otyugh Hide", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 2565.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, contagion, stinking cloud",
        description = "Fetid +1 hide armor that sickens (DC 13 Fortitude negates) any creature ending its turn adjacent to the wearer, or any creature that bites her, for as long as it stays adjacent plus 1 round; scent-using creatures take a -2 penalty on the save. Poison-immune creatures ignore this poison effect, and the wearer is immune to her own armor. She also gains a +2 competence bonus on saves against disease, poison, sickened, and nauseated.",
    )
    val plateArmorOfTheDeep = MagicItemDef(
        id = "ue_plate_armor_of_the_deep", name = "Plate Armor of the Deep", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate abjuration", price = 24650.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, freedom of movement, tongues, water breathing",
        description = "+1 full plate decorated with a wave motif. The wearer treats herself as unarmored for Swim checks, can breathe water, and can converse with any water-breathing creature that has a language.",
    )
    val prismaticPlate = MagicItemDef(
        id = "ue_prismatic_plate", name = "Prismatic Plate", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong abjuration", price = 160650.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, dimensional anchor, mind blank, neutralize poison, resist energy, stone to flesh, and prismatic sphere, prismatic spray, or prismatic wall",
        description = "+3 full plate that shifts through the colors of the rainbow; as a swift action the wearer sets the dominant color, which lets her ignore the matching effect of prismatic spray/sphere/wall (no protection from the other colors). Each color also grants a standing benefit: red=fire resist 30, orange=acid resist 30, yellow=electricity resist 30, green=poison immunity, blue=petrification immunity, indigo=+8 resistance bonus vs. mind-affecting, violet=protected as dimensional anchor.",
    )
    val rhinoHide = MagicItemDef(
        id = "ue_rhino_hide", name = "Rhino Hide", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 5165.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, bull's strength",
        description = "+2 hide armor made from rhinoceros hide (-1 armor check penalty). Deals an extra 2d6 damage on any successful charge attack by the wearer, mounted or not.",
    )
    val scarabBreastplate = MagicItemDef(
        id = "ue_scarab_breastplate", name = "Scarab Breastplate", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 32350.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, creeping doom, spell turning, vermin shape II",
        description = "+3 breastplate made from giant scarab carapace. The wearer takes half damage from vermin swarms and gains a +2 resistance bonus against their extraordinary abilities. Once per day on command, it transforms into a controlled swarm identical to an army ant swarm (while active, the wearer gains no armor benefit); a 6th-level druid wearer can use wild shape to duplicate vermin shape I (vermin shape II at 8th level).",
    )
    val soothsayersRaiment = MagicItemDef(
        id = "ue_soothsayers_raiment", name = "Soothsayer's Raiment", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 10300.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, augury, creator must be an oracle with the desired revelation",
        description = "+1 chainmail attuned to a specific oracle mystery revelation; a wearing oracle with that mystery gains access to the revelation (and an extra daily use if she already has it). Also grants a +5 bonus to divination spells with a percentage success chance, such as augury and divination. Has no effect on non-oracles.",
    )
    val wardenOfTheWoods = MagicItemDef(
        id = "ue_warden_of_the_woods", name = "Warden of the Woods", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 29350.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, ironwood, shillelagh, wood shape",
        description = "+3 greenwood splint mail treated as medium armor (arcane spell failure 25%, max Dex +2, armor check penalty -4). As a move action the wearer can snap off a strip that becomes a +1 greenwood club, +1/+1 greenwood quarterstaff, or +1 keen greenwood wooden stake (gaining shillelagh's benefits for a club/quarterstaff); each detached weapon lowers the armor's enhancement bonus by 1, up to three at once, and the armor regenerates and any still-detached weapons crumble at dawn.",
    )

    // --- Shields ---

    val absorbingShield = MagicItemDef(
        id = "ue_absorbing_shield", name = "Absorbing Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong transmutation", price = 50170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, disintegrate",
        description = "Matte-black +1 heavy steel shield. Once every 2 days on command, a melee touch attack with the shield disintegrates the object struck, as the spell; it cannot target a creature or weapon striking the shield.",
    )
    val avalancheShield = MagicItemDef(
        id = "ue_avalanche_shield", name = "Avalanche Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong evocation", price = 19170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, shape stone, flesh to stone",
        description = "+1 bashing heavy steel shield made to look like rubble. A shield bash entangles the target for 1d4 rounds (DC 14 Fortitude negates); once per day, the wielder can instead petrify the target for 1 minute (DC 16 Fortitude negates).",
    )
    val battlementShield = MagicItemDef(
        id = "ue_battlement_shield", name = "Battlement Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 16180.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, wall of stone",
        description = "+2 tower shield that, once per day on command, becomes a 1-foot-thick 10-by-10-foot masonry wall with a battlement and arrow slits (hardness 8, 90 hp, break DC 35), providing cover like any wall; the wielder can touch it to revert it to shield form. Destroying the wall reverts it to a broken, half-hit-point shield.",
    )
    val belligerentShield = MagicItemDef(
        id = "ue_belligerent_shield", name = "Belligerent Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong transmutation", price = 36170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, animate objects",
        description = "+1 animated bashing heavy steel shield that, once loosed to defend its wearer, also makes its own shield bash attack each round at the wearer's normal attack bonus against a foe of its choice within reach, without costing the wearer an off-hand penalty.",
    )
    val burglarsBuckler = MagicItemDef(
        id = "ue_burglars_buckler", name = "Burglar's Buckler", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 4655.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, major creation",
        description = "+1 buckler fitted with hidden tools, granting a +2 competence bonus on Disable Device, Sleight of Hand, dirty-trick combat maneuver checks, and CMD against dirty tricks. Once per day on command it becomes any mundane 1-5 lb. tool (crowbar, thieves' tools, etc.), retaining its hardness and hit points, and can be converted back on command.",
    )
    val castersShield = MagicItemDef(
        id = "ue_casters_shield", name = "Caster's Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate abjuration", price = 3153.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, Scribe Scroll, creator must be at least 6th level",
        description = "+1 light wooden shield (5% arcane spell failure) with a reusable scroll strip that can hold one spell of up to 3rd level at half the normal scribing cost. A randomly generated shield has a 50% chance of already bearing a medium-value scroll spell (80% divine, 20% arcane); its price varies with any spell currently scribed.",
    )
    val castersShieldGreater = MagicItemDef(
        id = "ue_casters_shield_greater", name = "Caster's Shield, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate abjuration", price = 10153.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, Scribe Scroll",
        description = "+3 light wooden shield that functions as a caster's shield, but its scroll strip can hold a spell of up to 5th level.",
    )
    val celestialShield = MagicItemDef(
        id = "ue_celestial_shield", name = "Celestial Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 13170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, feather fall, overland flight",
        description = "+2 blinding heavy steel shield with no armor check penalty or arcane spell failure chance, granting feather fall on command once per day. A wearer of celestial armor wielding this shield can use overland flight instead of fly for her armor's daily flight power.",
    )
    val collapsibleTower = MagicItemDef(
        id = "ue_collapsible_tower", name = "Collapsible Tower", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 8170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, shrink item",
        description = "+2 heavy steel shield that, up to three times per day, transforms on command into a +2 tower shield for 1 minute (or until commanded back, a swift action) without changing weight.",
    )
    val darkwoodBuckler = MagicItemDef(
        id = "ue_darkwood_buckler", name = "Darkwood Buckler", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 203.0, slot = "shield",
        description = "Masterwork light wooden shield crafted from darkwood, lighter than a normal wooden shield and with no armor check penalty; carries no enhancement bonus.",
    )
    val darkwoodShield = MagicItemDef(
        id = "ue_darkwood_shield", name = "Darkwood Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 257.0, slot = "shield",
        description = "Masterwork heavy wooden shield crafted from darkwood, lighter than a normal wooden shield and with no armor check penalty; carries no enhancement bonus.",
    )
    val dragonslayersShield = MagicItemDef(
        id = "ue_dragonslayers_shield", name = "Dragonslayer's Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 7170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, remove fear, shield of faith",
        description = "+2 heavy steel shield bearing a knight's device. Grants a +2 bonus on Reflex saves against effects bursting from outside the wearer's square (as though under cover, non-stacking with actual cover, and no benefit to allies), plus a +2 morale bonus on Will saves against frightful presence.",
    )
    val elysianShield = MagicItemDef(
        id = "ue_elysian_shield", name = "Elysian Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 52620.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, Turn Undead, death ward, etherealness",
        description = "+2 ghost touch tower shield engraved with funerary runes. The wielder is immune to the create spawn ability of undead and can negate a single energy drain, ability drain, or ability damage attack from an undead creature once per day as an immediate action; once per day as a standard action she can release a wave that panics undead as Turn Undead (DC 20 Will negates).",
    )
    val forceTower = MagicItemDef(
        id = "ue_force_tower", name = "Force Tower", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 46030.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, etherealness, resilient sphere, shield",
        description = "+1 arrow deflection ghost touch mithral tower shield that renders the wielder immune to magic missile and lets her use its arrow deflection ability against magical rays and ranged touch attacks (Reflex DC 20 + spell level, or half the caster's HD for a supernatural effect); against multi-ray effects it deflects only one ray per round.",
    )
    val fortressShield = MagicItemDef(
        id = "ue_fortress_shield", name = "Fortress Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration", price = 19180.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, wall of iron",
        description = "+1 tower shield that, as a full-round action, expands into a sealed 1-inch-thick iron cube around the wielder (hardness 10, 30 hp per side), granting total cover against everything outside it including swarms and gas; air runs out after two rounds. Destroying a side reverts it to a broken, half-hit-point shield; otherwise it reverts to shield form on command, if the wielder moves, or if she falls unconscious or dies.",
    )
    val lionsShield = MagicItemDef(
        id = "ue_lions_shield", name = "Lion's Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 9170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, summon nature's ally IV",
        description = "+2 heavy steel shield shaped as a roaring lion's head. Up to three times per day as a free action, the head bites independently at the wielder's full base attack bonus (including iteratives) for 2d6 damage, in addition to the wielder's own actions.",
    )
    val livingSteelHeavyShield = MagicItemDef(
        id = "ue_living_steel_heavy_shield", name = "Living Steel Heavy Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 120.0, slot = "shield",
        description = "Nonmagical heavy steel shield forged from living steel. Whenever a metal weapon (other than adamantine) scores a natural 1 against its wielder, the weapon must succeed at a DC 20 Fortitude save or gain the broken condition (or be destroyed if already broken).",
    )
    val maelstromShield = MagicItemDef(
        id = "ue_maelstrom_shield", name = "Maelstrom Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 14170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, control water, hydraulic push (Advanced Player's Guide)",
        description = "+1 bashing heavy steel shield decorated with rolling waves. A shield bash lets the wielder attempt a free trip maneuver without provoking, and on command it produces a gallon of fresh water; once per day it can unleash hydraulic push.",
    )
    val mithralHeavyShield = MagicItemDef(
        id = "ue_mithral_heavy_shield", name = "Mithral Heavy Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 1020.0, slot = "shield",
        description = "Heavy shield forged from mithral, far lighter than steel: 5% arcane spell failure chance and no armor check penalty.",
    )
    val quickBlockBuckler = MagicItemDef(
        id = "ue_quick_block_buckler", name = "Quick Block Buckler", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong abjuration", price = 36155.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, shield",
        description = "+3 arrow deflection buckler that, once per round as an immediate action declared before the attack roll, grants a +2 enhancement bonus against one incoming melee attack; using this disables its arrow deflection ability for 1 round.",
    )
    val spellWardTowerShield = MagicItemDef(
        id = "ue_spell_ward_tower_shield", name = "Spell Ward Tower Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong abjuration", price = 25180.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, cat's grace, spell resistance",
        description = "+2 spell resistance (13) tower shield granting a +4 resistance bonus on Reflex saves against spells and spell-like abilities. Once per day, on a successful half-damage Reflex save against such an effect, the wielder may spend an immediate action to take no damage instead.",
    )
    val spinedShield = MagicItemDef(
        id = "ue_spined_shield", name = "Spined Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 5580.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, magic missile",
        description = "+1 heavy steel shield covered in spines, functioning as a spiked shield. Up to three times per day on command, the wielder can fire a spine (+1 enhancement, 120-foot range increment, 1d10 damage, 19-20/x2); fired spines regrow daily.",
    )
    val tempestShield = MagicItemDef(
        id = "ue_tempest_shield", name = "Tempest Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 15170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, gust of wind",
        description = "+1 bashing heavy steel shield swirling with storm imagery. A shield bash lets the wielder attempt a free bull rush without provoking; once per day on command it emits a gust of wind.",
    )
    val volcanicShield = MagicItemDef(
        id = "ue_volcanic_shield", name = "Volcanic Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 14170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, bull's strength, burning hands, pyrotechnics",
        description = "+1 bashing heavy steel shield that gains the flaming special ability on shield bash attacks. On command it emits smokestick-like smoke without impairing the wielder's own vision; once per day it can erupt with burning hands.",
    )
    val wingedShield = MagicItemDef(
        id = "ue_winged_shield", name = "Winged Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 17257.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, fly",
        description = "+3 heavy wooden shield carved with wings. Once per day it can be commanded to fly (as the spell), carrying up to 133 pounds at 60 feet per round or up to 266 pounds at 40 feet per round.",
    )
    val wyrmslayersShield = MagicItemDef(
        id = "ue_wyrmslayers_shield", name = "Wyrmslayer's Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 20170.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, remove fear, shield of faith",
        description = "+4 heavy steel shield that functions as a dragonslayer's shield, but grants a +6 morale bonus on Will saves against frightful presence instead of +2.",
    )
    val zombieSkinShield = MagicItemDef(
        id = "ue_zombie_skin_shield", name = "Zombie Skin Shield", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "moderate abjuration", price = 2159.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, animate dead",
        description = "+1 light steel shield wrapped in gray skin. Once per day, the wearer can animate the skin as a controlled human zombie (as animate dead) for 5 minutes, after which it returns to the shield; if the zombie is destroyed or can't return, placing the shield on a Medium humanoid corpse for 1 hour restores its skin.",
    )

    val all: List<MagicItemDef> = listOf(
        adamantineBreastplate, armorOfInsults, bandedMailOfLuck, bonelessLeather, breastplateOfCommand,
        breastplateOfVanishing, buccaneersBreastplate, catskinLeather, celestialArmor, daystarHalfPlate,
        demonArmor, dragonhidePlate, dwarvenPlate, elvenChain, enchantedEelskin, equestrianPlate,
        foldingPlate, forsakenBandedMail, giantHideArmorOgre, giantHideArmorHillGiant,
        giantHideArmorStoneFireFrostGiant, giantHideArmorTroll, giantHideArmorCloudGiant,
        giantHideArmorStormGiant, hamatulaHide, invincibleArmor, mailOfMalevolence, mistmail,
        mithralFullPlateOfSpeed, mithralShirt, morlockHide, murderersBlackcloth, otyughHide,
        plateArmorOfTheDeep, prismaticPlate, rhinoHide, scarabBreastplate, soothsayersRaiment,
        wardenOfTheWoods,
        absorbingShield, avalancheShield, battlementShield, belligerentShield, burglarsBuckler,
        castersShield, castersShieldGreater, celestialShield, collapsibleTower, darkwoodBuckler,
        darkwoodShield, dragonslayersShield, elysianShield, forceTower, fortressShield, lionsShield,
        livingSteelHeavyShield, maelstromShield, mithralHeavyShield, quickBlockBuckler,
        spellWardTowerShield, spinedShield, tempestShield, volcanicShield, wingedShield,
        wyrmslayersShield, zombieSkinShield,
    )
}

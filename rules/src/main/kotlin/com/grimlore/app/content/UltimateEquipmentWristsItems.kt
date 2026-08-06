package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Wrists Slot section (pages
 * 270-275). Core Rulebook's own WONDROUS library already includes 5 of this section's names
 * (Bracelet of Friends, Bracers of Archery Greater/Lesser, Dimensional Shackles - all four exact
 * header matches - plus Bracers of Armor, which never appears as its own header but is glued into
 * the sidebar price table inside the Bracers of Archery, Lesser text block) - confirmed as exact
 * matches and skipped, leaving 28 new named headers. One further item, Bracers of Steadiness, is
 * hidden entirely inside the Bracers of Falcon's Aim text block (an inset Table 5-12 sidebar
 * interruption, the same contamination pattern seen repeatedly in earlier Chapter 5 subsections);
 * confirmed not a Core reprint and authored as its own entry. Vambraces of the Genie is priced
 * "varies" across four elementally-themed sub-items (Djinni/Efreeti/Marid/Shaitan) with materially
 * different granted spell-like abilities, matching the same-shape-but-distinct pattern Chapter 3's
 * Giant-Hide Armor established for splitting into separate entries rather than folding into one
 * bonusEquivalent-tiered item. Total: 32 new entries.
 */
object UltimateEquipmentWristsItems {

    val armbandsOfTheBrawler = MagicItemDef(
        id = "ue_armbands_of_the_brawler", name = "Armbands of the Brawler", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 500.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, bull's strength",
        description = "Grants a +1 competence bonus on grapple checks and checks to break a grapple.",
    )
    val arrowmastersBracers = MagicItemDef(
        id = "ue_arrowmasters_bracers", name = "Arrowmaster's Bracers", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 13900.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, protection from arrows, true strike",
        description = "Grants damage reduction 5/magic against ranged weapons and a +1 deflection bonus against ranged attacks; once per day as a swift action, the wearer can grant herself a +20 insight bonus on her next ranged attack roll before the end of her next turn.",
    )
    val bonebreakerBracers = MagicItemDef(
        id = "ue_bonebreaker_bracers", name = "Bonebreaker Bracers", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 6000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, bestow curse",
        description = "Once per day as part of a melee attack, on a hit the target must succeed at a DC 14 Will save or take a -6 penalty to Strength, Dexterity, or Constitution (wearer's choice), not reducing the score below 1; the penalty fades by 1 per day and is removed by heal, regenerate, restoration, or curse-breaking magic.",
    )
    val braceletOfBargaining = MagicItemDef(
        id = "ue_bracelet_of_bargaining", name = "Bracelet of Bargaining", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate divination", price = 14500.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, discern lies, detect thoughts",
        description = "Grants a +5 competence bonus on Bluff, Diplomacy, and Sense Motive checks; whenever the wearer shakes hands with another creature to seal a deal or promise, she can sense whether deceit is involved (DC 16 Will negates), though not its exact nature.",
    )
    val braceletOfMercy = MagicItemDef(
        id = "ue_bracelet_of_mercy", name = "Bracelet of Mercy", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 15000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, remove disease",
        description = "A wearer with the lay on hands class feature can use it one additional time per day and is always treated as having selected the diseased mercy; if she already has that mercy, her effective caster level for removing diseases increases by 4.",
    )
    val braceletOfSecondChances = MagicItemDef(
        id = "ue_bracelet_of_second_chances", name = "Bracelet of Second Chances", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 15750.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, breath of life",
        description = "Set with seven beads; when a critical hit or sneak attack is confirmed on the wearer, as an immediate action before damage is rolled he can convert it into a normal hit, shattering one bead. When all seven are spent, the bracelet crumbles.",
    )
    val bracersOfFalconsAim = MagicItemDef(
        id = "ue_bracers_of_falcons_aim", name = "Bracers of Falcon's Aim", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 4000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, aspect of the falcon (Advanced Player's Guide)",
        description = "Once per day on command, grants the benefits of aspect of the falcon for 1 minute; the wearer must have worn the bracers continuously for 24 hours before first activating this ability.",
    )
    val bracersOfSteadiness = MagicItemDef(
        id = "ue_bracers_of_steadiness", name = "Bracers of Steadiness", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 2000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, aid",
        description = "Whenever the wearer takes 20 on a skill check for a skill that primarily depends on her arms and hands, she gains a +5 competence bonus on the check.",
    )
    val bracersOfSwornVengeance = MagicItemDef(
        id = "ue_bracers_of_sworn_vengeance", name = "Bracers of Sworn Vengeance", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation", price = 25000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, shout, creator must be an elf",
        description = "Once per day, as an immediate action when the wearer takes hit point damage, he can swear vengeance against the attacker, gaining a +1 competence bonus on weapon attack rolls against that target and dealing an extra 2d6 damage on a hit, but taking a -2 penalty on attacks against any other target for 24 hours or until the sworn enemy is slain.",
    )
    val bracersOfTheAvengingKnight = MagicItemDef(
        id = "ue_bracers_of_the_avenging_knight", name = "Bracers of the Avenging Knight", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 11500.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, bless weapon",
        description = "A wearer with a class smite ability treats her smite damage as though her class level were 4 higher; a wearer without such an ability can instead make one smite attack per day, gaining a bonus on the attack roll equal to her Charisma bonus and a +5 bonus to damage on a hit.",
    )
    val bracersOfTheGlibEntertainer = MagicItemDef(
        id = "ue_bracers_of_the_glib_entertainer", name = "Bracers of the Glib Entertainer", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 7900.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, glibness",
        description = "Grants a +5 competence bonus on Perform checks; once per day on command, the wearer gains the benefit of glibness.",
    )
    val bracersOfTheMercifulKnight = MagicItemDef(
        id = "ue_bracers_of_the_merciful_knight", name = "Bracers of the Merciful Knight", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 15600.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, cure serious wounds, lesser restoration",
        description = "A paladin wearer is considered 4 levels higher for determining the uses per day and healing of her lay on hands; once per day she can infuse a use of lay on hands with the additional effect of a lesser restoration spell.",
    )
    val burglarsBracers = MagicItemDef(
        id = "ue_burglars_bracers", name = "Burglar's Bracers", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 1050.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, shrink item",
        description = "On command, transforms into a set of masterwork thieves' tools and back again; once per day, while using the tools or wearing the bracers, the wearer can take 10 on a single Disable Device check even when in immediate danger or distracted.",
    )
    val charmBracelet = MagicItemDef(
        id = "ue_charm_bracelet", name = "Charm Bracelet", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint varied", price = 8000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, calm emotions, charm person, cure moderate wounds, prayer, shadow weapon (Ultimate Magic)",
        description = "A gold bracelet carrying five one-use magic charms (Arming Sword conjures a masterwork longsword and heavy shield for 1 hour; Healthy Apple heals 2d8 hp and grants a new save against poison/disease; Loving Heart casts charm person, DC 11 Will; Lucky Star grants allies in a 20-foot burst a +2 luck bonus on checks/attacks/saves for 1 round; Peaceful Dove casts calm emotions, DC 13 Will, with a -2 penalty on the save for a raging creature), plus 1d4+4 nonmagical charms; the price drops by 1,580 gp per charm already expended.",
    )
    val duelistsVambraces = MagicItemDef(
        id = "ue_duelists_vambraces", name = "Duelist's Vambraces", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate abjuration", price = 8000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, cat's grace, shield, creator must have Two-Weapon Fighting",
        description = "Grants a +1 deflection bonus to AC while wielding a double weapon or two weapons (not counting natural weapons or unarmed strikes); once per round when attacking with an off-hand weapon, the wearer can reduce that attack's penalty by 2.",
    )
    val highElvenBracers = MagicItemDef(
        id = "ue_high_elven_bracers", name = "High Elven Bracers", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 30000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, Craft Magic Arms and Armor, creator must be an elf",
        description = "Grants proficiency with traditional elven weapons (longbows, composite longbows, longswords, rapiers, shortbows, composite shortbows, and any weapon with \"elven\" in its name); a wearer already proficient with such a weapon instead gains a +1 competence bonus on attack and damage rolls with it.",
    )
    val inquisitorsBastionVambraces = MagicItemDef(
        id = "ue_inquisitors_bastion_vambraces", name = "Inquisitor's Bastion Vambraces", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 4000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, shield of faith, creator must be an inquisitor with access to the protection judgment",
        description = "While under the effect of her protection judgment, an inquisitor wearer gains a sacred bonus to CMD and on checks to cast spells defensively equal to the judgment's sacred bonus to AC.",
    )
    val longarmBracers = MagicItemDef(
        id = "ue_longarm_bracers", name = "Longarm Bracers", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 7200.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, alter self",
        description = "Three times per day as a swift action, stretches the wearer's arms to increase her reach by 5 feet until the start of her next turn; weapon attacks take a -4 penalty while in effect, but unarmed strikes and natural weapons using the arms take no penalty.",
    )
    val manaclesOfCooperation = MagicItemDef(
        id = "ue_manacles_of_cooperation", name = "Manacles of Cooperation", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint enchantment", price = 2000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, charm person",
        description = "Fit any Small to Large humanoid; a helpless creature placed in them becomes docile and compliant, never attempting escape and agreeing to any reasonable request, unless it succeeds at a DC 11 Will save.",
    )
    val mercifulVambraces = MagicItemDef(
        id = "ue_merciful_vambraces", name = "Merciful Vambraces", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 8000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, cleanse (Advanced Player's Guide)",
        description = "Once per day, a paladin wearer using lay on hands can apply an additional mercy she has not already selected (provided she is high enough level to use it) to that use.",
    )
    val seducersBane = MagicItemDef(
        id = "ue_seducers_bane", name = "Seducer's Bane", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate abjuration", price = 9900.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, detect magic, magic aura, resistance, creator must have 3 ranks in Sense Motive",
        description = "Grants a +5 competence bonus on Sense Motive checks and a +5 resistance bonus on Will saves against enchantment effects; if the wearer succeeds on such a save, the caster incorrectly senses the spell succeeded, and the wearer instead learns that an enchantment targeted her and its source, until she acts in a way that reveals the deception.",
    )
    val shacklesOfCompliance = MagicItemDef(
        id = "ue_shackles_of_compliance", name = "Shackles of Compliance", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint enchantment", price = 3280.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, command",
        description = "Iron manacles that adjust to fit and lock around any Small to Large creature's wrists; a wearer takes a -4 penalty (i.e., others gain a +4 bonus) on saves against Intimidate checks made against her, and the key-holder can cast command (DC 25 Will) on her three times per day. Hardness 10, 10 hp, DC 30 Disable Device to pick, DC 28 Strength or DC 35 Escape Artist to break free.",
    )
    val shacklesOfDuranceVile = MagicItemDef(
        id = "ue_shackles_of_durance_vile", name = "Shackles of Durance Vile", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate enchantment", price = 16200.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, dominate person",
        description = "Once per day, when locked onto a helpless, restrained, or willing humanoid with a spoken command word, affects it as dominate person (DC 17 Will); if the save fails, the effect lasts as long as the shackles remain attached, ending immediately if they are removed or destroyed. Hardness 15, 20 hp, superior lock, DC 30 break, DC 35 Escape Artist.",
    )
    val sleevesOfManyGarments = MagicItemDef(
        id = "ue_sleeves_of_many_garments", name = "Sleeves of Many Garments", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint illusion", price = 200.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, disguise self",
        description = "When slipped on, transforms the appearance of the wearer's current garments into any other nonmagical outfit, perfectly fitted and always clean; her clothes revert to their original form when the sleeves are removed.",
    )
    val spellguardBracers = MagicItemDef(
        id = "ue_spellguard_bracers", name = "Spellguard Bracers", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint abjuration", price = 5000.0, slot = "wrists",
        prerequisites = "Combat Casting, Craft Wondrous Item, warding weapon (Ultimate Combat)",
        description = "Grants a +2 bonus on concentration checks made to cast defensively; three times per day, the wearer can roll such a check twice and take the better result.",
    )
    val vambracesOfDefense = MagicItemDef(
        id = "ue_vambraces_of_defense", name = "Vambraces of Defense", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint abjuration", price = 6000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, shield",
        description = "Grants a +1 deflection bonus to AC; once per day as an immediate action, with at least one hand free, the wearer can deflect an incoming ranged attack and take no damage from it, as the Deflect Arrows feat.",
    )
    val vambracesOfTheGenieDjinni = MagicItemDef(
        id = "ue_vambraces_of_the_genie_djinni", name = "Vambraces of the Genie (Djinni)", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 18900.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, protection from elements, gaseous form, invisibility, wind wall",
        description = "Mithral bracers that protect the wearer against hot and cold environments as endure elements, and allow her to use gaseous form, invisibility, and wind wall each once per day.",
    )
    val vambracesOfTheGenieEfreeti = MagicItemDef(
        id = "ue_vambraces_of_the_genie_efreeti", name = "Vambraces of the Genie (Efreeti)", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 14400.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, protection from elements, invisibility, produce flame, pyrotechnics",
        description = "Scorched bronze bracers that protect the wearer against hot and cold environments as endure elements, and allow her to use invisibility (self only), produce flame, and pyrotechnics each once per day.",
    )
    val vambracesOfTheGenieMarid = MagicItemDef(
        id = "ue_vambraces_of_the_genie_marid", name = "Vambraces of the Genie (Marid)", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 18900.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, protection from elements, hydraulic torrent (Advanced Player's Guide), invisibility, water breathing",
        description = "Coral bracers that protect the wearer against hot and cold environments as endure elements, and allow her to use hydraulic torrent, invisibility, and water breathing each once per day.",
    )
    val vambracesOfTheGenieShaitan = MagicItemDef(
        id = "ue_vambraces_of_the_genie_shaitan", name = "Vambraces of the Genie (Shaitan)", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 18900.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, protection from elements, glitterdust, meld into stone, stone shape",
        description = "Adamantine bracers that protect the wearer against hot and cold environments as endure elements, and allow her to use glitterdust, meld into stone, and stone shape each once per day.",
    )
    val vambracesOfTheTactician = MagicItemDef(
        id = "ue_vambraces_of_the_tactician", name = "Vambraces of the Tactician", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 8000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, heroism",
        description = "A cavalier wearer is considered two class levels higher for determining the effects of her challenge; once per day as a swift action, a cavalier with the tactician class feature can extend the area in which she next grants a teamwork feat to all allies within 60 feet who can see and hear her.",
    )
    val verdantVine = MagicItemDef(
        id = "ue_verdant_vine", name = "Verdant Vine", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 6000.0, slot = "wrists",
        prerequisites = "Craft Wondrous Item, entangle, plant growth",
        description = "Once per day on command, the wearer can throw a berry from this vine up to 30 feet as a splash weapon; thorny vines erupt in a 20-foot radius from the point of impact even on a miss, entangling creatures that fail a DC 16 Reflex save. Each round an entangled creature may save again; failure deals 1d4 damage. A DC 20 Strength check as a standard action breaks free but deals 1d4 damage on failure.",
    )

    val all: List<MagicItemDef> = listOf(
        armbandsOfTheBrawler, arrowmastersBracers, bonebreakerBracers, braceletOfBargaining,
        braceletOfMercy, braceletOfSecondChances, bracersOfFalconsAim, bracersOfSteadiness,
        bracersOfSwornVengeance, bracersOfTheAvengingKnight, bracersOfTheGlibEntertainer,
        bracersOfTheMercifulKnight, burglarsBracers, charmBracelet, duelistsVambraces,
        highElvenBracers, inquisitorsBastionVambraces, longarmBracers, manaclesOfCooperation,
        mercifulVambraces, seducersBane, shacklesOfCompliance, shacklesOfDuranceVile,
        sleevesOfManyGarments, spellguardBracers, vambracesOfDefense, vambracesOfTheGenieDjinni,
        vambracesOfTheGenieEfreeti, vambracesOfTheGenieMarid, vambracesOfTheGenieShaitan,
        vambracesOfTheTactician, verdantVine,
    )
}

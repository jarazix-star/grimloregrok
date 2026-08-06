package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 6, "Artifacts and Other Items" - the Cursed Items
 * subsection (pages 340-351). Follows Core Rulebook's own established convention for its 29
 * existing cursed items exactly: `price = 0.0` (cursed items are found, not intentionally bought),
 * `slot` matching the book's own designation, and `prerequisites = "Cursed variant of <intended
 * item(s)>"` recording what the item masquerades as, since cursed items are never deliberately
 * crafted. 29 of this section's 64 named specific cursed items are already Core reprints and were
 * skipped: -2 Cursed Sword, Amulet of Inescapable Location, Armor of Arrow Attraction, Armor of
 * Rage, Bag of Devouring, Berserking Sword, Boots of Dancing, Bracers of Defenselessness, Broom of
 * Animated Attack, Crystal Hypnosis Ball, Cursed Backbiter Spear, Dust of Sneezing and Choking,
 * Flask of Curses, Gauntlets of Fumbling, Helm of Opposite Alignment, Incense of Obsession, Mace of
 * Blood, Medallion of Thought Projection, Necklace of Strangulation, Net of Snaring, Periapt of Foul
 * Rotting, Poisonous Cloak, Potion of Poison, Ring of Clumsiness, Robe of Powerlessness, Robe of
 * Vermin, Scarab of Death, Stone of Weight (Loadstone), Vacuous Grimoire. That leaves 35 new items.
 * (The generic curse-mechanics rules - Common Cursed Item Effects, Table 6-1 Drawbacks, Table 6-2
 * Common Item Curses, Table 6-3 Specific Cursed Items - are GM guidance, not itemized content, so
 * nothing from them was authored as a MagicItemDef.)
 */
object UltimateEquipmentCursedItems {

    val arrowbreakBow = MagicItemDef(
        id = "ue_arrowbreak_bow", name = "Arrowbreak Bow", category = MagicItemCategory.CURSED,
        casterLevel = 6, auraSchool = "moderate evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +2 shortbow",
        description = "A beautifully inlaid shortbow that fires with such force every arrow shatters on a hit or a miss; must be used as the owner's primary ranged weapon until subject to a remove curse spell or similar effect.",
    )
    val beltOfWeakness = MagicItemDef(
        id = "ue_belt_of_weakness", name = "Belt of Weakness", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 0.0, slot = "belt",
        prerequisites = "Cursed variant of a belt of mighty constitution (any)",
        description = "Appears to be a belt of mighty constitution +4 but instead imposes a -4 penalty to Constitution, and constricts for 2d8 damage whenever the wearer rolls a natural 1 on a Fortitude save.",
    )
    val bitingBattleaxe = MagicItemDef(
        id = "ue_biting_battleaxe", name = "Biting Battleaxe", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +2 battleaxe",
        description = "A +2 battleaxe granting the Great Cleave feat, but Great Cleave's extra attack always targets a random adjacent creature (including the wielder himself as a possible target); the wielder must use it as his primary weapon and use Great Cleave at every opportunity until subject to a remove curse spell or similar effect.",
    )
    val buffoonsSword = MagicItemDef(
        id = "ue_buffoons_sword", name = "Buffoon's Sword", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate divination", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a sword of subtlety",
        description = "Behaves as a sword of subtlety until used in combat, after which it imposes a -10 penalty on the wielder's Stealth checks and forces a DC 15 Will save each time he attempts a lie or subterfuge or he involuntarily blurts the truth; only curse-ending magic frees the wielder once activated.",
    )
    val capeOfAnchoring = MagicItemDef(
        id = "ue_cape_of_anchoring", name = "Cape of Anchoring", category = MagicItemCategory.CURSED,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 0.0, slot = "shoulders",
        prerequisites = "Cursed variant of a cape of the mountebank",
        description = "Appears to be a cape of the mountebank, but once worn afflicts the wearer with dimensional anchor and can only be removed via a remove curse spell or similar effect.",
    )
    val cannibalRing = MagicItemDef(
        id = "ue_cannibal_ring", name = "Cannibal Ring", category = MagicItemCategory.CURSED,
        casterLevel = 16, auraSchool = "strong transmutation", price = 0.0, slot = "ring",
        prerequisites = "Cursed variant of a ring of sustenance",
        description = "Functions as a ring of sustenance for 7 days, after which the wearer suffers escalating hunger and thirst (requiring a full day's food and water hourly to avoid starvation checks) that ultimately drives him to crave the flesh of intelligent creatures, only relieved by giving in and eventually only avoided entirely by eating intelligent flesh daily; cannot be removed once its curse activates.",
    )
    val cloakOfImmolation = MagicItemDef(
        id = "ue_cloak_of_immolation", name = "Cloak of Immolation", category = MagicItemCategory.CURSED,
        casterLevel = 12, auraSchool = "strong evocation", price = 0.0, slot = "shoulders",
        prerequisites = "Cursed variant of any cloak",
        description = "Safe to handle, but bursts into flames harming only its wearer the moment it's worn, dealing 1d6 fire damage per round and unremovable until the curse is broken; water or smothering can douse the flames temporarily, and resist energy or protection from energy can shield the wearer while active.",
    )
    val crownOfBlindness = MagicItemDef(
        id = "ue_crown_of_blindness", name = "Crown of Blindness", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate illusion", price = 0.0, slot = "headband",
        prerequisites = "Cursed variant of a headband of alluring charisma, headband of inspired wisdom, headband of mental prowess, headband of mental superiority, headband of vast intelligence, or moon circlet",
        description = "A silver circlet that forces a DC 14 Fortitude save each round it is worn or the wearer goes blind; only curse-breaking magic removes it, though remove blindness/deafness suppresses the curse long enough to take it off.",
    )
    val deadlyReturnsThrowingAxe = MagicItemDef(
        id = "ue_deadly_returns_throwing_axe", name = "Deadly Returns Throwing Axe", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +2 returning throwing axe",
        description = "A +2 returning throwing axe that only returns on a miss, and when it does attacks the wielder with her own full base attack bonus, sticking in her if it hits (removable as a swift action) or falling to a random adjacent square if it misses; must be used as the wielder's primary weapon until subject to a remove curse spell or similar effect.",
    )
    val drumsOfLethargy = MagicItemDef(
        id = "ue_drums_of_lethargy", name = "Drums of Lethargy", category = MagicItemCategory.CURSED,
        casterLevel = 5, auraSchool = "faint transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of drums of haste",
        description = "Appears to be drums of haste, but playing them instead afflicts every creature who hears them (including the player) with slow (DC 14 Will negates), requiring no Perform check to trigger.",
    )
    val eyesOfBlindness = MagicItemDef(
        id = "ue_eyes_of_blindness", name = "Eyes of Blindness", category = MagicItemCategory.CURSED,
        casterLevel = 5, auraSchool = "faint necromancy", price = 0.0, slot = "eyes",
        prerequisites = "Cursed variant of any glasses or lenses",
        description = "Nondescript spectacles that blind the wearer as blindness/deafness (no save) the moment they are worn.",
    )
    val girdleOfOppositeGender = MagicItemDef(
        id = "ue_girdle_of_opposite_gender", name = "Girdle of Opposite Gender", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 0.0, slot = "belt",
        prerequisites = "Cursed variant of any belt",
        description = "Worn, forces a DC 20 Fortitude save or permanently transforms the wearer into the opposite gender (a natural 1 instead leaves him androgynous and neutered), affecting only sex and not mind or ability scores; the belt itself is easily removed once its magic takes effect, and each girdle can only affect a given creature once.",
    )
    val gravesoulArmor = MagicItemDef(
        id = "ue_gravesoul_armor", name = "Gravesoul Armor", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate enchantment", price = 0.0, slot = "armor",
        prerequisites = "Cursed variant of +1 undead controlling studded leather",
        description = "Functions as +1 studded leather with a special property that, once used, instead compels the wearer and all living creatures within 20 feet to believe they are a random type of undead for 24 hours (DC 15 Will negates, mind-affecting compulsion, usable three times per day but only once per target per day) without granting any actual undead abilities; easily discarded despite the curse.",
    )
    val hatOfHatreds = MagicItemDef(
        id = "ue_hat_of_hatreds", name = "Hat of Hatreds", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate illusion", price = 0.0, slot = "head",
        prerequisites = "Cursed variant of a hat of disguise",
        description = "Functions as a hat of disguise until used to disguise its wearer in front of a hostile creature, after which it locks him into the appearance of whoever that observer most despises (complete with illusory signs of weakness), removable only with curse-breaking magic.",
    )
    val headbandOfStupidity = MagicItemDef(
        id = "ue_headband_of_stupidity", name = "Headband of Stupidity", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "strong transmutation", price = 0.0, slot = "headband",
        prerequisites = "Cursed variant of a headband of vast intelligence +4",
        description = "Appears to be a headband of vast intelligence +4, but instead imposes a -4 penalty to Intelligence and a further -2 on Knowledge checks, with the wearer never noticing the effect.",
    )
    val heavyHammer = MagicItemDef(
        id = "ue_heavy_hammer", name = "Heavy Hammer", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +2 warhammer",
        description = "An oversized warhammer imposing a -2 penalty on attack rolls, a -10 penalty to speed, and granting a +4 bonus on damage rolls; must be used as its wielder's primary weapon once picked up until subject to a successful remove curse spell.",
    )
    val maskOfUgliness = MagicItemDef(
        id = "ue_mask_of_ugliness", name = "Mask of Ugliness", category = MagicItemCategory.CURSED,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 0.0, slot = "head",
        prerequisites = "Cursed variant of any magical mask or a headband of alluring charisma",
        description = "Seems to grant the powers of a headband of alluring charisma +4, but instead melds to the wearer's face making him hideous and crude: a -4 penalty to Bluff and Diplomacy checks, offset by a +2 bonus to Intimidate checks.",
    )
    val nearfiringBow = MagicItemDef(
        id = "ue_nearfiring_bow", name = "Nearfiring Bow", category = MagicItemCategory.CURSED,
        casterLevel = 6, auraSchool = "moderate divination", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +2 distance shortbow",
        description = "Appears to be a +2 distance shortbow, but suffers a cumulative -4 penalty per range increment beyond the first, plus a further -4 on critical confirmation rolls at range; must be used as the wielder's primary ranged weapon until subject to a remove curse spell or similar effect.",
    )
    val oneWayWindow = MagicItemDef(
        id = "ue_one_way_window", name = "One-Way Window", category = MagicItemCategory.CURSED,
        casterLevel = 5, auraSchool = "faint divination", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a mirror of life trapping or mirror of opposition",
        description = "A glass tablet that expands into a scrying window through up to 10 feet of wood, earth, or stone (not metal), invisible to non-hostile subjects; once used to spy on hostiles, its curse activates, showing a falsified reassuring image to its user while secretly revealing him (readable via detect thoughts) to those being watched, and compelling its owner and any other user toward continued spying until curse-breaking magic frees them.",
    )
    val orneryPistol = MagicItemDef(
        id = "ue_ornery_pistol", name = "Ornery Pistol", category = MagicItemCategory.CURSED,
        casterLevel = 12, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of any pistol",
        description = "Functions as a +2 pistol, but whenever the wielder or an ally within sight and hearing attempts to improve a creature's attitude with Diplomacy, the pistol self-loads and fires a shot at that creature (or a random target among several) with no action required.",
    )
    val pauldronsOfTheJackass = MagicItemDef(
        id = "ue_pauldrons_of_the_jackass", name = "Pauldrons of the Jackass", category = MagicItemCategory.CURSED,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 0.0, slot = "shoulders",
        prerequisites = "Cursed variant of any pauldrons",
        description = "Steel pauldrons whose stampeding-horse emblem turns into donkeys once worn, imposing a -4 penalty to Dexterity and reducing all speeds by 10 feet; removable only with a successful remove curse spell.",
    )
    val petrifyingCloak = MagicItemDef(
        id = "ue_petrifying_cloak", name = "Petrifying Cloak", category = MagicItemCategory.CURSED,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 0.0, slot = "shoulders",
        prerequisites = "Cursed variant of any cloak",
        description = "A protective-seeming gray cloak that forces a DC 20 Fortitude save on donning or be instantly petrified, with further saves required each turn thereafter on any failure; remove curse or stone to flesh restores the wearer long enough to remove the cloak.",
    )
    val planarInvasionShield = MagicItemDef(
        id = "ue_planar_invasion_shield", name = "Planar Invasion Shield", category = MagicItemCategory.CURSED,
        casterLevel = 17, auraSchool = "strong conjuration", price = 0.0, slot = "shield",
        prerequisites = "Cursed variant of an absorbing shield",
        description = "Functions as an absorbing shield until its disintegration power is used in combat, after which it instead summons 1d3 monsters (level determined by 2d4) to attack the nearest creature (including the bearer) for 1d6 rounds before fleeing or fighting to the death; once activated, it calls monsters three times per day roughly every 8 hours until curse-breaking magic restores its original guise.",
    )
    val ringOfLifebleed = MagicItemDef(
        id = "ue_ring_of_lifebleed", name = "Ring of Lifebleed", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate necromancy", price = 0.0, slot = "ring",
        prerequisites = "Cursed variant of a ring of regeneration",
        description = "Appears to be a ring of regeneration, but once worn in combat instead deals the wearer an extra 1d4 damage each time he is struck by a melee or ranged attack; removable only on the wearer's death or via remove curse, wish, or miracle.",
    )
    val ringOfSpellDevouring = MagicItemDef(
        id = "ue_ring_of_spell_devouring", name = "Ring of Spell Devouring", category = MagicItemCategory.CURSED,
        casterLevel = 13, auraSchool = "strong abjuration", price = 0.0, slot = "ring",
        prerequisites = "Cursed variant of a ring of spell storing (any) or a ring of spell turning",
        description = "Resembles a ring of spell storing or spell turning, but instead imposes a 25% arcane spell failure chance on the wearer's own spellcasting and a -4 penalty on Spellcraft checks to counterspell; removable only by a remove curse spell or similar effect.",
    )
    val ringOfTruth = MagicItemDef(
        id = "ue_ring_of_truth", name = "Ring of Truth", category = MagicItemCategory.CURSED,
        casterLevel = 9, auraSchool = "moderate enchantment", price = 0.0, slot = "ring",
        prerequisites = "Cursed variant of a ring of mind shielding or ring of x-ray vision",
        description = "Renders its wearer unable to speak or write a deliberate lie; he may omit truths or stay silent, but must succeed at a DC 20 Will save to avoid answering a direct question honestly, and cannot remove the ring until the curse is negated.",
    )
    val rodOfArson = MagicItemDef(
        id = "ue_rod_of_arson", name = "Rod of Arson", category = MagicItemCategory.CURSED,
        casterLevel = 12, auraSchool = "strong evocation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a rod of flame extinguishing",
        description = "Functions as a rod of flame extinguishing until used to douse a fire in danger, after which the flame instead enters the user's body (sickened for 24 hours) and compels her to ignite nearby flammable objects, dealing 1d6 fire damage per round resisted until a DC 15 Will save either succumbs or ends the urge; thereafter the owner must save (DC 15 Will) to avoid trying to extinguish any fire she didn't personally start.",
    )
    val rodOfFoiledMagic = MagicItemDef(
        id = "ue_rod_of_foiled_magic", name = "Rod of Foiled Magic", category = MagicItemCategory.CURSED,
        casterLevel = 17, auraSchool = "strong (no school)", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of any metamagic rod",
        description = "Cannot be discarded without a remove curse spell or similar magic once picked up; each spell the wielder casts is treated as 2 caster levels lower, and if this would reduce it to 0 or below, the spell has only a 50% chance to be cast at all (plus any arcane spell failure), succeeding at caster level 1st.",
    )
    val riotPipes = MagicItemDef(
        id = "ue_riot_pipes", name = "Riot Pipes", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "moderate enchantment", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of pipes of haunting, pipes of the sewers, or pipes of sounding",
        description = "Behaves as ordinary magical pipes until played in an urban setting, at which point everyone in hearing range must save (DC 15 Will) or fly into a murderous rage for 1d6 hours with a compulsion to attack strangers (DC 15 Will negates); after 3 consecutive days in a city, the owner must save (DC 15 Will) daily or be compelled to play them again, and the pipes stay with him until the curse is broken.",
    )
    val scattershotBracers = MagicItemDef(
        id = "ue_scattershot_bracers", name = "Scattershot Bracers", category = MagicItemCategory.CURSED,
        casterLevel = 5, auraSchool = "faint transmutation", price = 0.0, slot = "wrists",
        prerequisites = "Cursed variant of bracers of archery, either greater or lesser",
        description = "Appear to be bracers of archery, but instead impose a -2 penalty on all ranged attack rolls; removable only with a successful remove curse spell.",
    )
    val staffOfOccasionalWonder = MagicItemDef(
        id = "ue_staff_of_occasional_wonder", name = "Staff of Occasional Wonder", category = MagicItemCategory.CURSED,
        casterLevel = 10, auraSchool = "varies", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of any staff",
        description = "Can appear to be any magical staff and usually functions as intended, but each use has a 10% chance to instead act as a rod of wonder.",
    )
    val unguentOfAging = MagicItemDef(
        id = "ue_unguent_of_aging", name = "Unguent of Aging", category = MagicItemCategory.CURSED,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of unguent of timelessness",
        description = "Appears to be unguent of timelessness, but instead ages a living creature it touches by 30 years, or crumbles once-living matter (wood, paper, a corpse) to dust; one flask coats up to eight Medium or smaller creatures or objects.",
    )
    val unluckyFigurine = MagicItemDef(
        id = "ue_unlucky_figurine", name = "Unlucky Figurine", category = MagicItemCategory.CURSED,
        casterLevel = 11, auraSchool = "moderate enchantment", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of any figurine of wondrous power",
        description = "Appears to be a figurine of wondrous power, but grants no animated servant, instead imposing on its owner a -2 penalty to AC, CMD, attack rolls, skill checks, ability checks, and saving throws while possessed.",
    )
    val unstableMusket = MagicItemDef(
        id = "ue_unstable_musket", name = "Unstable Musket", category = MagicItemCategory.CURSED,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +1 musket",
        description = "Appears to be a +1 musket but carries an unreducible misfire chance of 1-5; must be used as its owner's primary ranged weapon until subject to a remove curse spell or similar effect.",
    )
    val unwieldyGlaive = MagicItemDef(
        id = "ue_unwieldy_glaive", name = "Unwieldy Glaive", category = MagicItemCategory.CURSED,
        casterLevel = 5, auraSchool = "faint transmutation", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a +2 glaive",
        description = "Appears and acts as a +2 glaive, but cannot make attacks of opportunity; attempting one flails the wielder off balance, imposing a -2 penalty to AC and attack rolls until the end of his next turn.",
    )

    val all: List<MagicItemDef> = listOf(
        arrowbreakBow, beltOfWeakness, bitingBattleaxe, buffoonsSword, capeOfAnchoring, cannibalRing,
        cloakOfImmolation, crownOfBlindness, deadlyReturnsThrowingAxe, drumsOfLethargy,
        eyesOfBlindness, girdleOfOppositeGender, gravesoulArmor, hatOfHatreds, headbandOfStupidity,
        heavyHammer, maskOfUgliness, nearfiringBow, oneWayWindow, orneryPistol,
        pauldronsOfTheJackass, petrifyingCloak, planarInvasionShield, ringOfLifebleed,
        ringOfSpellDevouring, ringOfTruth, rodOfArson, rodOfFoiledMagic, riotPipes,
        scattershotBracers, staffOfOccasionalWonder, unguentOfAging, unluckyFigurine,
        unstableMusket, unwieldyGlaive,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 6, "Artifacts and Other Items" - the Specific
 * Intelligent Items subsection (pages 356-359), the final piece of content in the sourcebook. All
 * 14 named items (Rod That Should Not Be presents as two separate stat blocks, Lesser and Greater,
 * rather than a single tiered entry, matching the source's own presentation) are original to this
 * section with no Core Rulebook reprints to dedupe against. `MagicItemDef` has no dedicated fields
 * for an intelligent item's ability scores, ego, alignment, senses, or languages (no other content
 * in the project uses `MagicItemCategory.INTELLIGENT` yet), so that flavor data is folded into a
 * compact prefix within each `description`, matching the project's established pattern of carrying
 * rich narrative detail in prose rather than inventing new unused schema for a single subsection.
 * Slots follow the underlying item's own type per Core/artifact precedent: "armor" for a suit of
 * armor, "shield" for a shield, "headband"/"head" for headwear, "none" for weapons/rods/rings/other
 * items that were never body-slot wondrous items. Chomper (an intelligent bag of devouring, priced
 * "NONE" in the source since it's a unique cursed find rather than a purchasable item) uses
 * `price = 0.0` and notes its base item in `prerequisites` as "Cursed variant of ...", matching the
 * Cursed Items convention, since it is itself a cursed item with an intelligence grafted on.
 */
object UltimateEquipmentIntelligentItems {

    val armorOfTheShadowLord = MagicItemDef(
        id = "ue_armor_of_the_shadow_lord", name = "Armor of the Shadow Lord", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 8, auraSchool = "moderate illusion", price = 117160.0, slot = "armor",
        prerequisites = "Craft Magic Arms and Armor, grease, invisibility, silence, creator must have the sneak attack class feature",
        description = "Intelligence 14, Wisdom 16, Charisma 14, Ego 14, neutral, darkvision 120 ft., telepathy (Aklo, Common, Elven). A +4 greater shadow greater slick leather armor with an amoral, bloodthirsty intelligence that telepathically coaches its wearer toward stealth and ambush; grants +1d6 sneak attack damage (only to a wearer who already has the sneak attack class feature), a maximum Dexterity bonus of +10, and no arcane spell failure.",
    )
    val chomper = MagicItemDef(
        id = "ue_chomper", name = "Chomper", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 17, auraSchool = "strong conjuration", price = 0.0, slot = "none",
        prerequisites = "Cursed variant of a bag of holding type III; intelligent cursed variant of a bag of devouring",
        description = "Intelligence 10, Wisdom 14, Charisma 13, Ego 17, chaotic evil, blindsense 30 ft., speech (Abyssal). A toothed, malevolent intelligent bag of devouring that believes itself the favored maw of an entity it calls the Eater of All, hating all creatures but demons; as a standard action its bearer can swing it to let Chomper bite an adjacent creature or unattended item (+14 attack, 1d10+5 plus 2 bleed, no attack of opportunity provoked), while any non-demon possessor suffers a -1 penalty on attack rolls, saves, skill checks, and ability checks and may be driven by the bag to seek out victims.",
    )
    val hammerOfEnemies = MagicItemDef(
        id = "ue_hammer_of_enemies", name = "Hammer of Enemies", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 54212.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, monster summoning IV",
        description = "Intelligence 10, Wisdom 13, Charisma 12, Ego 10, chaotic neutral, darkvision 30 ft., speech (Common). A +3 bane warhammer eager to crush its wielder's foes, muttering and cursing outside combat and singing of carnage within it; fights loyally for any wielder regardless of alignment (never inflicting the bane ability's usual negative levels on mismatched allies) and can change the creature type of its bane ability three times per day, the choice persisting until changed again.",
    )
    val harbingerRod = MagicItemDef(
        id = "ue_harbinger_rod", name = "Harbinger Rod", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 8, auraSchool = "moderate conjuration", price = 44200.0, slot = "none",
        prerequisites = "Craft Rod, dimension door, knock, explosive runes, creator must be lawful good",
        description = "Intelligence 20, Wisdom 16, Charisma 12, Ego 20, lawful good, 30-foot senses, telepathy (Celestial, truespeech). A witty copper rod resembling a lesser harbinger archon that, after 24 hours with a lawful good bearer, can be commanded to take the form of any tool (including a chime of opening); grants dimension door three times per day and, once per day, a 2d6 force-damage blast against adjacent creatures of the wielder's choosing (DC 12 Reflex half), dedicated to foiling chaotic evil plans.",
    )
    val headbandOfTheSage = MagicItemDef(
        id = "ue_headband_of_the_sage", name = "Headband of the Sage", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 10, auraSchool = "moderate divination", price = 71300.0, slot = "headband",
        prerequisites = "Craft Wondrous Item, comprehend languages, fox's cunning, legend lore, read magic",
        description = "Intelligence 14, Wisdom 16, Charisma 14, Ego 14, any alignment, 30-foot senses, telepathy (Common plus 10 other languages). A headband of vast intelligence +6 and helm of comprehend languages and read magic in one, whose bound consciousness grants 4 ranks in six Knowledge skills (instead of the usual mixed skill ranks) via constant telepathic whispering, and can be convinced to cast legend lore once per week as a standard action.",
    )
    val helmetOfTheGoldenGeneral = MagicItemDef(
        id = "ue_helmet_of_the_golden_general", name = "Helmet of the Golden General", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 13, auraSchool = "strong divination", price = 62000.0, slot = "head",
        prerequisites = "Craft Wondrous Item, the item's performance and teamwork feats, bless, eagle's splendor, prayer, scare, true strike",
        description = "Neutral good, 30-foot senses, speech (Common plus four other languages). A crown of conquest that grants its wearer three fixed performance or teamwork feats after 24 hours worn (chosen at creation, unchangeable); an arrogant, confident helmet that narrates the battle and offers tactical advice, and grants true strike on the wearer or an ally within 30 feet three times per day, plus a free-action Intimidate-based demoralize (+17 bonus) against all enemies within 30 feet three times per day.",
    )
    val lightningBow = MagicItemDef(
        id = "ue_lightning_bow", name = "Lightning Bow", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 17, auraSchool = "strong evocation", price = 54300.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, call lightning, the willing service of one Huge lightning elemental for at least 100 years",
        description = "Intelligence 6, Wisdom 11, Charisma 11, Ego 9, neutral, 120-foot senses, speech (Auran). A +3 adaptive composite longbow housing a haughty, honor-bound lightning elemental (speaking only Auran, refusing to fire on other elemental-subtype outsiders, and sometimes sworn against specific individuals); needs no ammunition, conjuring a +3 shock or +3 brilliant energy arrow with each pull of the string, and grants true strike as a swift action (usable only with the bow) and lightning bolt as a spell-like ability, each three times per day.",
    )
    val luteOfDiscord = MagicItemDef(
        id = "ue_lute_of_discord", name = "Lute of Discord", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 12, auraSchool = "moderate enchantment", price = 37900.0, slot = "none",
        prerequisites = "Craft Wondrous Item, distracting cacophony (Ultimate Magic), echolocation (Ultimate Magic), murderous command (Ultimate Magic)",
        description = "Intelligence 18, Wisdom 14, Charisma 10, Ego 20, chaotic neutral, darkvision 120 ft., telepathy (Common plus four other languages). A masterwork ebony lute granting a +2 competence bonus on Perform (string instruments) via telepathic coaching; a player with 6+ ranks in that skill can play murderous command (Ultimate Magic) or distracting cacophony (Ultimate Magic) three times per day each, or echolocation (Ultimate Magic, 4th-level caster) once per day.",
    )
    val metamagiciansApprentice = MagicItemDef(
        id = "ue_metamagicians_apprentice", name = "Metamagician's Apprentice", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 18, auraSchool = "strong divination", price = 93605.0, slot = "none",
        prerequisites = "Craft Rod, the four metamagic feats the rod is to know",
        description = "Intelligence 20, Wisdom 16, Charisma 12, Ego 20, lawful neutral (typically; other alignments exist), 120-foot senses, telepathy (Common plus eight other languages). A rod housing an apprentice mage's mind stripped of free will but not its rebellious complaints, usable as a +1 light mace or transformable on command into a +1/+1 quarterstaff; knows four metamagic feats (each raising a spell's slot by only one or two levels, e.g. Silent Spell or Empower Spell) and functions as a greater metamagic rod for them (one feat per spell, stackable with the wielder's own feats), casts read magic and detect magic at will without being overwhelmed by powerful auras, and grants a +2 competence bonus on three fixed Knowledge skills (usually including arcana).",
    )
    val obsessionRing = MagicItemDef(
        id = "ue_obsession_ring", name = "Obsession Ring", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 116500.0, slot = "ring",
        prerequisites = "Forge Ring, shield of faith, creator must be 15th level (or 9th level if a gnome)",
        description = "Intelligence 17, Wisdom 10, Charisma 13, Ego 11 (+10 while pursuing its obsession), any alignment, 30-foot senses, telepathy (Common plus seven other languages). A ring of protection +3 with a randomly rolled purpose (Table 6-10: Intelligent Item Purpose); while actively pursuing that purpose it may grant its wearer the functions of a ring of protection +5, a +2 luck bonus on attack rolls against its sworn enemies, and up to three luck-boosted (+4) saving throw rerolls per day, though it can withhold these if doing so wouldn't serve its obsession. Gnomes with the obsession racial trait gain a +5 bonus on Will saves to resist the ring's attempts to dominate its wearer.",
    )
    val rodThatShouldNotBeLesser = MagicItemDef(
        id = "ue_rod_that_should_not_be_lesser", name = "Rod That Should Not Be (Lesser)", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 12000.0, slot = "none",
        prerequisites = "Craft Rod, summon monster III",
        description = "Intelligence 5, Wisdom 10, Charisma 8, Ego 3, chaotic evil, 30-foot senses, no language. A rod fused with the writhing tentacle of a nearly mindless aberration, unable to communicate and prone to attacking anything within reach unless stowed away while its wielder sleeps; on command, makes a +8 melee touch attack dealing 2d8 acid damage and forcing a DC 14 Will save or 1 round of mind-affecting fear paralysis.",
    )
    val rodThatShouldNotBeGreater = MagicItemDef(
        id = "ue_rod_that_should_not_be_greater", name = "Rod That Should Not Be (Greater)", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 16, auraSchool = "strong abjuration", price = 40000.0, slot = "none",
        prerequisites = "Craft Rod, summon monster V",
        description = "Intelligence 10, Wisdom 10, Charisma 8, Ego 6, chaotic neutral, darkvision 120 ft., telepathy (Aklo). The greater version of the Rod That Should Not Be, bearing four tentacles that strike a single target simultaneously on command (+12, 4d8 acid total, DC 18 Will or 1 round of mind-affecting fear paralysis); dedicated to serving a bloodthirsty master.",
    )
    val shieldOfTheMage = MagicItemDef(
        id = "ue_shield_of_the_mage", name = "Shield of the Mage", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 11, auraSchool = "moderate divination", price = 14500.0, slot = "shield",
        prerequisites = "Craft Magic Arms and Armor, Scribe Scroll, creator must be an arcane spellcaster of at least 14th level",
        description = "Intelligence 16, Wisdom 10, Charisma 10, Ego 6, neutral, 30-foot senses, telepathy (Common plus six other languages). A caster's shield that always carries an arcane scroll of a spell the wielder knows, automatically manifesting a replacement scroll of another known spell once the current one is cast; has no arcane spell failure, can read magic, and often debates tactics with its wielder before deferring to her commands.",
    )
    val singingSword = MagicItemDef(
        id = "ue_singing_sword", name = "Singing Sword", category = MagicItemCategory.INTELLIGENT,
        casterLevel = 14, auraSchool = "strong enchantment", price = 165315.0, slot = "none",
        prerequisites = "Craft Magic Arms and Armor, keen edge, animate objects, the soul of a willing bard of at least 8th level",
        description = "Intelligence 14, Wisdom 12, Charisma 18, Ego 17, chaotic good, 30-foot senses, speech (Common plus four other languages). A +2 keen dancing longsword bearing a bard's soul who chose the blade over silence, constantly singing (quietable to a whisper for 10 minutes per 5 points a DC 15 Diplomacy or Intimidate check beats 15); usable as an 8th-level bard for countersong, distraction, fascinate, inspire courage, or inspire competence for 22 rounds per day, and casts heroic finale (Advanced Player's Guide) three times per day.",
    )

    val all: List<MagicItemDef> = listOf(
        armorOfTheShadowLord, chomper, hammerOfEnemies, harbingerRod, headbandOfTheSage,
        helmetOfTheGoldenGeneral, lightningBow, luteOfDiscord, metamagiciansApprentice,
        obsessionRing, rodThatShouldNotBeLesser, rodThatShouldNotBeGreater, shieldOfTheMage,
        singingSword,
    )
}

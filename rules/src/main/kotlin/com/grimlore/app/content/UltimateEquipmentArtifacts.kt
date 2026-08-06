package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 6, "Artifacts and Other Items" - the Minor and Major
 * Artifacts subsections (pages 328-339). Follows the exact convention Core Rulebook's own 12
 * artifacts already established in `CoreMagicItems.kt` (`price = 0.0`, `slot = "none"` unless the
 * book itself specifies a body/shield/head slot, and the "Destruction" section folded into
 * `prerequisites` as "Destroyed by/if ..." rather than a craft recipe, since artifacts cannot be
 * crafted). 12 of this section's 24 named artifacts are already Core reprints and were skipped:
 * minor - Book of Infinite Spells, Deck of Many Things, Philosopher's Stone, Sphere of Annihilation,
 * Staff of the Magi, Talisman of Pure Good, Talisman of the Sphere, Talisman of Ultimate Evil; major
 * - Axe of the Dwarvish Lords, Codex of the Infinite Planes, The Orbs of Dragonkind, The Shadowstaff.
 * That leaves 11 new minor and 13 new major artifacts, 24 total. Chapter 6's other two subsections,
 * Intelligent Items (a generic rules subsystem for making any item intelligent, not itemized
 * content) and Cursed Items (specific named cursed items), are handled separately per explicit user
 * direction and are not part of this file.
 */
object UltimateEquipmentArtifacts {

    val beaconOfTrueFaith = MagicItemDef(
        id = "ue_beacon_of_true_faith", name = "Beacon of True Faith", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong (all schools)", price = 0.0, slot = "none",
        prerequisites = "Destroyed if its bearer turns against the worship of his deity to willingly embrace an opposite alignment",
        description = "An electrum torch that functions as an everburning torch for most creatures, but grants a divine spellcaster, alignment-subtype outsider, or devout bearer command-word powers matching her alignment: chaotic grants word of chaos 1/day, good grants allies within 30 feet protection from evil and heroism, evil grants constant protection from good plus harm 2/day, and lawful grants dictum 1/day.",
    )
    val branchOfLife = MagicItemDef(
        id = "ue_branch_of_life", name = "Branch of Life", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 15, auraSchool = "strong conjuration", price = 0.0, slot = "none",
        prerequisites = "Destroyed by taking it to the heart of the Negative Energy Plane",
        description = "Cast heal at will (requiring a full hour) and resurrection once per day (requiring a full day); disappears from a non-good bearer within 1d4 days, or within 2d8 days from a good bearer who associates with nongood creatures.",
    )
    val crownOfTheIronKing = MagicItemDef(
        id = "ue_crown_of_the_iron_king", name = "Crown of the Iron King", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 18, auraSchool = "strong enchantment", price = 0.0, slot = "head",
        prerequisites = "Destroyed (killing the wearer beyond all but divine intervention) if a creature places the crown on its own head",
        description = "Placed on a willing or unconscious creature (a full-round action provoking attacks of opportunity), its four spikes burrow in and dominate the wearer as dominate person with no save, no type restriction, and no time limit, ending only when the one who placed it removes it (also a provoking full-round action).",
    )
    val hammerOfThunderbolts = MagicItemDef(
        id = "ue_hammer_of_thunderbolts", name = "Hammer of Thunderbolts", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong varied", price = 0.0, slot = "none",
        prerequisites = "Destroyed (becoming brittle and shattering on its next strike) if heated in a fire giant's forge and quenched in a good-aligned humanoid's blood; only bathing it in a fire giant's blood beforehand prevents this",
        description = "A Large +3 returning warhammer (2d6 base damage); wielded with a belt of giant strength by someone who knows its true nature, it becomes a Large +5 giant-bane returning thundering warhammer with a 30-foot range increment whose thrown hits stun all creatures within 90 feet for 1 round (DC 15 Fortitude negates, wielder included).",
    )
    val knucklebonefOfFickleFortune = MagicItemDef(
        id = "ue_knucklebone_of_fickle_fortune", name = "Knucklebone of Fickle Fortune", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong (all schools)", price = 0.0, slot = "none",
        prerequisites = "Disappears (per some sages, only relocating randomly rather than being destroyed) if its Eha-Zah face comes up on 20 consecutive rolls",
        description = "A bone die that, when rolled, hovers to eye level and resolves a random effect from a d20 table ranging from harmful (a permanent negative level, a harm spell, 2d12 hours of paralysis) to beneficial (a heroism spell, immunity to fear for 24 hours, a guaranteed resurrection on next death).",
    )
    val monkeysPaw = MagicItemDef(
        id = "ue_monkeys_paw", name = "Monkey's Paw", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong necromancy and universal", price = 0.0, slot = "none",
        prerequisites = "Destroyed when its user retains it and remains cursed by it for 1,000 years",
        description = "Grants each new possessor three wishes as a ring of three wishes, cannot be discarded (even by wish or miracle) until all three are used, and inflicts a cumulative major curse (-4 to attacks, saves, ability checks, skill checks, DC 25 to remove) each time a wish is used; once spent, it plane shifts to a random plane to begin anew.",
    )
    val perfectGoldenLute = MagicItemDef(
        id = "ue_perfect_golden_lute", name = "Perfect Golden Lute", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Shatters if a full day passes with no music played within 1,000 miles of it, or if its bearer is killed by a bard spell or bardic performance",
        description = "Grants a +10 competence bonus on Perform (string instruments) checks, lets anyone with ranks in that skill use countersong, distraction, or fascinate as a 1st-level bard for a number of rounds per day equal to Charisma modifier, and grants a bard bearer +2 to bardic performance DCs and 6 extra rounds of performance per day while played.",
    )
    val runescarredDragonship = MagicItemDef(
        id = "ue_runescarred_dragonship", name = "Runescarred Dragonship", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 13, auraSchool = "strong divination and necromancy", price = 0.0, slot = "none",
        prerequisites = "Crumbles to dust if taken 100 miles inland",
        description = "A crewless 26-ton longship, its hull bound with sailors' souls, that any creature aboard for a week can command by naming a sea-reachable destination (with commands from multiple creatures weighted equally); carries 5 tons of cargo or 120 Medium creatures at 10 miles per hour.",
    )
    val spindleOfPerfectKnowledge = MagicItemDef(
        id = "ue_spindle_of_perfect_knowledge", name = "Spindle of Perfect Knowledge", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed if worn by a mindless creature for an entire year",
        description = "A diamond ioun stone that functions as a headband of mental superiority +4, grants 5 ranks in two random Knowledge skills, and lets the wearer communicate via comprehend languages, tongues, and telepathy (100-foot range).",
    )
    val talismanOfReluctantWishes = MagicItemDef(
        id = "ue_talisman_of_reluctant_wishes", name = "Talisman of Reluctant Wishes", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 20, auraSchool = "strong conjuration", price = 0.0, slot = "none",
        prerequisites = "Destroyed (dealing 5d6 damage to the holder) by wishing it so, using one of its own wishes or an external wish spell",
        description = "Touched by a character who must make a DC 15 Charisma check: on failure it acts as a stone of weight (5d6 damage and vanishing if discarded); on success it grants one wish per 6 points of the holder's Charisma (rounded down) before vanishing in 5d6 hours or on use, leaving behind a diamond worth 1,000 gp per point of Charisma; a natural 20 instead binds it for months equal to Charisma score, and it warms near mechanical or magic traps.",
    )
    val weirdQueensMagpie = MagicItemDef(
        id = "ue_weird_queens_magpie", name = "Weird Queen's Magpie", category = MagicItemCategory.ARTIFACT_MINOR,
        casterLevel = 15, auraSchool = "strong enchantment and evocation", price = 0.0, slot = "none",
        prerequisites = "Destroyed if it enters the Positive Energy Plane",
        description = "An intelligent bone-construct bird (clockwork spy statistics, perfect maneuverability, DR 20/-) that serves a bearer of neither good nor evil alignment who spends 24 hours with it; three times per day it functions as a pearl of power recalling any spell level, at will it can carry messages as animal messenger, and three times per day it can cast breath of life on command.",
    )

    val bottleOfTheBound = MagicItemDef(
        id = "ue_bottle_of_the_bound", name = "Bottle of the Bound", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong abjuration", price = 0.0, slot = "none",
        prerequisites = "Destroyed only if every creature bound within is slain or banished and the empty bottle is then smashed with a holy weapon",
        description = "A sealed brass bottle binding 666 evil-subtype creatures; a wielder who knows all three secret command words (Opening, Binding, Banishment) can summon from it as summon monster IX at will, the summoned creatures lasting until the next sunrise or sunset. Opened without the Word of Binding, its inhabitants escape one per minute in ascending order of power; commanded without the Word of Banishment, a summoned creature is freed once its task is done.",
    )
    val brazenEgg = MagicItemDef(
        id = "ue_brazen_egg", name = "Brazen Egg", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 25, auraSchool = "overwhelming conjuration", price = 0.0, slot = "none",
        prerequisites = "Implodes, destroying everything inside beyond all but wish or miracle, if a devil with 20 or more Hit Dice enters its interior",
        description = "An intelligent, telepathic, Huge brass vessel that carries up to eight Medium creatures (or fewer larger ones) via dimension door or an unlimited, focus-free plane shift, bringing all occupants along; once per day it can dominate person and up to three times per day mass charm monster a creature within it in pursuit of its goal of thwarting Hell's archdevils.",
    )
    val celestialLens = MagicItemDef(
        id = "ue_celestial_lens", name = "Celestial Lens", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong evocation", price = 0.0, slot = "none",
        prerequisites = "Destroyed by focusing full-moon light through the lens at maximum intensity onto a flawless 10-foot silver mirror (DC 20 Craft [glass] to cast), shattering its indestructible glass",
        description = "A 12-foot lens orbiting a sun temple at a fixed 100-foot altitude and 20-foot-per-round pace, projecting a controllable 5-foot-radius damaging column (5d6-20d6, half fire/half divine by day, up to 10d6 pure light by night, inert for an hour around sunrise/sunset; DC 25 Reflex half) that cannot travel more than 3 miles from its temple.",
    )
    val cloudCastleOfTheStormKing = MagicItemDef(
        id = "ue_cloud_castle_of_the_storm_king", name = "Cloud Castle of the Storm King", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong (all schools)", price = 0.0, slot = "none",
        prerequisites = "Destroyed only by the most turbulent winds of the Plane of Air",
        description = "A storm-cloud-borne castle housing up to 300 Medium creatures, claimable by a 17th-level creature with Leadership and 17 ranks in Knowledge (arcana) who defeats any current master; its master gains call lightning storm and guards and wards 1/day, storm of vengeance 1/day, and an at-will 100-foot wind wall, and can pilot its clumsy fly speed 250 from its control chamber.",
    )
    val demonPrinceArmor = MagicItemDef(
        id = "ue_demon_prince_armor", name = "Demon Prince Armor", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 22, auraSchool = "overwhelming necromancy", price = 0.0, slot = "armor",
        prerequisites = "Dissolves if submerged in a demon lord's tears and the concoction is then drunk by an angel",
        description = "A +5 heavy fortification full plate with built-in claw attacks (2d10, +3 chaotic/evil for DR, inflicting contagion on a failed DC 20 Fortitude save) that also grants darkvision 60 feet (or +60 feet if already present), no need to breathe or eat, immunity to electricity and poison, resistance 10 to acid/cold/fire, and telepathy with Abyssal/Celestial/Draconic.",
    )
    val flameOfGuidance = MagicItemDef(
        id = "ue_flame_of_guidance", name = "Flame of Guidance", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed by holding it in a maximum-intensity blast of the celestial lens for 3 rounds",
        description = "An orbiting-orb charm that functions as an ioun stone and, hovering above its user's head, grants +4 natural armor, the fire subtype, immunity to fire, and vulnerability to cold; within 3 miles of a celestial lens, its bearer can steer that lens's horizontal orbit (though not its altitude or motion).",
    )
    val forkOfTheForgottenOne = MagicItemDef(
        id = "ue_fork_of_the_forgotten_one", name = "Fork of the Forgotten One", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed when a paladin of 19th level or higher touches it and chooses death over becoming lawful evil (she still dies, though she can be raised)",
        description = "A +5 flaming wounding unholy ranseur granting a +10 bonus on Diplomacy and Intimidate checks and scorching ray three times per day; any nonevil creature that touches it must instantly become lawful evil (compelled by a demand spell to free its imprisoned former wielder) or die (DC 30 Fortitude negates death).",
    )
    val jarOfDragonsTeeth = MagicItemDef(
        id = "ue_jar_of_dragons_teeth", name = "Jar of Dragon's Teeth", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed if simultaneously struck by the breath weapon attacks of every chromatic and metallic dragon type at once",
        description = "Produces 2d4 dragon teeth for each new user; swallowing one (dismissible as a non-provoking standard action) polymorphs the user into a dragon matching her alignment and Hit Dice (form of the dragon I/II/III) for a week, granting Draconic speech, a +4 bonus on Fly and on Bluff/Diplomacy/Intimidate/Sense Motive checks involving dragons, immunity to sleep and paralysis, spell resistance 11 + HD, and frightful presence (200-foot radius). No creature can receive a tooth from the jar more than once, and changing owners forfeits any of the original owner's unused teeth.",
    )
    val hornsOfNaraga = MagicItemDef(
        id = "ue_horns_of_naraga", name = "Horns of Naraga", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 22, auraSchool = "overwhelming necromancy", price = 0.0, slot = "head",
        prerequisites = "Destroyed by crushing it between the jaws of an ancient black dragon's skull in the middle of a desert with the sun at its zenith",
        description = "Worn by undead, halves positive energy damage taken and adds vampiric touch (5d6 negative energy, healing the wearer) to any touch; the wearer is immune to acid and sees perfectly in any darkness, and once per day can transform the helm into a loyal ancient black dragon for 1 hour (losing the helm's other benefits while transformed, though slaying the dragon only locks out the ability for a week).",
    )
    val theMoaningDiamond = MagicItemDef(
        id = "ue_the_moaning_diamond", name = "The Moaning Diamond", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "overwhelming transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed only by the combined power of three elemental princes (Air, Fire, Water) smashing it, its dust then cast where it will never fall upon stone",
        description = "A perpetually moaning uncut diamond that, three times per day, reshapes up to 5,000 cubic feet of earth and stone as stone shape, and once per day summons a single maximum-hp elder earth elemental to serve until slain.",
    )
    val perfectionsKey = MagicItemDef(
        id = "ue_perfections_key", name = "Perfection's Key", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 16, auraSchool = "strong transmutation", price = 0.0, slot = "none",
        prerequisites = "Destroyed when inserted into the legendary Impossible Lock, which it unlocks in the process",
        description = "A platinum key that unlocks any lock of DC 40 or lower on touch and breaks open any door with a break DC of 28 or lower; otherwise grants a +10 bonus on Disable Device checks to pick locks and on attempts to break down doors.",
    )
    val theShieldOfTheSun = MagicItemDef(
        id = "ue_the_shield_of_the_sun", name = "The Shield of the Sun", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 20, auraSchool = "strong abjuration", price = 0.0, slot = "shield",
        prerequisites = "Destroyed if a good-aligned character casts it into the Well of Eternal Night (a nongood character instead merely loses it, recoverable via a quest to the Plane of Shadow)",
        description = "A +5 Large shield granting spells per day as a 20th-level paladin with 20 Charisma (stacking with any actual paladin levels), spell resistance 15, and absorption of the first 10 points of damage from any energy attack; a chaotic or evil wielder instead takes four unremovable negative levels while holding it, and its true owner must undertake an annual quest for a lawful good deity.",
    )
    val skullsoul = MagicItemDef(
        id = "ue_skullsoul", name = "Skullsoul", category = MagicItemCategory.ARTIFACT_MAJOR,
        casterLevel = 18, auraSchool = "strong necromancy", price = 0.0, slot = "none",
        prerequisites = "Cannot be destroyed, only contained: it stays inert as long as it remains pierced by a vorpal weapon or a holy avenger",
        description = "An alabaster skull figurine that, once bonded via a 24-hour evil ritual (which strips paladins and good clerics of their class, requiring atonement to recover), functions as an obedient demilich (Bestiary 3, minus devour soul/rejuvenation/telekinetic storm/torpor, hardness 10) completely under its bonder's control.",
    )

    val all: List<MagicItemDef> = listOf(
        beaconOfTrueFaith, branchOfLife, crownOfTheIronKing, hammerOfThunderbolts,
        knucklebonefOfFickleFortune, monkeysPaw, perfectGoldenLute, runescarredDragonship,
        spindleOfPerfectKnowledge, talismanOfReluctantWishes, weirdQueensMagpie,
        bottleOfTheBound, brazenEgg, celestialLens, cloudCastleOfTheStormKing, demonPrinceArmor,
        flameOfGuidance, forkOfTheForgottenOne, jarOfDragonsTeeth, hornsOfNaraga, theMoaningDiamond,
        perfectionsKey, theShieldOfTheSun, skullsoul,
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.SpellDef
import com.grimlore.app.model.SpellSchool

object CoreSpells {
    val acidArrow = SpellDef(
        id = "acid_arrow",
        name = "Acid Arrow",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("acid"),
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 round + 1 round per three levels",
        savingThrow = "none",
        spellResistance = "no",
        description = "Ranged touch attack; 2d4 acid damage, plus 2d4/round for several more rounds.",
    )

    val acidFog = SpellDef(
        id = "acid_fog",
        name = "Acid Fog",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("acid"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Fog spreads in 20-ft. radius, obscures sight, deals 2d6 acid damage/round.",
    )

    val acidSplash = SpellDef(
        id = "acid_splash",
        name = "Acid Splash",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("acid"),
        levelsByClass = mapOf("sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Ranged touch attack; 1d3 acid damage.",
    )

    val aid = SpellDef(
        id = "aid",
        name = "Aid",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "yes (harmless)",
        description = "+1 morale bonus on attack rolls and fear saves, plus temporary hit points (1d8 + caster level, max +10).",
    )

    val airWalk = SpellDef(
        id = "air_walk",
        name = "Air Walk",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("cleric" to 4, "druid" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "yes (harmless)",
        description = "Subject can tread on air as if walking on solid ground.",
    )

    val alarm = SpellDef(
        id = "alarm",
        name = "Alarm",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 1, "ranger" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Wards an area; sounds a mental or audible alarm when a creature enters.",
    )

    val alignWeapon = SpellDef(
        id = "align_weapon",
        name = "Align Weapon",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Makes a weapon chaotic, evil, good, or lawful, bypassing matching damage reduction.",
    )

    val alterSelf = SpellDef(
        id = "alter_self",
        name = "Alter Self",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Assume the form of a Small or Medium humanoid, gaining some of its abilities.",
    )

    val analyzeDweomer = SpellDef(
        id = "analyze_dweomer",
        name = "Analyze Dweomer",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none or Will negates",
        spellResistance = "no",
        description = "Learn the magical properties, functions, and active spells on an object or creature.",
    )

    val animalGrowth = SpellDef(
        id = "animal_growth",
        name = "Animal Growth",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 5, "ranger" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Target animal doubles in size, gains +8 Str, +4 Con, -2 Dex, +2 natural armor.",
    )

    val animalMessenger = SpellDef(
        id = "animal_messenger",
        name = "Animal Messenger",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "druid" to 2, "ranger" to 1),
        castingTime = "1 minute",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Compels a Tiny animal to carry a small item or note to a designated spot.",
    )

    val animalShapes = SpellDef(
        id = "animal_shapes",
        name = "Animal Shapes",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("druid" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "yes (harmless)",
        description = "As beast shape III, affecting up to one willing creature per caster level.",
    )

    val animalTrance = SpellDef(
        id = "animal_trance",
        name = "Animal Trance",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting", "sonic"),
        levelsByClass = mapOf("bard" to 2, "druid" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "concentration",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Fascinates 2d6 HD of animals/magical beasts with Int 1 or 2.",
    )

    val animateDead = SpellDef(
        id = "animate_dead",
        name = "Animate Dead",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Turns corpses into skeletons or zombies under your control (max 2 HD/caster level per casting).",
    )

    val animateObjects = SpellDef(
        id = "animate_objects",
        name = "Animate Objects",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 6, "cleric" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Animates nonmagical objects to attack a designated target.",
    )

    val animatePlants = SpellDef(
        id = "animate_plants",
        name = "Animate Plants",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level or 1 hour/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Animates plants to attack a designated target, or entangles all plants in range.",
    )

    val animateRope = SpellDef(
        id = "animate_rope",
        name = "Animate Rope",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Animates a rope-like object to coil, knot, loop, or entangle a target.",
    )

    val antilifeShell = SpellDef(
        id = "antilife_shell",
        name = "Antilife Shell",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 6, "druid" to 6),
        castingTime = "1 round",
        range = "10 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "10-ft. emanation hedges out most living creature types.",
    )

    val antimagicField = SpellDef(
        id = "antimagic_field",
        name = "Antimagic Field",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "10-ft. emanation suppresses spells, spell-like abilities, and most magic items within it.",
    )

    val antipathy = SpellDef(
        id = "antipathy",
        name = "Antipathy",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("druid" to 9, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 hour",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level (D)",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "An object or location repels a specified kind or alignment of creature.",
    )

    val antiplantShell = SpellDef(
        id = "antiplant_shell",
        name = "Antiplant Shell",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("druid" to 4),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Mobile barrier protects those within from attacks by plant creatures.",
    )

    val arcaneEye = SpellDef(
        id = "arcane_eye",
        name = "Arcane Eye",
        school = SpellSchool.DIVINATION,
        subschools = setOf("scrying"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "10 minutes",
        range = "unlimited",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Invisible magical sensor travels and sends you visual information.",
    )

    val arcaneLock = SpellDef(
        id = "arcane_lock",
        name = "Arcane Lock",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent",
        savingThrow = "none",
        spellResistance = "no",
        description = "Magically locks a door, chest, or portal; +10 DC to open or break.",
    )

    val arcaneMark = SpellDef(
        id = "arcane_mark",
        name = "Arcane Mark",
        school = SpellSchool.UNIVERSAL,
        levelsByClass = mapOf("sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent",
        savingThrow = "none",
        spellResistance = "no",
        description = "Inscribes a personal rune or mark, visible or invisible, up to six characters.",
    )

    val arcaneSight = SpellDef(
        id = "arcane_sight",
        name = "Arcane Sight",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "See magical auras within 120 feet, as detect magic without needing concentration.",
    )

    val arcaneSightGreater = SpellDef(
        id = "arcane_sight_greater",
        name = "Arcane Sight, Greater",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As arcane sight, but automatically identifies active spells on any creature or object seen.",
    )

    val astralProjection = SpellDef(
        id = "astral_projection",
        name = "Astral Projection",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "30 minutes",
        range = "touch",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Projects you and companions' astral bodies onto the Astral Plane, leaving physical bodies behind.",
    )

    val atonement = SpellDef(
        id = "atonement",
        name = "Atonement",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 5, "druid" to 5),
        castingTime = "1 hour",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Removes the burden of misdeeds; restores lost class features or spellcasting, or reverses alignment change.",
    )

    val augury = SpellDef(
        id = "augury",
        name = "Augury",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 minute",
        range = "personal",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Reveals whether a contemplated action will bring good or bad results (70%+1%/level chance).",
    )

    val awaken = SpellDef(
        id = "awaken",
        name = "Awaken",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 5),
        castingTime = "24 hours",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Awakens an animal or tree to human-like sentience.",
    )

    val balefulPolymorph = SpellDef(
        id = "baleful_polymorph",
        name = "Baleful Polymorph",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("druid" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "permanent",
        savingThrow = "Fortitude negates, Will partial",
        spellResistance = "yes",
        description = "Changes the subject into a Small or smaller animal of 1 HD or less, possibly losing its own mind.",
    )

    val bane = SpellDef(
        id = "bane",
        name = "Bane",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "50 ft.",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Enemies in a 50-ft. burst take -1 on attack rolls and -1 on saves against fear.",
    )

    val banishment = SpellDef(
        id = "banishment",
        name = "Banishment",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 6, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Forces up to 2 HD/level of extraplanar creatures out of your home plane.",
    )

    val barkskin = SpellDef(
        id = "barkskin",
        name = "Barkskin",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 2, "ranger" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "yes (harmless)",
        description = "+2 enhancement to natural armor (up to +5 at 12th level).",
    )

    val bearsEndurance = SpellDef(
        id = "bears_endurance",
        name = "Bear's Endurance",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 2, "druid" to 2, "ranger" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "+4 enhancement bonus to Constitution.",
    )

    val bearsEnduranceMass = SpellDef(
        id = "bears_endurance_mass",
        name = "Bear's Endurance, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 6, "druid" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "As bear's endurance, affecting one creature/level within 30 ft. of each other.",
    )

    val beastShapeI = SpellDef(
        id = "beast_shape_i",
        name = "Beast Shape I",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Assume the form of a Small or Medium animal, gaining some of its abilities.",
    )

    val beastShapeII = SpellDef(
        id = "beast_shape_ii",
        name = "Beast Shape II",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As beast shape I, also allowing Tiny or Large animal forms.",
    )

    val beastShapeIII = SpellDef(
        id = "beast_shape_iii",
        name = "Beast Shape III",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As beast shape II, also allowing Diminutive/Huge animal or Small/Medium magical beast forms.",
    )

    val beastShapeIV = SpellDef(
        id = "beast_shape_iv",
        name = "Beast Shape IV",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As beast shape III, also allowing Tiny/Large magical beast forms.",
    )

    val bestowCurse = SpellDef(
        id = "bestow_curse",
        name = "Bestow Curse",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Curses the subject: -6 to an ability score, or -4 on attacks/saves/checks, or 50% chance to act normally each turn.",
    )

    val binding = SpellDef(
        id = "binding",
        name = "Binding",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 minute",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Creates a magical restraint to hold a creature; six versions from chaining to permanent minimus containment.",
    )

    val blackTentacles = SpellDef(
        id = "black_tentacles",
        name = "Black Tentacles",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Field of tentacles grapples every creature in a 20-ft.-radius spread, dealing 1d6+4 damage per successful grapple.",
    )

    val bladeBarrier = SpellDef(
        id = "blade_barrier",
        name = "Blade Barrier",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("cleric" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "Reflex half or Reflex negates",
        spellResistance = "yes",
        description = "Wall of whirling blades deals 1d6/caster level (max 15d6) to anyone passing through.",
    )

    val blasphemy = SpellDef(
        id = "blasphemy",
        name = "Blasphemy",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("evil", "sonic"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 standard action",
        range = "40 ft.",
        duration = "instantaneous",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "Nonevil creatures in a 40-ft. spread are dazed, weakened, paralyzed, or killed based on HD relative to caster level.",
    )

    val bleed = SpellDef(
        id = "bleed",
        name = "Bleed",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "A stabilized dying creature resumes dying.",
    )

    val bless = SpellDef(
        id = "bless",
        name = "Bless",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1),
        castingTime = "1 standard action",
        range = "50 ft.",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "yes (harmless)",
        description = "Allies in a 50-ft. burst gain +1 morale on attack rolls and saves against fear.",
    )

    val blessWater = SpellDef(
        id = "bless_water",
        name = "Bless Water",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1),
        castingTime = "1 minute",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Turns a flask of water into holy water.",
    )

    val blessWeapon = SpellDef(
        id = "bless_weapon",
        name = "Bless Weapon",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("paladin" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Weapon bypasses evil creatures' DR/good-aligned as +1, and automatically confirms crits against evil foes.",
    )

    val blindnessDeafness = SpellDef(
        id = "blindness_deafness",
        name = "Blindness/Deafness",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("bard" to 2, "cleric" to 3, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "permanent (D)",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Blinds or deafens the subject, caster's choice.",
    )

    val blink = SpellDef(
        id = "blink",
        name = "Blink",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Flickers between Material and Ethereal Planes; 50% miss chance against physical attacks, half damage from falls/area attacks.",
    )

    val blight = SpellDef(
        id = "blight",
        name = "Blight",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("druid" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude half",
        spellResistance = "yes",
        description = "Withers a plant; plant creatures take 1d6/level damage (max 15d6).",
    )

    val blur = SpellDef(
        id = "blur",
        name = "Blur",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subject gains concealment (20% miss chance) from blurred, shifting outline.",
    )

    val breakEnchantment = SpellDef(
        id = "break_enchantment",
        name = "Break Enchantment",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 4, "cleric" to 5, "paladin" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 minute",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Frees up to one target/level from enchantments, transmutations, curses, and some petrification/polymorph effects.",
    )

    val breathOfLife = SpellDef(
        id = "breath_of_life",
        name = "Breath of Life",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless) or Will half",
        spellResistance = "yes (harmless) or yes",
        description = "Cures 5d8+1/level (max +25) damage; can restore life to a creature dead less than 1 round.",
    )

    val bullsStrength = SpellDef(
        id = "bulls_strength",
        name = "Bull's Strength",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 2, "druid" to 2, "paladin" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+4 enhancement bonus to Strength.",
    )

    val bullsStrengthMass = SpellDef(
        id = "bulls_strength_mass",
        name = "Bull's Strength, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 6, "druid" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As bull's strength, affecting one creature/level within 30 ft. of each other.",
    )

    val burningHands = SpellDef(
        id = "burning_hands",
        name = "Burning Hands",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "15 ft.",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "Cone of flame deals 1d4 fire damage/caster level (max 5d4).",
    )

    val callLightning = SpellDef(
        id = "call_lightning",
        name = "Call Lightning",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("electricity"),
        levelsByClass = mapOf("druid" to 3),
        castingTime = "1 round",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "Calls down bolts of lightning (3d6 dmg, or 3d10 outdoors in a storm) once per round, up to caster level (max 10) times.",
    )

    val callLightningStorm = SpellDef(
        id = "call_lightning_storm",
        name = "Call Lightning Storm",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("electricity"),
        levelsByClass = mapOf("druid" to 5),
        castingTime = "1 round",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "As call lightning, but 5d6 dmg per bolt (5d10 in a storm), up to 15 bolts.",
    )

    val calmAnimals = SpellDef(
        id = "calm_animals",
        name = "Calm Animals",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Soothes 2d4 + caster level HD of animals, rendering them docile.",
    )

    val calmEmotions = SpellDef(
        id = "calm_emotions",
        name = "Calm Emotions",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "concentration, up to 1 round/level (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Calms agitated creatures in a 20-ft. spread, suppressing rage, fear, and morale effects.",
    )

    val catsGrace = SpellDef(
        id = "cats_grace",
        name = "Cat's Grace",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 2, "druid" to 2, "ranger" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "+4 enhancement bonus to Dexterity.",
    )

    val catsGraceMass = SpellDef(
        id = "cats_grace_mass",
        name = "Cat's Grace, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 6, "druid" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "As cat's grace, affecting one creature/level within 30 ft. of each other.",
    )

    val causeFear = SpellDef(
        id = "cause_fear",
        name = "Cause Fear",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("bard" to 1, "cleric" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1d4 rounds or 1 round",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "Target of 5 HD or less becomes frightened (or shaken on a successful save).",
    )

    val chainLightning = SpellDef(
        id = "chain_lightning",
        name = "Chain Lightning",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("electricity"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "1d6/level (max 20d6) electricity to primary target, arcing to one secondary target/level.",
    )

    val changestaff = SpellDef(
        id = "changestaff",
        name = "Changestaff",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 7),
        castingTime = "1 round",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Turns a prepared quarterstaff into a Huge treant-like creature that defends you.",
    )

    val chaosHammer = SpellDef(
        id = "chaos_hammer",
        name = "Chaos Hammer",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("chaotic"),
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous (1d6 rounds)",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "Damages and slows lawful creatures in a 20-ft. burst; half damage to others.",
    )

    val charmAnimal = SpellDef(
        id = "charm_animal",
        name = "Charm Animal",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("charm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As charm person, but affects an animal.",
    )

    val charmMonster = SpellDef(
        id = "charm_monster",
        name = "Charm Monster",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("charm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As charm person, but not restricted by creature type or size.",
    )

    val charmMonsterMass = SpellDef(
        id = "charm_monster_mass",
        name = "Charm Monster, Mass",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("charm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As charm monster, affecting creatures with combined HD up to twice your level.",
    )

    val charmPerson = SpellDef(
        id = "charm_person",
        name = "Charm Person",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("charm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Makes a humanoid regard you as a trusted friend and ally.",
    )

    val chillMetal = SpellDef(
        id = "chill_metal",
        name = "Chill Metal",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("druid" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "7 rounds",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Metal equipment becomes cold, dealing damage to those wearing/wielding it each round.",
    )

    val chillTouch = SpellDef(
        id = "chill_touch",
        name = "Chill Touch",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude partial or Will negates",
        spellResistance = "yes",
        description = "Touch attack (up to 1/level) deals 1d6 damage + 1 Str damage; undead flee in fear instead.",
    )

    val circleOfDeath = SpellDef(
        id = "circle_of_death",
        name = "Circle of Death",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Kills 1d4 HD of living creatures per caster level (max 20d4); none over 9 HD affected.",
    )

    val clairaudienceClairvoyance = SpellDef(
        id = "clairaudience_clairvoyance",
        name = "Clairaudience/Clairvoyance",
        school = SpellSchool.DIVINATION,
        subschools = setOf("scrying"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "10 minutes",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Invisible sensor lets you hear or see a known location remotely.",
    )

    val clenchedFist = SpellDef(
        id = "clenched_fist",
        name = "Clenched Fist",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As interposing hand, but the floating hand can also attack, dealing 1d8+11 and possibly stunning.",
    )

    val cloakOfChaos = SpellDef(
        id = "cloak_of_chaos",
        name = "Cloak of Chaos",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("chaotic"),
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "1 standard action",
        range = "20 ft.",
        duration = "1 round/level (D)",
        savingThrow = "see text",
        spellResistance = "yes (harmless)",
        description = "+4 deflection/+4 resistance, SR 25 vs lawful spells, and confuses lawful attackers.",
    )

    val clone = SpellDef(
        id = "clone",
        name = "Clone",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "0 ft.",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Grows a duplicate body that receives the original's soul if it dies (2d4 months to grow).",
    )

    val cloudkill = SpellDef(
        id = "cloudkill",
        name = "Cloudkill",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Fortitude partial",
        spellResistance = "no",
        description = "Poisonous fog kills creatures of 3 HD or less outright; damages Con of stronger creatures.",
    )

    val colorSpray = SpellDef(
        id = "color_spray",
        name = "Color Spray",
        school = SpellSchool.ILLUSION,
        subschools = setOf("pattern"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "15 ft.",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Cone stuns, blinds, or knocks unconscious based on target HD.",
    )

    val command = SpellDef(
        id = "command",
        name = "Command",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("language-dependent", "mind-affecting"),
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Gives a single command (approach, drop, fall, flee, or halt) which the subject obeys.",
    )

    val commandGreater = SpellDef(
        id = "command_greater",
        name = "Command, Greater",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("language-dependent", "mind-affecting"),
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As command, affecting one creature/level for the full duration.",
    )

    val commandPlants = SpellDef(
        id = "command_plants",
        name = "Command Plants",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 4, "ranger" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Gives a degree of control over up to 2 HD/level of plant creatures.",
    )

    val commandUndead = SpellDef(
        id = "command_undead",
        name = "Command Undead",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Gives a degree of control over an undead creature.",
    )

    val commune = SpellDef(
        id = "commune",
        name = "Commune",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "10 minutes",
        range = "personal",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Contact your deity for one yes/no answer per caster level.",
    )

    val communeWithNature = SpellDef(
        id = "commune_with_nature",
        name = "Commune with Nature",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("druid" to 5, "ranger" to 4),
        castingTime = "10 minutes",
        range = "personal",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Gain knowledge of up to 3 facts about the surrounding natural terrain.",
    )

    val comprehendLanguages = SpellDef(
        id = "comprehend_languages",
        name = "Comprehend Languages",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 1, "cleric" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Understand spoken words and read otherwise incomprehensible writing.",
    )

    val coneOfCold = SpellDef(
        id = "cone_of_cold",
        name = "Cone of Cold",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "Cone deals 1d6 cold damage/caster level (max 15d6).",
    )

    val confusion = SpellDef(
        id = "confusion",
        name = "Confusion",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Targets in a 15-ft. burst act randomly each round: normal, babble, self-harm, or attack nearest.",
    )

    val confusionLesser = SpellDef(
        id = "confusion_lesser",
        name = "Confusion, Lesser",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Single creature becomes confused for 1 round.",
    )

    val consecrate = SpellDef(
        id = "consecrate",
        name = "Consecrate",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Blesses an area: +3 to positive channel energy DCs, -1 penalty to undead within.",
    )

    val contactOtherPlane = SpellDef(
        id = "contact_other_plane",
        name = "Contact Other Plane",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "personal",
        duration = "concentration",
        savingThrow = "none",
        spellResistance = "no",
        description = "Send your mind to another plane to ask one question per two caster levels, risking Int/Cha loss.",
    )

    val contagion = SpellDef(
        id = "contagion",
        name = "Contagion",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 3, "druid" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Subject immediately contracts a disease of your choice.",
    )

    val contingency = SpellDef(
        id = "contingency",
        name = "Contingency",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "at least 10 minutes",
        range = "personal",
        duration = "1 day/level (D) or until discharged",
        savingThrow = "none",
        spellResistance = "no",
        description = "Places a companion spell (max level = 1/3 caster level) that triggers under a stated condition.",
    )

    val continualFlame = SpellDef(
        id = "continual_flame",
        name = "Continual Flame",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("cleric" to 3, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent",
        savingThrow = "none",
        spellResistance = "no",
        description = "Torch-brightness flame springs from a touched object, giving no heat.",
    )

    val controlPlants = SpellDef(
        id = "control_plants",
        name = "Control Plants",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "no",
        description = "Controls the actions of up to 2 HD/level of plant creatures.",
    )

    val controlUndead = SpellDef(
        id = "control_undead",
        name = "Control Undead",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Controls the actions of up to 2 HD/level of undead creatures.",
    )

    val controlWater = SpellDef(
        id = "control_water",
        name = "Control Water",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("water"),
        levelsByClass = mapOf("cleric" to 4, "druid" to 4, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Raises or lowers water level in the area by up to 2 ft./caster level.",
    )

    val controlWeather = SpellDef(
        id = "control_weather",
        name = "Control Weather",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 7, "druid" to 7, "sorcerer" to 7, "wizard" to 7),
        castingTime = "10 minutes",
        range = "2 miles",
        duration = "4d12 hours",
        savingThrow = "none",
        spellResistance = "no",
        description = "Changes the weather in a 2-mile radius, appropriate to the season.",
    )

    val controlWinds = SpellDef(
        id = "control_winds",
        name = "Control Winds",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("druid" to 5),
        castingTime = "1 standard action",
        range = "40 ft./level",
        duration = "10 min./level",
        savingThrow = "Fortitude negates",
        spellResistance = "no",
        description = "Alters wind direction and strength in the area.",
    )

    val createFoodAndWater = SpellDef(
        id = "create_food_and_water",
        name = "Create Food and Water",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "24 hours",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates food and water for three humans or one horse per level.",
    )

    val createGreaterUndead = SpellDef(
        id = "create_greater_undead",
        name = "Create Greater Undead",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 hour",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "As create undead, but shadows/wraiths/spectres/devourers depending on caster level.",
    )

    val createUndead = SpellDef(
        id = "create_undead",
        name = "Create Undead",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 hour",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Infuses a corpse with negative energy to create a ghoul, ghast, mummy, or mohrg.",
    )

    val createWater = SpellDef(
        id = "create_water",
        name = "Create Water",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("water"),
        levelsByClass = mapOf("cleric" to 0, "druid" to 0, "paladin" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates up to 2 gallons of drinkable water per caster level.",
    )

    val creepingDoom = SpellDef(
        id = "creeping_doom",
        name = "Creeping Doom",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)/100 ft.",
        duration = "1 round/level",
        savingThrow = "Fortitude partial",
        spellResistance = "no",
        description = "Summons four directable swarms of insects, each dealing 4d6 damage.",
    )

    val crushingDespair = SpellDef(
        id = "crushing_despair",
        name = "Crushing Despair",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "30 ft.",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Cone imposes -2 on attacks, saves, checks, and damage rolls.",
    )

    val crushingHand = SpellDef(
        id = "crushing_hand",
        name = "Crushing Hand",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As interposing hand, but can also grapple a foe for 2d6+12 damage per successful check.",
    )

    val cureLightWounds = SpellDef(
        id = "cure_light_wounds",
        name = "Cure Light Wounds",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 1, "cleric" to 1, "druid" to 1, "paladin" to 1, "ranger" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "Cures 1d8 damage + 1/caster level (max +5); deals damage instead to undead.",
    )

    val cureLightWoundsMass = SpellDef(
        id = "cure_light_wounds_mass",
        name = "Cure Light Wounds, Mass",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 5, "cleric" to 5, "druid" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "Cures 1d8 damage + 1/caster level (max +25) to one creature/level.",
    )

    val cureModerateWounds = SpellDef(
        id = "cure_moderate_wounds",
        name = "Cure Moderate Wounds",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "druid" to 3, "paladin" to 3, "ranger" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "As cure light wounds, but cures 2d8 damage + 1/caster level (max +10).",
    )

    val cureModerateWoundsMass = SpellDef(
        id = "cure_moderate_wounds_mass",
        name = "Cure Moderate Wounds, Mass",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 6, "cleric" to 6, "druid" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "As mass cure light wounds, but cures 2d8 damage + 1/caster level (max +30).",
    )

    val cureSeriousWounds = SpellDef(
        id = "cure_serious_wounds",
        name = "Cure Serious Wounds",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 3, "cleric" to 3, "druid" to 4, "paladin" to 4, "ranger" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "As cure light wounds, but cures 3d8 damage + 1/caster level (max +15).",
    )

    val cureSeriousWoundsMass = SpellDef(
        id = "cure_serious_wounds_mass",
        name = "Cure Serious Wounds, Mass",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 7, "druid" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "As mass cure light wounds, but cures 3d8 damage + 1/caster level (max +35).",
    )

    val cureCriticalWounds = SpellDef(
        id = "cure_critical_wounds",
        name = "Cure Critical Wounds",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 4, "cleric" to 4, "druid" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "As cure light wounds, but cures 4d8 damage + 1/caster level (max +20).",
    )

    val cureCriticalWoundsMass = SpellDef(
        id = "cure_critical_wounds_mass",
        name = "Cure Critical Wounds, Mass",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 8, "druid" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half (harmless)",
        spellResistance = "yes (harmless)",
        description = "As mass cure light wounds, but cures 4d8 damage + 1/caster level (max +40).",
    )

    val curseWater = SpellDef(
        id = "curse_water",
        name = "Curse Water",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 minute",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Turns a flask of water into unholy water.",
    )

    val dancingLights = SpellDef(
        id = "dancing_lights",
        name = "Dancing Lights",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 minute (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates up to four lights, or a glowing humanoid shape, that you can move.",
    )

    val darkness = SpellDef(
        id = "darkness",
        name = "Darkness",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("darkness"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Object radiates darkness in a 20-ft. radius, dropping light level by one step.",
    )

    val darkvision = SpellDef(
        id = "darkvision",
        name = "Darkvision",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("ranger" to 3, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subject sees 60 ft. in total darkness (black and white).",
    )

    val daylight = SpellDef(
        id = "daylight",
        name = "Daylight",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("bard" to 3, "cleric" to 3, "druid" to 3, "paladin" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Object sheds bright light in a 60-ft. radius.",
    )

    val daze = SpellDef(
        id = "daze",
        name = "Daze",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Humanoid of 4 HD or less takes no actions for 1 round.",
    )

    val dazeMonster = SpellDef(
        id = "daze_monster",
        name = "Daze Monster",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As daze, affecting any living creature of 6 HD or less.",
    )

    val deathKnell = SpellDef(
        id = "death_knell",
        name = "Death Knell",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death", "evil"),
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous/10 min. per HD of subject",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Slays a dying creature to gain a caster-level and Str bonus.",
    )

    val deathWard = SpellDef(
        id = "death_ward",
        name = "Death Ward",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 4, "druid" to 5, "paladin" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+4 morale vs. death effects; immune to energy drain and negative energy effects.",
    )

    val deathwatch = SpellDef(
        id = "deathwatch",
        name = "Deathwatch",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "30 ft.",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Reveals whether nearby creatures are dead, fragile, healthy, undead, or neither alive nor dead.",
    )

    val deepSlumber = SpellDef(
        id = "deep_slumber",
        name = "Deep Slumber",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As sleep, but affects up to 10 HD of targets.",
    )

    val deeperDarkness = SpellDef(
        id = "deeper_darkness",
        name = "Deeper Darkness",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("darkness"),
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As darkness, but 60-ft. radius and lowers light two steps; blocks even darkvision.",
    )

    val delayPoison = SpellDef(
        id = "delay_poison",
        name = "Delay Poison",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "druid" to 2, "paladin" to 2, "ranger" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subject is temporarily immune to poison.",
    )

    val delayedBlastFireball = SpellDef(
        id = "delayed_blast_fireball",
        name = "Delayed Blast Fireball",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "5 rounds or less",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "As fireball, but 1d6/level (max 20d6) and detonation can be delayed up to 5 rounds.",
    )

    val demand = SpellDef(
        id = "demand",
        name = "Demand",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "unlimited",
        duration = "see text",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "As sending, plus a suggestion the subject does its best to carry out.",
    )

    val desecrate = SpellDef(
        id = "desecrate",
        name = "Desecrate",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Imbues an area with negative energy, empowering undead within.",
    )

    val destruction = SpellDef(
        id = "destruction",
        name = "Destruction",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Fortitude partial",
        spellResistance = "yes",
        description = "Deals 10 damage/caster level, consuming the remains if it kills; 10d6 on a successful save.",
    )

    val detectAnimalsOrPlants = SpellDef(
        id = "detect_animals_or_plants",
        name = "Detect Animals or Plants",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration, up to 10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Detects a chosen kind of animal or plant in a cone, revealing presence, number, and condition.",
    )

    val detectChaos = SpellDef(
        id = "detect_chaos",
        name = "Detect Chaos",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As detect evil, but detects chaotic auras.",
    )

    val detectEvil = SpellDef(
        id = "detect_evil",
        name = "Detect Evil",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Senses the presence and strength of evil auras in a cone.",
    )

    val detectGood = SpellDef(
        id = "detect_good",
        name = "Detect Good",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As detect evil, but detects good auras.",
    )

    val detectLaw = SpellDef(
        id = "detect_law",
        name = "Detect Law",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As detect evil, but detects lawful auras.",
    )

    val detectMagic = SpellDef(
        id = "detect_magic",
        name = "Detect Magic",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 0, "cleric" to 0, "druid" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Detects magical auras in a cone, revealing number, strength, and school with study.",
    )

    val detectPoison = SpellDef(
        id = "detect_poison",
        name = "Detect Poison",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 0, "druid" to 0, "paladin" to 1, "ranger" to 1, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Determines whether a creature, object, or area is poisoned or poisonous.",
    )

    val detectScrying = SpellDef(
        id = "detect_scrying",
        name = "Detect Scrying",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "40 ft.",
        duration = "24 hours",
        savingThrow = "none",
        spellResistance = "no",
        description = "Alerts you to scrying attempts against you within the area.",
    )

    val detectSecretDoors = SpellDef(
        id = "detect_secret_doors",
        name = "Detect Secret Doors",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Cone-shaped emanation detects secret doors, compartments, and caches.",
    )

    val detectSnaresAndPits = SpellDef(
        id = "detect_snares_and_pits",
        name = "Detect Snares and Pits",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Cone-shaped emanation detects simple pits, deadfalls, snares, and natural-material mechanical traps.",
    )

    val detectThoughts = SpellDef(
        id = "detect_thoughts",
        name = "Detect Thoughts",
        school = SpellSchool.DIVINATION,
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 1 min./level (D)",
        savingThrow = "Will negates, see text",
        spellResistance = "no",
        description = "Cone-shaped emanation detects surface thoughts of creatures in the area.",
    )

    val detectUndead = SpellDef(
        id = "detect_undead",
        name = "Detect Undead",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "concentration, up to 1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Cone-shaped emanation reveals presence and aura strength of undead in the area.",
    )

    val dictum = SpellDef(
        id = "dictum",
        name = "Dictum",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("lawful", "sonic"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 standard action",
        range = "40 ft.",
        duration = "instantaneous",
        savingThrow = "none or Will negates; see text",
        spellResistance = "yes",
        description = "Nonlawful creatures in a 40-ft.-radius spread suffer deafness, staggering, paralysis, or death based on HD relative to caster level.",
    )

    val dimensionDoor = SpellDef(
        id = "dimension_door",
        name = "Dimension Door",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "none and Will negates (object)",
        spellResistance = "no and yes (object)",
        description = "Instantly teleports you and touched willing creatures/objects to a spot within range.",
    )

    val dimensionalAnchor = SpellDef(
        id = "dimensional_anchor",
        name = "Dimensional Anchor",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "yes (object)",
        description = "Ray blocks the target's extradimensional travel (teleport, plane shift, dimension door, etc.) for the duration.",
    )

    val dimensionalLock = SpellDef(
        id = "dimensional_lock",
        name = "Dimensional Lock",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 day/level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "20-ft.-radius emanation blocks all extradimensional travel into or out of the area.",
    )

    val diminishPlants = SpellDef(
        id = "diminish_plants",
        name = "Diminish Plants",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 3, "ranger" to 3),
        castingTime = "1 standard action",
        range = "see text",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Shrinks/prunes vegetation in a large area, or stunts productivity of plants within 1/2 mile for a year.",
    )

    val discernLies = SpellDef(
        id = "discern_lies",
        name = "Discern Lies",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 4, "paladin" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "concentration, up to 1 round/level",
        savingThrow = "Will negates",
        spellResistance = "no",
        description = "Reveals when a concentrated-upon target knowingly speaks a lie, one target per round.",
    )

    val discernLocation = SpellDef(
        id = "discern_location",
        name = "Discern Location",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "unlimited",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Reveals the exact location of a known creature or touched-once object, bypassing scrying protection.",
    )

    val disguiseSelf = SpellDef(
        id = "disguise_self",
        name = "Disguise Self",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Changes your apparent appearance, including gear; grants +10 to Disguise checks.",
    )

    val disintegrate = SpellDef(
        id = "disintegrate",
        name = "Disintegrate",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Fortitude partial (object)",
        spellResistance = "yes",
        description = "Ranged touch ray deals 2d6/caster level (max 40d6) damage; reduces target to 0 hp disintegrates it entirely.",
    )

    val dismissal = SpellDef(
        id = "dismissal",
        name = "Dismissal",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Forces one extraplanar creature back to its home plane on a failed Will save.",
    )

    val dispelChaos = SpellDef(
        id = "dispel_chaos",
        name = "Dispel Chaos",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("lawful"),
        levelsByClass = mapOf("cleric" to 5, "paladin" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level or until discharged",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "As dispel evil, but grants a bonus vs. chaotic creatures and dispels chaotic effects instead.",
    )

    val dispelEvil = SpellDef(
        id = "dispel_evil",
        name = "Dispel Evil",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 5, "paladin" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level or until discharged, whichever comes first",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "+4 deflection AC vs. evil; touch attack can banish an evil outsider or dispel one evil/enchantment spell.",
    )

    val dispelGood = SpellDef(
        id = "dispel_good",
        name = "Dispel Good",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level or until discharged",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "As dispel evil, but affects good creatures and spells instead.",
    )

    val dispelLaw = SpellDef(
        id = "dispel_law",
        name = "Dispel Law",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("chaotic"),
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level or until discharged",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "As dispel evil, but affects lawful creatures and spells instead.",
    )

    val dispelMagic = SpellDef(
        id = "dispel_magic",
        name = "Dispel Magic",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 3, "cleric" to 3, "druid" to 4, "paladin" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Targeted dispel check (1d20+CL vs. DC 11+spell's CL) ends one spell on a target, or counterspells.",
    )

    val dispelMagicGreater = SpellDef(
        id = "dispel_magic_greater",
        name = "Dispel Magic, Greater",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 5, "cleric" to 6, "druid" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "As dispel magic, but can dispel multiple spells (1 per 4 CL) and can target a 20-ft.-radius burst.",
    )

    val displacement = SpellDef(
        id = "displacement",
        name = "Displacement",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subject appears 2 ft. from its true location, granting 50% miss chance; true seeing negates.",
    )

    val disruptUndead = SpellDef(
        id = "disrupt_undead",
        name = "Disrupt Undead",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Ranged touch ray of positive energy deals 1d6 damage to an undead creature.",
    )

    val disruptingWeapon = SpellDef(
        id = "disrupting_weapon",
        name = "Disrupting Weapon",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level",
        savingThrow = "Will negates (harmless, object); see text",
        spellResistance = "yes (harmless, object)",
        description = "Melee weapon destroys undead with HD ≤ caster level that fail a Will save when struck.",
    )

    val divination = SpellDef(
        id = "divination",
        name = "Divination",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "10 minutes",
        range = "personal",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "As augury but more powerful; provides advice about a specific goal or event within the next week, 70%+1%/CL accuracy (max 90%).",
    )

    val divineFavor = SpellDef(
        id = "divine_favor",
        name = "Divine Favor",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 minute",
        savingThrow = "none",
        spellResistance = "no",
        description = "+1 luck bonus on attack and weapon damage rolls per three caster levels (max +3).",
    )

    val divinePower = SpellDef(
        id = "divine_power",
        name = "Divine Power",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "+1 luck bonus (max +6) to attack, weapon damage, and Str checks; 1 temp hp/CL; extra attack on full-attack.",
    )

    val dominateAnimal = SpellDef(
        id = "dominate_animal",
        name = "Dominate Animal",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("druid" to 3),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Establishes telepathic control over an animal, directing it with simple commands.",
    )

    val dominateMonster = SpellDef(
        id = "dominate_monster",
        name = "Dominate Monster",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As dominate person, but not restricted to humanoids.",
    )

    val dominatePerson = SpellDef(
        id = "dominate_person",
        name = "Dominate Person",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Establishes telepathic control over a humanoid; commands persist until changed, new save each day if not concentrated on.",
    )

    val doom = SpellDef(
        id = "doom",
        name = "Doom",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Target becomes shaken for the duration.",
    )

    val dream = SpellDef(
        id = "dream",
        name = "Dream",
        school = SpellSchool.ILLUSION,
        subschools = setOf("phantasm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 minute",
        range = "unlimited",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Sends a one-way message via a messenger who appears in the recipient's dream.",
    )

    val eaglesSplendor = SpellDef(
        id = "eagles_splendor",
        name = "Eagle's Splendor",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "paladin" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+4 enhancement bonus to Charisma.",
    )

    val eaglesSplendorMass = SpellDef(
        id = "eagles_splendor_mass",
        name = "Eagle's Splendor, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 6, "cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As eagle's splendor, affecting one creature/level, no two more than 30 ft. apart.",
    )

    val earthquake = SpellDef(
        id = "earthquake",
        name = "Earthquake",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("cleric" to 8, "druid" to 8),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 round",
        savingThrow = "see text",
        spellResistance = "no",
        description = "80-ft.-radius tremor knocks down creatures, collapses structures, and opens fissures; effect varies by terrain.",
    )

    val elementalBodyI = SpellDef(
        id = "elemental_body_i",
        name = "Elemental Body I",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Assume the form of a Small air, earth, fire, or water elemental, gaining its movement and resistances.",
    )

    val elementalBodyII = SpellDef(
        id = "elemental_body_ii",
        name = "Elemental Body II",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As elemental body I, also allowing a Medium elemental form with greater ability bonuses.",
    )

    val elementalBodyIII = SpellDef(
        id = "elemental_body_iii",
        name = "Elemental Body III",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As elemental body II, also allowing a Large elemental form; immune to bleed, critical hits, and sneak attacks.",
    )

    val elementalBodyIV = SpellDef(
        id = "elemental_body_iv",
        name = "Elemental Body IV",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As elemental body III, also allowing a Huge elemental form; gains DR 5/-.",
    )

    val elementalSwarm = SpellDef(
        id = "elemental_swarm",
        name = "Elemental Swarm",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 9),
        castingTime = "10 minutes",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons waves of elementals (Large, then Huge, then one greater) from a chosen element to serve you.",
    )

    val endureElements = SpellDef(
        id = "endure_elements",
        name = "Endure Elements",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 1, "druid" to 1, "paladin" to 1, "ranger" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "24 hours",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Protects the subject from harm in extreme hot or cold environments (-50 to 140°F).",
    )

    val energyDrain = SpellDef(
        id = "energy_drain",
        name = "Energy Drain",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Fortitude partial; see text",
        spellResistance = "yes",
        description = "As enervation, but the target gains 2d4 temporary negative levels that can become permanent.",
    )

    val enervation = SpellDef(
        id = "enervation",
        name = "Enervation",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Ranged touch ray of negative energy inflicts 1d4 temporary negative levels.",
    )

    val enlargePerson = SpellDef(
        id = "enlarge_person",
        name = "Enlarge Person",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Doubles a humanoid's height, increases size category; +2 Str, -2 Dex, -1 attack/AC.",
    )

    val enlargePersonMass = SpellDef(
        id = "enlarge_person_mass",
        name = "Enlarge Person, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "As enlarge person, affecting one humanoid/level, no two more than 30 ft. apart.",
    )

    val entangle = SpellDef(
        id = "entangle",
        name = "Entangle",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "Reflex partial; see text",
        spellResistance = "no",
        description = "Plants in a 40-ft.-radius spread entangle creatures failing a Reflex save; area is difficult terrain.",
    )

    val enthrall = SpellDef(
        id = "enthrall",
        name = "Enthrall",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("charm"),
        descriptors = setOf("language dependent", "mind-affecting", "sonic"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2),
        castingTime = "1 round",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 hour or less",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Holds an audience's undivided, friendly attention with a speech or song for up to 1 hour.",
    )

    val entropicShield = SpellDef(
        id = "entropic_shield",
        name = "Entropic Shield",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Grants a 20% miss chance against incoming ranged attacks requiring an attack roll.",
    )

    val erase = SpellDef(
        id = "erase",
        name = "Erase",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Removes magical or mundane writing from a scroll or one to two pages; may trigger trapped writings on failure.",
    )

    val etherealJaunt = SpellDef(
        id = "ethereal_jaunt",
        name = "Ethereal Jaunt",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 7, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "You and your gear become ethereal, able to move through solid objects, for the duration.",
    )

    val etherealness = SpellDef(
        id = "etherealness",
        name = "Etherealness",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "touch; see text",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As ethereal jaunt, but brings one willing creature per three caster levels along to the Ethereal Plane.",
    )

    val expeditiousRetreat = SpellDef(
        id = "expeditious_retreat",
        name = "Expeditious Retreat",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Increases your base land speed by 30 feet.",
    )

    val explosiveRunes = SpellDef(
        id = "explosive_runes",
        name = "Explosive Runes",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent until discharged (D)",
        savingThrow = "see text",
        spellResistance = "yes",
        description = "Runes on a written object detonate for 6d6 force damage to the reader when read by anyone but you or your designees.",
    )

    val eyebite = SpellDef(
        id = "eyebite",
        name = "Eyebite",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Inflicts sickened, panicked, and/or comatose on a target based on its HD; one target per round.",
    )

    val fabricate = SpellDef(
        id = "fabricate",
        name = "Fabricate",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "see text",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Converts raw material into a finished product of the same material, up to 10 cu. ft./level.",
    )

    val faerieFire = SpellDef(
        id = "faerie_fire",
        name = "Faerie Fire",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("druid" to 1),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Outlines creatures/objects in light, negating concealment/blur/invisibility benefits and imposing -20 Stealth.",
    )

    val falseLife = SpellDef(
        id = "false_life",
        name = "False Life",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 hour/level or until discharged; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Grants temporary hit points equal to 1d10 + 1/caster level (max +10).",
    )

    val falseVision = SpellDef(
        id = "false_vision",
        name = "False Vision",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Scrying attempts into the area see a false image of your choosing instead of the truth.",
    )

    val fear = SpellDef(
        id = "fear",
        name = "Fear",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "30 ft.",
        duration = "1 round/level or 1 round; see text",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "Cone causes living creatures to become panicked, or shaken on a successful save.",
    )

    val featherFall = SpellDef(
        id = "feather_fall",
        name = "Feather Fall",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 immediate action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "until landing or 1 round/level",
        savingThrow = "Will negates (harmless) or Will negates (object)",
        spellResistance = "yes (object)",
        description = "Slows the fall of targeted creatures/objects to 60 ft./round, negating fall damage.",
    )

    val feeblemind = SpellDef(
        id = "feeblemind",
        name = "Feeblemind",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Drops target's Int and Cha to 1 permanently, until heal, limited wish, miracle, or wish removes it.",
    )

    val findThePath = SpellDef(
        id = "find_the_path",
        name = "Find the Path",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 6, "cleric" to 6, "druid" to 6),
        castingTime = "3 rounds",
        range = "personal or touch",
        duration = "10 min./level",
        savingThrow = "none or Will negates (harmless)",
        spellResistance = "no or yes (harmless)",
        description = "Reveals the shortest, most direct route to a prominent destination on the same plane.",
    )

    val findTraps = SpellDef(
        id = "find_traps",
        name = "Find Traps",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Grants an insight bonus of 1/2 caster level (max +10) on Perception checks to find traps.",
    )

    val fingerOfDeath = SpellDef(
        id = "finger_of_death",
        name = "Finger of Death",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death"),
        levelsByClass = mapOf("druid" to 8, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Fortitude partial",
        spellResistance = "yes",
        description = "Deals 10 damage/caster level, or 3d6+1/level on a successful Fortitude save.",
    )

    val fireSeeds = SpellDef(
        id = "fire_seeds",
        name = "Fire Seeds",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 6),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level or until used",
        savingThrow = "none or Reflex half; see text",
        spellResistance = "no",
        description = "Turns acorns into thrown fire grenades or holly berries into remote-detonated fire bombs.",
    )

    val fireShield = SpellDef(
        id = "fire_shield",
        name = "Fire Shield",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire", "cold"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Wreathes you in cool or warm flame, damaging melee attackers 1d6+1/level and halving fire or cold damage to you.",
    )

    val fireStorm = SpellDef(
        id = "fire_storm",
        name = "Fire Storm",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("cleric" to 8, "druid" to 7),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "Deals 1d6 fire damage/caster level (max 20d6) across two 10-ft. cubes/level; failed save ignites the target for 4d6/round.",
    )

    val fireTrap = SpellDef(
        id = "fire_trap",
        name = "Fire Trap",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 2, "sorcerer" to 4, "wizard" to 4),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent until discharged (D)",
        savingThrow = "Reflex half; see text",
        spellResistance = "yes",
        description = "Wards an openable object; opening it by an unauthorized creature triggers a 5-ft.-radius fire burst dealing 1d4+1/level (max +20).",
    )

    val fireball = SpellDef(
        id = "fireball",
        name = "Fireball",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "20-ft.-radius burst deals 1d6 fire damage per caster level (max 10d6).",
    )

    val flameArrow = SpellDef(
        id = "flame_arrow",
        name = "Flame Arrow",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Up to 50 pieces of ammunition each deal an extra 1d6 fire damage.",
    )

    val flameBlade = SpellDef(
        id = "flame_blade",
        name = "Flame Blade",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 2),
        castingTime = "1 standard action",
        range = "0 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Creates a scimitar-like beam of fire dealing 1d8 + 1/two caster levels (max +10) fire damage on melee touch attacks.",
    )

    val flameStrike = SpellDef(
        id = "flame_strike",
        name = "Flame Strike",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("cleric" to 5, "druid" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "Column of divine fire deals 1d6/caster level (max 15d6), half fire and half untyped divine damage.",
    )

    val flamingSphere = SpellDef(
        id = "flaming_sphere",
        name = "Flaming Sphere",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "Reflex negates",
        spellResistance = "yes",
        description = "A rolling burning sphere moves 30 ft./round, dealing 3d6 fire damage to creatures it strikes.",
    )

    val flare = SpellDef(
        id = "flare",
        name = "Flare",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("bard" to 0, "druid" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Burst of light dazzles a single creature for 1 minute.",
    )

    val fleshToStone = SpellDef(
        id = "flesh_to_stone",
        name = "Flesh to Stone",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Turns a fleshy creature and its gear into a mindless, inert statue.",
    )

    val floatingDisk = SpellDef(
        id = "floating_disk",
        name = "Floating Disk",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates a 3-ft. disk of force that follows you, carrying up to 100 lbs./caster level.",
    )

    val fly = SpellDef(
        id = "fly",
        name = "Fly",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subject flies at 60 ft. (40 ft. in medium/heavy armor or load) with good maneuverability.",
    )

    val fogCloud = SpellDef(
        id = "fog_cloud",
        name = "Fog Cloud",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("druid" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Fog spreads in a 20-ft. radius, obscuring sight beyond 5 ft.; disperses in wind and does not work underwater.",
    )

    val forbiddance = SpellDef(
        id = "forbiddance",
        name = "Forbiddance",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 6),
        castingTime = "6 rounds",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "permanent",
        savingThrow = "see text",
        spellResistance = "yes",
        description = "Seals a 60-ft. cube/level against planar travel; damages creatures of differing alignment that enter.",
    )

    val forcecage = SpellDef(
        id = "forcecage",
        name = "Forcecage",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "Reflex negates",
        spellResistance = "no",
        description = "Creates a 20-ft. barred cage or 10-ft. windowless cell of force that traps creatures inside.",
    )

    val forcefulHand = SpellDef(
        id = "forceful_hand",
        name = "Forceful Hand",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As interposing hand, but also bull rushes a chosen opponent away from you each round.",
    )

    val foresight = SpellDef(
        id = "foresight",
        name = "Foresight",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("druid" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "personal or touch",
        duration = "10 min./level",
        savingThrow = "none or Will negates (harmless)",
        spellResistance = "no or yes (harmless)",
        description = "Grants warnings of impending danger; you are never surprised or flat-footed and gain +2 insight to AC and Reflex saves.",
    )

    val formOfTheDragonI = SpellDef(
        id = "form_of_the_dragon_i",
        name = "Form of the Dragon I",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "see below",
        spellResistance = "no",
        description = "Assume a Medium dragon form gaining Str/Con bonuses, natural armor, flight, darkvision, natural attacks, and a once-per-casting breath weapon.",
    )

    val formOfTheDragonII = SpellDef(
        id = "form_of_the_dragon_ii",
        name = "Form of the Dragon II",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "see below",
        spellResistance = "no",
        description = "As form of the dragon I, allowing a Large dragon form with greater bonuses, DR 5/magic, and a twice-per-casting breath weapon.",
    )

    val formOfTheDragonIII = SpellDef(
        id = "form_of_the_dragon_iii",
        name = "Form of the Dragon III",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "see below",
        spellResistance = "no",
        description = "As form of the dragon II, allowing a Huge dragon form, DR 10/magic, frightful presence, elemental immunity, and unlimited breath weapon uses.",
    )

    val foxsCunning = SpellDef(
        id = "foxs_cunning",
        name = "Fox's Cunning",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "+4 enhancement bonus to Intelligence.",
    )

    val foxsCunningMass = SpellDef(
        id = "foxs_cunning_mass",
        name = "Fox's Cunning, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "As fox's cunning, affecting one creature/level, no two more than 30 ft. apart.",
    )

    val freedom = SpellDef(
        id = "freedom",
        name = "Freedom",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels) or see text",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "Frees the subject from movement-restricting effects such as paralysis, petrification, imprisonment, maze, and web.",
    )

    val freedomOfMovement = SpellDef(
        id = "freedom_of_movement",
        name = "Freedom of Movement",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 4, "cleric" to 4, "druid" to 4, "ranger" to 4),
        castingTime = "1 standard action",
        range = "personal or touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subject moves and attacks normally despite paralysis, grapples, webs, or being underwater.",
    )

    val freezingSphere = SpellDef(
        id = "freezing_sphere",
        name = "Freezing Sphere",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous or 1 round/level; see text",
        savingThrow = "Reflex half; see text",
        spellResistance = "yes",
        description = "40-ft.-radius burst deals 1d6 cold damage/caster level (max 15d6); can instead freeze a body of water.",
    )

    val gaseousForm = SpellDef(
        id = "gaseous_form",
        name = "Gaseous Form",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "2 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Subject becomes insubstantial and misty, gaining DR 10/magic, immunity to poison/sneak attack/crits, and a 10-ft. fly speed.",
    )

    val gate = SpellDef(
        id = "gate",
        name = "Gate",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation", "calling"),
        levelsByClass = mapOf("cleric" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous or concentration (up to 1 round/level); see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Opens an interplanar connection for travel, or calls a named or specified creature through to serve you.",
    )

    val geasQuest = SpellDef(
        id = "geas_quest",
        name = "Geas/Quest",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("language-dependent", "mind-affecting"),
        levelsByClass = mapOf("bard" to 6, "cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As lesser geas, but affects a creature of any HD and allows no saving throw.",
    )

    val geasLesser = SpellDef(
        id = "geas_lesser",
        name = "Geas, Lesser",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("language-dependent", "mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 day/level or until discharged (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Compels a creature of 7 HD or less to carry out a service; disobedience accrues cumulative ability score penalties.",
    )

    val gentleRepose = SpellDef(
        id = "gentle_repose",
        name = "Gentle Repose",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 day/level",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Preserves a corpse from decay, extending the time limit for raising the creature from the dead.",
    )

    val ghostSound = SpellDef(
        id = "ghost_sound",
        name = "Ghost Sound",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "Will disbelief",
        spellResistance = "no",
        description = "Creates illusory sound as loud as four humans per caster level (max 40).",
    )

    val ghoulTouch = SpellDef(
        id = "ghoul_touch",
        name = "Ghoul Touch",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1d6+2 rounds",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Melee touch paralyzes a living humanoid, which then sickens nearby creatures with carrion stench.",
    )

    val giantFormI = SpellDef(
        id = "giant_form_i",
        name = "Giant Form I",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Assume the form of a Large giant-subtype creature, gaining Str/Con bonuses, natural armor, and its special abilities.",
    )

    val giantFormII = SpellDef(
        id = "giant_form_ii",
        name = "Giant Form II",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As giant form I, allowing a Huge giant-subtype form with greater bonuses and a speed increase.",
    )

    val giantVermin = SpellDef(
        id = "giant_vermin",
        name = "Giant Vermin",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 4, "druid" to 4),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Turns normal centipedes, scorpions, or spiders into giant versions that obey simple commands.",
    )

    val glibness = SpellDef(
        id = "glibness",
        name = "Glibness",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "+20 bonus on Bluff checks to convince others of the truth of your words; resists lie-detection effects.",
    )

    val glitterdust = SpellDef(
        id = "glitterdust",
        name = "Glitterdust",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "Will negates (blinding only)",
        spellResistance = "no",
        description = "Golden dust blinds creatures and outlines invisible things in a 10-ft.-radius spread; -40 Stealth for those covered.",
    )

    val globeOfInvulnerability = SpellDef(
        id = "globe_of_invulnerability",
        name = "Globe of Invulnerability",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As lesser globe of invulnerability, but also excludes 4th-level spells and spell-like effects.",
    )

    val globeOfInvulnerabilityLesser = SpellDef(
        id = "globe_of_invulnerability_lesser",
        name = "Globe of Invulnerability, Lesser",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "10-ft.-radius emanation excludes spell effects of 3rd level or lower centered on you.",
    )

    val glyphOfWarding = SpellDef(
        id = "glyph_of_warding",
        name = "Glyph of Warding",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent until discharged (D)",
        savingThrow = "see text",
        spellResistance = "no (object) and yes; see text",
        description = "Wards an area or object; intruders trigger a damaging blast or a stored 3rd-level or lower spell.",
    )

    val glyphOfWardingGreater = SpellDef(
        id = "glyph_of_warding_greater",
        name = "Glyph of Warding, Greater",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 6),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent until discharged (D)",
        savingThrow = "see text",
        spellResistance = "no (object) and yes; see text",
        description = "As glyph of warding, but blast deals up to 10d8 and the stored spell can be 6th level or lower.",
    )

    val goodberry = SpellDef(
        id = "goodberry",
        name = "Goodberry",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 day/level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Turns 2d4 berries into food that also cures 1 hp each, up to 8 hp/24 hours.",
    )

    val goodHope = SpellDef(
        id = "good_hope",
        name = "Good Hope",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+2 morale bonus on saves, attack rolls, ability/skill checks, and weapon damage rolls for one creature/level.",
    )

    val graspingHand = SpellDef(
        id = "grasping_hand",
        name = "Grasping Hand",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As interposing hand, but also grapples a chosen opponent each round.",
    )

    val grease = SpellDef(
        id = "grease",
        name = "Grease",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Covers a surface or object with slippery grease, causing falls and dropped items.",
    )

    val guardsAndWards = SpellDef(
        id = "guards_and_wards",
        name = "Guards and Wards",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "30 minutes",
        range = "anywhere within the area to be warded",
        duration = "2 hours/level (D)",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "Wards a stronghold of up to 200 sq. ft./level with fog, arcane locks, webs, confusion, illusory doors, and one chosen extra effect.",
    )

    val guidance = SpellDef(
        id = "guidance",
        name = "Guidance",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 0, "druid" to 0),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 minute or until discharged",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "+1 competence bonus on a single attack roll, saving throw, or skill check.",
    )

    val gustOfWind = SpellDef(
        id = "gust_of_wind",
        name = "Gust of Wind",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("druid" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "1 round",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "A severe line-shaped wind blast knocks down or blows back small creatures and penalizes ranged attacks/Perception in its path.",
    )

    val hallow = SpellDef(
        id = "hallow",
        name = "Hallow",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 5, "druid" to 5),
        castingTime = "24 hours",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "Makes a site holy: wards vs. evil, boosts positive/negative channeled energy DCs, blocks undead creation, and fixes one spell effect for a year.",
    )

    val hallucinatoryTerrain = SpellDef(
        id = "hallucinatory_terrain",
        name = "Hallucinatory Terrain",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "10 minutes",
        range = "long (400 ft. + 40 ft./level)",
        duration = "2 hours/level (D)",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "Makes natural terrain look, sound, and smell like a different sort of natural terrain over one 30-ft. cube/level.",
    )

    val haltUndead = SpellDef(
        id = "halt_undead",
        name = "Halt Undead",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "Will negates (see text)",
        spellResistance = "yes",
        description = "Renders up to three undead creatures immobile; effect breaks if they take damage.",
    )

    val harm = SpellDef(
        id = "harm",
        name = "Harm",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 6),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half; see text",
        spellResistance = "yes",
        description = "Deals 10 damage/caster level (max 150), leaving the target at 1 hp minimum; heals undead instead.",
    )

    val haste = SpellDef(
        id = "haste",
        name = "Haste",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "One creature/level gains an extra attack on full attack, +1 attack, +1 dodge AC/Reflex, and +30 ft. to all movement speeds.",
    )

    val heal = SpellDef(
        id = "heal",
        name = "Heal",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 6, "druid" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Cures 10 hp/caster level (max 150) and ends most adverse conditions; harms undead instead.",
    )

    val healMass = SpellDef(
        id = "heal_mass",
        name = "Heal, Mass",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As heal, affecting one creature/level, no two more than 30 ft. apart.",
    )

    val healMount = SpellDef(
        id = "heal_mount",
        name = "Heal Mount",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("paladin" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As heal, but only affects the paladin's special mount.",
    )

    val heatMetal = SpellDef(
        id = "heat_metal",
        name = "Heat Metal",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "7 rounds",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Metal equipment heats up over 7 rounds, dealing rising then falling fire damage to its wearer.",
    )

    val helpingHand = SpellDef(
        id = "helping_hand",
        name = "Helping Hand",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "1 standard action",
        range = "5 miles",
        duration = "1 hour/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "A ghostly hand seeks a described creature within 5 miles and guides it back to you if willing.",
    )

    val heroesFeast = SpellDef(
        id = "heroes_feast",
        name = "Heroes' Feast",
        school = SpellSchool.CONJURATION,
        descriptors = setOf("creation"),
        levelsByClass = mapOf("bard" to 6, "cleric" to 6),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour plus 12 hours; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "A feast cures sickness/nausea, grants neutralize poison and remove disease, temp hp, and morale bonuses for 12 hours.",
    )

    val heroism = SpellDef(
        id = "heroism",
        name = "Heroism",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+2 morale bonus on attack rolls, saves, and skill checks.",
    )

    val heroismGreater = SpellDef(
        id = "heroism_greater",
        name = "Heroism, Greater",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As heroism, but +4 morale bonus, immunity to fear, and temporary hp equal to caster level (max 20).",
    )

    val hideFromAnimals = SpellDef(
        id = "hide_from_animals",
        name = "Hide from Animals",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "Warded creatures become undetectable to animals, even via blindsense, scent, or tremorsense.",
    )

    val hideFromUndead = SpellDef(
        id = "hide_from_undead",
        name = "Hide from Undead",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level (D)",
        savingThrow = "Will negates (harmless); see text",
        spellResistance = "yes",
        description = "Warded creatures become undetectable to undead; nonintelligent undead are automatically fooled, intelligent ones get a Will save.",
    )

    val hideousLaughter = SpellDef(
        id = "hideous_laughter",
        name = "Hideous Laughter",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Subject collapses in uncontrollable laughter, falling prone and unable to act.",
    )

    val holdAnimal = SpellDef(
        id = "hold_animal",
        name = "Hold Animal",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("druid" to 2, "ranger" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D); see text",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "As hold person, but affects an animal instead of a humanoid.",
    )

    val holdMonster = SpellDef(
        id = "hold_monster",
        name = "Hold Monster",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D); see text",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "As hold person, but affects any living creature.",
    )

    val holdMonsterMass = SpellDef(
        id = "hold_monster_mass",
        name = "Hold Monster, Mass",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D); see text",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "As hold monster, affecting multiple living creatures, no two more than 30 ft. apart.",
    )

    val holdPerson = SpellDef(
        id = "hold_person",
        name = "Hold Person",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D); see text",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Paralyzes a humanoid, who may attempt a new save each round to end the effect.",
    )

    val holdPersonMass = SpellDef(
        id = "hold_person_mass",
        name = "Hold Person, Mass",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D); see text",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "As hold person, affecting multiple humanoids, no two more than 30 ft. apart.",
    )

    val holdPortal = SpellDef(
        id = "hold_portal",
        name = "Hold Portal",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Magically holds a door, gate, or window shut, adding 5 to the DC to force it open.",
    )

    val holyAura = SpellDef(
        id = "holy_aura",
        name = "Holy Aura",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "1 standard action",
        range = "20 ft.",
        duration = "1 round/level (D)",
        savingThrow = "see text",
        spellResistance = "yes (harmless)",
        description = "Grants +4 deflection/resistance, SR 25 vs. evil, mental-influence protection, and blinds evil melee attackers.",
    )

    val holySmite = SpellDef(
        id = "holy_smite",
        name = "Holy Smite",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous (1 round); see text",
        savingThrow = "Will partial; see text",
        spellResistance = "yes",
        description = "20-ft.-radius burst harms evil creatures for 1d8/two levels (max 5d8) and blinds them 1 round; neutral creatures take half.",
    )

    val holySword = SpellDef(
        id = "holy_sword",
        name = "Holy Sword",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("paladin" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Melee weapon becomes a +5 holy weapon dealing extra 2d6 damage to evil, and emits magic circle against evil.",
    )

    val holyWord = SpellDef(
        id = "holy_word",
        name = "Holy Word",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("good", "sonic"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 standard action",
        range = "40 ft.",
        duration = "instantaneous",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "Nongood creatures in a 40-ft.-radius spread suffer deafness, blindness, paralysis, or death based on HD relative to caster level.",
    )

    val horridWilting = SpellDef(
        id = "horrid_wilting",
        name = "Horrid Wilting",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "Fortitude half",
        spellResistance = "yes",
        description = "Evaporates moisture from living creatures for 1d6/caster level (max 20d6); water elementals and plants take 1d8/level instead.",
    )

    val hypnoticPattern = SpellDef(
        id = "hypnotic_pattern",
        name = "Hypnotic Pattern",
        school = SpellSchool.ILLUSION,
        subschools = setOf("pattern"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "concentration + 2 rounds",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Fascinates 2d4+caster level (max 10) total HD of creatures in a 10-ft.-radius spread with shifting colors.",
    )

    val hypnotism = SpellDef(
        id = "hypnotism",
        name = "Hypnotism",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2d4 rounds (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Fascinates 2d4 total HD of creatures who can see/hear you, letting you make one plausible request.",
    )

    val iceStorm = SpellDef(
        id = "ice_storm",
        name = "Ice Storm",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("druid" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Hailstones deal 3d6 bludgeoning + 2d6 cold damage once, then snow/sleet impose -4 Perception and difficult terrain for the duration.",
    )

    val identify = SpellDef(
        id = "identify",
        name = "Identify",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "3 rounds/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As detect magic, plus a +10 bonus on Spellcraft checks to identify magic items in your possession.",
    )

    val illusoryScript = SpellDef(
        id = "illusory_script",
        name = "Illusory Script",
        school = SpellSchool.ILLUSION,
        subschools = setOf("phantasm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 minute per page",
        range = "touch",
        duration = "one day/level (D)",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Writing is unreadable except by designated readers; unauthorized readers trigger an implanted suggestion.",
    )

    val illusoryWall = SpellDef(
        id = "illusory_wall",
        name = "Illusory Wall",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "permanent",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "Creates a permanent illusion of a wall, floor, or ceiling that objects can pass through.",
    )

    val imbueWithSpellAbility = SpellDef(
        id = "imbue_with_spell_ability",
        name = "Imbue with Spell Ability",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent until discharged (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Transfers one or two of your prepared abjuration/divination/healing spells to another creature, based on its HD.",
    )

    val implosion = SpellDef(
        id = "implosion",
        name = "Implosion",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "concentration (up to 1 round per 2 levels)",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Each round of concentration collapses one corporeal creature, dealing 10 damage/caster level.",
    )

    val imprisonment = SpellDef(
        id = "imprisonment",
        name = "Imprisonment",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Entombs a touched creature in suspended animation far underground until a freedom spell is cast at the site.",
    )

    val incendiaryCloud = SpellDef(
        id = "incendiary_cloud",
        name = "Incendiary Cloud",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "Reflex half, see text",
        spellResistance = "no",
        description = "A moving cloud obscures sight and deals 6d6 fire damage each round to everything within it.",
    )

    val inflictCriticalWounds = SpellDef(
        id = "inflict_critical_wounds",
        name = "Inflict Critical Wounds",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "As inflict light wounds, but deals 4d8 + 1/caster level (max +20) damage.",
    )

    val inflictCriticalWoundsMass = SpellDef(
        id = "inflict_critical_wounds_mass",
        name = "Inflict Critical Wounds, Mass",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "As mass inflict light wounds, but deals 4d8 + 1/caster level (max +40) damage.",
    )

    val inflictLightWounds = SpellDef(
        id = "inflict_light_wounds",
        name = "Inflict Light Wounds",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "Touch deals 1d8 + 1/caster level (max +5) negative energy damage; heals undead instead.",
    )

    val inflictLightWoundsMass = SpellDef(
        id = "inflict_light_wounds_mass",
        name = "Inflict Light Wounds, Mass",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "Deals 1d8 + 1/caster level (max +25) damage to one living creature/level, no two more than 30 ft. apart.",
    )

    val inflictModerateWounds = SpellDef(
        id = "inflict_moderate_wounds",
        name = "Inflict Moderate Wounds",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "As inflict light wounds, but deals 2d8 + 1/caster level (max +10) damage.",
    )

    val inflictModerateWoundsMass = SpellDef(
        id = "inflict_moderate_wounds_mass",
        name = "Inflict Moderate Wounds, Mass",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "As mass inflict light wounds, but deals 2d8 + 1/caster level (max +30) damage.",
    )

    val inflictSeriousWounds = SpellDef(
        id = "inflict_serious_wounds",
        name = "Inflict Serious Wounds",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "As inflict light wounds, but deals 3d8 + 1/caster level (max +15) damage.",
    )

    val inflictSeriousWoundsMass = SpellDef(
        id = "inflict_serious_wounds_mass",
        name = "Inflict Serious Wounds, Mass",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will half",
        spellResistance = "yes",
        description = "As mass inflict light wounds, but deals 3d8 + 1/caster level (max +35) damage.",
    )

    val insanity = SpellDef(
        id = "insanity",
        name = "Insanity",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Inflicts a continuous confusion effect; only greater restoration, heal, or a wish-tier spell can cure it.",
    )

    val insectPlague = SpellDef(
        id = "insect_plague",
        name = "Insect Plague",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("cleric" to 5, "druid" to 5),
        castingTime = "1 round",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons stationary wasp swarms (one per three levels, max six) that attack creatures sharing their area.",
    )

    val instantSummons = SpellDef(
        id = "instant_summons",
        name = "Instant Summons",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "see text",
        duration = "permanent until discharged",
        savingThrow = "none",
        spellResistance = "no",
        description = "Calls a previously arcane-marked and gem-bound item of 10 lbs. or less directly to your hand.",
    )

    val interposingHand = SpellDef(
        id = "interposing_hand",
        name = "Interposing Hand",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Creates a Large magic hand that stays between you and one opponent, granting +4 AC against it.",
    )

    val invisibility = SpellDef(
        id = "invisibility",
        name = "Invisibility",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "personal or touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless) or Will negates (harmless, object)",
        spellResistance = "yes (harmless) or yes (harmless, object)",
        description = "Subject and carried gear turn invisible; ends if the subject attacks.",
    )

    val invisibilityGreater = SpellDef(
        id = "invisibility_greater",
        name = "Invisibility, Greater",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "personal or touch",
        duration = "1 round/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As invisibility, but does not end if the subject attacks.",
    )

    val invisibilityMass = SpellDef(
        id = "invisibility_mass",
        name = "Invisibility, Mass",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As invisibility, affecting any number of creatures within 180 ft. of each other; ends for individuals who attack or stray too far.",
    )

    val invisibilityPurge = SpellDef(
        id = "invisibility_purge",
        name = "Invisibility Purge",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Negates all invisibility within a radius of 5 ft./caster level around you.",
    )

    val invisibilitySphere = SpellDef(
        id = "invisibility_sphere",
        name = "Invisibility Sphere",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "personal or touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As invisibility, affecting all creatures within 10 ft. of the recipient when cast; the field moves with the recipient.",
    )

    val ironBody = SpellDef(
        id = "iron_body",
        name = "Iron Body",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Turns your body to living iron: DR 15/adamantine, many immunities, +6 Str, -6 Dex, half speed, 35% arcane spell failure.",
    )

    val ironwood = SpellDef(
        id = "ironwood",
        name = "Ironwood",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 6),
        castingTime = "1 minute/lb. created",
        range = "0 ft.",
        duration = "1 day/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Transforms wood into ironwood as strong and fire-resistant as steel, up to 5 lbs./level.",
    )

    val irresistibleDance = SpellDef(
        id = "irresistible_dance",
        name = "Irresistible Dance",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1d4+1 rounds",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "Forces the subject to dance helplessly, at -4 AC and -10 Reflex saves, provoking attacks of opportunity.",
    )

    val jump = SpellDef(
        id = "jump",
        name = "Jump",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "+10 enhancement bonus on Acrobatics checks for jumping (scaling to +20 at CL 5, +30 at CL 9).",
    )

    val keenEdge = SpellDef(
        id = "keen_edge",
        name = "Keen Edge",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Doubles the threat range of a piercing or slashing weapon.",
    )

    val knock = SpellDef(
        id = "knock",
        name = "Knock",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Opens stuck, barred, locked, or arcane locked doors, boxes, and chests; undoes up to two means of closure.",
    )

    val knowDirection = SpellDef(
        id = "know_direction",
        name = "Know Direction",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 0, "druid" to 0),
        castingTime = "1 standard action",
        range = "personal",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Instantly reveals the direction of north from your current position.",
    )

    val legendLore = SpellDef(
        id = "legend_lore",
        name = "Legend Lore",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 6, "wizard" to 6),
        castingTime = "see text",
        range = "personal",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Brings legends about a person, place, or thing to mind; casting time and completeness depend on prior knowledge of the subject.",
    )

    val levitate = SpellDef(
        id = "levitate",
        name = "Levitate",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "personal or close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Moves yourself, a willing creature, or an object vertically up to 20 ft./round.",
    )

    val light = SpellDef(
        id = "light",
        name = "Light",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("bard" to 0, "cleric" to 0, "druid" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Touched object glows like a torch, shedding normal light in a 20-ft. radius.",
    )

    val lightningBolt = SpellDef(
        id = "lightning_bolt",
        name = "Lightning Bolt",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("electricity"),
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "120 ft.",
        duration = "instantaneous",
        savingThrow = "Reflex half",
        spellResistance = "yes",
        description = "120-ft. line deals 1d6 electricity damage per caster level (max 10d6).",
    )

    val limitedWish = SpellDef(
        id = "limited_wish",
        name = "Limited Wish",
        school = SpellSchool.UNIVERSAL,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "none, see text",
        spellResistance = "yes",
        description = "Duplicates lower-level spells, undoes harmful effects, or produces a comparable minor miracle.",
    )

    val liveoak = SpellDef(
        id = "liveoak",
        name = "Liveoak",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 6),
        castingTime = "10 minutes",
        range = "touch",
        duration = "1 day/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Turns a Huge oak into a treant guardian, triggered by a phrase you set.",
    )

    val locateCreature = SpellDef(
        id = "locate_creature",
        name = "Locate Creature",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "As locate object, but senses the direction and movement of a known creature; blocked by running water.",
    )

    val locateObject = SpellDef(
        id = "locate_object",
        name = "Locate Object",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 2, "cleric" to 3, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Senses the direction of a well-known or clearly visualized object; blocked by a thin sheet of lead.",
    )

    val longstrider = SpellDef(
        id = "longstrider",
        name = "Longstrider",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "+10 ft. enhancement bonus to your base speed.",
    )

    val lullaby = SpellDef(
        id = "lullaby",
        name = "Lullaby",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 0),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "concentration + 1 round/level (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Creatures in a 10-ft.-radius burst take -5 Perception and -2 on saves against sleep effects.",
    )

    val mageArmor = SpellDef(
        id = "mage_armor",
        name = "Mage Armor",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no",
        description = "+4 armor bonus to AC with no armor check penalty, arcane spell failure, or speed reduction.",
    )

    val mageHand = SpellDef(
        id = "mage_hand",
        name = "Mage Hand",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "concentration",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lifts and moves a nonmagical unattended object of up to 5 lbs. at range.",
    )

    val magesDisjunction = SpellDef(
        id = "mages_disjunction",
        name = "Mage's Disjunction",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 minute/level",
        savingThrow = "Will negates (object)",
        spellResistance = "no",
        description = "Unravels spells and suppresses or destroys magic items in a 40-ft.-radius burst, or targets a single item.",
    )

    val magesFaithfulHound = SpellDef(
        id = "mages_faithful_hound",
        name = "Mage's Faithful Hound",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/caster level or until discharged, then 1 round/caster level; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Conjures an invisible phantom watchdog that barks at intruders and bites (2d6+3) those who approach.",
    )

    val magesLucubration = SpellDef(
        id = "mages_lucubration",
        name = "Mage's Lucubration",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("wizard" to 6),
        castingTime = "1 standard action",
        range = "personal",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Instantly re-prepares any one 5th-level or lower spell you cast within the past 24 hours.",
    )

    val magesMagnificentMansion = SpellDef(
        id = "mages_magnificent_mansion",
        name = "Mage's Magnificent Mansion",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Conjures a furnished extradimensional mansion, up to three 10-ft. cubes/level, with servants and a banquet.",
    )

    val magesPrivateSanctum = SpellDef(
        id = "mages_private_sanctum",
        name = "Mage's Private Sanctum",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "24 hours (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Blocks sight, sound, and scrying into a 30-ft. cube/level, ensuring privacy.",
    )

    val magesSword = SpellDef(
        id = "mages_sword",
        name = "Mage's Sword",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Conjures a force sword that attacks a designated foe each round for 4d6+3 force damage, threat 19-20/x2.",
    )

    val magicAura = SpellDef(
        id = "magic_aura",
        name = "Magic Aura",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 day/level (D)",
        savingThrow = "none; see text",
        spellResistance = "no",
        description = "Alters an item's magical aura to register as nonmagical, a different item, or under a different spell.",
    )

    val magicCircleAgainstChaos = SpellDef(
        id = "magic_circle_against_chaos",
        name = "Magic Circle against Chaos",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("lawful"),
        levelsByClass = mapOf("cleric" to 3, "paladin" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "As magic circle against evil, but wards against and can imprison a nonlawful creature instead.",
    )

    val magicCircleAgainstEvil = SpellDef(
        id = "magic_circle_against_evil",
        name = "Magic Circle against Evil",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 3, "paladin" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "Wards a 10-ft. emanation with protection from evil for all inside; can instead bind a called nongood creature.",
    )

    val magicCircleAgainstGood = SpellDef(
        id = "magic_circle_against_good",
        name = "Magic Circle against Good",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "As magic circle against evil, but wards against and can imprison a nonevil creature instead.",
    )

    val magicCircleAgainstLaw = SpellDef(
        id = "magic_circle_against_law",
        name = "Magic Circle against Law",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("chaotic"),
        levelsByClass = mapOf("cleric" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "As magic circle against evil, but wards against and can imprison a nonchaotic creature instead.",
    )

    val magicFang = SpellDef(
        id = "magic_fang",
        name = "Magic Fang",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+1 enhancement bonus on attack and damage rolls for one natural weapon or unarmed strike.",
    )

    val magicFangGreater = SpellDef(
        id = "magic_fang_greater",
        name = "Magic Fang, Greater",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 3, "ranger" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As magic fang, but +1 per four caster levels (max +5), or +1 to all of a creature's natural weapons.",
    )

    val magicJar = SpellDef(
        id = "magic_jar",
        name = "Magic Jar",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 hour/level or until you return to your body",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Traps your soul in a gem, letting you possess nearby bodies and force their souls into the jar.",
    )

    val magicMissile = SpellDef(
        id = "magic_missile",
        name = "Magic Missile",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Unerring missile deals 1d4+1 force damage; gain one extra missile per two caster levels beyond 1st (max 5).",
    )

    val magicMouth = SpellDef(
        id = "magic_mouth",
        name = "Magic Mouth",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "permanent until discharged",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "An enchanted mouth appears on an object/creature and speaks a 25-word message when a set trigger occurs.",
    )

    val magicStone = SpellDef(
        id = "magic_stone",
        name = "Magic Stone",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 1, "druid" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "30 minutes or until discharged",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Up to three pebbles become +1 thrown/sling weapons dealing 1d6+1 (2d6+2 vs. undead).",
    )

    val magicVestment = SpellDef(
        id = "magic_vestment",
        name = "Magic Vestment",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Imbues armor or a shield with +1 enhancement bonus per four caster levels (max +5).",
    )

    val magicWeapon = SpellDef(
        id = "magic_weapon",
        name = "Magic Weapon",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Gives a weapon a +1 enhancement bonus on attack and damage rolls.",
    )

    val magicWeaponGreater = SpellDef(
        id = "magic_weapon_greater",
        name = "Magic Weapon, Greater",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 4, "paladin" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "As magic weapon, but +1 per four caster levels (max +5); can instead affect up to 50 projectiles.",
    )

    val majorCreation = SpellDef(
        id = "major_creation",
        name = "Major Creation",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "As minor creation, but can also create mineral objects; duration varies by material rarity.",
    )

    val majorImage = SpellDef(
        id = "major_image",
        name = "Major Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration + 3 rounds",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "As silent image, but includes sound, smell, and thermal illusions and can be moved while concentrating.",
    )

    val makeWhole = SpellDef(
        id = "make_whole",
        name = "Make Whole",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Repairs 1d6 damage/level (max 5d6) to an object or construct; can fix destroyed magic items.",
    )

    val markOfJustice = SpellDef(
        id = "mark_of_justice",
        name = "Mark of Justice",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 5, "paladin" to 4),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent; see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Marks a creature with a condition that triggers a chosen curse-like penalty if it performs a stated behavior.",
    )

    val maze = SpellDef(
        id = "maze",
        name = "Maze",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Banishes a creature into an extradimensional labyrinth; escape requires a DC 20 Intelligence check each round, or 10 minutes pass.",
    )

    val meldIntoStone = SpellDef(
        id = "meld_into_stone",
        name = "Meld into Stone",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("cleric" to 3, "druid" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Melds your body and up to 100 lbs. of gear into a block of stone.",
    )

    val mending = SpellDef(
        id = "mending",
        name = "Mending",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 0, "cleric" to 0, "druid" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "10 minutes",
        range = "10 ft.",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Repairs 1d4 hp to a damaged object of up to 1 lb./level.",
    )

    val message = SpellDef(
        id = "message",
        name = "Message",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("language-dependent"),
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you whisper messages to and hear whispered replies from targeted creatures within range.",
    )

    val meteorSwarm = SpellDef(
        id = "meteor_swarm",
        name = "Meteor Swarm",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "none or Reflex half, see text",
        spellResistance = "yes",
        description = "Four fiery spheres streak to chosen spots, each dealing 2d6 bludgeoning on impact and 6d6 fire in a 40-ft.-radius burst.",
    )

    val mindBlank = SpellDef(
        id = "mind_blank",
        name = "Mind Blank",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "24 hours",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Protects the subject from divination and scrying, and grants +8 resistance vs. mind-affecting effects.",
    )

    val mindFog = SpellDef(
        id = "mind_fog",
        name = "Mind Fog",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "30 minutes and 2d6 rounds; see text",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Fog imposes -10 on Wisdom checks and Will saves for creatures within it and briefly after leaving.",
    )

    val minorCreation = SpellDef(
        id = "minor_creation",
        name = "Minor Creation",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 minute",
        range = "0 ft.",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates a nonmagical object of nonliving vegetable matter, up to 1 cu. ft./level.",
    )

    val minorImage = SpellDef(
        id = "minor_image",
        name = "Minor Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration + 2 rounds",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "As silent image, including minor sounds but not understandable speech.",
    )

    val miracle = SpellDef(
        id = "miracle",
        name = "Miracle",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 9),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "see text",
        spellResistance = "yes",
        description = "Requests divine intervention to duplicate a lower-level spell, undo harmful effects, or grant an equivalent boon.",
    )

    val mirageArcana = SpellDef(
        id = "mirage_arcana",
        name = "Mirage Arcana",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration +1 hour/level (D)",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "As hallucinatory terrain, but can also add or alter structures over one 20-ft. cube/level.",
    )

    val mirrorImage = SpellDef(
        id = "mirror_image",
        name = "Mirror Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates 1d4 + 1/three caster levels (max 8) illusory duplicates that may absorb attacks meant for you.",
    )

    val misdirection = SpellDef(
        id = "misdirection",
        name = "Misdirection",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "none or Will negates; see text",
        spellResistance = "no",
        description = "Divinations targeting the subject instead reveal information about a second chosen object.",
    )

    val mislead = SpellDef(
        id = "mislead",
        name = "Mislead",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment", "glamer"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D) and concentration + 3 rounds; see text",
        savingThrow = "none or Will disbelief (if interacted with); see text",
        spellResistance = "no",
        description = "Turns you invisible while an illusory double of you appears and moves as you direct.",
    )

    val mnemonicEnhancer = SpellDef(
        id = "mnemonic_enhancer",
        name = "Mnemonic Enhancer",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("wizard" to 4),
        castingTime = "10 minutes",
        range = "personal",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Prepares three additional spell levels, or retains a 3rd-level or lower spell cast within the last round.",
    )

    val modifyMemory = SpellDef(
        id = "modify_memory",
        name = "Modify Memory",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 4),
        castingTime = "1 round; see text",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "permanent",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Alters up to 5 minutes of a creature's memories: eliminating, changing, or implanting them.",
    )

    val momentOfPrescience = SpellDef(
        id = "moment_of_prescience",
        name = "Moment of Prescience",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 hour/level or until discharged",
        savingThrow = "none",
        spellResistance = "no",
        description = "Grants an insight bonus equal to caster level (max +25) to one roll or to AC against one attack.",
    )

    val mount = SpellDef(
        id = "mount",
        name = "Mount",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons a horse or pony with saddle and bridle to serve as a mount.",
    )

    val moveEarth = SpellDef(
        id = "move_earth",
        name = "Move Earth",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("druid" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "see text",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Reshapes dirt terrain up to 750 ft. square and 10 ft. deep; cannot move rock formations.",
    )

    val neutralizePoison = SpellDef(
        id = "neutralize_poison",
        name = "Neutralize Poison",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("bard" to 4, "cleric" to 4, "druid" to 3, "paladin" to 4, "ranger" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous or 10 min./level; see text",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Detoxifies venom affecting a touched creature or object via a caster level check against each poison's DC.",
    )

    val nightmare = SpellDef(
        id = "nightmare",
        name = "Nightmare",
        school = SpellSchool.ILLUSION,
        subschools = setOf("phantasm"),
        descriptors = setOf("mind-affecting", "evil"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "unlimited",
        duration = "instantaneous",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Sends a hideous vision to a named creature, dealing 1d10 damage and leaving it fatigued and unable to regain arcane spells for 24 hours.",
    )

    val nondetection = SpellDef(
        id = "nondetection",
        name = "Nondetection",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("ranger" to 4, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level",
        savingThrow = "Will negates (harmless, object)",
        spellResistance = "yes (harmless, object)",
        description = "Wards a creature or object against divination and scrying, requiring the diviner to beat a caster level check.",
    )

    val obscureObject = SpellDef(
        id = "obscure_object",
        name = "Obscure Object",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 1, "cleric" to 3, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "8 hours (D)",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Hides a touched object of up to 100 lbs./level from scrying and location divinations.",
    )

    val obscuringMist = SpellDef(
        id = "obscuring_mist",
        name = "Obscuring Mist",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("cleric" to 1, "druid" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "20 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "A stationary mist obscures sight beyond 5 ft.; disperses in wind and burns away from fire spells.",
    )

    val openClose = SpellDef(
        id = "open_close",
        name = "Open/Close",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Opens or closes a small door, chest, or container at range.",
    )

    val ordersWrath = SpellDef(
        id = "orders_wrath",
        name = "Order's Wrath",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("lawful"),
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous (1 round); see text",
        savingThrow = "Will partial; see text",
        spellResistance = "yes",
        description = "30-ft. cube burst harms chaotic creatures for 1d8/two levels (max 5d8) and daze them 1 round; neutral creatures take half.",
    )

    val overlandFlight = SpellDef(
        id = "overland_flight",
        name = "Overland Flight",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 hour/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "As fly, but at 40 ft. speed and suited for long-distance travel without nonlethal hustle damage.",
    )

    val owlsWisdom = SpellDef(
        id = "owls_wisdom",
        name = "Owl's Wisdom",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 2, "druid" to 2, "paladin" to 2, "ranger" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "+4 enhancement bonus to Wisdom.",
    )

    val owlsWisdomMass = SpellDef(
        id = "owls_wisdom_mass",
        name = "Owl's Wisdom, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 6, "druid" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes",
        description = "As owl's wisdom, affecting one creature/level, no two more than 30 ft. apart.",
    )

    val passwall = SpellDef(
        id = "passwall",
        name = "Passwall",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates a 5-by-8-ft. passage through wood, plaster, or stone walls, 10 ft. deep plus 5 ft. per three levels above 9th.",
    )

    val passWithoutTrace = SpellDef(
        id = "pass_without_trace",
        name = "Pass Without Trace",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Subjects leave no tracks or scent, making them untrackable by nonmagical means.",
    )

    val permanency = SpellDef(
        id = "permanency",
        name = "Permanency",
        school = SpellSchool.UNIVERSAL,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "2 rounds",
        range = "see text",
        duration = "permanent; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Makes certain previously cast spells permanent, requiring a minimum caster level and a diamond dust cost per spell.",
    )

    val permanentImage = SpellDef(
        id = "permanent_image",
        name = "Permanent Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "permanent (D)",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "As silent image, but permanent and includes sound, smell, and thermal elements.",
    )

    val persistentImage = SpellDef(
        id = "persistent_image",
        name = "Persistent Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "As silent image, including sound/smell/thermal elements, following a preset script without concentration.",
    )

    val phantasmalKiller = SpellDef(
        id = "phantasmal_killer",
        name = "Phantasmal Killer",
        school = SpellSchool.ILLUSION,
        subschools = setOf("phantasm"),
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Will disbelief, then Fortitude partial; see text",
        spellResistance = "yes",
        description = "Manifests the subject's worst fear; failing both saves kills it from fright, or deals 3d6 damage on a successful Fortitude save.",
    )

    val phantomSteed = SpellDef(
        id = "phantom_steed",
        name = "Phantom Steed",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "10 minutes",
        range = "0 ft.",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Conjures a quasi-real horselike mount with speed and special movement abilities that scale with caster level.",
    )

    val phantomTrap = SpellDef(
        id = "phantom_trap",
        name = "Phantom Trap",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Makes a lock or mechanism seem trapped to anyone who checks for traps, though no real trap exists.",
    )

    val phaseDoor = SpellDef(
        id = "phase_door",
        name = "Phase Door",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "one usage per two levels",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates an invisible ethereal passage through walls usable only by you (and optionally one other creature).",
    )

    val planarAlly = SpellDef(
        id = "planar_ally",
        name = "Planar Ally",
        school = SpellSchool.CONJURATION,
        subschools = setOf("calling"),
        levelsByClass = mapOf("cleric" to 6),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "As lesser planar ally, calling one creature of 12 HD or less, or two of the same kind totaling no more than 12 HD.",
    )

    val planarAllyGreater = SpellDef(
        id = "planar_ally_greater",
        name = "Planar Ally, Greater",
        school = SpellSchool.CONJURATION,
        subschools = setOf("calling"),
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "As lesser planar ally, calling up to three creatures of the same kind totaling no more than 18 HD.",
    )

    val planarAllyLesser = SpellDef(
        id = "planar_ally_lesser",
        name = "Planar Ally, Lesser",
        school = SpellSchool.CONJURATION,
        subschools = setOf("calling"),
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Calls an outsider of 6 HD or less to perform a task in exchange for a negotiated payment.",
    )

    val planarBinding = SpellDef(
        id = "planar_binding",
        name = "Planar Binding",
        school = SpellSchool.CONJURATION,
        subschools = setOf("calling"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels); see text",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "no and yes; see text",
        description = "As lesser planar binding, trapping up to three elementals/outsiders totaling no more than 12 HD.",
    )

    val planarBindingGreater = SpellDef(
        id = "planar_binding_greater",
        name = "Planar Binding, Greater",
        school = SpellSchool.CONJURATION,
        subschools = setOf("calling"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels); see text",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "no and yes; see text",
        description = "As lesser planar binding, trapping up to three elementals/outsiders totaling no more than 18 HD.",
    )

    val planarBindingLesser = SpellDef(
        id = "planar_binding_lesser",
        name = "Planar Binding, Lesser",
        school = SpellSchool.CONJURATION,
        subschools = setOf("calling"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels); see text",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "no and yes; see text",
        description = "Lures an elemental or outsider of 6 HD or less into a prepared magic circle trap until it agrees to a service.",
    )

    val planeShift = SpellDef(
        id = "plane_shift",
        name = "Plane Shift",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("cleric" to 5, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Moves you or up to eight linked creatures to another plane of existence, landing 5-500 miles from the intended spot.",
    )

    val plantGrowth = SpellDef(
        id = "plant_growth",
        name = "Plant Growth",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 3, "ranger" to 3),
        castingTime = "1 standard action",
        range = "see text",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Makes vegetation overgrown into difficult terrain over a large area, or enriches plants' yield for a year.",
    )

    val plantShapeI = SpellDef(
        id = "plant_shape_i",
        name = "Plant Shape I",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Assume the form of a Small or Medium plant creature, gaining its abilities and Str/Con/natural armor bonuses.",
    )

    val plantShapeII = SpellDef(
        id = "plant_shape_ii",
        name = "Plant Shape II",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As plant shape I, also allowing a Large plant form with greater bonuses and elemental resistance.",
    )

    val plantShapeIII = SpellDef(
        id = "plant_shape_iii",
        name = "Plant Shape III",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As plant shape II, also allowing a Huge plant form with DR, regeneration, or trample.",
    )

    val poison = SpellDef(
        id = "poison",
        name = "Poison",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 4, "druid" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous; see text",
        savingThrow = "Fortitude negates; see text",
        spellResistance = "yes",
        description = "Melee touch attack inflicts 1d3 Con damage per round for 6 rounds; a Fortitude save each round ends it.",
    )

    val polarRay = SpellDef(
        id = "polar_ray",
        name = "Polar Ray",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Ranged touch ray deals 1d6 cold damage/caster level (max 25d6) and 1d4 Dexterity drain.",
    )

    val polymorph = SpellDef(
        id = "polymorph",
        name = "Polymorph",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Transforms a willing creature into an animal, humanoid, or elemental, functioning as the matching lower-level shape spell.",
    )

    val polymorphGreater = SpellDef(
        id = "polymorph_greater",
        name = "Polymorph, Greater",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As polymorph, but also allows dragon, magical beast, or plant forms.",
    )

    val polymorphAnyObject = SpellDef(
        id = "polymorph_any_object",
        name = "Polymorph Any Object",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text",
        savingThrow = "Fortitude negates (object); see text",
        spellResistance = "yes (object)",
        description = "As greater polymorph, but can transform any creature or nonmagical object into another; duration scales with how radical the change is.",
    )

    val powerWordBlind = SpellDef(
        id = "power_word_blind",
        name = "Power Word Blind",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Instantly blinds a creature of 200 hp or less; duration scales inversely with its current hit points.",
    )

    val powerWordKill = SpellDef(
        id = "power_word_kill",
        name = "Power Word Kill",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("death", "mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Instantly kills one living creature with 100 hp or less.",
    )

    val powerWordStun = SpellDef(
        id = "power_word_stun",
        name = "Power Word Stun",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Instantly stuns a creature of 150 hp or less; duration scales inversely with its current hit points.",
    )

    val prayer = SpellDef(
        id = "prayer",
        name = "Prayer",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 3, "paladin" to 3),
        castingTime = "1 standard action",
        range = "40 ft.",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "You and allies gain +1 luck on attacks/damage/saves/skills; enemies take -1 on the same, in a 40-ft.-radius burst.",
    )

    val prestidigitation = SpellDef(
        id = "prestidigitation",
        name = "Prestidigitation",
        school = SpellSchool.UNIVERSAL,
        levelsByClass = mapOf("bard" to 0, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "1 hour",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Performs minor magical tricks: lifting, cleaning, chilling, warming, flavoring, or crudely crafting small fragile objects.",
    )

    val prismaticSphere = SpellDef(
        id = "prismatic_sphere",
        name = "Prismatic Sphere",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "10 min./level (D)",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "As prismatic wall, but forms an immobile globe around you that blinds and harms attackers with seven color effects.",
    )

    val prismaticSpray = SpellDef(
        id = "prismatic_spray",
        name = "Prismatic Spray",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "yes",
        description = "Cone of seven colored beams randomly strikes creatures with damage, petrification, insanity, or banishment; low-HD creatures are also blinded.",
    )

    val prismaticWall = SpellDef(
        id = "prismatic_wall",
        name = "Prismatic Wall",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "10 min./level (D)",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "Creates a seven-colored wall that blinds nearby low-HD creatures and must be brought down color by color to pass.",
    )

    val produceFlame = SpellDef(
        id = "produce_flame",
        name = "Produce Flame",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 1),
        castingTime = "1 standard action",
        range = "0 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Flame in your palm can be used for melee touch attacks or hurled up to 120 ft., dealing 1d6+1/level (max +5) fire damage.",
    )

    val programmedImage = SpellDef(
        id = "programmed_image",
        name = "Programmed Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "permanent until triggered, then 1 round/level",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "As silent image, but the figment activates only when a preset trigger condition occurs.",
    )

    val projectImage = SpellDef(
        id = "project_image",
        name = "Project Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "Creates an intangible shadow duplicate of yourself through which you can see, hear, and cast touch-or-greater spells.",
    )

    val protectionFromArrows = SpellDef(
        id = "protection_from_arrows",
        name = "Protection from Arrows",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level or until discharged",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants DR 10/magic against ranged weapons until it absorbs 10 damage/caster level (max 100).",
    )

    val protectionFromChaos = SpellDef(
        id = "protection_from_chaos",
        name = "Protection from Chaos",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("lawful"),
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "As protection from evil, but wards against chaotic creatures and their control effects instead.",
    )

    val protectionFromEnergy = SpellDef(
        id = "protection_from_energy",
        name = "Protection from Energy",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 3, "druid" to 3, "ranger" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level or until discharged",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants temporary immunity to a chosen energy type until it absorbs 12 damage/caster level (max 120).",
        effectIds = setOf(
            "protection_from_energy_acid", "protection_from_energy_cold", "protection_from_energy_electricity",
            "protection_from_energy_fire", "protection_from_energy_sonic",
        ),
    )

    val protectionFromEvil = SpellDef(
        id = "protection_from_evil",
        name = "Protection from Evil",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("good"),
        levelsByClass = mapOf("cleric" to 1, "paladin" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "+2 deflection/resistance vs. evil attacks, new saves against mental control, and blocks contact by evil summoned creatures.",
    )

    val protectionFromGood = SpellDef(
        id = "protection_from_good",
        name = "Protection from Good",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "As protection from evil, but wards against good creatures and their control effects instead.",
    )

    val protectionFromLaw = SpellDef(
        id = "protection_from_law",
        name = "Protection from Law",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("chaotic"),
        levelsByClass = mapOf("cleric" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no; see text",
        description = "As protection from evil, but wards against lawful creatures and their control effects instead.",
    )

    val protectionFromSpells = SpellDef(
        id = "protection_from_spells",
        name = "Protection from Spells",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+8 resistance bonus on saves against spells and spell-like abilities; requires each subject to carry a diamond focus.",
    )

    val pryingEyes = SpellDef(
        id = "prying_eyes",
        name = "Prying Eyes",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 minute",
        range = "1 mile",
        duration = "1 hour/level; see text (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates 1d4+caster level fragile scouting eyes that explore and report their visual findings back to you.",
    )

    val pryingEyesGreater = SpellDef(
        id = "prying_eyes_greater",
        name = "Prying Eyes, Greater",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 minute",
        range = "1 mile",
        duration = "1 hour/level; see text (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As prying eyes, but each eye sees as though under true seeing.",
    )

    val purifyFoodAndDrink = SpellDef(
        id = "purify_food_and_drink",
        name = "Purify Food and Drink",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 0, "druid" to 0),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Purifies spoiled, diseased, or poisoned food and water, up to 1 cu. ft./level.",
    )

    val pyrotechnics = SpellDef(
        id = "pyrotechnics",
        name = "Pyrotechnics",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1d4+1 rounds, or 1d4+1 rounds after creatures leave the smoke cloud; see text",
        savingThrow = "Will negates or Fortitude negates; see text",
        spellResistance = "yes or no; see text",
        description = "Extinguishes a fire source to create blinding fireworks or a choking smoke cloud that weakens Str/Dex.",
    )

    val quench = SpellDef(
        id = "quench",
        name = "Quench",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "none or Will negates (object)",
        spellResistance = "no or yes (object)",
        description = "Extinguishes nonmagical fires and attempts to dispel fire spells in a 20-ft. cube/level, or suppresses a fire-based magic item.",
    )

    val rage = SpellDef(
        id = "rage",
        name = "Rage",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "concentration + 1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Grants willing creatures +2 Str/Con, +1 Will, -2 AC, similar to a barbarian's rage but without fatigue afterward.",
    )

    val rainbowPattern = SpellDef(
        id = "rainbow_pattern",
        name = "Rainbow Pattern",
        school = SpellSchool.ILLUSION,
        subschools = setOf("pattern"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "concentration +1 round/level (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Fascinates up to 24 HD of creatures with moving colored lights that they follow.",
    )

    val raiseDead = SpellDef(
        id = "raise_dead",
        name = "Raise Dead",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 minute",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none, see text",
        spellResistance = "yes (harmless)",
        description = "Restores life to a creature dead no longer than 1 day/caster level, at the cost of two permanent negative levels.",
    )

    val rayOfEnfeeblement = SpellDef(
        id = "ray_of_enfeeblement",
        name = "Ray of Enfeeblement",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Fortitude half",
        spellResistance = "yes",
        description = "Ranged touch ray inflicts a Strength penalty of 1d6+1 per two caster levels (max 1d6+5).",
    )

    val rayOfExhaustion = SpellDef(
        id = "ray_of_exhaustion",
        name = "Ray of Exhaustion",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Fortitude partial; see text",
        spellResistance = "yes",
        description = "Ranged touch ray leaves the target exhausted, or merely fatigued on a successful save.",
    )

    val rayOfFrost = SpellDef(
        id = "ray_of_frost",
        name = "Ray of Frost",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Ranged touch ray deals 1d3 cold damage.",
    )

    val readMagic = SpellDef(
        id = "read_magic",
        name = "Read Magic",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 0, "cleric" to 0, "druid" to 0, "paladin" to 1, "ranger" to 1, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you decipher magical inscriptions on scrolls, books, and other writings.",
    )

    val reduceAnimal = SpellDef(
        id = "reduce_animal",
        name = "Reduce Animal",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 2, "ranger" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As reduce person, but affects a willing animal of Small to Huge size.",
    )

    val reducePerson = SpellDef(
        id = "reduce_person",
        name = "Reduce Person",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Halves a humanoid's size, dividing weight by 8; +2 Dex, -2 Str, +1 attack/AC.",
    )

    val reducePersonMass = SpellDef(
        id = "reduce_person_mass",
        name = "Reduce Person, Mass",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "As reduce person, affecting one humanoid/level, no two more than 30 ft. apart.",
    )

    val refuge = SpellDef(
        id = "refuge",
        name = "Refuge",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("cleric" to 7, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent until discharged",
        savingThrow = "none",
        spellResistance = "no",
        description = "Enchants an object that instantly teleports its possessor to your abode when broken with a command word.",
    )

    val regenerate = SpellDef(
        id = "regenerate",
        name = "Regenerate",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 7, "druid" to 9),
        castingTime = "3 full rounds",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Regrows severed body parts and cures 4d8+1/caster level (max +35) damage, removing fatigue/exhaustion.",
    )

    val reincarnate = SpellDef(
        id = "reincarnate",
        name = "Reincarnate",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 4),
        castingTime = "10 minutes",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none, see text",
        spellResistance = "yes (harmless)",
        description = "Restores a creature dead no more than a week into a new random young adult body, at the cost of two permanent negative levels.",
    )

    val removeBlindnessDeafness = SpellDef(
        id = "remove_blindness_deafness",
        name = "Remove Blindness/Deafness",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 3, "paladin" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Cures normal or magical blindness or deafness.",
    )

    val removeCurse = SpellDef(
        id = "remove_curse",
        name = "Remove Curse",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 3, "cleric" to 3, "paladin" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Removes curses on a creature or object via a caster level check against each curse's DC.",
    )

    val removeDisease = SpellDef(
        id = "remove_disease",
        name = "Remove Disease",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 3, "druid" to 3, "ranger" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Cures all diseases (and some hazards like green slime) affecting the subject via a caster level check per disease.",
    )

    val removeFear = SpellDef(
        id = "remove_fear",
        name = "Remove Fear",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 1, "cleric" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "10 minutes; see text",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants +4 morale bonus against fear for 10 minutes and suppresses an existing fear effect.",
    )

    val removeParalysis = SpellDef(
        id = "remove_paralysis",
        name = "Remove Paralysis",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 2, "paladin" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none or Will negates (harmless)",
        spellResistance = "no or yes (harmless)",
        description = "Frees one or more creatures from paralysis or magical slowing.",
    )

    val repelMetalOrStone = SpellDef(
        id = "repel_metal_or_stone",
        name = "Repel Metal or Stone",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("druid" to 8),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Pushes metal and stone objects away from you along a 60-ft. line at 40 ft./round.",
    )

    val repelVermin = SpellDef(
        id = "repel_vermin",
        name = "Repel Vermin",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 4, "cleric" to 4, "druid" to 4, "ranger" to 3),
        castingTime = "1 standard action",
        range = "10 ft.",
        duration = "10 min./level (D)",
        savingThrow = "none or Will negates; see text",
        spellResistance = "yes",
        description = "An invisible barrier holds back low-HD vermin and damages higher-HD vermin that push through.",
    )

    val repelWood = SpellDef(
        id = "repel_wood",
        name = "Repel Wood",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 6),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Pushes wooden objects away from you along a 60-ft. line at 40 ft./round.",
    )

    val repulsion = SpellDef(
        id = "repulsion",
        name = "Repulsion",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 7, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "up to 10 ft./level",
        duration = "1 round/level (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "A mobile field prevents creatures that fail a save from approaching you.",
    )

    val resilientSphere = SpellDef(
        id = "resilient_sphere",
        name = "Resilient Sphere",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Reflex negates",
        spellResistance = "yes",
        description = "Encloses a creature in an immobile force sphere that functions as a wall of force.",
    )

    val resistance = SpellDef(
        id = "resistance",
        name = "Resistance",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 0, "cleric" to 0, "druid" to 0, "paladin" to 1, "sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 minute",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+1 resistance bonus on saving throws.",
    )

    val resistEnergy = SpellDef(
        id = "resist_energy",
        name = "Resist Energy",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 2, "druid" to 2, "paladin" to 2, "ranger" to 1, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Fortitude negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants resist energy 10 (20 at CL 7, 30 at CL 11) against a chosen energy type.",
        effectIds = setOf(
            "resist_energy_acid", "resist_energy_cold", "resist_energy_electricity",
            "resist_energy_fire", "resist_energy_sonic",
        ),
    )

    val restoration = SpellDef(
        id = "restoration",
        name = "Restoration",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 4, "paladin" to 4),
        castingTime = "3 rounds",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As lesser restoration, also dispelling temporary negative levels or one permanent negative level.",
    )

    val restorationGreater = SpellDef(
        id = "restoration_greater",
        name = "Restoration, Greater",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "3 rounds",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As lesser restoration, dispelling all negative levels, all drained ability points, and mental effects like insanity or confusion.",
    )

    val restorationLesser = SpellDef(
        id = "restoration_lesser",
        name = "Restoration, Lesser",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 2, "druid" to 2, "paladin" to 1),
        castingTime = "3 rounds",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Dispels ability-reducing effects or cures 1d4 temporary ability damage; eliminates fatigue and improves exhaustion.",
    )

    val resurrection = SpellDef(
        id = "resurrection",
        name = "Resurrection",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 minute",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none, see text",
        spellResistance = "yes (harmless)",
        description = "As raise dead, but restores full hit points and can recall creatures dead up to 10 years/caster level.",
    )

    val reverseGravity = SpellDef(
        id = "reverse_gravity",
        name = "Reverse Gravity",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 8, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none; see text",
        spellResistance = "no",
        description = "Reverses gravity in an area, causing unattached creatures and objects to fall upward.",
    )

    val righteousMight = SpellDef(
        id = "righteous_might",
        name = "Righteous Might",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Doubles your size, granting +4 Str/Con, -2 Dex, +2 natural armor, and DR 5/evil or 5/good (10/ at CL 15).",
        effectIds = setOf("righteous_might_good_caster", "righteous_might_evil_caster"),
    )

    val ropeTrick = SpellDef(
        id = "rope_trick",
        name = "Rope Trick",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Makes a rope rise into the air, leading to a hidden extradimensional space holding up to eight creatures.",
    )

    val rustingGrasp = SpellDef(
        id = "rusting_grasp",
        name = "Rusting Grasp",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Touch destroys nonmagical ferrous metal; melee touch attacks corrode armor AC or destroy weapons, and damage ferrous creatures.",
    )

    val sanctuary = SpellDef(
        id = "sanctuary",
        name = "Sanctuary",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "no",
        description = "Opponents attacking the warded creature must succeed on a Will save or lose that attack action.",
    )

    val scare = SpellDef(
        id = "scare",
        name = "Scare",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level or 1 round; see text for cause fear",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "As cause fear, but frightens all targeted creatures of less than 6 HD, one per three levels.",
    )

    val scintillatingPattern = SpellDef(
        id = "scintillating_pattern",
        name = "Scintillating Pattern",
        school = SpellSchool.ILLUSION,
        subschools = setOf("pattern"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "concentration + 2 rounds",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Colorful lights in a 20-ft.-radius spread confuse, stun, or render unconscious creatures based on their HD.",
    )

    val scorchingRay = SpellDef(
        id = "scorching_ray",
        name = "Scorching Ray",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Fires rays of fire (one plus one per four levels beyond 3rd, max three) each dealing 4d6 fire damage on a ranged touch hit.",
    )

    val screen = SpellDef(
        id = "screen",
        name = "Screen",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "24 hours",
        savingThrow = "none or Will disbelief (if interacted with); see text",
        spellResistance = "no",
        description = "Creates a powerful illusion that automatically deceives scrying and observation of the warded area.",
    )

    val scrying = SpellDef(
        id = "scrying",
        name = "Scrying",
        school = SpellSchool.DIVINATION,
        subschools = setOf("scrying"),
        levelsByClass = mapOf("bard" to 3, "cleric" to 5, "druid" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 hour",
        range = "see text",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Creates a magical sensor to observe a known creature at any distance, if it fails a Will save.",
    )

    val scryingGreater = SpellDef(
        id = "scrying_greater",
        name = "Scrying, Greater",
        school = SpellSchool.DIVINATION,
        subschools = setOf("scrying"),
        levelsByClass = mapOf("bard" to 6, "cleric" to 7, "druid" to 7, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "see text",
        duration = "1 hour/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As scrying, but faster to cast and lets several detection spells function reliably through the sensor.",
    )

    val sculptSound = SpellDef(
        id = "sculpt_sound",
        name = "Sculpt Sound",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level (D)",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Changes the sounds creatures or objects make, creating, deadening, or transforming them.",
    )

    val searingLight = SpellDef(
        id = "searing_light",
        name = "Searing Light",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Ranged touch ray of light deals 1d8/two levels (max 5d8) to living creatures, more to undead and constructs.",
    )

    val secretChest = SpellDef(
        id = "secret_chest",
        name = "Secret Chest",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "see text",
        duration = "60 days or until discharged",
        savingThrow = "none",
        spellResistance = "no",
        description = "Hides a specially crafted chest on the Ethereal Plane, retrievable at will using a replica for up to 60 days.",
    )

    val secretPage = SpellDef(
        id = "secret_page",
        name = "Secret Page",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent",
        savingThrow = "none",
        spellResistance = "no",
        description = "Disguises a page's true contents as another spell or text, revealed only by a chosen password.",
    )

    val secureShelter = SpellDef(
        id = "secure_shelter",
        name = "Secure Shelter",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "10 minutes",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Conjures a sturdy furnished cottage warded with arcane lock and alarm, served by an unseen servant.",
    )

    val seeInvisibility = SpellDef(
        id = "see_invisibility",
        name = "See Invisibility",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you see invisible and ethereal creatures/objects as translucent shapes.",
    )

    val seeming = SpellDef(
        id = "seeming",
        name = "Seeming",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "12 hours (D)",
        savingThrow = "Will negates or Will disbelief (if interacted with); see text",
        spellResistance = "yes or no; see text",
        description = "As disguise self, but changes the appearance of other creatures too, one per two levels.",
    )

    val sending = SpellDef(
        id = "sending",
        name = "Sending",
        school = SpellSchool.EVOCATION,
        levelsByClass = mapOf("cleric" to 4, "sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "see text",
        duration = "1 round; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Sends a 25-word message to a known creature, who can reply immediately.",
    )

    val sepiaSnakeSigil = SpellDef(
        id = "sepia_snake_sigil",
        name = "Sepia Snake Sigil",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("force"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent or until discharged; until released or 1d4 days + 1 day/level; see text",
        savingThrow = "Reflex negates",
        spellResistance = "no",
        description = "Hides a trap in written text that immobilizes a reader who fails a Reflex save in a field of force.",
    )

    val sequester = SpellDef(
        id = "sequester",
        name = "Sequester",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 day/level (D)",
        savingThrow = "none or Will negates (object)",
        spellResistance = "no or yes (object)",
        description = "Hides the target from divination and renders it invisible, leaving it comatose in suspended animation.",
    )

    val shades = SpellDef(
        id = "shades",
        name = "Shades",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "Will disbelief (if interacted with); varies; see text",
        spellResistance = "yes; see text",
        description = "As shadow conjuration, but mimics conjuration spells of 8th level or lower at 80% strength.",
    )

    val shadowConjuration = SpellDef(
        id = "shadow_conjuration",
        name = "Shadow Conjuration",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "Will disbelief (if interacted with); varies; see text",
        spellResistance = "yes; see text",
        description = "Mimics conjuration (summoning/creation) spells of 3rd level or lower at 20% strength against disbelievers.",
    )

    val shadowConjurationGreater = SpellDef(
        id = "shadow_conjuration_greater",
        name = "Shadow Conjuration, Greater",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "Will disbelief (if interacted with); varies; see text",
        spellResistance = "yes; see text",
        description = "As shadow conjuration, but mimics spells of 6th level or lower at 60% strength.",
    )

    val shadowEvocation = SpellDef(
        id = "shadow_evocation",
        name = "Shadow Evocation",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "yes",
        description = "Mimics evocation spells of 4th level or lower at 20% strength against disbelievers.",
    )

    val shadowEvocationGreater = SpellDef(
        id = "shadow_evocation_greater",
        name = "Shadow Evocation, Greater",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "yes",
        description = "As shadow evocation, but mimics spells of 7th level or lower at 60% strength.",
    )

    val shadowWalk = SpellDef(
        id = "shadow_walk",
        name = "Shadow Walk",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Transports you and touched creatures along the Plane of Shadow, allowing rapid travel at 50 miles/hour.",
    )

    val shambler = SpellDef(
        id = "shambler",
        name = "Shambler",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("druid" to 9),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "7 days or 7 months (D); see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates 1d4+2 advanced shambling mounds that aid you in combat or guard a location.",
    )

    val shapechange = SpellDef(
        id = "shapechange",
        name = "Shapechange",
        school = SpellSchool.TRANSMUTATION,
        subschools = setOf("polymorph"),
        levelsByClass = mapOf("druid" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "personal",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you assume nearly any creature form, functioning as alter self, beast shape IV, elemental body IV, form of the dragon III, giant form II, or plant shape III.",
    )

    val shatter = SpellDef(
        id = "shatter",
        name = "Shatter",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("sonic"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates (object); Will negates (object) or Fortitude half; see text",
        spellResistance = "yes",
        description = "Destroys brittle nonmagical objects in a 5-ft. radius, or damages a single object or crystalline creature (1d6/level, max 10d6).",
    )

    val shield = SpellDef(
        id = "shield",
        name = "Shield",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "+4 shield bonus to AC (works vs. incorporeal touch attacks) and negates magic missile.",
    )

    val shieldOfFaith = SpellDef(
        id = "shield_of_faith",
        name = "Shield of Faith",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+2 deflection bonus to AC, +1 more per six caster levels (max +5 at CL 18).",
    )

    val shieldOfLaw = SpellDef(
        id = "shield_of_law",
        name = "Shield of Law",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("lawful"),
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "1 standard action",
        range = "20 ft.",
        duration = "1 round/level (D)",
        savingThrow = "see text",
        spellResistance = "yes (harmless)",
        description = "Grants +4 deflection/resistance, SR 25 vs. chaos, mental-influence protection, and slows chaotic melee attackers.",
    )

    val shieldOther = SpellDef(
        id = "shield_other",
        name = "Shield Other",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 2, "paladin" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "+1 deflection/resistance to the subject, who takes half hp damage while you take the other half.",
    )

    val shillelagh = SpellDef(
        id = "shillelagh",
        name = "Shillelagh",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Your club or quarterstaff gains +1 enhancement and deals damage as if two size categories larger, usable only by you.",
    )

    val shrinkItem = SpellDef(
        id = "shrink_item",
        name = "Shrink Item",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 day/level; see text",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Shrinks a nonmagical object to 1/16 size in each dimension; restorable by tossing it down or a command word.",
    )

    val shockingGrasp = SpellDef(
        id = "shocking_grasp",
        name = "Shocking Grasp",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("electricity"),
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Melee touch attack deals 1d6 electricity damage/caster level (max 5d6); +3 to hit vs. metal-armored foes.",
    )

    val shout = SpellDef(
        id = "shout",
        name = "Shout",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("sonic"),
        levelsByClass = mapOf("bard" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "30 ft.",
        duration = "instantaneous",
        savingThrow = "Fortitude partial or Reflex negates (object); see text",
        spellResistance = "yes (object)",
        description = "Cone deafens creatures for 2d6 rounds and deals 5d6 sonic damage, plus extra damage to crystalline/brittle objects.",
    )

    val shoutGreater = SpellDef(
        id = "shout_greater",
        name = "Shout, Greater",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("sonic"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "instantaneous",
        savingThrow = "Fortitude partial or Reflex negates (object); see text",
        spellResistance = "yes (object)",
        description = "As shout, but deals 10d6 sonic damage and stuns for 1 round plus deafens for 4d6 rounds.",
    )

    val silence = SpellDef(
        id = "silence",
        name = "Silence",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2),
        castingTime = "1 round",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "Will negates; see text or none (object)",
        spellResistance = "yes; see text or no (object)",
        description = "Creates a 20-ft.-radius zone of total silence, blocking verbal spellcasting and sonic effects.",
    )

    val silentImage = SpellDef(
        id = "silent_image",
        name = "Silent Image",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "Creates a visual-only illusion of an object, creature, or force that you can move while concentrating.",
    )

    val simulacrum = SpellDef(
        id = "simulacrum",
        name = "Simulacrum",
        school = SpellSchool.ILLUSION,
        subschools = setOf("shadow"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "12 hours",
        range = "0 ft.",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates a partially real duplicate of a creature, formed from ice or snow, with a fraction of the original's abilities.",
    )

    val slayLiving = SpellDef(
        id = "slay_living",
        name = "Slay Living",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death"),
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Fortitude partial",
        spellResistance = "yes",
        description = "Melee touch attack deals 12d6+1/level damage, or 3d6+1/level on a successful Fortitude save.",
    )

    val sleep = SpellDef(
        id = "sleep",
        name = "Sleep",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 round",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Puts up to 4 HD of living creatures into magical slumber, rendering them helpless.",
    )

    val sleetStorm = SpellDef(
        id = "sleet_storm",
        name = "Sleet Storm",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("cold"),
        levelsByClass = mapOf("druid" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Blinding sleet blocks sight and ices the ground in a 40-ft.-radius cylinder, causing falls and extinguishing small fires.",
    )

    val slow = SpellDef(
        id = "slow",
        name = "Slow",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Staggers affected creatures to a single action per turn, half speed, and -1 attack/AC/Reflex.",
    )

    val snare = SpellDef(
        id = "snare",
        name = "Snare",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 3, "ranger" to 2),
        castingTime = "3 rounds",
        range = "touch",
        duration = "until triggered or broken",
        savingThrow = "none",
        spellResistance = "no",
        description = "Enchants a cord into a hidden trap that snares and entangles or lifts a creature that steps into it.",
    )

    val softenEarthAndStone = SpellDef(
        id = "soften_earth_and_stone",
        name = "Soften Earth and Stone",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("druid" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Softens natural earth/stone into mud, loose dirt, or clay over a 10-ft. square/level area, hindering movement.",
    )

    val solidFog = SpellDef(
        id = "solid_fog",
        name = "Solid Fog",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "As fog cloud, but also halves movement speed and imposes -2 melee attack/damage within the cloud.",
    )

    val songOfDiscord = SpellDef(
        id = "song_of_discord",
        name = "Song of Discord",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting", "sonic"),
        levelsByClass = mapOf("bard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Creatures in a 20-ft.-radius spread have a 50% chance each round to attack their nearest neighbor instead of acting normally.",
    )

    val soulBind = SpellDef(
        id = "soul_bind",
        name = "Soul Bind",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "permanent",
        savingThrow = "Will negates",
        spellResistance = "no",
        description = "Traps a newly dead creature's soul in a gem, preventing all forms of resurrection until the gem is destroyed or dispelled.",
    )

    val soundBurst = SpellDef(
        id = "sound_burst",
        name = "Sound Burst",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("sonic"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Fortitude partial",
        spellResistance = "yes",
        description = "10-ft.-radius burst deals 1d8 sonic damage and stuns for 1 round unless the target succeeds on a Fortitude save.",
    )

    val speakWithAnimals = SpellDef(
        id = "speak_with_animals",
        name = "Speak with Animals",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 3, "druid" to 1, "ranger" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you ask questions of and receive answers from animals.",
    )

    val speakWithDead = SpellDef(
        id = "speak_with_dead",
        name = "Speak with Dead",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("language-dependent"),
        levelsByClass = mapOf("cleric" to 3),
        castingTime = "10 minutes",
        range = "10 ft.",
        duration = "1 min./level",
        savingThrow = "Will negates; see text",
        spellResistance = "no",
        description = "Animates a corpse to answer questions with the knowledge it held in life.",
    )

    val speakWithPlants = SpellDef(
        id = "speak_with_plants",
        name = "Speak with Plants",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 4, "druid" to 3, "ranger" to 2),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you communicate with normal plants and plant creatures.",
    )

    val spectralHand = SpellDef(
        id = "spectral_hand",
        name = "Spectral Hand",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "A ghostly hand delivers touch-range spells of 4th level or lower at range, granting +2 on the touch attack.",
    )

    val spellImmunity = SpellDef(
        id = "spell_immunity",
        name = "Spell Immunity",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants unbeatable immunity to one specified 4th-level or lower spell per four caster levels.",
    )

    val spellImmunityGreater = SpellDef(
        id = "spell_immunity_greater",
        name = "Spell Immunity, Greater",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "As spell immunity, but the immunity applies to spells of 8th level or lower.",
    )

    val spellResistance = SpellDef(
        id = "spell_resistance",
        name = "Spell Resistance",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("cleric" to 5),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants the target spell resistance equal to 12 + your caster level.",
    )

    val spellstaff = SpellDef(
        id = "spellstaff",
        name = "Spellstaff",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 6),
        castingTime = "10 minutes",
        range = "touch",
        duration = "permanent until discharged (D)",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Stores one of your spells in a quarterstaff, castable later without using a normal spell slot.",
    )

    val spellTurning = SpellDef(
        id = "spell_turning",
        name = "Spell Turning",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "until expended or 10 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Reflects targeted spells back at their caster for 1d4+6 spell levels' worth of protection.",
    )

    val spiderClimb = SpellDef(
        id = "spider_climb",
        name = "Spider Climb",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants a climb speed of 20 ft. and +8 racial bonus on Climb checks, letting the subject scale walls and ceilings.",
    )

    val spikeGrowth = SpellDef(
        id = "spike_growth",
        name = "Spike Growth",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 3, "ranger" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 hour/level (D)",
        savingThrow = "Reflex partial",
        spellResistance = "yes",
        description = "Turns vegetation or roots into hidden spikes, dealing 1d4 piercing damage per 5 ft. moved and possibly halving speed.",
    )

    val spikeStones = SpellDef(
        id = "spike_stones",
        name = "Spike Stones",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("druid" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 hour/level (D)",
        savingThrow = "Reflex partial",
        spellResistance = "yes",
        description = "Shapes rocky ground into hidden spikes, halving speed and dealing 1d8 piercing damage per 5 ft. moved.",
    )

    val spiritualWeapon = SpellDef(
        id = "spiritual_weapon",
        name = "Spiritual Weapon",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Conjures a force weapon that attacks a designated foe each round for 1d8 + 1/three levels (max +5) force damage.",
    )

    val stabilize = SpellDef(
        id = "stabilize",
        name = "Stabilize",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 0, "druid" to 0),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Stabilizes a dying creature at -1 or fewer hit points, preventing further hit point loss unless it takes new damage.",
    )

    val statue = SpellDef(
        id = "statue",
        name = "Statue",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 round",
        range = "touch",
        duration = "1 hour/level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Turns the subject to solid stone with hardness 8, reversible to normal form as a free action at will.",
    )

    val status = SpellDef(
        id = "status",
        name = "Status",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Lets you mentally monitor the direction, distance, and condition of touched allies on the same plane.",
    )

    val stinkingCloud = SpellDef(
        id = "stinking_cloud",
        name = "Stinking Cloud",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "Fortitude negates; see text",
        spellResistance = "no",
        description = "As fog cloud, but nauseates living creatures within it and briefly after they leave.",
    )

    val stoneShape = SpellDef(
        id = "stone_shape",
        name = "Stone Shape",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("cleric" to 3, "druid" to 3, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "no",
        description = "Reshapes a touched piece of stone of up to 10 cu. ft. + 1 cu. ft./level into any crude form.",
    )

    val stoneskin = SpellDef(
        id = "stoneskin",
        name = "Stoneskin",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("druid" to 5, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level or until discharged",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Grants DR 10/adamantine until it absorbs 10 damage/caster level (max 150).",
    )

    val stoneTell = SpellDef(
        id = "stone_tell",
        name = "Stone Tell",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("druid" to 6),
        castingTime = "10 minutes",
        range = "personal",
        duration = "1 min./level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you speak with natural or worked stone, learning what has touched it or is hidden nearby.",
    )

    val stoneToFlesh = SpellDef(
        id = "stone_to_flesh",
        name = "Stone to Flesh",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Fortitude negates (object); see text",
        spellResistance = "yes",
        description = "Restores a petrified creature to normal (with a DC 15 Fortitude save to survive), or converts a mass of stone into inert flesh.",
    )

    val stormOfVengeance = SpellDef(
        id = "storm_of_vengeance",
        name = "Storm of Vengeance",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("cleric" to 9, "druid" to 9),
        castingTime = "1 round",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration (maximum 10 rounds) (D)",
        savingThrow = "see text",
        spellResistance = "yes",
        description = "Summons a huge storm cloud that deafens, then rains acid, lightning bolts, hail, and finally obscuring wind/rain each round you concentrate.",
    )

    val suggestion = SpellDef(
        id = "suggestion",
        name = "Suggestion",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("language-dependent", "mind-affecting"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level or until completed",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Compels a creature to follow a suggested course of action that sounds reasonable.",
    )

    val suggestionMass = SpellDef(
        id = "suggestion_mass",
        name = "Suggestion, Mass",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("language-dependent", "mind-affecting"),
        levelsByClass = mapOf("bard" to 5, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 hour/level or until completed",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As suggestion, affecting one creature/level, no two more than 30 ft. apart, all given the same suggestion.",
    )

    val summonInstrument = SpellDef(
        id = "summon_instrument",
        name = "Summon Instrument",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 0),
        castingTime = "1 round",
        range = "0 ft.",
        duration = "1 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons one handheld musical instrument that plays only for you.",
    )

    val summonMonsterI = SpellDef(
        id = "summon_monster_i",
        name = "Summon Monster I",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 1, "cleric" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons one extraplanar creature from the 1st-level summon list to fight for you.",
    )

    val summonMonsterII = SpellDef(
        id = "summon_monster_ii",
        name = "Summon Monster II",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 2, "cleric" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 2nd-level list, or 1d3 creatures from the 1st-level list.",
    )

    val summonMonsterIII = SpellDef(
        id = "summon_monster_iii",
        name = "Summon Monster III",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 3, "cleric" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 3rd-level list, or multiple creatures from a lower-level list.",
    )

    val summonMonsterIV = SpellDef(
        id = "summon_monster_iv",
        name = "Summon Monster IV",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 4, "cleric" to 4, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 4th-level list, or multiple creatures from a lower-level list.",
    )

    val summonMonsterV = SpellDef(
        id = "summon_monster_v",
        name = "Summon Monster V",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 5, "cleric" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 5th-level list, or multiple creatures from a lower-level list.",
    )

    val summonMonsterVI = SpellDef(
        id = "summon_monster_vi",
        name = "Summon Monster VI",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 6, "cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 6th-level list, or multiple creatures from a lower-level list.",
    )

    val summonMonsterVII = SpellDef(
        id = "summon_monster_vii",
        name = "Summon Monster VII",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("cleric" to 7, "sorcerer" to 7, "wizard" to 7),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 7th-level list, or multiple creatures from a lower-level list.",
    )

    val summonMonsterVIII = SpellDef(
        id = "summon_monster_viii",
        name = "Summon Monster VIII",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 8th-level list, or multiple creatures from a lower-level list.",
    )

    val summonMonsterIX = SpellDef(
        id = "summon_monster_ix",
        name = "Summon Monster IX",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("cleric" to 9, "sorcerer" to 9, "wizard" to 9),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon monster I, but from the 9th-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyI = SpellDef(
        id = "summon_natures_ally_i",
        name = "Summon Nature's Ally I",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 1, "ranger" to 1),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons one natural creature from the 1st-level list to fight for you.",
    )

    val summonNaturesAllyII = SpellDef(
        id = "summon_natures_ally_ii",
        name = "Summon Nature's Ally II",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 2, "ranger" to 2),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 2nd-level list, or 1d3 creatures from the 1st-level list.",
    )

    val summonNaturesAllyIII = SpellDef(
        id = "summon_natures_ally_iii",
        name = "Summon Nature's Ally III",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 3, "ranger" to 3),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 3rd-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyIV = SpellDef(
        id = "summon_natures_ally_iv",
        name = "Summon Nature's Ally IV",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 4, "ranger" to 4),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 4th-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyV = SpellDef(
        id = "summon_natures_ally_v",
        name = "Summon Nature's Ally V",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 5),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 5th-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyVI = SpellDef(
        id = "summon_natures_ally_vi",
        name = "Summon Nature's Ally VI",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 6),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 6th-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyVII = SpellDef(
        id = "summon_natures_ally_vii",
        name = "Summon Nature's Ally VII",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 7),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 7th-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyVIII = SpellDef(
        id = "summon_natures_ally_viii",
        name = "Summon Nature's Ally VIII",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 8),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 8th-level list, or multiple creatures from a lower-level list.",
    )

    val summonNaturesAllyIX = SpellDef(
        id = "summon_natures_ally_ix",
        name = "Summon Nature's Ally IX",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("druid" to 9),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "As summon nature's ally I, but from the 9th-level list, or multiple creatures from a lower-level list.",
    )

    val summonSwarm = SpellDef(
        id = "summon_swarm",
        name = "Summon Swarm",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("bard" to 2, "druid" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 round",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "concentration + 2 rounds",
        savingThrow = "none",
        spellResistance = "no",
        description = "Summons a swarm of bats, rats, or spiders that attacks the nearest creature, uncontrolled by you.",
    )

    val sunbeam = SpellDef(
        id = "sunbeam",
        name = "Sunbeam",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("druid" to 7),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "1 round/level or until all beams are exhausted",
        savingThrow = "Reflex negates and Reflex half; see text",
        spellResistance = "yes",
        description = "Evokes a line of light each round (one per three levels, max six) blinding and dealing 4d6 damage, double to sunlight-vulnerable creatures.",
    )

    val sunburst = SpellDef(
        id = "sunburst",
        name = "Sunburst",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("light"),
        levelsByClass = mapOf("druid" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "Reflex partial; see text",
        spellResistance = "yes",
        description = "80-ft.-radius burst blinds and deals 6d6 damage (double to sunlight-vulnerable creatures); harms undead/oozes further and dispels weaker darkness.",
    )

    val symbolOfDeath = SpellDef(
        id = "symbol_of_death",
        name = "Symbol of Death",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death"),
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "A triggered rune kills creatures within 60 ft. totaling up to 150 hp, until its hp pool or duration is spent.",
    )

    val symbolOfFear = SpellDef(
        id = "symbol_of_fear",
        name = "Symbol of Fear",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As symbol of death, but panics creatures within 60 ft. for 1 round/caster level instead.",
    )

    val symbolOfInsanity = SpellDef(
        id = "symbol_of_insanity",
        name = "Symbol of Insanity",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 8, "sorcerer" to 8, "wizard" to 8),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As symbol of death, but permanently drives creatures insane (as insanity) instead, with no hit point limit.",
    )

    val symbolOfPain = SpellDef(
        id = "symbol_of_pain",
        name = "Symbol of Pain",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "As symbol of death, but inflicts -4 on attacks/skill/ability checks for an hour after leaving the area, with no hit point limit.",
    )

    val symbolOfPersuasion = SpellDef(
        id = "symbol_of_persuasion",
        name = "Symbol of Persuasion",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("charm"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As symbol of death, but charms creatures within 60 ft. (as charm monster) for 1 hour/caster level, with no hit point limit.",
    )

    val symbolOfSleep = SpellDef(
        id = "symbol_of_sleep",
        name = "Symbol of Sleep",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As symbol of death, but puts creatures of 10 HD or less within 60 ft. into an unwakeable slumber for 3d6x10 minutes.",
    )

    val symbolOfStunning = SpellDef(
        id = "symbol_of_stunning",
        name = "Symbol of Stunning",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 7, "sorcerer" to 7, "wizard" to 7),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As symbol of death, but stuns creatures within 60 ft. for 1d6 rounds instead.",
    )

    val symbolOfWeakness = SpellDef(
        id = "symbol_of_weakness",
        name = "Symbol of Weakness",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 7, "sorcerer" to 7, "wizard" to 7),
        castingTime = "10 minutes",
        range = "0 ft.; see text",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "As symbol of death, but deals 3d6 Strength damage to creatures within 60 ft. instead, each only once, with no hit point limit.",
    )

    val sympatheticVibration = SpellDef(
        id = "sympathetic_vibration",
        name = "Sympathetic Vibration",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("sonic"),
        levelsByClass = mapOf("bard" to 6),
        castingTime = "10 minutes",
        range = "touch",
        duration = "up to 1 round/level",
        savingThrow = "none; see text",
        spellResistance = "yes",
        description = "Attunes to a freestanding structure, causing it to shake and take damage each round you maintain the effect.",
    )

    val sympathy = SpellDef(
        id = "sympathy",
        name = "Sympathy",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("druid" to 9, "sorcerer" to 8, "wizard" to 8),
        castingTime = "1 hour",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "2 hours/level (D)",
        savingThrow = "Will negates; see text",
        spellResistance = "yes",
        description = "Makes a location or object magically attractive to a specified kind or alignment of creature, compelling them to approach and stay.",
    )

    val telekinesis = SpellDef(
        id = "telekinesis",
        name = "Telekinesis",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration (up to 1 round/level) or instantaneous; see text",
        savingThrow = "Will negates (object) or none; see text",
        spellResistance = "yes (object); see text",
        description = "Moves objects/creatures as a sustained force, performs a combat maneuver, or hurls objects/creatures as a violent thrust.",
    )

    val telekineticSphere = SpellDef(
        id = "telekinetic_sphere",
        name = "Telekinetic Sphere",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Reflex negates (object)",
        spellResistance = "yes (object)",
        description = "As resilient sphere, but its contents become nearly weightless and the sphere can be moved telekinetically.",
    )

    val telepathicBond = SpellDef(
        id = "telepathic_bond",
        name = "Telepathic Bond",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Forges telepathic communication among you and willing creatures, one per three levels, regardless of distance or language.",
    )

    val teleport = SpellDef(
        id = "teleport",
        name = "Teleport",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "personal and touch",
        duration = "instantaneous",
        savingThrow = "none and Will negates (object)",
        spellResistance = "no and yes (object)",
        description = "Instantly transports you and willing touched creatures/objects up to 100 miles/caster level, with accuracy based on familiarity with the destination.",
    )

    val teleportGreater = SpellDef(
        id = "teleport_greater",
        name = "Teleport, Greater",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal and touch",
        duration = "instantaneous",
        savingThrow = "none and Will negates (object)",
        spellResistance = "no and yes (object)",
        description = "As teleport, but unlimited range with no chance of landing off target, given a reliable description of the destination.",
    )

    val teleportObject = SpellDef(
        id = "teleport_object",
        name = "Teleport Object",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "As teleport, but teleports a touched object of up to 50 lbs./level instead of you.",
    )

    val teleportationCircle = SpellDef(
        id = "teleportation_circle",
        name = "Teleportation Circle",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "10 minutes",
        range = "0 ft.",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Creates a circle that teleports (as greater teleport) any creature stepping on it to a designated destination.",
    )

    val temporalStasis = SpellDef(
        id = "temporal_stasis",
        name = "Temporal Stasis",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action",
        range = "touch",
        duration = "permanent",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Melee touch places a creature into permanent suspended animation until dispelled or freed.",
    )

    val timeStop = SpellDef(
        id = "time_stop",
        name = "Time Stop",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1d4+1 rounds (apparent time); see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you act freely for 1d4+1 rounds while other creatures are frozen and cannot be targeted by you.",
    )

    val tinyHut = SpellDef(
        id = "tiny_hut",
        name = "Tiny Hut",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("bard" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "20 ft.",
        duration = "2 hours/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates a 20-ft.-radius opaque dome of force sheltering you and up to nine others from weather and missiles.",
    )

    val tongues = SpellDef(
        id = "tongues",
        name = "Tongues",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("bard" to 2, "cleric" to 4, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "no",
        description = "Grants the subject the ability to speak and understand any intelligent creature's language.",
    )

    val touchOfFatigue = SpellDef(
        id = "touch_of_fatigue",
        name = "Touch of Fatigue",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 0, "wizard" to 0),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 round/level",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "Melee touch attack fatigues the target for the duration.",
    )

    val touchOfIdiocy = SpellDef(
        id = "touch_of_idiocy",
        name = "Touch of Idiocy",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level",
        savingThrow = "no",
        spellResistance = "yes",
        description = "Melee touch attack inflicts a 1d6 penalty to Intelligence, Wisdom, and Charisma.",
    )

    val transformation = SpellDef(
        id = "transformation",
        name = "Transformation",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 round/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Turns you into a combat-focused fighting machine with +4 physical stats, +4 natural armor, weapon proficiencies, and full BAB, at the cost of spellcasting.",
    )

    val transmuteMetalToWood = SpellDef(
        id = "transmute_metal_to_wood",
        name = "Transmute Metal to Wood",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 7),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "instantaneous",
        savingThrow = "none",
        spellResistance = "yes (object; see text)",
        description = "Turns all metal objects in a 40-ft.-radius burst to wood, weakening any weapons or armor affected.",
    )

    val transmuteMudToRock = SpellDef(
        id = "transmute_mud_to_rock",
        name = "Transmute Mud to Rock",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("druid" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "permanent",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Permanently turns mud or quicksand in up to two 10-ft. cubes/level into soft stone.",
    )

    val transmuteRockToMud = SpellDef(
        id = "transmute_rock_to_mud",
        name = "Transmute Rock to Mud",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("earth"),
        levelsByClass = mapOf("druid" to 5, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "permanent; see text",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Turns natural rock in up to two 10-ft. cubes/level into mud, mired creatures moving at 5 ft. with -2 attack/AC.",
    )

    val transportViaPlants = SpellDef(
        id = "transport_via_plants",
        name = "Transport via Plants",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("druid" to 6),
        castingTime = "1 standard action",
        range = "unlimited",
        duration = "1 round",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you enter a living plant and emerge from another plant of the same kind any distance away.",
    )

    val trapTheSoul = SpellDef(
        id = "trap_the_soul",
        name = "Trap the Soul",
        school = SpellSchool.CONJURATION,
        subschools = setOf("summoning"),
        levelsByClass = mapOf("sorcerer" to 8, "wizard" to 8),
        castingTime = "1 standard action or see text",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "permanent; see text",
        savingThrow = "see text",
        spellResistance = "yes; see text",
        description = "Forces a creature's life force and body into a gem, releasable only by breaking the gem.",
    )

    val treeShape = SpellDef(
        id = "tree_shape",
        name = "Tree Shape",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 2, "ranger" to 3),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Turns you into a Large tree or shrub, granting +10 natural armor and immunity to critical hits.",
    )

    val treeStride = SpellDef(
        id = "tree_stride",
        name = "Tree Stride",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("druid" to 5, "ranger" to 4),
        castingTime = "1 standard action",
        range = "personal",
        duration = "1 hour/level or until expended; see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Lets you step into a tree and teleport to another tree of the same kind within a range depending on tree type.",
    )

    val trueResurrection = SpellDef(
        id = "true_resurrection",
        name = "True Resurrection",
        school = SpellSchool.CONJURATION,
        subschools = setOf("healing"),
        levelsByClass = mapOf("cleric" to 9),
        castingTime = "10 minutes",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "none, see text",
        spellResistance = "yes (harmless)",
        description = "As raise dead, but restores full hp/spells with no negative levels, works even without remains, and reaches 10 years/caster level.",
    )

    val trueSeeing = SpellDef(
        id = "true_seeing",
        name = "True Seeing",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("cleric" to 5, "druid" to 7, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min./level",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Lets the subject see through darkness, illusions, and disguises, and see invisible/ethereal things within 120 ft.",
    )

    val trueStrike = SpellDef(
        id = "true_strike",
        name = "True Strike",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "personal",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "Grants a +20 insight bonus on your next single attack roll.",
    )

    val undeathToDeath = SpellDef(
        id = "undeath_to_death",
        name = "Undeath to Death",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("cleric" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "As circle of death, but destroys undead creatures totaling up to 2d4 HD/caster level within a 40-ft.-radius burst.",
    )

    val undetectableAlignment = SpellDef(
        id = "undetectable_alignment",
        name = "Undetectable Alignment",
        school = SpellSchool.ABJURATION,
        levelsByClass = mapOf("bard" to 1, "cleric" to 2, "paladin" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "24 hours",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Conceals a creature's or object's alignment from all divination.",
    )

    val unhallow = SpellDef(
        id = "unhallow",
        name = "Unhallow",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 5, "druid" to 5),
        castingTime = "24 hours",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "see text",
        description = "Makes a site unholy: wards vs. good, boosts negative/positive channeled energy DCs, and fixes one spell effect for a year.",
    )

    val unholyAura = SpellDef(
        id = "unholy_aura",
        name = "Unholy Aura",
        school = SpellSchool.ABJURATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 8),
        castingTime = "1 standard action",
        range = "20 ft.",
        duration = "1 round/level (D)",
        savingThrow = "see text",
        spellResistance = "yes (harmless)",
        description = "Grants +4 deflection/resistance, SR 25 vs. good, mental-influence protection, and Str damage to good melee attackers.",
    )

    val unholyBlight = SpellDef(
        id = "unholy_blight",
        name = "Unholy Blight",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("evil"),
        levelsByClass = mapOf("cleric" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous (1d4 rounds); see text",
        savingThrow = "Will partial",
        spellResistance = "yes",
        description = "20-ft.-radius spread harms good creatures for 1d8/two levels (max 5d8) and sickens them; neutral creatures take half.",
    )

    val unseenServant = SpellDef(
        id = "unseen_servant",
        name = "Unseen Servant",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 hour/level",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates an invisible, mindless servant that performs simple tasks like fetching and cleaning.",
    )

    val vampiricTouch = SpellDef(
        id = "vampiric_touch",
        name = "Vampiric Touch",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous/1 hour; see text",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Melee touch deals 1d6 damage/two caster levels (max 10d6) and grants you an equal number of temporary hit points.",
    )

    val veil = SpellDef(
        id = "veil",
        name = "Veil",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 6, "sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "concentration + 1 hour/level (D)",
        savingThrow = "Will negates; see text",
        spellResistance = "yes; see text",
        description = "Changes the appearance of subjects to resemble any creature you choose for the duration.",
    )

    val ventriloquism = SpellDef(
        id = "ventriloquism",
        name = "Ventriloquism",
        school = SpellSchool.ILLUSION,
        subschools = setOf("figment"),
        levelsByClass = mapOf("bard" to 1, "sorcerer" to 1, "wizard" to 1),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level (D)",
        savingThrow = "Will disbelief (if interacted with)",
        spellResistance = "no",
        description = "Throws your voice to seem to come from elsewhere.",
    )

    val virtue = SpellDef(
        id = "virtue",
        name = "Virtue",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 0, "druid" to 0, "paladin" to 1),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 min.",
        savingThrow = "none",
        spellResistance = "yes (harmless)",
        description = "Grants the subject 1 temporary hit point.",
    )

    val vision = SpellDef(
        id = "vision",
        name = "Vision",
        school = SpellSchool.DIVINATION,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "personal",
        duration = "see text",
        savingThrow = "none",
        spellResistance = "no",
        description = "As legend lore, but faster; success is checked via a caster level check against a DC based on prior knowledge, leaving you fatigued afterward.",
    )

    val wailOfTheBanshee = SpellDef(
        id = "wail_of_the_banshee",
        name = "Wail of the Banshee",
        school = SpellSchool.NECROMANCY,
        descriptors = setOf("death", "sonic"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Fortitude negates",
        spellResistance = "yes",
        description = "A deadly scream deals 10 damage/caster level to up to one creature/level in a 40-ft.-radius spread.",
    )

    val wallOfFire = SpellDef(
        id = "wall_of_fire",
        name = "Wall of Fire",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("fire"),
        levelsByClass = mapOf("druid" to 5, "sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "concentration + 1 round/level",
        savingThrow = "none",
        spellResistance = "yes",
        description = "Creates a wall or ring of fire dealing 2d4/1d4 fire damage to nearby creatures and 2d6+1/level to those passing through.",
    )

    val wallOfForce = SpellDef(
        id = "wall_of_force",
        name = "Wall of Force",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("force"),
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 round/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates an invisible wall of force up to one 10-ft. square/level, immune to most attacks except disintegrate.",
    )

    val wallOfIce = SpellDef(
        id = "wall_of_ice",
        name = "Wall of Ice",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("cold"),
        levelsByClass = mapOf("sorcerer" to 4, "wizard" to 4),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 min./level",
        savingThrow = "Reflex negates; see text",
        spellResistance = "yes",
        description = "Creates an anchored plane or hemisphere of ice that blocks passage and deals cold damage to those breaching it.",
    )

    val wallOfIron = SpellDef(
        id = "wall_of_iron",
        name = "Wall of Iron",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 6, "wizard" to 6),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Creates a flat iron wall up to one 5-ft. square/level, optionally tippable to crush creatures beneath it.",
    )

    val wallOfStone = SpellDef(
        id = "wall_of_stone",
        name = "Wall of Stone",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        descriptors = setOf("earth"),
        levelsByClass = mapOf("cleric" to 5, "druid" to 6, "sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "see text",
        spellResistance = "no",
        description = "Creates a stone wall merging with existing rock, up to one 5-ft. square/level, in nearly any shape.",
    )

    val wallOfThorns = SpellDef(
        id = "wall_of_thorns",
        name = "Wall of Thorns",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("druid" to 5),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "10 min./level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Creates a barrier of thorny brush up to one 10-ft. cube/level, dealing piercing damage to creatures moving through it.",
    )

    val warpWood = SpellDef(
        id = "warp_wood",
        name = "Warp Wood",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Permanently bends and warps up to one Small wooden object/level, ruining ranged weapons and weakening melee ones.",
    )

    val waterBreathing = SpellDef(
        id = "water_breathing",
        name = "Water Breathing",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("cleric" to 3, "druid" to 3, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "2 hours/level; see text",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Lets touched creatures breathe water freely, with duration divided among all subjects.",
    )

    val waterWalk = SpellDef(
        id = "water_walk",
        name = "Water Walk",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("water"),
        levelsByClass = mapOf("cleric" to 3, "ranger" to 3),
        castingTime = "1 standard action",
        range = "touch",
        duration = "10 min./level (D)",
        savingThrow = "Will negates (harmless)",
        spellResistance = "yes (harmless)",
        description = "Lets touched creatures tread on any liquid surface as if it were solid ground.",
    )

    val wavesOfExhaustion = SpellDef(
        id = "waves_of_exhaustion",
        name = "Waves of Exhaustion",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 7, "wizard" to 7),
        castingTime = "1 standard action",
        range = "60 ft.",
        duration = "instantaneous",
        savingThrow = "no",
        spellResistance = "yes",
        description = "A cone of negative energy exhausts all living creatures in the area.",
    )

    val wavesOfFatigue = SpellDef(
        id = "waves_of_fatigue",
        name = "Waves of Fatigue",
        school = SpellSchool.NECROMANCY,
        levelsByClass = mapOf("sorcerer" to 5, "wizard" to 5),
        castingTime = "1 standard action",
        range = "30 ft.",
        duration = "instantaneous",
        savingThrow = "no",
        spellResistance = "yes",
        description = "A cone of negative energy fatigues all living creatures in the area.",
    )

    val web = SpellDef(
        id = "web",
        name = "Web",
        school = SpellSchool.CONJURATION,
        subschools = setOf("creation"),
        levelsByClass = mapOf("sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "10 min./level (D)",
        savingThrow = "Reflex negates; see text",
        spellResistance = "no",
        description = "Fills a 20-ft.-radius spread with sticky strands that grapple creatures and create difficult, flammable terrain.",
    )

    val weird = SpellDef(
        id = "weird",
        name = "Weird",
        school = SpellSchool.ILLUSION,
        subschools = setOf("phantasm"),
        descriptors = setOf("fear", "mind-affecting"),
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "instantaneous",
        savingThrow = "Will disbelief, then Fortitude partial; see text",
        spellResistance = "yes",
        description = "As phantasmal killer, but affects multiple creatures; on a successful Fortitude save each still takes 3d6 damage, is stunned, and takes 1d4 Str damage.",
    )

    val whirlwind = SpellDef(
        id = "whirlwind",
        name = "Whirlwind",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("druid" to 8),
        castingTime = "1 standard action",
        range = "long (400 ft. + 40 ft./level)",
        duration = "1 round/level (D)",
        savingThrow = "Reflex negates; see text",
        spellResistance = "yes",
        description = "Creates a controllable cyclone that damages and can pick up and hold Large or smaller creatures.",
    )

    val whisperingWind = SpellDef(
        id = "whispering_wind",
        name = "Whispering Wind",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("bard" to 2, "sorcerer" to 2, "wizard" to 2),
        castingTime = "1 standard action",
        range = "1 mile/level",
        duration = "no more than 1 hour/level or until discharged (destination is reached)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Sends a 25-word message or brief sound to a familiar location within range.",
    )

    val windWalk = SpellDef(
        id = "wind_walk",
        name = "Wind Walk",
        school = SpellSchool.TRANSMUTATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("cleric" to 6, "druid" to 7),
        castingTime = "1 standard action",
        range = "touch",
        duration = "1 hour/level (D); see text",
        savingThrow = "no and Will negates (harmless)",
        spellResistance = "no and yes (harmless)",
        description = "Turns you and touched creatures into cloudlike vapor able to fly at high speed.",
    )

    val windWall = SpellDef(
        id = "wind_wall",
        name = "Wind Wall",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("air"),
        levelsByClass = mapOf("cleric" to 3, "druid" to 3, "ranger" to 2, "sorcerer" to 3, "wizard" to 3),
        castingTime = "1 standard action",
        range = "medium (100 ft. + 10 ft./level)",
        duration = "1 round/level",
        savingThrow = "none; see text",
        spellResistance = "yes",
        description = "Creates a wall of roaring wind that deflects arrows, small flying creatures, and loose objects.",
    )

    val wish = SpellDef(
        id = "wish",
        name = "Wish",
        school = SpellSchool.UNIVERSAL,
        levelsByClass = mapOf("sorcerer" to 9, "wizard" to 9),
        castingTime = "1 standard action",
        range = "see text",
        duration = "see text",
        savingThrow = "none, see text",
        spellResistance = "yes",
        description = "The mightiest spell: duplicates lower-level spells, grants inherent ability bonuses, heals afflictions, revives the dead, or alters reality.",
    )

    val woodShape = SpellDef(
        id = "wood_shape",
        name = "Wood Shape",
        school = SpellSchool.TRANSMUTATION,
        levelsByClass = mapOf("druid" to 2),
        castingTime = "1 standard action",
        range = "touch",
        duration = "instantaneous",
        savingThrow = "Will negates (object)",
        spellResistance = "yes (object)",
        description = "Reshapes a touched piece of wood of up to 10 cu. ft. + 1 cu. ft./level into any crude form.",
    )

    val wordOfRecall = SpellDef(
        id = "word_of_recall",
        name = "Word of Recall",
        school = SpellSchool.CONJURATION,
        subschools = setOf("teleportation"),
        levelsByClass = mapOf("cleric" to 6, "druid" to 8),
        castingTime = "1 standard action",
        range = "unlimited",
        duration = "instantaneous",
        savingThrow = "none or Will negates (harmless, object)",
        spellResistance = "no or yes (harmless, object)",
        description = "Instantly teleports you and willing companions back to a predesignated sanctuary anywhere on the same plane.",
    )

    val wordOfChaos = SpellDef(
        id = "word_of_chaos",
        name = "Word of Chaos",
        school = SpellSchool.EVOCATION,
        descriptors = setOf("chaotic", "sonic"),
        levelsByClass = mapOf("cleric" to 7),
        castingTime = "1 standard action",
        range = "40 ft.",
        duration = "instantaneous",
        savingThrow = "none or Will negates; see text",
        spellResistance = "yes",
        description = "Nonchaotic creatures in a 40-ft.-radius spread suffer deafness, stunning, confusion, or death based on HD relative to caster level.",
    )

    val zoneOfSilence = SpellDef(
        id = "zone_of_silence",
        name = "Zone of Silence",
        school = SpellSchool.ILLUSION,
        subschools = setOf("glamer"),
        levelsByClass = mapOf("bard" to 4),
        castingTime = "1 round",
        range = "personal",
        duration = "1 hour/level (D)",
        savingThrow = "none",
        spellResistance = "no",
        description = "Blocks sound from escaping a 5-ft.-radius emanation centered on you, while allowing normal conversation inside.",
    )

    val zoneOfTruth = SpellDef(
        id = "zone_of_truth",
        name = "Zone of Truth",
        school = SpellSchool.ENCHANTMENT,
        subschools = setOf("compulsion"),
        descriptors = setOf("mind-affecting"),
        levelsByClass = mapOf("cleric" to 2, "paladin" to 2),
        castingTime = "1 standard action",
        range = "close (25 ft. + 5 ft./2 levels)",
        duration = "1 min./level",
        savingThrow = "Will negates",
        spellResistance = "yes",
        description = "Prevents creatures within a 20-ft.-radius emanation from speaking deliberate lies.",
    )

    val all: List<SpellDef> = listOf(
        acidArrow, acidFog, acidSplash, aid, airWalk, alarm, alignWeapon, alterSelf,
        analyzeDweomer, animalGrowth, animalMessenger, animalShapes, animalTrance,
        animateDead, animateObjects, animatePlants, animateRope, antilifeShell, antimagicField,
        antipathy, antiplantShell, arcaneEye, arcaneLock, arcaneMark, arcaneSight, arcaneSightGreater,
        astralProjection, atonement, augury, awaken, balefulPolymorph, bane, banishment,
        barkskin, bearsEndurance, bearsEnduranceMass, beastShapeI, beastShapeII, beastShapeIII, beastShapeIV,
        bestowCurse, binding, blackTentacles, bladeBarrier, blasphemy, bleed, bless, blessWater,
        blessWeapon, blindnessDeafness, blink, blight, blur, breakEnchantment,
        breathOfLife, bullsStrength, bullsStrengthMass, burningHands, callLightning, callLightningStorm,
        calmAnimals, calmEmotions, catsGrace, catsGraceMass, causeFear, chainLightning, changestaff,
        chaosHammer, charmAnimal, charmMonster, charmMonsterMass, charmPerson, chillMetal,
        chillTouch, circleOfDeath, clairaudienceClairvoyance, clenchedFist, cloakOfChaos, clone,
        cloudkill, colorSpray, command, commandGreater, commandPlants, commandUndead,
        commune, communeWithNature, comprehendLanguages,
        coneOfCold, confusion, confusionLesser, consecrate, contactOtherPlane, contagion,
        contingency, continualFlame, controlPlants, controlUndead, controlWater, controlWeather, controlWinds,
        createFoodAndWater, createGreaterUndead, createUndead, createWater, creepingDoom,
        crushingDespair, crushingHand, cureLightWounds, cureLightWoundsMass, cureModerateWounds,
        cureModerateWoundsMass, cureSeriousWounds, cureSeriousWoundsMass, cureCriticalWounds,
        cureCriticalWoundsMass, curseWater, dancingLights, darkness, darkvision, daylight,
        daze, dazeMonster, deathKnell,
        deathWard, deathwatch, deepSlumber, deeperDarkness, delayPoison, delayedBlastFireball,
        demand, desecrate, destruction, detectAnimalsOrPlants, detectChaos, detectEvil,
        detectGood, detectLaw, detectMagic, detectPoison, detectScrying,
        detectSecretDoors, detectSnaresAndPits, detectThoughts, detectUndead,
        dictum, dimensionDoor, dimensionalAnchor, dimensionalLock, diminishPlants,
        discernLies, discernLocation, disguiseSelf, disintegrate, dismissal,
        dispelChaos, dispelEvil, dispelGood, dispelLaw, dispelMagic, dispelMagicGreater,
        displacement, disruptUndead, disruptingWeapon, divination, divineFavor, divinePower,
        dominateAnimal, dominateMonster, dominatePerson, doom, dream,
        eaglesSplendor, eaglesSplendorMass, earthquake, elementalBodyI,
        elementalBodyII, elementalBodyIII, elementalBodyIV, elementalSwarm, endureElements,
        energyDrain, enervation, enlargePerson, enlargePersonMass, entangle, enthrall,
        entropicShield, erase, etherealJaunt, etherealness, expeditiousRetreat, explosiveRunes,
        eyebite, fabricate, faerieFire, falseLife, falseVision, fear, featherFall,
        feeblemind, findThePath, findTraps, fingerOfDeath, fireSeeds, fireShield, fireStorm,
        fireTrap, fireball, flameArrow, flameBlade, flameStrike, flamingSphere, flare,
        fleshToStone, floatingDisk, fly, fogCloud, forbiddance, forcecage, forcefulHand,
        foresight, formOfTheDragonI, formOfTheDragonII, formOfTheDragonIII, foxsCunning, foxsCunningMass,
        freedom, freedomOfMovement, freezingSphere, gaseousForm, gate, geasQuest, geasLesser,
        gentleRepose, ghostSound, ghoulTouch, giantFormI, giantFormII, giantVermin, glibness,
        glitterdust, globeOfInvulnerability, globeOfInvulnerabilityLesser,
        glyphOfWarding, glyphOfWardingGreater, goodberry, goodHope, graspingHand, grease,
        guardsAndWards, guidance, gustOfWind, hallow, hallucinatoryTerrain, haltUndead,
        harm, haste, heal, healMass,
        healMount, heatMetal, helpingHand, heroesFeast, heroism, heroismGreater,
        hideFromAnimals, hideFromUndead, hideousLaughter, holdAnimal, holdMonster, holdMonsterMass,
        holdPerson, holdPersonMass, holdPortal, holyAura, holySmite, holySword,
        holyWord, horridWilting, hypnoticPattern, hypnotism, iceStorm, identify,
        illusoryScript, illusoryWall, imbueWithSpellAbility, implosion, imprisonment, incendiaryCloud,
        inflictCriticalWounds, inflictCriticalWoundsMass, inflictLightWounds, inflictLightWoundsMass,
        inflictModerateWounds, inflictModerateWoundsMass, inflictSeriousWounds, inflictSeriousWoundsMass,
        insanity, insectPlague, instantSummons, interposingHand, invisibility,
        invisibilityGreater, invisibilityMass, invisibilityPurge, invisibilitySphere, ironBody,
        ironwood, irresistibleDance, jump, keenEdge, knock, knowDirection, legendLore, levitate,
        light, lightningBolt, limitedWish, liveoak, locateCreature, locateObject, longstrider,
        lullaby, mageArmor, mageHand, magesDisjunction, magesFaithfulHound, magesLucubration,
        magesMagnificentMansion, magesPrivateSanctum, magesSword, magicAura,
        magicCircleAgainstChaos, magicCircleAgainstEvil, magicCircleAgainstGood, magicCircleAgainstLaw,
        magicFang, magicFangGreater, magicJar, magicMissile, magicMouth, magicStone,
        magicVestment, magicWeapon, magicWeaponGreater, majorCreation, majorImage, makeWhole,
        markOfJustice,
        maze, meldIntoStone, mending, message, meteorSwarm, mindBlank, mindFog,
        minorCreation, minorImage, miracle, mirageArcana, mirrorImage, misdirection,
        mislead, mnemonicEnhancer, modifyMemory,
        momentOfPrescience, mount, moveEarth, neutralizePoison, nightmare, nondetection,
        obscureObject, obscuringMist, openClose,
        ordersWrath, overlandFlight, owlsWisdom, owlsWisdomMass, passwall, passWithoutTrace,
        permanency, permanentImage, persistentImage, phantasmalKiller, phantomSteed, phantomTrap,
        phaseDoor, planarAlly, planarAllyGreater, planarAllyLesser,
        planarBinding, planarBindingGreater, planarBindingLesser, planeShift, plantGrowth,
        plantShapeI, plantShapeII, plantShapeIII, poison, polarRay, polymorph, polymorphGreater,
        polymorphAnyObject,
        powerWordBlind, powerWordKill, powerWordStun, prayer, prestidigitation,
        prismaticSphere, prismaticSpray, prismaticWall,
        produceFlame, programmedImage, projectImage, protectionFromArrows, protectionFromChaos,
        protectionFromEnergy, protectionFromEvil, protectionFromGood, protectionFromLaw,
        protectionFromSpells, pryingEyes, pryingEyesGreater, purifyFoodAndDrink, pyrotechnics,
        quench, rage, rainbowPattern, raiseDead, rayOfEnfeeblement, rayOfExhaustion, rayOfFrost,
        readMagic, reduceAnimal,
        reducePerson, reducePersonMass, refuge, regenerate, reincarnate,
        removeBlindnessDeafness, removeCurse, removeDisease, removeFear, removeParalysis,
        repelMetalOrStone, repelVermin, repelWood, repulsion, resilientSphere, resistance,
        resistEnergy, restoration, restorationGreater, restorationLesser, resurrection,
        reverseGravity, righteousMight, ropeTrick, rustingGrasp, sanctuary, scare, scintillatingPattern,
        scorchingRay, screen, scrying, scryingGreater, sculptSound, searingLight, secretChest,
        secretPage, secureShelter, seeInvisibility,
        seeming, sending, sepiaSnakeSigil, sequester, shades, shadowConjuration, shadowConjurationGreater,
        shadowEvocation, shadowEvocationGreater, shadowWalk, shambler, shapechange,
        shatter, shield, shieldOfFaith, shieldOfLaw, shieldOther, shillelagh, shrinkItem,
        shockingGrasp, shout, shoutGreater, silence, silentImage, simulacrum,
        slayLiving, sleep, sleetStorm, slow, snare, softenEarthAndStone, solidFog,
        songOfDiscord, soulBind, soundBurst, speakWithAnimals, speakWithDead,
        speakWithPlants, spectralHand, spellImmunity, spellImmunityGreater, spellResistance,
        spellstaff, spellTurning, spiderClimb, spikeGrowth, spikeStones, spiritualWeapon,
        stabilize, statue, status, stinkingCloud, stoneShape, stoneskin, stoneTell, stoneToFlesh,
        stormOfVengeance, suggestion,
        suggestionMass, summonInstrument, summonMonsterI, summonMonsterII, summonMonsterIII,
        summonMonsterIV, summonMonsterV, summonMonsterVI, summonMonsterVII, summonMonsterVIII,
        summonMonsterIX,
        summonNaturesAllyI, summonNaturesAllyII, summonNaturesAllyIII, summonNaturesAllyIV,
        summonNaturesAllyV, summonNaturesAllyVI, summonNaturesAllyVII, summonNaturesAllyVIII,
        summonNaturesAllyIX,
        summonSwarm, sunbeam, sunburst, symbolOfDeath, symbolOfFear, symbolOfInsanity,
        symbolOfPain, symbolOfPersuasion, symbolOfSleep, symbolOfStunning, symbolOfWeakness,
        sympatheticVibration,
        sympathy, telekinesis, telekineticSphere, telepathicBond, teleport, teleportGreater,
        teleportObject, teleportationCircle,
        temporalStasis, timeStop, tinyHut, tongues, touchOfFatigue, touchOfIdiocy,
        transformation, transmuteMetalToWood, transmuteMudToRock, transmuteRockToMud,
        transportViaPlants,
        trapTheSoul, treeShape, treeStride, trueResurrection, trueSeeing, trueStrike,
        undeathToDeath, undetectableAlignment, unhallow, unholyAura, unholyBlight, unseenServant,
        vampiricTouch, veil, ventriloquism, virtue, vision, wailOfTheBanshee, wallOfFire,
        wallOfForce, wallOfIce, wallOfIron, wallOfStone, wallOfThorns, warpWood,
        waterBreathing, waterWalk, wavesOfExhaustion,
        wavesOfFatigue, web, weird, whirlwind, whisperingWind, windWalk, windWall, wish,
        woodShape, wordOfRecall, wordOfChaos, zoneOfSilence, zoneOfTruth,
    ) + BloodragerAcgSpells.all + PsychicSpells.all
}

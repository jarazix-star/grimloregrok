package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

/**
 * Deep L3 option catalogs for ACG hybrid classes (PCGen ACG ability categories + d20pfsrd).
 * Selection grants live on HybridDeepClasses ClassDefs; engines resolve picks where applicable.
 */

object HunterOptions {
    const val ANIMAL_FOCUS_POOL = "hunter_animal_focus"
    const val ANIMAL_FOCUS_SELECTION = "hunter_animal_focus_choice"

    private fun focus(id: String, name: String, description: String) =
        SelectableOptionDef("hunter_focus_$id", ANIMAL_FOCUS_POOL, name, description)

    val animalFoci: List<SelectableOptionDef> = listOf(
        focus("bat", "Bat", "Darkvision 60 ft (or +30 ft) while focus active; scales to blindsense at higher hunter levels."),
        focus("bear", "Bear", "+2 enhancement Constitution (+4 at 8th, +6 at 15th)."),
        focus("bull", "Bull", "+2 enhancement Strength (+4 at 8th, +6 at 15th)."),
        focus("falcon", "Falcon", "+4 competence Perception (+6 at 8th, +8 at 15th)."),
        focus("frog", "Frog", "+4 competence Swim and Acrobatics (jump) (+6/+8)."),
        focus("monkey", "Monkey", "+4 competence Climb (+6 at 8th, +8 at 15th)."),
        focus("mouse", "Mouse", "Evasion while focus is active (improved evasion at high levels)."),
        focus("owl", "Owl", "+4 competence Stealth (+6 at 8th, +8 at 15th)."),
        focus("snake", "Snake", "+2 enhancement to attack rolls on attacks of opportunity (+4/+6); +2 CMB for trips later."),
        focus("stag", "Stag", "+5-ft enhancement bonus to speed (+10 at 8th, +20 at 15th)."),
        focus("tiger", "Tiger", "+2 enhancement Dexterity (+4 at 8th, +6 at 15th)."),
        focus("wolf", "Wolf", "Scent; improved scent range at higher levels."),
    )

    val all: List<SelectableOptionDef> = animalFoci
}

object InvestigatorOptions {
    const val TALENT_POOL = "investigator_talent"
    const val TALENT_SELECTION = "investigator_talent_choice"

    private fun talent(
        id: String,
        name: String,
        description: String,
        minLevel: Int = 3,
        extraPrerequisites: List<Prerequisite> = emptyList(),
    ) =
        SelectableOptionDef(
            id = "investigator_talent_$id",
            poolId = TALENT_POOL,
            name = name,
            description = description,
            prerequisites = listOf(Prerequisite.HasClassLevel("investigator", minLevel)) + extraPrerequisites,
        )

    /** Talents whose wrapper can be selected again, each time choosing a new nested option. */
    val repeatableTalentIds: Set<String> = setOf(
        "investigator_talent_alchemist_discovery",
        "investigator_talent_greater_combat_inspiration",
        "investigator_talent_rogue_talent",
        "investigator_talent_unconventional_inspiration",
    )

    val talents: List<SelectableOptionDef> = listOf(
        talent("alchemist_discovery", "Alchemist Discovery", "Select one alchemist discovery you qualify for, using investigator level as alchemist level. Repeatable; choose a new discovery each time."),
        talent("amazing_inspiration", "Amazing Inspiration", "Roll d8 instead of d6 for inspiration (2d8 at investigator level 20).", 7),
        talent("blinding_strike", "Blinding Strike", "Studied strike: Fortitude negates permanent blindness; a successful save leaves the target dazzled for 1d4 rounds.", 17),
        talent("combat_inspiration", "Combat Inspiration", "Inspiration on attack rolls or saving throws costs 1 use instead of 2.", 9),
        talent("confusing_strike", "Confusing Strike", "Studied strike: Fortitude negates confusion for 1d4+1 rounds; a successful save reduces it to 1 round.", 19),
        talent("deafening_strike", "Deafening Strike", "Studied strike: Fortitude negates permanent deafness; a successful save reduces it to 1 round.", 15),
        talent("device_talent", "Device Talent", "Use Magic Device can be used untrained; if trained, inspiration on UMD costs no uses."),
        talent("effortless_aid", "Effortless Aid", "Aid another as a move action; spend inspiration to aid as a swift action."),
        talent("eidetic_recollection", "Eidetic Recollection", "Always take 10 on Knowledge checks; spend 1 inspiration to take 20 even while threatened or distracted.", 11),
        talent("empathy", "Empathy", "Roll Sense Motive twice and take the higher result; roll inspiration twice on Sense Motive. Once/day spend 1 inspiration to detect one target's surface thoughts (Will negates).", 5),
        talent("expanded_inspiration", "Expanded Inspiration", "Free inspiration on Diplomacy, Heal, Perception, Profession, and Sense Motive when trained."),
        talent("greater_combat_inspiration", "Greater Combat Inspiration", "Choose a weapon type. While at least 1 inspiration remains, inspiration on attacks with that weapon costs no uses. Repeatable for another weapon.", 19, listOf(Prerequisite.HasSelection("investigator_talent_combat_inspiration"))),
        talent("hidden_agendas", "Hidden Agendas", "Roll inspiration twice for Bluff secret messages and Linguistics forgeries; inspiration on saves against divinations costs no uses.", 11),
        talent("inspirational_expertise", "Inspirational Expertise", "After identifying a monster with Knowledge, spend 1 inspiration as a swift action to give hearing allies within 30 feet +4 insight on attacks against that monster/type for 1 round.", 7),
        talent("inspired_alertness", "Inspired Alertness", "When becoming flat-footed, spend 1 inspiration with no action to ignore that condition; must be conscious."),
        talent("inspired_intelligence", "Inspired Intelligence", "Inspiration on Knowledge, Linguistics, and Spellcraft costs no uses, even when untrained."),
        talent("inspired_intimidator", "Inspired Intimidator", "After a successful demoralize check, spend inspiration to increase the result by 5 per use for determining duration.", extraPrerequisites = listOf(Prerequisite.HasSkillRanks("intimidate", 1))),
        talent("item_lore", "Item Lore", "Use Spellcraft to identify magic-item properties and command words without detect magic.", 7),
        talent("perceptive_tracking", "Perceptive Tracking", "Use Perception instead of Survival to find and follow tracks.", extraPrerequisites = listOf(Prerequisite.HasSkillRanks("perception", 1))),
        talent("quick_study", "Quick Study", "Study a combat target as a swift action instead of move."),
        talent("repositioning_strike", "Repositioning Strike", "After studied strike damage, make a free reposition maneuver against that target without provoking.", 13),
        talent("rogue_talent", "Rogue Talent", "Select a legal rogue talent, using investigator level for level-based effects and satisfying its prerequisites. Repeatable; choose a new talent each time."),
        talent("sapping_offensive", "Sapping Offensive", "A studied target you damage cannot make attacks of opportunity for 1 round.", 5),
        talent("sickening_offensive", "Sickening Offensive", "A studied target you damage is sickened for 1 round; no saving throw.", 7),
        talent("stealing_strike", "Stealing Strike", "After studied strike damage, make a free steal maneuver against that target without provoking.", 13),
        talent("studied_defense", "Studied Defense", "When starting studied combat, apply its insight bonus to AC against the target instead of attack rolls; damage bonus remains.", 9),
        talent("tenacious_inspiration", "Tenacious Inspiration", "Roll an additional inspiration die and take the higher result.", 13),
        talent("toppling_strike", "Toppling Strike", "After studied strike damage, make a free trip maneuver against that target without provoking.", 9),
        talent("unconventional_inspiration", "Unconventional Inspiration", "Choose one trained skill; inspiration on that skill costs no uses. Repeatable for another skill.", 17),
        talent("underworld_inspiration", "Underworld Inspiration", "Inspiration on trained Bluff, Disable Device, Disguise, Intimidate, and Sleight of Hand checks costs no uses."),
    )

    val all: List<SelectableOptionDef> = talents
}

object ShamanOptions {
    const val SPIRIT_POOL = "shaman_spirit"
    const val SPIRIT_SELECTION = "shaman_spirit_choice"
    const val WANDERING_SPIRIT_POOL = "shaman_wandering_spirit"
    const val WANDERING_SPIRIT_SELECTION = "shaman_wandering_spirit_choice"
    const val HEX_POOL = "shaman_hex"
    const val HEX_SELECTION = "shaman_hex_choice"

    private fun spirit(id: String, name: String, description: String) =
        SelectableOptionDef("shaman_spirit_$id", SPIRIT_POOL, name, description)

    private fun wandering(id: String, name: String, description: String) =
        SelectableOptionDef(
            "shaman_wandering_spirit_$id", WANDERING_SPIRIT_POOL, name, description,
            prerequisites = listOf(Prerequisite.HasClassLevel("shaman", 4)),
        )

    private fun hex(id: String, name: String, description: String) =
        SelectableOptionDef(
            "shaman_hex_$id", HEX_POOL, name, description,
            prerequisites = listOf(Prerequisite.HasClassLevel("shaman", 2)),
        )

    val spirits: List<SelectableOptionDef> = listOf(
        spirit("battle", "Battle", "Spirit of combat: battle spirit ability, hexes (battle ward, etc.), and spirit magic list (true strike, etc.)."),
        spirit("bones", "Bones", "Spirit of death and undeath: bone spirit ability, hexes, and spirit magic (chill touch, etc.)."),
        spirit("flame", "Flame", "Spirit of fire: flame spirit ability, hexes, and spirit magic (burning hands, etc.)."),
        spirit("heavens", "Heavens", "Spirit of the sky and stars: heavens spirit ability, hexes, and spirit magic."),
        spirit("life", "Life", "Spirit of healing: life spirit ability, hexes, and spirit magic (cure spells, etc.)."),
        spirit("lore", "Lore", "Spirit of knowledge: lore spirit ability, hexes, and spirit magic (identify, etc.)."),
        spirit("nature", "Nature", "Spirit of the wild: nature spirit ability, hexes, and spirit magic."),
        spirit("stone", "Stone", "Spirit of earth and stone: stone spirit ability, hexes, and spirit magic."),
        spirit("waves", "Waves", "Spirit of water: waves spirit ability, hexes, and spirit magic."),
        spirit("wind", "Wind", "Spirit of air: wind spirit ability, hexes, and spirit magic."),
    )

    val wanderingSpirits: List<SelectableOptionDef> = spirits.map {
        wandering(it.id.removePrefix("shaman_spirit_"), it.name, it.description)
    }

    val hexes: List<SelectableOptionDef> = listOf(
        hex("chant", "Chant", "As a move action, extend the duration of nearby hexes (evil eye, fortune, misfortune, etc.) by 1 round."),
        hex("charm", "Charm", "Improve a creature attitude for Wis-mod rounds (Will negates); once per creature per day."),
        hex("evil_eye", "Evil Eye", "Impose -2 (-4 at 8th) on AC, ability checks, attack, saves, or skills (Will reduces duration)."),
        hex("fetish", "Fetish", "Create a fetish that grants a temporary bonus related to your spirit."),
        hex("fortune", "Fortune", "Ally rolls twice and takes better on one roll each round for rounds equal to shaman level; once/day per creature."),
        hex("fury", "Fury", "Grant ally temporary attack/damage bonuses while cursing another."),
        hex("healing", "Healing", "Touch heal as cure light (moderate at 5th); once per creature per day."),
        hex("misfortune", "Misfortune", "Target rolls twice and takes worse for 1+ rounds (Will negates); once per creature per day."),
        hex("secret", "Secret", "Gain a metamagic feat or other secret depending on spirit options."),
        hex("shapeshift", "Shapeshift", "Transform into a small animal form for minutes per day."),
        hex("tongues", "Tongues", "Speak and understand languages for minutes per day."),
        hex("ward", "Ward", "Grant ally +2 (+3 later) deflection AC and resistance saves until hit or fail a save."),
        hex("witch_hex", "Witch Hex", "Select a witch hex you qualify for (shaman level as witch level for hex DCs where applicable)."),
    )

    val all: List<SelectableOptionDef> = spirits + wanderingSpirits + hexes
}

object SlayerOptions {
    const val TALENT_POOL = "slayer_talent"
    const val ADVANCED_TALENT_POOL = "slayer_advanced_talent"
    const val TALENT_SELECTION = "slayer_talent_choice"

    private fun talent(
        id: String,
        name: String,
        description: String,
        minLevel: Int = 2,
        advanced: Boolean = false,
    ) = SelectableOptionDef(
        id = if (advanced) "slayer_advanced_talent_$id" else "slayer_talent_$id",
        poolId = if (advanced) ADVANCED_TALENT_POOL else TALENT_POOL,
        name = name,
        description = description,
        prerequisites = listOf(Prerequisite.HasClassLevel("slayer", minLevel)),
    )

    val talents: List<SelectableOptionDef> = listOf(
        talent("bleeding_attack", "Bleeding Attack", "Sneak attacks deal bleed equal to sneak attack dice.", 2, false),
        talent("combat_style_i", "Combat Style I", "Gain a ranger combat-style feat (1st tier).", 2, false),
        talent("combat_style_ii", "Combat Style II", "Gain a ranger combat-style feat (2nd tier).", 6, false),
        talent("combat_style_iii", "Combat Style III", "Gain a ranger combat-style feat (3rd tier).", 10, false),
        talent("combat_trick", "Combat Trick", "Gain one combat feat you qualify for.", 2, false),
        talent("camouflage", "Camouflage", "Use Stealth in any of your favored terrains without cover/concealment.", 6, false),
        talent("deadly_range", "Deadly Range", "Increase range for ranged sneak attacks by 10 ft (stackable).", 2, false),
        talent("fast_stealth", "Fast Stealth", "Move at full speed using Stealth without penalty.", 2, false),
        talent("finesse_rogue", "Finesse Rogue", "Gain Weapon Finesse as a bonus feat.", 2, false),
        talent("firearm_training", "Firearm Training", "Gain Exotic Weapon Proficiency (firearms) and Gunsmithing if you qualify.", 2, false),
        talent("foil_scrutiny", "Foil Scrutiny", "Bonus on Bluff and Disguise; harder to discern your lies and alignment.", 2, false),
        talent("grit", "Grit", "Gain Amateur Gunslinger and a 1st-level deed; Wis-based grit pool.", 2, false),
        talent("hard_to_fool", "Hard to Fool", "Bonus on saving throws against illusion and on Sense Motive.", 2, false),
        talent("lasting_poison", "Lasting Poison", "Poison applied to a weapon remains for additional strikes.", 2, false),
        talent("powerful_sneak", "Powerful Sneak", "Treat all 1s on sneak attack dice as 2s.", 2, false),
        talent("slayer_crawl", "Slayer Crawl", "Crawl at half speed and stand as a move action without provoking (as rogue crawl).", 2, false),
        talent("slow_reactions", "Slow Reactions", "Creatures damaged by your sneak attack cannot make attacks of opportunity for 1 round.", 2, false),
        talent("slowing_strike", "Slowing Strike", "Sneak attack can slow the target (Fort negates).", 2, false),
        talent("snap_shot", "Snap Shot", "Threaten with a ranged weapon within 5 feet (requires Point-Blank Shot).", 2, false),
        talent("snipers_eye", "Sniper's Eye", "Sneak attack at range into concealment (not total concealment).", 2, false),
        talent("surprise_attack", "Surprise Attack", "During surprise round, treat targets as flat-footed even if they have acted.", 2, false),
        talent("swift_poison", "Swift Poison", "Apply poison as a swift action.", 2, false),
        talent("poison_use", "Poison Use", "Never risk poisoning yourself when applying poison.", 2, false),
        talent("trapfinding", "Trapfinding", "Add 1/2 level to Perception and Disable Device vs traps; disable magical traps.", 2, false),
        talent("trap_spotter", "Trap Spotter", "Automatic Perception check within 10 ft of a trap.", 2, false),
        talent("weapon_training", "Weapon Training", "Gain Weapon Focus with one weapon as a bonus feat.", 2, false),
        talent("terrain_mastery", "Terrain Mastery", "Gain a favored terrain (as ranger) or improve an existing one.", 2, false),
        talent("unwitting_ally", "Unwitting Ally", "Treat an adjacent flat-footed enemy as providing flanking for you.", 2, false),
        talent("assassinate", "Assassinate", "Study then coup-de-grace-like death attack (Fort or die) against studied target.", 10, true),
        talent("deadly_sneak", "Deadly Sneak", "Treat 1s and 2s on sneak attack dice as 3s.", 10, true),
        talent("evasion", "Evasion", "Take no damage on successful Reflex saves that normally deal half.", 10, true),
        talent("feat", "Feat", "Gain any feat you qualify for.", 10, true),
        talent("hunters_surprise", "Hunter's Surprise", "Once per day, designate all enemies you flank as flat-footed to you for 1 round.", 10, true),
        talent("knock_out_blow", "Knock-Out Blow", "Once per day, studied target Fort or unconscious from sneak attack.", 10, true),
        talent("master_of_disguise", "Master of Disguise", "Disguise faster; free Disguise skill checks in some cases.", 10, true),
        talent("opportunist", "Opportunist", "Once per round, AoO against a creature just damaged in melee by an ally.", 10, true),
        talent("slayer_camouflage", "Slayer Camouflage", "Use Stealth while being observed in any of your favored terrains.", 10, true),
        talent("stealthy_sniper", "Stealthy Sniper", "Reduce sniping Stealth penalty to -10.", 10, true),
        talent("woodland_stride", "Woodland Stride", "Move through undergrowth without impairment (as druid).", 10, true),
    )

    val all: List<SelectableOptionDef> = talents
}

object WarpriestOptions {
    const val BLESSING_POOL = "warpriest_blessing"
    const val BLESSING_SELECTION = "warpriest_blessing_choice"

    private fun blessing(id: String, name: String, description: String) =
        SelectableOptionDef("warpriest_blessing_$id", BLESSING_POOL, "$name Blessing", description)

    val blessings: List<SelectableOptionDef> = listOf(
        blessing("air", "Air", "Minor: push target with wind; Major: electricity resistance / flight burst."),
        blessing("animal", "Animal", "Minor: speak with animals / natural attack boost; Major: animal aspect."),
        blessing("artifice", "Artifice", "Minor: mend/repair; Major: weapon/armor enhancement surge."),
        blessing("chaos", "Chaos", "Minor: chaos-touched attack; Major: confusion-like pressure."),
        blessing("charm", "Charm", "Minor: improve attitude / daze; Major: dominate-lite charm."),
        blessing("community", "Community", "Minor: aid allies; Major: communal defense."),
        blessing("darkness", "Darkness", "Minor: darkness / vision; Major: deeper shadow powers."),
        blessing("death", "Death", "Minor: death knell-like; Major: undead control / death attack."),
        blessing("destruction", "Destruction", "Minor: smite object/creature; Major: destruction surge."),
        blessing("earth", "Earth", "Minor: acid / stability; Major: stone shape-like defense."),
        blessing("evil", "Evil", "Minor: unholy damage; Major: fear / fiendish power."),
        blessing("fire", "Fire", "Minor: fire damage; Major: fire shield / resistance."),
        blessing("glory", "Glory", "Minor: dazzle / morale; Major: holy radiance."),
        blessing("good", "Good", "Minor: sacred damage; Major: protection from evil-like."),
        blessing("healing", "Healing", "Minor: heal touch; Major: mass healing surge."),
        blessing("knowledge", "Knowledge", "Minor: identify / lore; Major: true seeing-lite."),
        blessing("law", "Law", "Minor: axiomatic strike; Major: hold / order power."),
        blessing("liberation", "Liberation", "Minor: freedom step; Major: freedom of movement burst."),
        blessing("luck", "Luck", "Minor: reroll; Major: fortune aura."),
        blessing("madness", "Madness", "Minor: confusion touch; Major: insanity pressure."),
        blessing("magic", "Magic", "Minor: dispel aid; Major: spell resistance / counter."),
        blessing("nobility", "Nobility", "Minor: command; Major: leadership aura."),
        blessing("plant", "Plant", "Minor: entangle step; Major: plant control."),
        blessing("protection", "Protection", "Minor: resistance bonus; Major: sanctuary / shield."),
        blessing("repose", "Repose", "Minor: calm undead / sleep; Major: undead bane rest."),
        blessing("rune", "Rune", "Minor: explosive rune-like; Major: symbol power."),
        blessing("strength", "Strength", "Minor: bull strength surge; Major: strength of stone."),
        blessing("sun", "Sun", "Minor: searing light; Major: daylight / undead bane."),
        blessing("travel", "Travel", "Minor: speed bonus; Major: dimension door-lite."),
        blessing("trickery", "Trickery", "Minor: blur / deception; Major: invisibility / mislead-lite."),
        blessing("war", "War", "Minor: weapon bonus; Major: battle mastery surge."),
        blessing("water", "Water", "Minor: cold / swim; Major: water walk / freeze."),
        blessing("weather", "Weather", "Minor: call lightning spark; Major: storm burst."),
    )

    val all: List<SelectableOptionDef> = blessings
}

object BrawlerOptions {
    const val MANEUVER_POOL = "brawler_maneuver_training"
    const val MANEUVER_SELECTION = "brawler_maneuver_training_choice"

    private fun maneuver(id: String, name: String) =
        SelectableOptionDef(
            "brawler_maneuver_$id",
            MANEUVER_POOL,
            name,
            "Maneuver training: +1 on $name combat maneuver checks and to CMD against $name. " +
                "Each later maneuver-training milestone increases this bonus by 1.",
        )

    val maneuvers: List<SelectableOptionDef> = listOf(
        maneuver("bull_rush", "Bull Rush"),
        maneuver("dirty_trick", "Dirty Trick"),
        maneuver("disarm", "Disarm"),
        maneuver("drag", "Drag"),
        maneuver("grapple", "Grapple"),
        maneuver("overrun", "Overrun"),
        maneuver("reposition", "Reposition"),
        maneuver("steal", "Steal"),
        maneuver("sunder", "Sunder"),
        maneuver("trip", "Trip"),
    )

    val all: List<SelectableOptionDef> = maneuvers
}

object SwashbucklerOptions {
    const val DEED_POOL = "swashbuckler_deed"

    data class DeedSpec(val id: String, val name: String, val minLevel: Int, val description: String)

    val deedSpecs: List<DeedSpec> = listOf(
        DeedSpec("swashbuckler_deed_derring_do", "Derring-Do", 1, "Spend 1 panache to add 1d6 to Acrobatics, Climb, Escape Artist, Fly, Ride, or Swim; explode 6s."),
        DeedSpec("swashbuckler_deed_dodging_panache", "Dodging Panache", 1, "When attacked in melee, spend 1 panache as immediate to move 5 ft and gain Cha to AC vs that attack."),
        DeedSpec("swashbuckler_deed_opportune_parry_riposte", "Opportune Parry and Riposte", 1, "Spend 1 panache as immediate to parry a melee attack, then riposte if panache remains."),
        DeedSpec("swashbuckler_deed_kip_up", "Kip-Up", 3, "Stand from prone as a swift (or free with panache) without provoking while you have at least 1 panache."),
        DeedSpec("swashbuckler_deed_menacing_swordplay", "Menacing Swordplay", 3, "On a hit with a light/1H piercing weapon, spend 1 panache to demoralize as a swift Intimidate."),
        DeedSpec("swashbuckler_deed_precise_strike", "Precise Strike", 3, "While at least 1 panache, +level precision damage with light/1H piercing (double cost options apply)."),
        DeedSpec("swashbuckler_deed_swashbuckler_initiative", "Swashbuckler Initiative", 3, "While at least 1 panache, +2 initiative; draw light/1H piercing weapon as part of initiative."),
        DeedSpec("swashbuckler_deed_swashbucklers_grace", "Swashbuckler's Grace", 7, "While at least 1 panache, no Acrobatics penalty for full-speed difficult movement; ignore some reductions."),
        DeedSpec("swashbuckler_deed_superior_feint", "Superior Feint", 7, "Feint as a standard; spend 1 panache to feint as a move."),
        DeedSpec("swashbuckler_deed_targeted_strike", "Targeted Strike", 7, "Spend 1 panache on a hit to cripple a body part (blind, silence, etc.) with save."),
        DeedSpec("swashbuckler_deed_bleeding_wound", "Bleeding Wound", 11, "Spend 1 panache on a hit to deal bleed (1d6+; ability bleed options at cost)."),
        DeedSpec("swashbuckler_deed_evasive", "Evasive", 11, "While at least 1 panache, gain evasion, uncanny dodge, and improved uncanny dodge as rogue of your level."),
        DeedSpec("swashbuckler_deed_subtle_blade", "Subtle Blade", 11, "While at least 1 panache, immune to disarm of light/1H piercing weapons; spend to negate steal attempts."),
        DeedSpec("swashbuckler_deed_dizzying_defense", "Dizzying Defense", 15, "Fighting defensively with panache: total defense benefits while still threatening."),
        DeedSpec("swashbuckler_deed_perfect_thrust", "Perfect Thrust", 15, "Spend 1 panache as full-round: single attack as touch attack ignoring DR/hardness partially."),
        DeedSpec("swashbuckler_deed_swashbucklers_edge", "Swashbuckler's Edge", 15, "Take 10 on listed skills while at least 1 panache; spend to take 20 as a swift."),
        DeedSpec("swashbuckler_deed_cheat_death", "Cheat Death", 19, "When reduced to 0 or fewer hp, spend all panache (min 1) to instead be stable at negative hp short of death."),
        DeedSpec("swashbuckler_deed_deadly_stab", "Deadly Stab", 19, "Spend 1 panache on a critical hit to force Fort save or die (damage still applies on success)."),
        DeedSpec("swashbuckler_deed_stunning_stab", "Stunning Stab", 19, "Spend 2 panache on a hit to stun (Fort negates) for 1 round."),
    )

    val deeds: List<SelectableOptionDef> = deedSpecs.map {
        SelectableOptionDef(
            it.id,
            DEED_POOL,
            it.name,
            it.description,
            prerequisites = listOf(Prerequisite.HasClassLevel("swashbuckler", it.minLevel)),
        )
    }

    fun deedsAvailableAt(level: Int): List<DeedSpec> = deedSpecs.filter { it.minLevel <= level }

    val all: List<SelectableOptionDef> = deeds
}

object SkaldOptions {
    const val RAGE_POWER_SELECTION = "skald_rage_power_choice"
    /** Matches [CORE_RAGE_POWER_POOL] / CoreRagePowers. */
    const val RAGE_POWER_POOL = CORE_RAGE_POWER_POOL
    const val VERSATILE_POOL = "skald_versatile_performance"
    const val VERSATILE_SELECTION = "skald_versatile_performance_choice"

    private fun versatile(id: String, name: String, skills: String) =
        SelectableOptionDef(
            "skald_versatile_$id",
            VERSATILE_POOL,
            name,
            "Use Perform ($name) in place of $skills.",
        )

    val versatilePerformances: List<SelectableOptionDef> = listOf(
        versatile("act", "Act", "Bluff and Disguise"),
        versatile("comedy", "Comedy", "Bluff and Intimidate"),
        versatile("dance", "Dance", "Acrobatics and Fly"),
        versatile("keyboard", "Keyboard Instruments", "Diplomacy and Intimidate"),
        versatile("oratory", "Oratory", "Diplomacy and Sense Motive"),
        versatile("percussion", "Percussion", "Handle Animal and Intimidate"),
        versatile("sing", "Sing", "Bluff and Sense Motive"),
        versatile("string", "String", "Bluff and Diplomacy"),
        versatile("wind", "Wind", "Diplomacy and Handle Animal"),
    )

    val all: List<SelectableOptionDef> = versatilePerformances
}

/** Aggregate of all hybrid deep option catalogs for DefaultRulesDatabase. */
object HybridOptionCatalogs {
    val all: List<SelectableOptionDef> =
        HunterOptions.all +
            InvestigatorOptions.all +
            ShamanOptions.all +
            SkaldOptions.all +
            SlayerOptions.all +
            SwashbucklerOptions.all +
            WarpriestOptions.all +
            BrawlerOptions.all
}

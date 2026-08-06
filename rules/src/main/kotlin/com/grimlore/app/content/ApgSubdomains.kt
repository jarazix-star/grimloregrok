package com.grimlore.app.content

/** Source-reviewed APG subdomain metadata layered over the generated PCGen spell catalogs.
 *
 * The generated entry retains each full nine-level spell list. This overlay adds the associated
 * Core domain and concise replacement-power rules after direct review of APG 2nd printing pp. 86-96.
 */
object ApgSubdomains {
    data class Review(val associatedDomainId: String, val description: String)

    val reviewed: Map<String, Review> = mapOf(
        "domain_agathion_subdomain" to Review("domain_good", "Protective Aura replaces Holy Lance: at 8th, standard action, allies in 30 ft. gain +2 deflection AC, +2 resistance saves, and protection from evil for cleric-level rounds/day."),
        "domain_ancestors_subdomain" to Review("domain_repose", "Speak With Dead replaces Ward Against Death: at 8th, standard action, ask one question as speak with dead without the differing-alignment Will save, cleric-level times/day."),
        "domain_arcane_subdomain" to Review("domain_magic", "Arcane Beacon replaces Hand of the Acolyte: standard action, 15-ft. aura through end of next turn; each arcane caster chooses +1 caster level or +1 save DC, 3+Wis/day."),
        "domain_archon_subdomain_good" to Review("domain_good", "Aura of Menace replaces Holy Lance: at 8th, standard action, enemies in 30 ft. take -2 AC, attacks, and saves for cleric-level rounds/day."),
        "domain_archon_subdomain_law" to Review("domain_law", "Aura of Menace replaces Staff of Order: at 8th, standard action, enemies in 30 ft. take -2 AC, attacks, and saves for cleric-level rounds/day."),
        "domain_ash_subdomain" to Review("domain_fire", "Wall of Ashes replaces Fire Resistance: at 8th, create a sight-blocking ash wall within 100 ft.; crossing creatures save or are blinded 1d4 rounds, cleric-level minutes/day."),
        "domain_azata_subdomain_chaos" to Review("domain_chaos", "Elysium's Call replaces Touch of Chaos: touch grants an immediate reroll against charm/compulsion, +2 on those saves and grapple escape CMB, and ignores 5 ft. difficult terrain; 3+Wis rounds/day."),
        "domain_azata_subdomain_good" to Review("domain_good", "Elysium's Call replaces Touch of Good: touch grants an immediate reroll against charm/compulsion, +2 on those saves and grapple escape CMB, and ignores 5 ft. difficult terrain; 3+Wis rounds/day."),
        "domain_blood_subdomain" to Review("domain_war", "Wounding Blade replaces Weapon Master: at 8th, touched weapon gains wounding for half cleric level rounds, once/day plus once per four levels beyond 8th."),
        "domain_catastrophe_subdomain" to Review("domain_destruction", "Deadly Weather replaces Destructive Aura: at 8th, create a 5-ft./level storm with a chosen rain, wind, snow, or lightning effect for cleric-level rounds/day."),
        "domain_caves_subdomain" to Review("domain_earth", "Tunnel Runner replaces Acid Resistance: at 8th, gain spider climb on stone, darkvision 60 ft., underground Stealth + cleric level and initiative +Wis for cleric-level minutes/day."),
        "domain_cloud_subdomain" to Review("domain_air", "Thundercloud replaces Electricity Resistance: at 8th, standard action, create a movable fog cloud that deafens and deals 2d6 electricity each round, cleric-level rounds/day."),
        "domain_construct_subdomain" to Review("domain_artifice", "Animate Servant replaces Dancing Weapons: at 8th, standard action, animate objects at cleric caster level, once/day plus once per four levels beyond 8th."),
        "domain_curse_subdomain" to Review("domain_luck", "Malign Eye replaces Bit of Luck: standard action, target within 30 ft. takes -2 on saves against your spells for 1 minute or until it hits you, 3+Wis/day."),
        "domain_daemon_subdomain" to Review("domain_evil", "Whispering Evil replaces Scythe of Evil: at 8th, standard action, hearing enemies in 30 ft. save or are fascinated while you continue, cleric-level rounds/day."),
        "domain_day_subdomain" to Review("domain_sun", "Day's Resurgence replaces Nimbus of Light: at 8th, spend 10 minutes to grant one willing creature nightly hit-point recovery and new daily-affliction saves, once/day plus once per two levels beyond 8th."),
        "domain_decay_subdomain" to Review("domain_plant", "Aura of Decay replaces Bramble Armor: at 8th, standard 30-ft. aura deals 1d6 per round (2d6 to plants) and cumulative -1 Strength to living creatures, cleric-level rounds/day."),
        "domain_deception_subdomain" to Review("domain_trickery", "Sudden Shift replaces Copycat: immediate action after a melee attack misses you, teleport up to 10 ft. within the attacker's reach, 3+Wis/day."),
        "domain_defense_subdomain" to Review("domain_protection", "Deflection Aura replaces Resistant Touch: once/day emit a 20-ft. aura for cleric-level rounds; allies gain +2 deflection AC and CMD."),
        "domain_demon_subdomain_chaos" to Review("domain_chaos", "Fury of the Abyss replaces Touch of Chaos: swift action, gain +half cleric level on melee attacks, melee damage, and CMB for 1 round while taking -2 AC, 3+Wis/day."),
        "domain_demon_subdomain_evil" to Review("domain_evil", "Fury of the Abyss replaces Touch of Evil: swift action, gain +half cleric level on melee attacks, melee damage, and CMB for 1 round while taking -2 AC, 3+Wis/day."),
        "domain_devil_subdomain_evil" to Review("domain_evil", "Hell's Corruption replaces Touch of Evil: melee touch imposes -2 on saves and disadvantage on opposed skill checks for half cleric level rounds, 3+Wis/day."),
        "domain_devil_subdomain_law" to Review("domain_law", "Hell's Corruption replaces Touch of Law: melee touch imposes -2 on saves and disadvantage on opposed skill checks for half cleric level rounds, 3+Wis/day."),
        "domain_divine_subdomain" to Review("domain_magic", "Divine Vessel replaces Hand of the Acolyte: after a divine spell targets you, swift action grants allies within 15 ft. +2 on their next attack, skill, or ability check before the end of their next turn, 3+Wis/day."),
        "domain_exploration_subdomain" to Review("domain_travel", "Door Sight replaces Agile Feet: spend 1 minute touching a surface to see through it as clairvoyance for up to 10 minutes; maximum thickness 6 inches + 1 inch/level, 3+Wis/day."),
        "domain_family_subdomain" to Review("domain_community", "Binding Ties replaces Calming Touch: standard touch transfers one ally's condition to you for cleric-level rounds, protecting the ally until it ends or returns, 3+Wis/day."),
        "domain_fate_subdomain" to Review("domain_luck", "Tugging Strands replaces Good Fortune: at 8th, force a creature in sight to reroll before the result is revealed, once/day plus once per six levels beyond 8th."),
        "domain_feather_subdomain" to Review("domain_animal", "Eyes of the Hawk replaces Speak With Animals: Fly is a class skill, flight spells improve maneuverability one step, Perception gains +half cleric level racial bonus, and acting in a surprise round grants +2 racial initiative."),
        "domain_ferocity_subdomain" to Review("domain_strength", "Ferocious Strike replaces Strength Surge: designate a melee attack to deal +half cleric level damage on a hit, 3+Wis/day."),
        "domain_freedom_subdomain" to Review("domain_liberation", "Liberty's Blessing replaces Liberation: standard touch grants a willing creature one swift-action retry against an ongoing effect within 1 minute, 3+Wis/day."),
        "domain_fur_subdomain" to Review("domain_animal", "Predator's Grace replaces Speak With Animals: swift action grants +10 ft. speed plus 5 ft. per five cleric levels and low-light vision for 1 round, 3+Wis/day."),
        "domain_growth_subdomain" to Review("domain_plant", "Enlarge replaces Wooden Fist: swift action enlarge yourself as enlarge person for 1 round, 3+Wis/day."),
        "domain_heroism_subdomain" to Review("domain_glory", "Aura of Heroism replaces Divine Presence: at 8th, swift action creates a 30-ft. aura whose allies receive heroism, cleric-level rounds/day."),
        "domain_home_subdomain" to Review("domain_community", "Guarded Hearth replaces Unity: at 8th, spend 10 minutes to ward 5 ft. per two levels for 1 hour/level; chosen creatures are alerted and gain +Wis sacred attacks and saves within it, once/day."),
        "domain_honor_subdomain" to Review("domain_glory", "Honor Bound replaces Touch of Glory: touch grants new saves against charm/compulsion effects, or immediate action grants yourself a retry after failing, 3+Wis/day."),
        "domain_ice_subdomain" to Review("domain_water", "Body of Ice replaces Cold Resistance: at 8th, standard action grants cold immunity and DR 5/- but doubles fire damage, cleric-level rounds/day."),
        "domain_inevitable_subdomain" to Review("domain_law", "Command replaces Touch of Law: standard action duplicates command with a Will save; each creature can be targeted once/day, 3+Wis/day."),
        "domain_insanity_subdomain" to Review("domain_madness", "Insane Focus replaces Visions of Madness: standard touch grants +4 saves vs. mind-affecting and confusion immunity for 1 minute; a failed save ends immunity and confuses for 1 round, 3+Wis/day."),
        "domain_language_subdomain" to Review("domain_rune", "Rune Shift replaces Spell Rune: at 6th, swift action move one blast rune within 30 ft. to a square adjacent to you, including an occupied square."),
        "domain_leadership_subdomain" to Review("domain_nobility", "Inspiring Command replaces Inspiring Word: standard action grants 1 ally + 1 per three cleric levels within 30 ft. +2 insight attacks, AC, CMD, and skills for 1 round."),
        "domain_light_subdomain" to Review("domain_sun", "Blinding Flash replaces Sun's Blessing: standard 20-ft. flash blinds lower-HD creatures for 1d4 rounds on failed Fortitude and dazzles all creatures for half cleric level rounds, 3+Wis/day."),
        "domain_loss_subdomain" to Review("domain_darkness", "Aura of Forgetfulness replaces Eyes of Darkness: at 8th, 30-ft. aura erases memories on failed Will and drains one escalating prepared spell/slot per round on a separate failed save, cleric-level rounds/day."),
        "domain_love_subdomain" to Review("domain_charm", "Adoration replaces Dazing Touch: immediate action after an attack is declared duplicates sanctuary against that one attack, Will negates, 3+Wis/day."),
        "domain_lust_subdomain" to Review("domain_charm", "Anything to Please replaces Charming Smile: at 8th, standard action compels a creature within 30 ft. on failed Will to attack enemies, surrender its best item, or grovel, once/day plus once per four levels beyond 8th."),
        "domain_martyr_subdomain" to Review("domain_nobility", "Sacrificial Bond replaces Leadership: at 8th, immediate action transfer an ally's attack damage and accompanying effects to yourself without reduction, once/day plus once at 14th and 20th."),
        "domain_memory_subdomain" to Review("domain_knowledge", "Recall replaces Lore Keeper: touch lets a creature retry a Knowledge check made in the past minute with +Wis insight, 3+Wis/day."),
        "domain_metal_subdomain" to Review("domain_earth", "Metal Fist replaces Acid Dart: swift action makes unarmed strikes deal 1d6+Str, avoid provoking, and ignore hardness 10 or less for 1 round, 3+Wis/day."),
        "domain_murder_subdomain" to Review("domain_death", "Killing Blow replaces Death's Embrace: at 8th, a confirmed weapon critical deals bleed equal to half cleric level, once/day plus once per four levels beyond 8th."),
        "domain_night_subdomain" to Review("domain_darkness", "Night Hunter replaces Touch of Darkness: standard action makes you invisible in dim light/darkness to creatures without darkvision for half cleric level rounds, 3+Wis/day."),
        "domain_nightmare_subdomain" to Review("domain_madness", "Fearful Touch replaces Visions of Madness: melee touch strips fear immunity, imposes -2 attacks against you and -half cleric level Will vs. fear for 1 round, 3+Wis/day."),
        "domain_oceans_subdomain" to Review("domain_water", "Surge replaces Icicle: standard action makes a bull rush or drag check using cleric level + Wisdom modifier as CMB, 3+Wis/day."),
        "domain_protean_subdomain" to Review("domain_chaos", "Aura of Chaos replaces Chaos Blade: at 8th, enemies in a 30-ft. aura declare an action and on failed Will must choose another, cleric-level rounds/day."),
        "domain_purity_subdomain" to Review("domain_protection", "Purifying Touch replaces Aura of Protection: at 8th, willing creature may save against every current effect and end each successful one, once/day plus once at 14th and 20th."),
        "domain_rage_subdomain" to Review("domain_destruction", "Rage replaces Destructive Aura: at 8th, rage as a barbarian for cleric-level rounds/day; at 12th and 16th select a rage power without a level prerequisite using half cleric level as barbarian level."),
        "domain_resolve_subdomain" to Review("domain_strength", "Bestow Resolve replaces Might of the Gods: at 8th, allies within 20 ft. gain level+Wis temporary hp for 1 minute, once/day plus once per four levels beyond 8th."),
        "domain_restoration_subdomain" to Review("domain_healing", "Restorative Touch replaces Rebuke Death: touch removes dazed, fatigued, shaken, sickened, or staggered, 3+Wis/day."),
        "domain_resurrection_subdomain" to Review("domain_healing", "Gift of Life replaces Healer's Blessing: at 8th, touch a creature dead within 1 minute to restore it for cleric-level rounds at half-level hp before it dies again, once/day plus once per four levels beyond 8th."),
        "domain_revolution_subdomain" to Review("domain_liberation", "Powerful Persuader replaces Freedom's Call: at 8th, free action roll Diplomacy or Intimidate twice and keep higher, once/day plus once per two levels beyond 8th."),
        "domain_seasons_subdomain" to Review("domain_weather", "Untouched by the Seasons replaces Storm Burst: touch grants endure elements for 1 hour per cleric level, 3+Wis/day."),
        "domain_smoke_subdomain" to Review("domain_fire", "Cloud of Smoke replaces Fire Bolt: standard action creates a 5-ft. smoke cloud within 30 ft. that grants concealment and imposes -2 attacks/Perception, 3+Wis/day."),
        "domain_souls_subdomain" to Review("domain_repose", "Touch the Spirit World replaces Gentle Rest: touch empowers a weapon for cleric-level rounds to deal half damage to incorporeal creatures, or full if magic, 3+Wis/day."),
    )

    val resolvedSpellOverrides: Map<String, Map<Int, String>> = mapOf(
        "domain_ancestors_subdomain" to mapOf(4 to "rest_eternal"),
        "domain_caves_subdomain" to mapOf(2 to "create_pit", 3 to "spiked_pit", 6 to "hungry_pit"),
        "domain_divine_subdomain" to mapOf(5 to "cleanse"),
        "domain_fate_subdomain" to mapOf(1 to "true_strike", 2 to "augury", 3 to "borrow_fortune", 9 to "miracle"),
        "domain_language_subdomain" to mapOf(2 to "share_language"),
        "domain_martyr_subdomain" to mapOf(6 to "sacrificial_oath"),
        "domain_nightmare_subdomain" to mapOf(6 to "cloak_of_dreams"),
    )
}

package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 3, "Specific Magic Weapons" (pages 150-163) - named
 * weapons with real mechanical write-ups, as opposed to the modular "+N special ability" abilities
 * in [UltimateEquipmentWeaponAbilities]. Like [UltimateEquipmentSpecificArmorAndShields], none of
 * these fit an existing [MagicItemCategory]; modeled as WONDROUS with `slot = "weapon"`, and
 * `prerequisites` still lists the real Craft Magic Arms and Armor feat.
 *
 * 3 entries (Adamantine Battleaxe, Adamantine Dagger, Cold Iron Masterwork Longsword, Masterwork
 * Silver Dagger) are nonmagical special-material weapons (`CL -` in the source table); they use
 * `casterLevel = 0` and `auraSchool = "no aura (nonmagical)"` sentinels and have no `prerequisites`.
 *
 * Several source headers hid a second item glued into the same text block by an inset sidebar
 * price-table (the same failure mode as Giant-Hide Armor in the prior file) or bundled multiple
 * priced tiers under one header; these are split into their own entries here rather than merged or
 * dropped: Blade of the Rising Sun hid Blade of the Sword-Saint; Boulderhead Mace hid both
 * Burrowing Bullet (split into its Lesser/Greater tiers) and Cold Iron Masterwork Longsword;
 * Life-Drinker hid Luck Blade (only its base 0-wishes price is modeled - the 1/2/3-wish prices are
 * noted in the description rather than split into their own entries, since a wish count is
 * random/consumable treasure content rather than a fixed variant like Giant-Hide Armor's six
 * giant types); Hushing Arrow, Mace of Smiting, and Slaying Arrow are each split into their two
 * priced tiers (base and Greater/Lesser).
 *
 * None of these names collide with any existing Core Rulebook, Mythic, or prior Ultimate Equipment
 * magic item entry in this codebase - several (Holy Avenger, Luck Blade, Flame Tongue, Frost
 * Brand, Nine Lives Stealer, Oathbow, Sun Blade, Dwarven Thrower, Mace of Smiting, Sword of Life
 * Stealing) are classic named weapons that originate in the Core Rulebook's own "Specific Weapons"
 * table, but this codebase's `CoreMagicItems.kt` never ingested that table, so they're new content
 * here rather than duplicates.
 */
object UltimateEquipmentSpecificWeapons {

    val adamantineBattleaxe = MagicItemDef(
        id = "ue_adamantine_battleaxe", name = "Adamantine Battleaxe", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 3010.0, slot = "weapon",
        description = "Battleaxe forged from adamantine; as a masterwork weapon it grants a +1 enhancement bonus on attack rolls.",
    )
    val adamantineDagger = MagicItemDef(
        id = "ue_adamantine_dagger", name = "Adamantine Dagger", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 3002.0, slot = "weapon",
        description = "Dagger forged from adamantine; as a masterwork weapon it grants a +1 enhancement bonus on attack rolls.",
    )
    val alchemistsBullet = MagicItemDef(
        id = "ue_alchemists_bullet", name = "Alchemist's Bullet", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 330.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, shrink item",
        description = "+1 sling bullet with a magical reservoir that holds one vial of any alchemical splash weapon; on a hit it also delivers the stored substance's splash damage, and a miss that doesn't destroy the bullet leaves it reusable.",
    )
    val assassinsDagger = MagicItemDef(
        id = "ue_assassins_dagger", name = "Assassin's Dagger", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 10302.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, slay living",
        description = "Curved +2 dagger that adds +1 to the DC of an assassin's death attack Fortitude save.",
    )
    val bastardsSting = MagicItemDef(
        id = "ue_bastards_sting", name = "Bastard's Sting", category = MagicItemCategory.WONDROUS,
        casterLevel = 18, auraSchool = "strong necromancy", price = 123035.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, unholy aura, unholy blight, creator must be evil",
        description = "+2 adamantine bastard sword that becomes a +5 unholy adamantine bastard sword in an antipaladin's hands, dealing 2d6 negative energy damage each round to all living creatures adjacent to the wielder at the start of their turn and granting the antipaladin fast healing 5 while it does; also lets the antipaladin use unholy blight at will at her class level (paladins take a -2 penalty on the save).",
    )
    val beaststrikeClub = MagicItemDef(
        id = "ue_beaststrike_club", name = "Beaststrike Club", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate transmutation", price = 7300.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, shillelagh",
        description = "+1 club that, as a standard action, transforms into an animal's bite/claw/gore/slam/sting/talon (changing its damage type to match) while still counting as both a manufactured and natural weapon for feats, spells, and Weapon Focus; a wielder with wild shape can expend a use of it to step up the club's damage die for that wild shape's duration.",
    )
    val bladeOfBinding = MagicItemDef(
        id = "ue_blade_of_binding", name = "Blade of Binding", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint conjuration", price = 12350.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, animate rope",
        description = "+1 greatsword that, on a hit against a same-size-or-smaller foe, can start a free grapple; on a success it becomes a chain wrapped around the target (+5 further grapple checks), and the wielder can release the chain to leave the target entangled (Escape Artist DC 20, break DC 28, hardness 10, 10 hp) while the blade regrows a handle.",
    )
    val bladeOfTheRisingSun = MagicItemDef(
        id = "ue_blade_of_the_rising_sun", name = "Blade of the Rising Sun", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation and necromancy", price = 51850.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, blindness/deafness, daylight, flare, miracle, sunburst",
        description = "+1 glorious undead bane katana that surrounds any creature it threatens a critical against with faerie fire-like sunlight until the wielder's next turn (dealing 1d6 to undead each round); the wielder can trigger a sacrificial strike that unleashes a DC 22 sunburst harmless to allies (optionally healing them as mass cure light wounds or breath of life), destroying her own body but giving her a 50% chance of reincarnation a day later, while the sword teleports at least 100 miles away.",
    )
    val bladeOfTheSwordSaint = MagicItemDef(
        id = "ue_blade_of_the_sword_saint", name = "Blade of the Sword-Saint", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 75350.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, creator must be a monk",
        description = "+3 ki intensifying katana crafted for master swordsmen; a monk can wield it as though unarmed for feats like Deflect Arrows or Snatch Arrows, and treats it as a monk weapon for flurry of blows.",
    )
    val bloodlettingKukri = MagicItemDef(
        id = "ue_bloodletting_kukri", name = "Bloodletting Kukri", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 6308.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bleed, vampiric touch",
        description = "+1 kukri that deals 2 bleed damage on a critical hit (stacking with any other bleed already dealt); each time it deals bleed damage, the wielder gains temporary hit points equal to the bleed amount (none if the target was already bleeding), lasting 1 minute.",
    )
    val bloodthirstDagger = MagicItemDef(
        id = "ue_bloodthirst_dagger", name = "Bloodthirst Dagger", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 60802.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bleed, inflict serious wounds",
        description = "+2 wounding dagger that deals +1 damage per bleeding wound the target has (max +10) against a target already bleeding from it; on a confirmed critical hit the wielder may instead deal +1d6 per bleeding wound (max +5d6, unmultiplied), which heals all of the wielder's own bleeding wounds.",
    )
    val boulderheadMace = MagicItemDef(
        id = "ue_boulderhead_mace", name = "Boulderhead Mace", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 6812.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, wall of stone",
        description = "+1 heavy mace with a granite head that, once per day on command, detaches and grows into a Large boulder that rolls up to 60 feet in a line, dealing 3d8+5 damage (DC 19 Reflex half) and leaving difficult terrain where it stops; a new head regrows over the next 24 hours, during which the mace is unusable.",
    )
    val burrowingBulletLesser = MagicItemDef(
        id = "ue_burrowing_bullet_lesser", name = "Burrowing Bullet, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "moderate necromancy", price = 1722.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, symbol of pain",
        description = "+1 firearm bullet that burrows into a struck living creature's flesh, staggering it for 1d3 rounds until removed (DC 15 Heal check as a standard action) or until it burrows back out.",
    )
    val burrowingBulletGreater = MagicItemDef(
        id = "ue_burrowing_bullet_greater", name = "Burrowing Bullet, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "moderate necromancy", price = 3447.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, symbol of stunning",
        description = "As the lesser burrowing bullet, but the staggered effect lasts 1d3+2 rounds and removal requires a DC 20 Heal check.",
    )
    val coldIronMasterworkLongsword = MagicItemDef(
        id = "ue_cold_iron_masterwork_longsword", name = "Cold Iron Masterwork Longsword", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 330.0, slot = "weapon",
        description = "Longsword forged from cold iron; as a masterwork weapon it grants a +1 enhancement bonus on attack rolls.",
    )
    val cutthroatsApprentice = MagicItemDef(
        id = "ue_cutthroats_apprentice", name = "Cutthroat's Apprentice", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 33910.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, animate objects, unwitting ally (Advanced Player's Guide)",
        description = "+1 dancing shortsword drawable as a free action (as Quick Draw) that dances for 8 rounds (twice per day) instead of the usual 4, moving into a struck target's space to grant its activator flanking against that same foe.",
    )
    val daggerOfDoubling = MagicItemDef(
        id = "ue_dagger_of_doubling", name = "Dagger of Doubling", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 10302.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, shadow weapon (Ultimate Magic)",
        description = "+1 dagger that a free-handed wielder can split into two identical +1 daggers as a swift action (free with Quick Draw); a thrown doubled dagger vanishes after the attack, letting the remaining one split again, and any dagger that leaves the wielder's person likewise vanishes.",
    )
    val daggerOfVenom = MagicItemDef(
        id = "ue_dagger_of_venom", name = "Dagger of Venom", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint necromancy", price = 8302.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, poison",
        description = "Black +1 dagger that once per day, as a free action taken the same round it strikes, delivers a poison effect (as the spell, DC 14) to the struck creature.",
    )
    val demonsorrowCurveBlade = MagicItemDef(
        id = "ue_demonsorrow_curve_blade", name = "Demonsorrow Curve Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong evocation and necromancy", price = 90469.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dimensional anchor, holy smite, summon monster I",
        description = "+3 cold iron holy demon bane elven curve blade that bars every demon-subtype creature within 60 feet of the wielder from teleporting, as though under a dimensional anchor (no save).",
    )
    val disarmingBlade = MagicItemDef(
        id = "ue_disarming_blade", name = "Disarming Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 17820.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, cat's grace, mage hand",
        description = "+1 dueling rapier that lets the wielder move a foe's weapon 5 feet in any direction as a swift action immediately after a successful disarm with it.",
    )
    val dragoncatchGuisarme = MagicItemDef(
        id = "ue_dragoncatch_guisarme", name = "Dragoncatch Guisarme", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate conjuration", price = 13308.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, black tentacles, summon monster",
        description = "+1 dragon bane guisarme wrapped in dragonhide that can trip a flying winged creature; on a success the target's wings foul, it falls and becomes entangled (removable with a DC 15 Fly check as a move action).",
    )
    val dragonsDoom = MagicItemDef(
        id = "ue_dragons_doom", name = "Dragon's Doom", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination and evocation", price = 40310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, discern location, light, summon monster",
        description = "+2 dragon bane halberd whose head glows within 100 feet of a dragon; three times per day, a hit against a dragon can ignore that dragon's DR as a free action.",
    )
    val dustBolt = MagicItemDef(
        id = "ue_dust_bolt", name = "Dust Bolt", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 1730.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, cup of dust (Advanced Player's Guide), summon monster I",
        description = "+1 outsider (water) bane bolt that inflicts cup of dust (DC 14 Fortitude negates) on any living creature it strikes; aquatic/water subtype creatures save at -4 and are also sickened and staggered for 1 round on a failure.",
    )
    val dustburstBullet = MagicItemDef(
        id = "ue_dustburst_bullet", name = "Dustburst Bullet", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 196.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, stinking cloud",
        description = "+1 sling bullet that bursts into a 5-foot cube of choking dust following the target for 1d6 rounds; anyone ending their turn in it must save (DC 13 Fortitude) or be sickened and blinded for 1 round.",
    )
    val dwarfbondHammer = MagicItemDef(
        id = "ue_dwarfbond_hammer", name = "Dwarfbond Hammer", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate evocation", price = 25312.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, creator must be a dwarf of at least 7th level",
        description = "+1 warhammer that functions as a +2 returning warhammer (20-foot range increment) in a dwarf's hands, dealing +1d8 damage when thrown against giant-subtype creatures.",
    )
    val dwarvenThrower = MagicItemDef(
        id = "ue_dwarven_thrower", name = "Dwarven Thrower", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 60312.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, creator must be a dwarf of at least 10th level",
        description = "+2 warhammer that gains an extra +1 enhancement bonus (total +3) and the returning property (30-foot range increment) in a dwarf's hands, dealing +2d8 damage thrown against giants or +1d8 against any other thrown target.",
    )
    val earthenflail = MagicItemDef(
        id = "ue_earthenflail", name = "Earthenflail", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong evocation and transmutation", price = 11315.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, phase door, shatter",
        description = "+1 heavy flail that ignores the hardness of anything under hardness 20; as a swift action the wielder can instead suppress that property to let the head phase through earth/stone, ignoring cover from such structures (though it can't then harm them).",
    )
    val everflowingAspergillum = MagicItemDef(
        id = "ue_everflowing_aspergillum", name = "Everflowing Aspergillum", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 7805.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bless water, create water",
        description = "+1 battle aspergillum that never runs dry (though its water vanishes 1 round after leaving it); as a full-round action it dispenses a vial's worth of holy water as a 10-foot ranged touch attack, and it counts as good-aligned for overcoming DR.",
    )
    val fightersFork = MagicItemDef(
        id = "ue_fighters_fork", name = "Fighter's Fork", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 7315.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, shrink item",
        description = "+1 trident that can lengthen (two-handed reach, can't be thrown) or shorten (light weapon or thrown javelin) as a swift action; feats/abilities keyed to tridents apply in either form.",
    )
    val firedrakePistol = MagicItemDef(
        id = "ue_firedrake_pistol", name = "Firedrake Pistol", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 20300.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, burning hands, fireball",
        description = "+1 flaming pistol that can convert its normal ammunition damage to fire damage on command; as a standard action it can instead expend one round to fire a burning hands-equivalent cone.",
    )
    val flameTongue = MagicItemDef(
        id = "ue_flame_tongue", name = "Flame Tongue", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong evocation", price = 20715.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, scorching ray and fireball, flame blade, or flame strike",
        description = "+1 flaming burst longsword that, once per day, can fire a fiery ray up to 30 feet as a ranged touch attack for 4d6 fire damage.",
    )
    val frostBrand = MagicItemDef(
        id = "ue_frost_brand", name = "Frost Brand", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong evocation", price = 54475.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dispel magic, ice storm, protection from energy",
        description = "+3 frost greatsword that sheds torchlight below 0 degrees F (unconcealable then) and absorbs the first 10 fire damage the wielder would take each round; it extinguishes nonmagical fires in a 20-foot radius and can dispel ongoing (not instantaneous) fire spells as a standard action (1d20+14 dispel check vs. DC 11 + the fire spell's caster level).",
    )
    val frostbiteSling = MagicItemDef(
        id = "ue_frostbite_sling", name = "Frostbite Sling", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 9380.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, frostbite (Ultimate Magic)",
        description = "+1 frost sling that, up to three times per day instead of adding cold damage to normal ammunition, hurls a magical snowball (40-foot range, ranged touch, 1d6+6 nonlethal cold damage) that leaves the target fatigued until it recovers from that nonlethal damage.",
    )
    val ghoulsLament = MagicItemDef(
        id = "ue_ghouls_lament", name = "Ghoul's Lament", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate evocation", price = 35312.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, heal, plane shift",
        description = "+1 ghost touch disruption warhammer that, up to three times per day as a free action, can knock a struck undead creature prone (DC 20 Fortitude negates).",
    )
    val gloomBlade = MagicItemDef(
        id = "ue_gloom_blade", name = "Gloom Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong evocation", price = 8810.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, deeper darkness",
        description = "Short sword that acts as +1 in dim light, +2 in darkness (also granting Blind-Fight in supernatural darkness), and as a mere masterwork weapon in bright light/daylight, resuming its bonuses once out of the light.",
    )
    val guardingBlade = MagicItemDef(
        id = "ue_guarding_blade", name = "Guarding Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "moderate transmutation", price = 65310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, animate objects, mage's faithful hound",
        description = "+1 dancing short sword that activates when its wielder falls unconscious or dies while holding it, then attacks (for up to 4 rounds) any non-ally who tries to touch or strike her; it picks targets essentially at random among multiple attackers unless it's an intelligent item.",
    )
    val heartswoodSpear = MagicItemDef(
        id = "ue_heartswood_spear", name = "Heartswood Spear", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong conjuration", price = 50302.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, heal, summon monster I",
        description = "Humble-looking +2 undead bane spear that, when swung as a quarterstaff instead, deals bludgeoning damage and gains the disruption property.",
    )
    val hellscourge = MagicItemDef(
        id = "ue_hellscourge", name = "Hellscourge", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate necromancy", price = 39305.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, fear, scorching ray, unholy blight",
        description = "+1 unholy scorpion whip flayed from a barbed devil's back, granting a +5 competence bonus on Intimidate; a shaken creature it strikes must save (DC 17 Will) or become frightened for 1 round (a frightened/panicked target instead cowers 1d4 rounds). Worn together with hamatula hide armor, it becomes a +1 flaming unholy whip that can lash out two scorching-ray bolts once per day.",
    )
    val holyAvenger = MagicItemDef(
        id = "ue_holy_avenger", name = "Holy Avenger", category = MagicItemCategory.WONDROUS,
        casterLevel = 18, auraSchool = "strong abjuration", price = 120630.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, holy aura, creator must be good",
        description = "+2 cold iron longsword that becomes a +5 holy cold iron longsword in a paladin's hands, granting SR (5 + her class level) to herself and adjacent allies, and letting her cast area-only greater dispel magic once per round as a standard action at her class level.",
    )
    val hurricaneQuarterstaff = MagicItemDef(
        id = "ue_hurricane_quarterstaff", name = "Hurricane Quarterstaff", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint evocation", price = 7840.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, gust of wind",
        description = "Hollow, whistling +1/+1 quarterstaff that, once per day as a standard action (or via 1 ki point for a monk/ninja, DC 12 + Wisdom modifier), releases a gust of wind (DC 13 Fortitude negates).",
    )
    val hushingArrow = MagicItemDef(
        id = "ue_hushing_arrow", name = "Hushing Arrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 547.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, silence",
        description = "+1 arrow that flies and lands silently; a struck creature must save (DC 13 Will) or suffer silence for 5 rounds (only on a hit, not on a miss or against an inanimate target). Hushing bolts share the same statistics.",
    )
    val hushingArrowGreater = MagicItemDef(
        id = "ue_hushing_arrow_greater", name = "Hushing Arrow, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 1047.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, Heighten Spell, silence",
        description = "As a hushing arrow, but the target's Will save DC to resist silence rises to 16.",
    )
    val javelinOfLightning = MagicItemDef(
        id = "ue_javelin_of_lightning", name = "Javelin of Lightning", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 1500.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, lightning bolt",
        description = "Javelin that becomes a 5d6 lightning bolt when thrown (DC 14 Reflex half), consumed in the attack.",
    )
    val lanceOfJousting = MagicItemDef(
        id = "ue_lance_of_jousting", name = "Lance of Jousting", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint evocation", price = 4310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bull's strength",
        description = "+1 lance that, on a successful hit against a mounted foe, forces a Ride check (DC 10 + damage dealt) or the target is knocked from the saddle.",
    )
    val lashOfTheHowler = MagicItemDef(
        id = "ue_lash_of_the_howler", name = "Lash of the Howler", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 18305.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, enervation, ray of sickening (Ultimate Magic)",
        description = "+1 vicious scorpion whip tipped with howler quills; each time it deals damage, a quill breaks off and lodges in the target (DC 14 Reflex negates) leaving it sickened until removed (DC 15 Heal check as a full-round action, extra quills removable per 5 the check beats the DC by; a failed check still removes a quill but deals 1d4+1 damage).",
    )
    val lifeDrinker = MagicItemDef(
        id = "ue_life_drinker", name = "Life-Drinker", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 40320.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, enervation",
        description = "+1 greataxe favored by undead and constructs (who are unaffected by its drawback) that bestows two negative levels on any other creature it damages (permanent after a failed DC 16 Fortitude save the next day); each hit also bestows one negative level (lasting 1 hour) on the wielder herself.",
    )
    val luckBlade = MagicItemDef(
        id = "ue_luck_blade", name = "Luck Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong evocation", price = 22060.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, miracle or wish",
        description = "+2 short sword granting a +1 luck bonus on all saving throws and, once per day, the power to reroll one of the possessor's own just-made rolls (must accept the new result). A luck blade may also hold up to three wishes (usable by its possessor, consumed on use); a randomly found one holds 1d4-1. A luck blade with all its wishes spent keeps its sword bonus and reroll power. Prices rise steeply with stored wishes (roughly +40,300 gp per wish).",
    )
    val maceOfSmitingLesser = MagicItemDef(
        id = "ue_mace_of_smiting_lesser", name = "Mace of Smiting, Lesser", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 16012.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, disintegrate",
        description = "+1 adamantine heavy mace with a +3 enhancement bonus against constructs; a confirmed critical against a construct deals x4 damage instead of x2, and against an outsider deals x3 instead of x2.",
    )
    val maceOfSmiting = MagicItemDef(
        id = "ue_mace_of_smiting", name = "Mace of Smiting", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 75312.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, disintegrate",
        description = "+3 adamantine heavy mace with a +5 enhancement bonus against constructs; a confirmed critical against a construct destroys it outright (no save), and against an outsider deals x4 damage instead of x2.",
    )
    val maceOfTerror = MagicItemDef(
        id = "ue_mace_of_terror", name = "Mace of Terror", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 38552.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, fear",
        description = "+2 heavy mace that, on command up to three times per day, transforms the wielder's appearance into an illusion of horror, panicking (DC 16 Will partial) every living creature in a 30-foot cone; those who fail flee and take a -2 morale penalty on saves.",
    )
    val masterworkSilverDagger = MagicItemDef(
        id = "ue_masterwork_silver_dagger", name = "Masterwork Silver Dagger", category = MagicItemCategory.WONDROUS,
        casterLevel = 0, auraSchool = "no aura (nonmagical)", price = 322.0, slot = "weapon",
        description = "Alchemical silver dagger that, as a masterwork weapon, grants a +1 enhancement bonus on attack rolls (but not damage rolls).",
    )
    val nineLivesStealer = MagicItemDef(
        id = "ue_nine_lives_stealer", name = "Nine Lives Stealer", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 23057.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, finger of death",
        description = "+2 longsword that, on a confirmed critical hit (up to nine times before losing the power and becoming a plain +2 longsword with a faint evil aura), forces the target to succeed at a DC 20 Fortitude save or die; a good wielder takes two permanent-while-wielded negative levels for carrying this evil blade.",
    )
    val oathbow = MagicItemDef(
        id = "ue_oathbow", name = "Oathbow", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation", price = 25600.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, creator must be an elf",
        description = "White +2 composite longbow (+2 Str) that, once per day, lets its archer swear aloud to slay a target, granting +5 enhancement and +2d6 damage (x4 critical instead of x3) against that sworn foe for 7 days or until it dies; against every other target the bow acts as merely masterwork, and the archer takes a -1 penalty using any other weapon during that oath.",
    )
    val pistolOfTheInfiniteSky = MagicItemDef(
        id = "ue_pistol_of_the_infinite_sky", name = "Pistol of the Infinite Sky", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong conjuration", price = 73300.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, reloading hands",
        description = "+5 pistol that never needs reloading - a bullet and powder magically appear in the chamber after each shot - and its ammunition never misfires.",
    )
    val polarityHammer = MagicItemDef(
        id = "ue_polarity_hammer", name = "Polarity Hammer", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate transmutation", price = 12310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, force punch, shield",
        description = "+1/+1 meteor hammer made of ferrous metal that manipulates metal objects: in meteor mode it grants +2 on drag/reposition maneuvers against metal-armored, metal-shielded, or metal foes and lets a successful trip push (rather than pull) such a foe 5 feet; in fortress mode it can move an unattended metal object within reach to another square within reach (up to one-handed-weapon size), and its shield bonus to AC rises from +1 to +3 against metal-equipped or metal foes.",
    )
    val quarterstaffOfVaulting = MagicItemDef(
        id = "ue_quarterstaff_of_vaulting", name = "Quarterstaff of Vaulting", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 19100.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, jump",
        description = "+1/+1 darkwood quarterstaff granting a +5 competence bonus on Acrobatics (with no speed penalty on narrow/uneven surfaces) and reducing the high-jump Acrobatics DC multiplier (3x height instead of 4x); with a DC 25 Acrobatics check it can vault the wielder over a foe up to one size larger without provoking, replacing a 5-foot step.",
    )
    val rapierOfPuncturing = MagicItemDef(
        id = "ue_rapier_of_puncturing", name = "Rapier of Puncturing", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 50320.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, harm",
        description = "+2 wounding rapier that, up to three times per day, makes a touch attack draining 1d6 Constitution damage by blood (ineffective against creatures immune to critical hits).",
    )
    val ricochetHammer = MagicItemDef(
        id = "ue_ricochet_hammer", name = "Ricochet Hammer", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 20301.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, telekinesis",
        description = "+1 returning light hammer that, when its wielder has multiple attacks from high BAB, can rebound off the first target hit to strike additional targets with each remaining attack (each bounce's distance adding to total range for range-penalty purposes); it stops ricocheting and returns normally on a miss, and only the first strike benefits from single-attack bonuses like true strike.",
    )
    val scimitarOfTheSpellthief = MagicItemDef(
        id = "ue_scimitar_of_the_spellthief", name = "Scimitar of the Spellthief", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong divination", price = 75815.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, death knell, greater arcane sight, keen edge, limited wish",
        description = "+1 keen heartseeking spellstealing scimitar granting a +2 bonus on Spellcraft and Use Magic Device, and able to reveal magical auras (as detect magic, single target, by touch while concentrating) visibly to all onlookers.",
    )
    val screamingBolt = MagicItemDef(
        id = "ue_screaming_bolt", name = "Screaming Bolt", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 267.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, doom",
        description = "+2 bolt that screams when fired, shaking (DC 14 Will negates) every enemy of the shooter within 20 feet of its flight path for 1 round.",
    )
    val searingArrow = MagicItemDef(
        id = "ue_searing_arrow", name = "Searing Arrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate evocation", price = 1516.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor; flame blade, flame strike, or fireball",
        description = "+1 flaming arrow that keeps burning its target for 1d6 fire damage each of the attacker's turns over the next 3 rounds; removing it (DC 10 Heal, DC 15 to remove from oneself) destroys the arrow and stops the damage, and it burns up on its own after 3 rounds.",
    )
    val shatterspike = MagicItemDef(
        id = "ue_shatterspike", name = "Shatterspike", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong evocation", price = 4315.0, slot = "weapon",
        prerequisites = "Str 13, Craft Magic Arms and Armor, Improved Sunder, Power Attack, shatter",
        description = "Longsword that functions as merely +1 unless the wielder has Improved Sunder, in which case it becomes a +4 longsword specifically when sundering a foe's weapon.",
    )
    val shieldsplitterLance = MagicItemDef(
        id = "ue_shieldsplitter_lance", name = "Shieldsplitter Lance", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 18310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, keen edge, shatter",
        description = "+1 keen lance that transfers its damage to a struck opponent's carried shield as well, and bypasses a shield's hardness entirely when used to sunder one.",
    )
    val shiftersSorrow = MagicItemDef(
        id = "ue_shifters_sorrow", name = "Shifter's Sorrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong transmutation", price = 12780.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, baleful polymorph",
        description = "+1/+1 silver two-bladed sword dealing +2d6 damage against shapechanger-subtype creatures; any shapechanger (or a creature in an alternate form, such as wild shape) it strikes must succeed at a DC 15 Will save or revert to its natural form.",
    )
    val sizzlingArrow = MagicItemDef(
        id = "ue_sizzling_arrow", name = "Sizzling Arrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate evocation", price = 1516.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, acid arrow",
        description = "+1 corrosive arrow that keeps leaking acid onto its target for 1d6 acid damage each of the attacker's turns over the next 3 rounds; removing it (DC 10 Heal, DC 15 from oneself) destroys the arrow, which otherwise dissolves after 3 rounds.",
    )
    val slayingArrow = MagicItemDef(
        id = "ue_slaying_arrow", name = "Slaying Arrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 2282.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, finger of death",
        description = "+1 arrow keyed to a random creature type/subtype that, on a hit against a matching creature, forces a DC 20 Fortitude save or 50 damage (a death effect, so death ward blocks it even against normally Fortitude-exempt undead/constructs).",
    )
    val slayingArrowGreater = MagicItemDef(
        id = "ue_slaying_arrow_greater", name = "Slaying Arrow, Greater", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 4057.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, heightened finger of death",
        description = "As a slaying arrow, but the Fortitude save DC rises to 23 and a failure deals 100 damage instead of 50.",
    )
    val sleepArrow = MagicItemDef(
        id = "ue_sleep_arrow", name = "Sleep Arrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 132.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, sleep",
        description = "White-fletched +1 arrow that, instead of dealing normal damage on a hit, bursts into energy dealing equivalent nonlethal damage and forcing a DC 11 Will save or the target falls asleep.",
    )
    val sparkwakeStarknife = MagicItemDef(
        id = "ue_sparkwake_starknife", name = "Sparkwake Starknife", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate evocation", price = 21324.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, lightning bolt",
        description = "+1 shock starknife that, once per day when thrown, transforms mid-flight into an 8th-level lightning bolt (DC 14 Reflex half) before reforming at the bolt's end.",
    )
    val spidersFang = MagicItemDef(
        id = "ue_spiders_fang", name = "Spider's Fang", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 79102.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, bleed, keen edge, ray of enfeeblement",
        description = "+2 keen wounding punching dagger that, twice per day as a free action, delivers a poison effect (as the spell, DC 20 Fortitude negates) on a hit, and grants a +2 competence bonus on Acrobatics checks to move through threatened squares without provoking.",
    )
    val spiritBlade = MagicItemDef(
        id = "ue_spirit_blade", name = "Spirit Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 48502.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dispel magic, plane shift, creator must be 9th level",
        description = "+3 ghost touch dagger, nearly transparent and glowing with ethereal energy, that can cast dispel magic once per day.",
    )
    val spiritCaller = MagicItemDef(
        id = "ue_spirit_caller", name = "Spirit Caller", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 25302.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, magic jar, plane shift",
        description = "+1 ghost touch mere club of carved jade that, on a hit, forces incorporeal undead/ghosts to save (DC 16 Will) or be drawn inside and trapped for up to 1 hour (destroying them, though ghosts still rejuvenate normally); while holding a spirit it glows and functions as a +2 ghost touch undead bane mere club, and can only hold one spirit at a time.",
    )
    val summonersSorrow = MagicItemDef(
        id = "ue_summoners_sorrow", name = "Summoner's Sorrow", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate abjuration", price = 42816.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, dismissal, dispel magic",
        description = "+2 cold iron glaive dealing +2d6 damage against summoned creatures (including eidolons); once per round on a hit against one, the wielder can attempt a free-action dispel check (using her BAB in place of caster level) to banish it, or once per day instead attempt a dismissal (DC 17 Will) against an extraplanar target.",
    )
    val sunBlade = MagicItemDef(
        id = "ue_sun_blade", name = "Sun Blade", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 50335.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, daylight, creator must be good",
        description = "Bastard-sword-sized blade wielded with a short sword's weight and ease (Weapon Focus/Specialization in either apply, without stacking); it's a +2 weapon normally, +4 against evil, and deals double damage (x3 critical) against undead or creatures native to the Negative Energy Plane. Once per day it can shed bright, sunlight-equivalent radiance in an expanding globe up to 60 feet. Any evil wielder takes a permanent-while-wielded negative level.",
    )
    val swiftObsidianGreataxe = MagicItemDef(
        id = "ue_swift_obsidian_greataxe", name = "Swift Obsidian Greataxe", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 11320.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, expeditious retreat, keen edge",
        description = "+1 keen greataxe of black obsidian that grants its charging wielder +10 feet of speed for that round; once per day it can extend the same +10-foot speed bonus to all allies within 30 feet for 1 round.",
    )
    val swordOfLifeStealing = MagicItemDef(
        id = "ue_sword_of_life_stealing", name = "Sword of Life Stealing", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong necromancy", price = 25715.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, enervation",
        description = "Black iron +2 longsword that bestows a negative level on a confirmed critical hit, granting the wielder 1d6 temporary hit points (lasting 24 hours) each time; the target's negative level becomes permanent after a failed DC 16 Fortitude save the next day.",
    )
    val swordOfSubtlety = MagicItemDef(
        id = "ue_sword_of_subtlety", name = "Sword of Subtlety", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate illusion", price = 22310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, blur",
        description = "+1 short sword with a dull gray blade that grants a +4 bonus on the wielder's attack and damage rolls when making a sneak attack with it.",
    )
    val swordOfThePlanes = MagicItemDef(
        id = "ue_sword_of_the_planes", name = "Sword of the Planes", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation", price = 22315.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, plane shift",
        description = "Longsword that's +1 on the Material Plane, +2 on any elemental plane (or against creatures native to one, anywhere), +3 on the Astral or Ethereal Plane (or against their natives), and +4 on any other plane or against any outsider.",
    )
    val sylvanScimitar = MagicItemDef(
        id = "ue_sylvan_scimitar", name = "Sylvan Scimitar", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate evocation", price = 47315.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, divine power or creator must be a 7th-level druid",
        description = "+3 scimitar that, when used outdoors in a temperate climate, grants the wielder the use of Cleave and deals +1d6 damage.",
    )
    val tangleBolt = MagicItemDef(
        id = "ue_tangle_bolt", name = "Tangle Bolt", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong conjuration", price = 226.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, true seeing, and either web or creator must have 5 ranks in Craft (alchemy)",
        description = "+1 seeking bolt that transforms into sticky, air-hardening goo on impact, entangling the target as a tanglefoot bag in addition to the bolt's own damage.",
    )
    val tenRingSword = MagicItemDef(
        id = "ue_ten_ring_sword", name = "Ten-Ring Sword", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate transmutation", price = 14315.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, mage hand, versatile weapon",
        description = "+2 nine-ring broadsword with an extra empty ring-slot; a full-round action seats a magic ring there, letting the wielder benefit from it even while already wearing two other rings, or seats a metal-specific ring (e.g. adamantine, cold iron) to let the sword bypass DR of that material without granting the metal's other properties; with a silver-type ring the wielder chooses (and can swap as a move action) which of the ring's benefits is active.",
    )
    val tracerBullet = MagicItemDef(
        id = "ue_tracer_bullet", name = "Tracer Bullet", category = MagicItemCategory.WONDROUS,
        casterLevel = 2, auraSchool = "faint evocation", price = 100.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, faerie fire",
        description = "+1 firearm bullet that deals no damage but outlines the target with a faerie fire-like glow for 1d4 rounds, imposing a -2 penalty to its AC against ranged attacks.",
    )
    val tridentOfFishCommand = MagicItemDef(
        id = "ue_trident_of_fish_command", name = "Trident of Fish Command", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 18650.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, charm animals, speak with animals",
        description = "+1 trident that, up to three times per day, charms up to 14 HD of aquatic animals (as charm animals, DC 16 Will negates, +5 if under attack, none more than 30 feet apart) and lets the wielder speak with animals to any charmed creatures; freed animals won't approach within 10 feet of the trident.",
    )
    val tridentOfStability = MagicItemDef(
        id = "ue_trident_of_stability", name = "Trident of Stability", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 9815.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, levitate",
        description = "+1 trident with a footrest bar that acts as an immovable rod triggered by planting a foot on it (ending when the foot lifts): while braced the wielder gains +10 CMD against forced movement, counts as braced against charges, and can plant a foot as an immediate action to halt a fall (though still taking fall damage for the distance already fallen).",
    )
    val tridentOfWarning = MagicItemDef(
        id = "ue_trident_of_warning", name = "Trident of Warning", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate divination", price = 10115.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, locate creature",
        description = "+2 trident that, when grasped and pointed (a 1-round scan), reveals the location, depth, kind, and number of aquatic predators within 680 feet.",
    )
    val tritonsTrident = MagicItemDef(
        id = "ue_tritons_trident", name = "Triton's Trident", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 15065.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, hydraulic push, hydraulic torrent, summon monster I",
        description = "+1 monstrous humanoid bane trident that can unleash hydraulic push up to three times per day (once per tine) or combine all three into a single daily hydraulic torrent, each at CMB +6.",
    )
    val undercuttingAxe = MagicItemDef(
        id = "ue_undercutting_axe", name = "Undercutting Axe", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate necromancy", price = 23310.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, Maximize Spell, ray of enfeeblement, summon monster I",
        description = "Unusually heavy +1 giant bane battleaxe that, once per day as a swift action after a successful attack, unleashes a maximized ray of enfeeblement (11 Strength penalty, 7 rounds, DC 16 Fortitude half) on the struck creature.",
    )
    val valorsMinion = MagicItemDef(
        id = "ue_valors_minion", name = "Valor's Minion", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong evocation", price = 41335.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, holy smite",
        description = "+2 holy bastard sword that lets a wielder with the challenge or smite evil class feature sacrifice an additional use of it to treat that challenge/smite as though she were three class levels higher.",
    )
    val voidScythe = MagicItemDef(
        id = "ue_void_scythe", name = "Void Scythe", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong necromancy", price = 95318.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, disintegrate, enervation",
        description = "+1 brilliant energy scythe whose blade is lightless negative energy; the wielder can channel negative energy into it to charge it for 1 round per die channeled, during which each hit bestows a negative level (permanent after a failed DC 16 Fortitude save the next day), and any creature slain by it is utterly consumed, leaving gear but no body, recoverable only by true resurrection or a carefully worded miracle or wish.",
    )
    val warbringer = MagicItemDef(
        id = "ue_warbringer", name = "Warbringer", category = MagicItemCategory.WONDROUS,
        casterLevel = 14, auraSchool = "strong enchantment", price = 61375.0, slot = "weapon",
        prerequisites = "Craft Magic Arms and Armor, keen edge, murderous command (Ultimate Magic), rage",
        description = "+3 keen vicious falchion that murmurs a battle chant when drawn; on a confirmed critical hit the wielder gains the benefits of rage for 1 round (an extra round of rage that day if she's a barbarian), while the struck creature must succeed at a DC 14 Will save or be compelled to attack its nearest ally next turn, as murderous command.",
    )

    val all: List<MagicItemDef> = listOf(
        adamantineBattleaxe, adamantineDagger, alchemistsBullet, assassinsDagger, bastardsSting,
        beaststrikeClub, bladeOfBinding, bladeOfTheRisingSun, bladeOfTheSwordSaint, bloodlettingKukri,
        bloodthirstDagger, boulderheadMace, burrowingBulletLesser, burrowingBulletGreater,
        coldIronMasterworkLongsword, cutthroatsApprentice, daggerOfDoubling, daggerOfVenom,
        demonsorrowCurveBlade, disarmingBlade, dragoncatchGuisarme, dragonsDoom, dustBolt,
        dustburstBullet, dwarfbondHammer, dwarvenThrower, earthenflail, everflowingAspergillum,
        fightersFork, firedrakePistol, flameTongue, frostBrand, frostbiteSling, ghoulsLament,
        gloomBlade, guardingBlade, heartswoodSpear, hellscourge, holyAvenger, hurricaneQuarterstaff,
        hushingArrow, hushingArrowGreater, javelinOfLightning, lanceOfJousting, lashOfTheHowler,
        lifeDrinker, luckBlade, maceOfSmitingLesser, maceOfSmiting, maceOfTerror,
        masterworkSilverDagger, nineLivesStealer, oathbow, pistolOfTheInfiniteSky, polarityHammer,
        quarterstaffOfVaulting, rapierOfPuncturing, ricochetHammer, scimitarOfTheSpellthief,
        screamingBolt, searingArrow, shatterspike, shieldsplitterLance, shiftersSorrow, sizzlingArrow,
        slayingArrow, slayingArrowGreater, sleepArrow, sparkwakeStarknife, spidersFang, spiritBlade,
        spiritCaller, summonersSorrow, sunBlade, swiftObsidianGreataxe, swordOfLifeStealing,
        swordOfSubtlety, swordOfThePlanes, sylvanScimitar, tangleBolt, tenRingSword, tracerBullet,
        tridentOfFishCommand, tridentOfStability, tridentOfWarning, tritonsTrident, undercuttingAxe,
        valorsMinion, voidScythe, warbringer,
    )
}

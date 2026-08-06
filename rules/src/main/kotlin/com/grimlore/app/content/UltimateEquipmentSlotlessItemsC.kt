package com.grimlore.app.content

import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.MagicItemDef

/**
 * Ultimate Equipment (2nd Printing) Chapter 5, "Wondrous Items" - Slotless Wondrous Items section
 * (pages 276-325), continued from [UltimateEquipmentSlotlessItemsB]. This file (C) covers Horn of
 * Judgment through Ornament of Healing Light (40 entries). Horn of Goodness/Evil, glued into the
 * Horn of Fog text block as a sidebar interruption, was confirmed as an exact-name Core reprint and
 * excluded, matching the Horn of Fog header it interrupts (also a Core reprint). The generic "Ioun
 * Stone" header (its own price-varies entry describing the shared floating-stone mechanic) was
 * deliberately not authored as a standalone new item: Core already models all 16 specific colored/
 * shaped ioun stones as their own individually priced entries, so a generic wrapper here would only
 * restate mechanics already fully covered rather than add new content. Knight's Pennon and Lord's
 * Banner (both multi-tier "varies" items) are priced at their cheapest tier with the other tiers
 * noted in the description, matching Core's own established precedent.
 */
object UltimateEquipmentSlotlessItemsC {

    val hornOfJudgment = MagicItemDef(
        id = "ue_horn_of_judgment", name = "Horn of Judgment", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 15000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, ghostbane dirge",
        description = "Once per day, sounds a clarion note affecting up to 9 incorporeal creatures within 30 feet with ghostbane dirge (Advanced Player's Guide, DC 17 Will negates) for 9 rounds.",
    )
    val hornOfTheHuntmaster = MagicItemDef(
        id = "ue_horn_of_the_huntmaster", name = "Horn of the Huntmaster", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate enchantment", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, greater heroism",
        description = "Once per day, a bearer with the hunter's bond (companions) class feature can blow this horn as a standard action to grant his full favored enemy bonus against a single target (instead of half) to all allies within 30 feet who can see and hear him, for 1 minute.",
    )
    val hornOfTheTritons = MagicItemDef(
        id = "ue_horn_of_the_tritons", name = "Horn of the Tritons", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 15000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, control water, dismissal, fear, summon nature's ally V, creator must be a triton",
        description = "Blown once per day (three times for a triton), can calm rough waters in a 1-mile radius or dismiss a targeted water elemental (DC 19 negates), summon 1d4+1 sharks or 1d3 advanced sharks as summon nature's ally V, or frighten low-Intelligence aquatic/amphibious creatures in a 500-foot radius (DC 16 Will negates); audible to all tritons within 3 miles.",
    )
    val horsemastersSaddle = MagicItemDef(
        id = "ue_horsemasters_saddle", name = "Horsemaster's Saddle", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 12000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, mount, creator must have 5 ranks in Ride",
        description = "Grants the mount a +5 competence bonus on Acrobatics checks and the rider a +5 competence bonus on Ride checks, and lets the mount benefit from any teamwork feats the rider has.",
    )
    val hourglassOfLastChances = MagicItemDef(
        id = "ue_hourglass_of_last_chances", name = "Hourglass of Last Chances", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate conjuration and transmutation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, freedom of movement, heal",
        description = "Turned to activate, grants a target within 30 feet freedom of movement and suspends (rather than dispels) blinded, confused, dazed, dazzled, deafened, diseased, exhausted, fatigued, feebleminded, insanity, nauseated, poisoned, sickened, and stunned conditions, which resume when the hourglass's effect ends (a swift action); usable for up to 5 total rounds (not necessarily consecutive) before being consumed.",
    )
    val hybridizationFunnel = MagicItemDef(
        id = "ue_hybridization_funnel", name = "Hybridization Funnel", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, fabricate or combine extracts discovery",
        description = "With 10 minutes and a DC 25 Craft (alchemy) check (DC 30 if mixing with holy or unholy water; half-elves get +5 on either check), safely combines two liquid alchemical splash weapons into one vial that applies both effects on a hit, going inert after 24 hours; failure destroys both components, and potions, elixirs, extracts, or identical substances cannot be mixed this way.",
    )
    val incenseOfTranscendence = MagicItemDef(
        id = "ue_incense_of_transcendence", name = "Incense of Transcendence", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate enchantment", price = 1000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, prayer, creator must be oracle level 7th",
        description = "Burned for 8 hours while an oracle prays and meditates nearby, lets her swap one revelation for another available at the same class level (available for 24 hours, after which her original revelations return); any ability that depended on a swapped-out revelation is unusable while the incense's effect lasts.",
    )
    val insigniaOfValor = MagicItemDef(
        id = "ue_insignia_of_valor", name = "Insignia of Valor", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, cure critical wounds",
        description = "Attached to shield or armor (DC 15 Craft (armor) check, 10 minutes), functions only for a wearer with both channel energy and smite abilities: whenever she kills or destroys a foe with a smite attack, she may expend a use of channel energy as a swift action that round.",
    )
    val insistentDoorknocker = MagicItemDef(
        id = "ue_insistent_doorknocker", name = "Insistent Doorknocker", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate transmutation", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, passwall",
        description = "Once per day, fused against a wall, floor, or ceiling, creates a usable doorway penetrating up to 1 foot into the surface as passwall; the same command word ends the effect and releases the knocker.",
    )
    val instantBridge = MagicItemDef(
        id = "ue_instant_bridge", name = "Instant Bridge", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate transmutation", price = 7000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, shrink item, wall of iron",
        description = "On command, unfolds from a steel plate into a bridge 3 feet wide and up to 30 feet long (hardness 10, 30 hp per 5-foot segment, supports 4,000 lbs.), stopping at obstructions; usable up to three times per day and collapsed again with a repeated command word, losing all magic if destroyed while extended.",
    )
    val iounTorch = MagicItemDef(
        id = "ue_ioun_torch", name = "Ioun Torch", category = MagicItemCategory.WONDROUS,
        casterLevel = 12, auraSchool = "strong universal", price = 75.0, slot = "none",
        prerequisites = "Craft Wondrous Item, continual flame, creator must be 12th level",
        description = "A burned-out ioun stone bearing a continual flame spell, retaining the ability to float and orbit its owner's head, letting the bearer carry light hands-free.",
    )
    val ironRope = MagicItemDef(
        id = "ue_iron_rope", name = "Iron Rope", category = MagicItemCategory.WONDROUS,
        casterLevel = 4, auraSchool = "faint transmutation", price = 750.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate rope",
        description = "A 25-foot gray hemp rope that, on command, irrevocably transmutes into solid iron with the hardness and hp of a normal iron bar (losing all magic in the process); can be cut into up to four sections beforehand, each hardenable independently.",
    )
    val ironSpikeOfSafePassage = MagicItemDef(
        id = "ue_iron_spike_of_safe_passage", name = "Iron Spike of Safe Passage", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint illusion", price = 2000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, silent image",
        description = "Hammered into place (a full-round action), creates a lasting illusion up to 15 feet high in a 15-foot radius (a hillock, crates, rubble, or a small structure, chosen when placed); interacting with it grants a DC 12 Will save to disbelieve.",
    )
    val keyOfLockJamming = MagicItemDef(
        id = "ue_key_of_lock_jamming", name = "Key of Lock Jamming", category = MagicItemCategory.WONDROUS,
        casterLevel = 1, auraSchool = "faint abjuration", price = 400.0, slot = "none",
        prerequisites = "Craft Wondrous Item, hold portal",
        description = "Reshapes to fit any standard keyhole; once placed inside a lock it fuses in place, adding +2 hardness, +8 hp, and +5 Break DC to the lock while rendering it unopenable (even magically) until the key is touched and its command word spoken, disintegrating the key and freeing the lock.",
    )
    val kiMat = MagicItemDef(
        id = "ue_ki_mat", name = "Ki Mat", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate conjuration", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, lesser restoration, creator must be a monk",
        description = "Each hour a monk spends sitting on this mat doing nothing else, he may attempt a Wisdom check (DC 10 + his current ki point total) to regain 1 ki point.",
    )
    val knightsPennon = MagicItemDef(
        id = "ue_knights_pennon", name = "Knight's Pennon", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate abjuration or transmutation", price = 2200.0, slot = "none",
        prerequisites = "Craft Wondrous Item, heroism (battle), protection from evil (honor), eagle's splendor (parley)",
        description = "A flag attached to a lance, spear, polearm, or staff, with no effect if not mounted. This gold Honor pennon (2,200 gp) grants protection from evil once per day. A red Battle pennon (4,500 gp) instead grants heroism once per day, and a white Parley pennon (4,500 gp) grants a +4 enhancement bonus on Bluff, Diplomacy, Intimidate, and Sense Motive checks for 1 hour while displayed and no hostile action is taken.",
    )
    val lastLeavesOfTheAutumnDryad = MagicItemDef(
        id = "ue_last_leaves_of_the_autumn_dryad", name = "Last Leaves of the Autumn Dryad", category = MagicItemCategory.WONDROUS,
        casterLevel = 8, auraSchool = "moderate divination and transmutation", price = 52000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, arcane eye, tree shape, whispering wind",
        description = "Once per day, touched to the tongue to assume tree shape for up to 8 hours; while a tree, the bearer can release her leaves as a scrying sensor with arcane eye's abilities (statted as an army ant swarm with plant traits, fast healing 5, and fire vulnerability), shaping them into a speaking face, and creatures with wild empathy or the fey sorcerer bloodline can cast ghost sound, speak with animals, or speak with plants through the leaves even while transformed.",
    )
    val lifeLinkBadge = MagicItemDef(
        id = "ue_life_link_badge", name = "Life Link Badge", category = MagicItemCategory.WONDROUS,
        casterLevel = 13, auraSchool = "strong conjuration", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, rejuvenate eidolon (Advanced Player's Guide)",
        description = "Sewn onto a summoner's clothing; expending a summoner spell slot as a standard action adds charges equal to the slot's level (maximum 5). When using life link, the summoner may spend badge charges instead of his own hit points to heal his eidolon 1d6 hp per charge; all charges are lost when he next prepares spells.",
    )
    val loathsomeMirror = MagicItemDef(
        id = "ue_loathsome_mirror", name = "Loathsome Mirror", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint enchantment", price = 9000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, unadulterated loathing (Ultimate Magic)",
        description = "Held in one hand, three times per day as a standard action can project a creature's own reflection onto it (target within 30 feet, must see the mirror), making it appear loathsome for 5 rounds: any creature attempting to target it with a beneficial effect must succeed at a DC 14 Will save or redirect the effect to a new target, though a creature that succeeds once can target it normally thereafter.",
    )
    val lordsBanner = MagicItemDef(
        id = "ue_lords_banner", name = "Lord's Banner", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate varies", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, freedom of movement (swiftness), hallow (crusades), fear (terror), heroism (victory)",
        description = "A carried or planted standard, ineffective unless properly mounted. This Swiftness banner (10,000 gp) lets an army traveling under it make forced marches without Constitution checks or nonlethal damage, affecting allies within 1 mile who see it daily. A Crusades banner (100,000 gp) emits hallow in a 40-foot radius while borne by a co-religionist; a Terror banner (56,000 gp) panics enemies within 30 feet who see it (DC 16 Will negates, success leaves them shaken, and a successful save grants 24-hour immunity); a Victory banner (75,000 gp) grants allies who can see it a +2 morale bonus on attack rolls, saves, and skill checks.",
    )
    val malleableSymbol = MagicItemDef(
        id = "ue_malleable_symbol", name = "Malleable Symbol", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, mass cure light wounds, creator must be able to channel energy",
        description = "A worshipper who concentrates on this lump for 1 minute transforms it into a masterwork holy symbol of her deity; used as a channel energy focus, it lets the bearer reshape her channel area as a free action into a 10-foot burst within 30 feet, a 60-foot line, or a 30-foot cone. Reverts to its lump form after 24 hours away from its bearer.",
    )
    val malletOfBuilding = MagicItemDef(
        id = "ue_mallet_of_building", name = "Mallet of Building", category = MagicItemCategory.WONDROUS,
        casterLevel = 9, auraSchool = "moderate conjuration", price = 5000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, minor creation",
        description = "As a full-round action, creates and hammers into place a copper nail, iron spike, iron piton, or 4-foot fence post (penetrating earth, or also wood/stone for the metal items); removing it destroys it, but otherwise it lasts as a normal object. Usable up to 100 times per day.",
    )
    val manualOfWar = MagicItemDef(
        id = "ue_manual_of_war", name = "Manual of War", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate enchantment", price = 7500.0, slot = "none",
        prerequisites = "Craft Wondrous Item, modify memory, creator must be a fighter",
        description = "Once per day, after 1 hour of study, a fighter may exchange one fighter bonus feat for another combat feat she qualifies for (not one used as a prerequisite elsewhere), lasting 24 hours or until she spends 10 minutes with the manual to end it early.",
    )
    val martyrsTear = MagicItemDef(
        id = "ue_martyrs_tear", name = "Martyr's Tear", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate necromancy", price = 6000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, vampiric touch",
        description = "Once per day as a standard action, the bearer can transfer 3d6 of his own hit points into this gem (maximum 18 stored); as a standard action he can then touch the gem to any creature to transfer all stored hit points to it as healing, resetting the gem.",
    )
    val mastersPerfectGoldenBell = MagicItemDef(
        id = "ue_masters_perfect_golden_bell", name = "Master's Perfect Golden Bell", category = MagicItemCategory.WONDROUS,
        casterLevel = 15, auraSchool = "strong abjuration", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, banishment",
        description = "Rung by an unarmed strike (no attack roll, no damage to the bell), reduces the damage reduction and spell resistance of all extraplanar creatures within 30 feet by 5 for 1d6 rounds (stifling early is a standard action); usable up to 10 rounds per day.",
    )
    val migrusLocker = MagicItemDef(
        id = "ue_migrus_locker", name = "Migrus Locker", category = MagicItemCategory.WONDROUS,
        casterLevel = 6, auraSchool = "moderate evocation", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, reincarnate or stone to flesh",
        description = "Contains a migrus, a construct with a cat familiar's statistics whose face takes on the likeness of whoever opens the locker, who becomes its master; if slain it decays overnight and reconstitutes within the locker by the next dawn, and is destroyed permanently only if the locker itself is destroyed (hardness 5, 10 hp).",
    )
    val mirrorOfGuardingReflections = MagicItemDef(
        id = "ue_mirror_of_guarding_reflections", name = "Mirror of Guarding Reflections", category = MagicItemCategory.WONDROUS,
        casterLevel = 7, auraSchool = "moderate illusion", price = 7000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, mirror image",
        description = "Usable three times per day: when the holder is targeted by an attack, an immediate action summons a mirror image-style reflection to intercept it; if struck, the image shatters and the attacker must roll twice and take the worse result on its next attack roll or save, while an attack that misses leaves the image to fade at the start of the bearer's next turn.",
    )
    val mirrorOfMentalProwess = MagicItemDef(
        id = "ue_mirror_of_mental_prowess", name = "Mirror of Mental Prowess", category = MagicItemCategory.WONDROUS,
        casterLevel = 17, auraSchool = "strong abjuration and divination", price = 175000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, clairaudience/clairvoyance, detect thoughts, gate, legend lore",
        description = "A tall mirror that lets its controller read the thoughts of any creature reflected in it within 25 feet, view other places as clairvoyance (even other planes if familiar), open a passable portal to a viewed location for up to 24 hours (closable early by command word), and once per week answer one short question about a shown creature as legend lore.",
    )
    val nagaScaleBindi = MagicItemDef(
        id = "ue_naga_scale_bindi", name = "Naga-Scale Bindi", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate transmutation", price = 6600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, monstrous physique IV (Ultimate Magic)",
        description = "Affixed to the skin, transforms the wearer to take on one chosen naga type's traits for 11 minutes (up to twice before losing its magic): +4 natural armor, darkvision 60 feet, and a poisonous bite (1d4 damage, or 1d3 Small; injury save Fort DC 19, 1/round for 6 rounds), plus a type-specific special ability (e.g. a dark naga wearer gains a +8 bonus against mind reading and +2 against charm; a spirit naga wearer can charm person once per minute, DC 19).",
    )
    val necromancersAthame = MagicItemDef(
        id = "ue_necromancers_athame", name = "Necromancer's Athame", category = MagicItemCategory.WONDROUS,
        casterLevel = 11, auraSchool = "moderate necromancy", price = 20000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, create undead, creator must be a necromancer",
        description = "A necromancer who selects this bone dagger-shaped athame as his bonded object can spontaneously convert any prepared wizard necromancy spell into another wizard necromancy spell he knows of the same level or lower.",
    )
    val needlesOfFleshgraving = MagicItemDef(
        id = "ue_needles_of_fleshgraving", name = "Needles of Fleshgraving", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 8000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, shrink item, creator must have 5 ranks in Craft (tattoos)",
        description = "Grants a +5 competence bonus on Craft (tattoos) checks; once per day, over 10 minutes, can transform an object (DC 17 Fortitude negates) into a tattoo on a willing creature, which can be peeled off as a standard action to restore the object, and automatically reverts after 7 days, on dispel, or the tattooed creature's death.",
    )
    val nightdrops = MagicItemDef(
        id = "ue_nightdrops", name = "Nightdrops", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint transmutation", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, beast shape I",
        description = "A vial of 5 doses; dripped into a willing creature's eyes, grants low-light vision for 1 hour, but the creature takes a -2 penalty on saves against light-based effects and gains light sensitivity for the duration.",
    )
    val noblesVigilantPillbox = MagicItemDef(
        id = "ue_nobles_vigilant_pillbox", name = "Noble's Vigilant Pillbox", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint divination", price = 3600.0, slot = "none",
        prerequisites = "Craft Wondrous Item, delay poison, detect poison, remove disease, see invisibility",
        description = "A charm set with white, silver, and black pearls; a command word activates all three pearls' passive detection (poison, disease, and invisible creatures respectively) within 10 feet for 1 round, while swallowing a pearl (destroying it) instead grants delay poison, remove disease, or see invisibility for 1 minute.",
    )
    val oilOfSilence = MagicItemDef(
        id = "ue_oil_of_silence", name = "Oil of Silence", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint illusion", price = 250.0, slot = "none",
        prerequisites = "Craft Wondrous Item, silence",
        description = "Applied to a one- or two-handed firearm, renders it silent for 1 hour; five vials silence a Large firearm siege engine, and ten silence a Huge one (it does not work on anything larger).",
    )
    val orbOfFoulAbaddon = MagicItemDef(
        id = "ue_orb_of_foul_abaddon", name = "Orb of Foul Abaddon", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate conjuration", price = 18000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, dread bolt (Ultimate Magic), creator must be evil",
        description = "Once per day unleashes dread bolt on command, and grants a +1 caster level bonus when used as an additional focus for evil-descriptor spells; bestows a permanent, unremovable negative level on any good creature holding or carrying it, ending only when it is set down.",
    )
    val orbOfHeaven = MagicItemDef(
        id = "ue_orb_of_heaven", name = "Orb of Heaven", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate evocation", price = 22000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, bless water, consecrate, daylight, searing light",
        description = "Sheds light as continual flame and doubles as a flask of holy water on a melee touch attack; a good creature holding it can invoke consecrate and searing light once each per day. Bestows a permanent, unremovable negative level on any evil creature holding or carrying it, ending only when set down.",
    )
    val orbOfPureLaw = MagicItemDef(
        id = "ue_orb_of_pure_law", name = "Orb of Pure Law", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate divination", price = 60000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, arrow of law (Ultimate Magic), detect chaos, detect law, dispel chaos",
        description = "Grants the bearer a +4 deflection bonus to AC against chaotic creatures and a +4 resistance bonus on saves against polymorph, chaotic-descriptor, and confusion effects, plus at-will detect chaos and detect law; a lawful holder can invoke dispel chaos and arrow of law once each per day. Bestows a permanent, unremovable negative level on any chaotic creature holding or carrying it.",
    )
    val orbOfUtterChaos = MagicItemDef(
        id = "ue_orb_of_utter_chaos", name = "Orb of Utter Chaos", category = MagicItemCategory.WONDROUS,
        casterLevel = 10, auraSchool = "moderate abjuration", price = 36000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, aid, dispel magic, entropic shield",
        description = "Constantly grants entropic shield; three times per day the bearer may modify her caster level by 1d6-2 when casting a polymorph, chaotic, or confusion-inducing spell while holding it, and once per day may command it to attempt dispel magic, gaining the benefit of aid on success. Bestows a permanent, unremovable negative level on any lawful creature holding or carrying it.",
    )
    val origamiSwarm = MagicItemDef(
        id = "ue_origami_swarm", name = "Origami Swarm", category = MagicItemCategory.WONDROUS,
        casterLevel = 3, auraSchool = "faint transmutation", price = 300.0, slot = "none",
        prerequisites = "Craft Wondrous Item, animate objects",
        description = "Folded, this paper pest multiplies into a construct rat swarm-equivalent (with fire vulnerability, no disease) filling a 10-foot space that attacks anything but its creator for 5 rounds before crumpling inert; consumed on use.",
    )
    val ornamentOfHealingLight = MagicItemDef(
        id = "ue_ornament_of_healing_light", name = "Ornament of Healing Light", category = MagicItemCategory.WONDROUS,
        casterLevel = 5, auraSchool = "faint conjuration", price = 10000.0, slot = "none",
        prerequisites = "Craft Wondrous Item, sacred bond (Advanced Player's Guide)",
        description = "As a free action, projects the image of its holy symbol onto a creature or surface within 15 feet (not bright enough to illuminate); a paladin bearer can use lay on hands on a creature touched by the projected light, effectively extending her lay on hands range to 15 feet.",
    )

    val all: List<MagicItemDef> = listOf(
        hornOfJudgment, hornOfTheHuntmaster, hornOfTheTritons, horsemastersSaddle,
        hourglassOfLastChances, hybridizationFunnel, incenseOfTranscendence, insigniaOfValor,
        insistentDoorknocker, instantBridge, iounTorch, ironRope, ironSpikeOfSafePassage,
        keyOfLockJamming, kiMat, knightsPennon, lastLeavesOfTheAutumnDryad, lifeLinkBadge,
        loathsomeMirror, lordsBanner, malleableSymbol, malletOfBuilding, manualOfWar, martyrsTear,
        mastersPerfectGoldenBell, migrusLocker, mirrorOfGuardingReflections, mirrorOfMentalProwess,
        nagaScaleBindi, necromancersAthame, needlesOfFleshgraving, nightdrops, noblesVigilantPillbox,
        oilOfSilence, orbOfFoulAbaddon, orbOfHeaven, orbOfPureLaw, orbOfUtterChaos, origamiSwarm,
        ornamentOfHealingLight,
    )
}

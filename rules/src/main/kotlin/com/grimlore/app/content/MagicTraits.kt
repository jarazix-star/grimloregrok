package com.grimlore.app.content

import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object MagicTraits {
    val aeromanticAffinityMagicTrait = TraitDef(
        id = "magic_aeromantic_affinity_magic_trait",
        name = "Aeromantic Affinity",
        category = TraitCategory.MAGIC,
        description = "One of your distant ancestors was either a powerful aeromancer or a creature of elemental air, granting you greater skill with air magic.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val airTouched = TraitDef(
        id = "magic_air_touched",
        name = "Air-Touched",
        category = TraitCategory.MAGIC,
        description = "You gain DR 1/— against creatures and attacks with the air type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val alchemicalAdept = TraitDef(
        id = "magic_alchemical_adept",
        name = "Alchemical Adept",
        category = TraitCategory.MAGIC,
        description = "You gain a +2 trait bonus on all Craft (alchemy) checks made to craft alchemical items. Furthermore, when you fail a Craft (alchemy) check by 5 or more but don’t roll a natural 1, you don’t ruin any raw materials or have to pay that cost again.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val alchemicalIntuition = TraitDef(
        id = "magic_alchemical_intuition",
        name = "Alchemical Intuition",
        category = TraitCategory.MAGIC,
        description = "Once per day as a free action , you may gain a trait bonus equal to your Charisma modifier (minimum 0) on a Craft (alchemy) check you make. You can apply this bonus after you roll the check, possibly turning a failure into a success.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val ancientAdherentMagic = TraitDef(
        id = "magic_ancient_adherent_magic",
        name = "Ancient Adherent",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : While you suffer a physical ailment, such as disease , poison , or ability damage to Strength , Dexterity , or Constitution (but not including hit point damage), you gain a +2 trait bonus on Will saving throws. While you suffer a mental ailment, including insanity, any charm or compulsion effect, or ability damage to Intelligence , Wisdom , or Charisma , you gain a +2 trait bonus on Fortitude saving throws.",
        source = "Pathfinder Player Companion: Haunted Heroes Handbook",
    )
    val arcaneResearcherMagicTrait = TraitDef(
        id = "magic_arcane_researcher_magic_trait",
        name = "Arcane Researcher",
        category = TraitCategory.MAGIC,
        description = "Your curiosity and ingenuity have driven you to experiment and push new boundaries, and you have a knack for tampering with magic.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val arcaneRevitalization = TraitDef(
        id = "magic_arcane_revitalization",
        name = "Arcane Revitalization",
        category = TraitCategory.MAGIC,
        description = "Once per day, when you confirm a critical hit with a weapon attack, you regain 1 arcane pool point. You can’t exceed your maximum number of arcane pool points.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val arcaneTemper = TraitDef(
        id = "magic_arcane_temper",
        name = "Arcane Temper",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on concentration and initiative checks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val ascendantRecollection = TraitDef(
        id = "magic_ascendant_recollection",
        name = "Ascendant Recollection",
        category = TraitCategory.MAGIC,
        description = "Your sorcerer level is considered to be 1 level higher when determining the effects of your 1st-level bloodline power .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val balancerSBanishingMagic = TraitDef(
        id = "magic_balancer_s_banishing_magic",
        name = "Balancer’s Banishing",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : As long as you remain neutral, whenever you cast a spell that would send an outsider with the chaotic , evil , good , or lawful subtype back to its home plane, the spell’s saving throw DC increases by 1.",
        source = "Pathfinder Player Companion: Champions of Balance",
    )
    val beastOfTheSocietyDruidPathfinderSociety = TraitDef(
        id = "magic_beast_of_the_society_druid_pathfinder_society",
        name = "Beast of the Society (Druid, Society)",
        category = TraitCategory.MAGIC,
        description = "Whenever you use your wild shape class ability to turn yourself into a Small or Medium-sized animal, the effect lasts for 2 hours per druid level instead of 1 hour per druid level.",
        source = "PCh:FG",
    )
    val bladedMagic = TraitDef(
        id = "magic_bladed_magic",
        name = "Bladed Magic",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Craft checks made to craft magic or masterwork weapons. In addition, when you use your arcane pool class ability to grant a weapon an enhancement bonus , that bonus lasts for 2 minutes instead of 1.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val bountifulHerbLoreMagic = TraitDef(
        id = "magic_bountiful_herb_lore_magic",
        name = "Bountiful Herb-Lore",
        category = TraitCategory.MAGIC,
        description = "Once per day after 10 minutes of foraging, you can sprinkle nutritious herbs into a magical consumable item (such as a potion of cure light wounds ). If the item is consumed within 1 minute, it provides nourishment as if it were a normal meal to the creature that partakes of it.",
        source = "Pathfinder Player Companion: Adventurer’s Armory 2",
    )
    val charlatanGnomeMagic = TraitDef(
        id = "magic_charlatan_gnome_magic",
        name = "Charlatan (Gnome)",
        category = TraitCategory.MAGIC,
        description = "Prerequisite: Non-lawful alignment. As a swift action , you may expend one prepared spell or spell slot to gain a bonus on the next Bluff check you make, provided the check takes place before the beginning of your next turn. The bonus on this check is equal to the level of the spell consumed. You may use this ability 3 times per day.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val childOfTheMoonMagic = TraitDef(
        id = "magic_child_of_the_moon_magic",
        name = "Child of the Moon",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) Choose either Climb, Stealth, or Swim. You gain a +1 trait bonus on checks made with the chosen skill. On dates during and after the first quarter of a lunar phase but before end of the last quarter (the half of the lunar cycle where the moon is fuller), this bonus increases to +2. During the full moon, this bonus increases to +4.",
    )
    val classicallySchooled = TraitDef(
        id = "magic_classically_schooled",
        name = "Classically Schooled",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Spellcraft checks, and Spellcraft is always a class skill for you.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "spellcraft")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val crossDisciplined = TraitDef(
        id = "magic_cross_disciplined",
        name = "Cross-Disciplined",
        category = TraitCategory.MAGIC,
        description = "Once per day, you may cast a spell you have prepared that appears on both the magus and wizard spell lists as if your caster level were 1 level higher.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val crossKnowledge = TraitDef(
        id = "magic_cross_knowledge",
        name = "Cross-Knowledge",
        category = TraitCategory.MAGIC,
        description = "Once per day, you may treat an extract you drink as if your caster level were 1 level higher as long as that extract appears on the wizard spell list and the alchemist list of formulae.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val dangerouslyCurious = TraitDef(
        id = "magic_dangerously_curious",
        name = "Dangerously Curious",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 bonus on Use Magic Device checks, and Use Magic Device is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val deepGuardianDwarfMagicTrait = TraitDef(
        id = "magic_deep_guardian_dwarf_magic_trait",
        name = "Deep Guardian (Dwarf)",
        category = TraitCategory.MAGIC,
        description = "Any creature you conjure with a summon spell that has the earth subtype or a burrow speed gains a +1 morale bonus on attack rolls and a +1 enhancement bonus to Armor Class for the duration of the spell that summoned it.",
    )
    val demonblightResistanceMagic = TraitDef(
        id = "magic_demonblight_resistance_magic",
        name = "Demonblight Resistance",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +3 trait bonus on saving throws against diseases you are exposed to while fighting one or more creatures of the demon subtype, or while such a hostile creature is within 100 feet.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val desperateFocus = TraitDef(
        id = "magic_desperate_focus",
        name = "Desperate Focus",
        category = TraitCategory.MAGIC,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val desperateResolve = TraitDef(
        id = "magic_desperate_resolve",
        name = "Desperate Resolve",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on concentration checks. This trait bonus increases to + 4 when you are grappled , pinned , in violent weather, or entangled .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val desperateSpeed = TraitDef(
        id = "magic_desperate_speed",
        name = "Desperate Speed",
        category = TraitCategory.MAGIC,
        description = "Your eidolon receives a +5-foot enhancement bonus to one type of speed it has that you do not, such as a climb or swim speed. If your eidolon doesn’t already possess such a mode of movement, you may apply this trait bonus later if it gains an evolution that grants it such a mode. Once this bonus is applied to a mode of movement, it can’t be switched to another mode.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val diabolicalDabbler = TraitDef(
        id = "magic_diabolical_dabbler",
        name = "Diabolical Dabbler",
        category = TraitCategory.MAGIC,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val distanceAptitude = TraitDef(
        id = "magic_distance_aptitude",
        name = "Distance Aptitude",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Treat your caster level as 1 higher for the purposes of determining the range of spells and spell-like abilities .",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val domineering = TraitDef(
        id = "magic_domineering",
        name = "Domineering",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Choose one 1st-level enchantment spell you are capable of casting. The DC of that spell increases by 1.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val draconicInfusionMagic = TraitDef(
        id = "magic_draconic_infusion_magic",
        name = "Draconic Infusion",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Choose the acid, cold, electricity, or fire spell descriptor when you take this trait. Once per day for every 2 caster levels you have (minimum once per day), when you cast a spell that has your chosen elemental descriptor, you can deal an additional 1d4 points of damage of that energy type to one target of that spell.",
        source = "Pathfinder Player Companion: Legacy of Dragons",
    )
    val earthTouched = TraitDef(
        id = "magic_earth_touched",
        name = "Earth-Touched",
        category = TraitCategory.MAGIC,
        description = "You gain DR 1/— against creatures and attacks with the earth type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val earthbound = TraitDef(
        id = "magic_earthbound",
        name = "Earthbound (Dwarf)",
        category = TraitCategory.MAGIC,
        description = "While you are touching the ground, you add a +2 trait bonus to saving throw DCs and on caster level checks to overcome spell resistance for all spells you cast against creatures with the air subtype.",
    )
    val eldritchAuditorMagic = TraitDef(
        id = "magic_eldritch_auditor_magic",
        name = "Eldritch Auditor",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +2 trait bonus on Spellcraft checks and Will saves to identify an item’s true properties, such as against spells like magic aura .",
        source = "Pathfinder Player Companion: Merchant’s Manifest",
    )
    val eldritchDelver = TraitDef(
        id = "magic_eldritch_delver",
        name = "Eldritch Delver",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on all Knowledge (dungeoneering) and Knowledge (history) checks, and you may treat your caster level as 1 level higher for all conjuration spells of the teleportation subschool.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val eldritchSmith = TraitDef(
        id = "magic_eldritch_smith",
        name = "Eldritch Smith (Dwarf)",
        category = TraitCategory.MAGIC,
        description = "Whenever you use the Craft skill or a crafting feat to make a stone or metal item, you reduce the cost of making the item by 5%. This includes metal-headed weapons with nonmetal parts, such as axes and spears.",
    )
    val elementalAccidentMagic = TraitDef(
        id = "magic_elemental_accident_magic",
        name = "Elemental Accident",
        category = TraitCategory.MAGIC,
        description = "A traumatic experience in your childhood, such as surviving a violent earthquake, fleeing a shipwreck, escaping a devastating fire, or getting struck by lightning, caused you to develop a fear of the corresponding element. You can instinctively shield yourself against elemental dangers of that type.",
        source = "Pathfinder Player Companion: Elemental Master’s Handbook",
    )
    val enduringMutagen = TraitDef(
        id = "magic_enduring_mutagen",
        name = "Enduring Mutagen",
        category = TraitCategory.MAGIC,
        description = "The bonuses and penalties granted by your mutagens last for 1 additional minute per alchemist level.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val eyeForTheWondrousMagic = TraitDef(
        id = "magic_eye_for_the_wondrous_magic",
        name = "Eye for the Wondrous",
        category = TraitCategory.MAGIC,
        description = "Your experience with magic items clues you in to their properties more quickly than others. You can identify the properties of a magic item using detect magic in 1 round.",
        source = "Pathfinder Player Companion: Adventurer’s Armory 2",
    )
    val feyProtection = TraitDef(
        id = "magic_fey_protection",
        name = "Fey Protection",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +1 trait bonus to AC against attacks of opportunities made by fey and a +1 trait bonus on saving throws against the effects of fey creatures.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val flameTouched = TraitDef(
        id = "magic_flame_touched",
        name = "Flame-Touched",
        category = TraitCategory.MAGIC,
        description = "You gain DR 1/— against creatures and attacks with the fire type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val focusedBurn = TraitDef(
        id = "magic_focused_burn",
        name = "Focused Burn",
        category = TraitCategory.MAGIC,
        description = "Any bombs you have that deal fire damage deal 1 additional point of fire damage on a direct hit per 2d6 of fire damage normally dealt (minimum 1 point). This additional damage does not apply to the bomb’s splash damage.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val focusedMind = TraitDef(
        id = "magic_focused_mind",
        name = "Focused Mind",
        category = TraitCategory.MAGIC,
        description = "You gain a +2 trait bonus on concentration checks.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val fortunate = TraitDef(
        id = "magic_fortunate",
        name = "Fortunate",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Once per day when you use a spell or magic item with a randomized effect (such as confusion , mirror image , prismatic spray , or a bag of tricks), before you roll to determine the result, you may choose to roll twice and pick either result.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val ghostSight = TraitDef(
        id = "magic_ghost_sight",
        name = "Ghost Sight",
        category = TraitCategory.MAGIC,
        description = "Join Our Discord!",
    )
    val giftedAdept = TraitDef(
        id = "magic_gifted_adept",
        name = "Gifted Adept",
        category = TraitCategory.MAGIC,
        description = "Pick one spell when you choose this trait—from this point on, whenever you cast that spell, its effects manifest at +1 caster level .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val greaterAdeptOfTheSocietyWizardPathfinderSociety = TraitDef(
        id = "magic_greater_adept_of_the_society_wizard_pathfinder_society",
        name = "Greater Adept of the Society (Wizard, Society)",
        category = TraitCategory.MAGIC,
        description = "You gain one additional 0-level spell slot.",
        source = "PCh:FG",
    )
    val greaterLink = TraitDef(
        id = "magic_greater_link",
        name = "Greater Link",
        category = TraitCategory.MAGIC,
        description = "Your eidolon ‘s current and maximum hit point totals are not reduced by 50% until you are separated by 110 feet or more. Your eidolon ‘s current and maximum hit point totals are not reduced by 75% until you are separated by 1,100 feet or more. All other aspects of your life link class feature are unaffected.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val greaterPurpose = TraitDef(
        id = "magic_greater_purpose",
        name = "Greater Purpose",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on all saving throws to resist death effects and a +1 trait bonus on Constitution checks made to stabilize while dying .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val greenBloodedMagic = TraitDef(
        id = "magic_green_blooded_magic",
        name = "Green-Blooded",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) Choose a single 0-level druid spell. You can cast this spell once per day as a spell-like ability with a caster level equal to your character level.",
        source = "Pathfinder Player Companion: Heroes of the Wild",
    )
    val guidingSpiritMagic = TraitDef(
        id = "magic_guiding_spirit_magic",
        name = "Guiding Spirit (Magic)",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Once per day as a swift action , you can look to your guiding spirit for advice. The next time you roll a d20 in that same round, roll twice and pick the better result. If one of these two rolls is a natural 20, you can use this ability again that same day.",
        source = "Pathfinder Player Companion: Haunted Heroes Handbook",
    )
    val havocOfTheSocietySorcererPathfinderSociety = TraitDef(
        id = "magic_havoc_of_the_society_sorcerer_pathfinder_society",
        name = "Havoc of the Society (Sorcerer, Society)",
        category = TraitCategory.MAGIC,
        description = "Whenever you cast a spell that deals damage, you gain a +1 trait bonus to the total damage dealt. This damage is considered force damage regardless of the type of damage dealt by the spell.",
        source = "PCh:FG",
    )
    val hedgeMagician = TraitDef(
        id = "magic_hedge_magician",
        name = "Hedge Magician",
        category = TraitCategory.MAGIC,
        description = "Whenever you craft a magic item, you reduce the required gp cost to make the item by 5%.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val horrifyingMindMagic = TraitDef(
        id = "magic_horrifying_mind_magic",
        name = "Horrifying Mind",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : When a non-evil humanoid attempts to read your mind via a magical effect, the reader must attempt a Will save opposed by your Wisdom or Charisma check (your choice). If the reader fails this save, she is shaken for 1 round. If she fails by 10 or more, she is instead frightened for 1 round, then shaken for 1 round.",
    )
    val houseOfGreenMothersPupilMagic = TraitDef(
        id = "magic_house_of_green_mothers_pupil_magic",
        name = "House of Green Mothers Pupil (Magic)",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Handle Animal checks. You may substitute this trait for Iron Will as the prerequisite for the Familiar Bond feat.",
        source = "Pathfinder Campaign Setting: Distant Shores",
    )
    val insistentBenefactor = TraitDef(
        id = "magic_insistent_benefactor",
        name = "Insistent Benefactor",
        category = TraitCategory.MAGIC,
        description = "Whenever you cast a harmless spell, you gain a +2 trait bonus on caster level checks to overcome spell resistance , and the saving throw DC of the spell (if any) is increased by 2.",
    )
    val internalCompassMagic = TraitDef(
        id = "magic_internal_compass_magic",
        name = "Internal Compass",
        category = TraitCategory.MAGIC,
        description = "You maintain a sense of direction, even on planes where direction is relative. If you are on a plane that has no analogue to north, you automatically know the direction toward the plane’s major dominating feature. If there is no such dominating feature, you instead know the direction of the closest feature significant to one of the plane’s divinities or demigods.",
        source = "Pathfinder Player Companion: Plane-Hopper’s Handbook",
    )
    val inuredToDeath = TraitDef(
        id = "magic_inured_to_death",
        name = "Inured to Death",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +2 trait bonus on saving throws against death effects.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val keenAppraiser = TraitDef(
        id = "magic_keen_appraiser",
        name = "Keen Appraiser",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +1 trait bonus on Appraise checks.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val kinBond = TraitDef(
        id = "magic_kin_bond",
        name = "Kin Bond",
        category = TraitCategory.MAGIC,
        description = "Choose a single sibling with whom to share this bond. Once per day when you fail a saving throw while your sibling is within 30 feet, you may reroll that saving throw using your sibling’s saving throw modifier. If you and the sibling are twins or otherwise part of a multiple birth, you gain a +2 trait bonus on the rerolled saving throw. Your sibling must be willing to grant you the reroll. If you fail the saving throw, you and your sibling are dazed for 1 round.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val knowledgeableCaster = TraitDef(
        id = "magic_knowledgeable_caster",
        name = "Knowledgeable Caster",
        category = TraitCategory.MAGIC,
        description = "Once per day when you cast a divination spell, you can cast that spell as if your caster level were 1 level higher in the appropriate class. You also gain a +1 trait bonus on any Knowledge checks associated with your sorcerer bloodline , if any.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val lamiasBaneMagic = TraitDef(
        id = "magic_lamias_bane_magic",
        name = "Lamia’s Bane",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +1 trait bonus on saving throws against enchantment effects and a +2 trait bonus on saving throws against the spells and spell-like abilities of lamias .",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val linkedSurge = TraitDef(
        id = "magic_linked_surge",
        name = "Linked Surge",
        category = TraitCategory.MAGIC,
        description = "Once per day, you may make a Strength – or Constitution -based ability check or skill check using you eidolon ‘s ability score in place of your own. Your eidolon must be summoned and with 30 feet for you to use this trait.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val lucidDreamerVarisianWanderersWonderseekers = TraitDef(
        id = "magic_lucid_dreamer_varisian_wanderers_wonderseekers",
        name = "Lucid Dreamer",
        category = TraitCategory.MAGIC,
        description = "You receive a +1 trait bonus on Knowledge (planes) checks and a +2 trait bonus on Will saves against effects on your dreaming mind or subconscious, such as a night hag’s dream haunting ability, the nightmare spell, and illusions of the phantasm subschool.",
    )
    val lunarBirth = TraitDef(
        id = "magic_lunar_birth",
        name = "Lunar Birth",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) You gain a +1 trait bonus on saving throws against the spells and spell-like abilities cast by humans .",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val magicCrafter = TraitDef(
        id = "magic_magic_crafter",
        name = "Magic Crafter",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Appraise checks and a +1 bonus on any Craft checks attempted while making magic items.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val magicalFlair = TraitDef(
        id = "magic_magical_flair",
        name = "Magical Flair",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You can cause spells you cast to manifest with strange visual, auditory, or olfactory features that make them hard to identify.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val magicalKnack = TraitDef(
        id = "magic_magical_knack",
        name = "Magical Knack",
        category = TraitCategory.MAGIC,
        description = "Pick a class when you gain this trait—your caster level in that class gains a +2 trait bonus as long as this bonus doesn’t raise your caster level above your current Hit Dice .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val magicalLineage = TraitDef(
        id = "magic_magical_lineage",
        name = "Magical Lineage",
        category = TraitCategory.MAGIC,
        description = "Pick one spell when you choose this trait. When you apply metamagic feats to this spell that add at least 1 level to the spell, treat its actual level as 1 lower for determining the spell’s final adjusted level.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val magicalTalent = TraitDef(
        id = "magic_magical_talent",
        name = "Magical Talent",
        category = TraitCategory.MAGIC,
        description = "Choose a 0-level spell. You may cast that spell once per day as a spell-like ability . This spell-like ability is cast at your highest caster level gained; if you have no caster level , it functions at CL 1st. The spell-like ability ‘s save DC is Charisma -based.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val malleableMagic = TraitDef(
        id = "magic_malleable_magic",
        name = "Malleable Magic",
        category = TraitCategory.MAGIC,
        description = "Once per day as a swift action , you can lose a single 1st-, 2nd- or 3rd-level magus spell to regain 1 arcane pool point. You can’t exceed the maximum number of arcane pool points in your arcane pool by using this trait.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val mathematicalProdigy = TraitDef(
        id = "magic_mathematical_prodigy",
        name = "Mathematical Prodigy",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 bonus on Knowledge (arcana) and Knowledge (engineering) checks, and one of these skills (your choice) is always a class skill for you.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val mechanicalAptitudeMagicTrait = TraitDef(
        id = "magic_mechanical_aptitude_magic_trait",
        name = "Mechanical Aptitude",
        category = TraitCategory.MAGIC,
        description = "You have learned much from tinkering with ancient technology.",
        source = "Pathfinder Player Companion: Blood of the Ancients",
    )
    val meticulousConcoction = TraitDef(
        id = "magic_meticulous_concoction",
        name = "Meticulous Concoction",
        category = TraitCategory.MAGIC,
        description = "Once per day, you can either add a +2 trait bonus to the save DC for one bomb you throw or extend the duration of one extract you imbibe by 2 rounds. Extracts with an instantaneous duration are not affected by this trait.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val mutantEye = TraitDef(
        id = "magic_mutant_eye",
        name = "Mutant Eye",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You have a third eye on your forehead. As long as it is uncovered and open, you can get a clearer sense of the emotions of those you see, granting you a +2 trait bonus on Sense Motive checks that increases to +4 on checks to notice whether a character is under a mind-affecting effect. However, the eye is unsettling, and you take a –1 penalty on Bluff and Diplomacy checks against humanoids who can see it.",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val naturallyGiftedGnomeMagic = TraitDef(
        id = "magic_naturally_gifted_gnome_magic",
        name = "Naturally Gifted (Gnome)",
        category = TraitCategory.MAGIC,
        description = "Wherever the truth lies, you gain an additional use of one of your gnome magic spell-like abilities each day. This does not always have to be the same spell-like ability —one day you might use dancing lights twice, only to use the additional casting for speak with animals the next day.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val outcastSIntuition = TraitDef(
        id = "magic_outcast_s_intuition",
        name = "Outcast’s Intuition",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Sense Motive checks, and Sense Motive is always a class skill for you. In addition, your caster level is treated as 1 level higher for the purposes of any attempts to dispel your magic.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val overwhelmingBeautyMagic = TraitDef(
        id = "magic_overwhelming_beauty_magic",
        name = "Overwhelming Beauty",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : The DC of your mind-affecting effects increases by 1 against creatures that have at least one of the same subtypes as you.",
        source = "Pathfinder Player Companion: Bastards of Golarion",
    )
    val partialProtege = TraitDef(
        id = "magic_partial_protege",
        name = "Partial Protege",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Bluff checks and on Use Magic Device checks made to emulate a class feature.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val pathfinderSFocus = TraitDef(
        id = "magic_pathfinder_s_focus",
        name = "Pathfinder’s Focus",
        category = TraitCategory.MAGIC,
        description = "You can select a magnetic compass for your arcane bond class feature; this compass is non-magical, but you can later spend 250 gp to upgrade it into a wayfinder.",
    )
    val perfectionistSBrew = TraitDef(
        id = "magic_perfectionist_s_brew",
        name = "Perfectionist’s Brew",
        category = TraitCategory.MAGIC,
        description = "You gain a +2 trait bonus on all Craft (alchemy) checks and on Spellcraft checks made to brew potions .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val planarEscapeeMagic = TraitDef(
        id = "magic_planar_escapee_magic",
        name = "Planar Escapee",
        category = TraitCategory.MAGIC,
        description = "You were a prisoner or slave in a city on the Elemental Planes , such as the cruel efreet’s City of Brass on the Plane of Fire or a dwarven city on the Plane of Earth . When you escaped that city, you had to use your captors’ weapons and magic against them in addition to your sheer wits, and you learned how to find weaknesses in their natural resistances.",
        source = "Pathfinder Player Companion: Elemental Master’s Handbook",
    )
    val possessed = TraitDef(
        id = "magic_possessed",
        name = "Possessed",
        category = TraitCategory.MAGIC,
        description = "Once per day, you can attempt a Knowledge check of your choice even if you are not trained in that skill and it is not usually possible to use that skill untrained. If you can normally use that skill untrained, you gain a +2 trait bonus on the check.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val pragmaticActivator = TraitDef(
        id = "magic_pragmatic_activator",
        name = "Pragmatic Activator",
        category = TraitCategory.MAGIC,
        description = "You may use your Intelligence modifier when making Use Magic Device checks instead of your Charisma modifier.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val preciseTreatment = TraitDef(
        id = "magic_precise_treatment",
        name = "Precise Treatment",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on all Heal checks, and you may use your Intelligence modifier when making Heal checks instead of your Wisdom modifier.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val reluctantApprentice = TraitDef(
        id = "magic_reluctant_apprentice",
        name = "Reluctant Apprentice",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Knowledge (arcana) checks, and are considered trained in that skill even if you have no ranks in it.",
        modifiers = listOf(StatModifier(StatTarget.SKILL, 1, skillId = "knowledge_arcana")),
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val resilientCaster = TraitDef(
        id = "magic_resilient_caster",
        name = "Resilient Caster",
        category = TraitCategory.MAGIC,
        description = "Your caster level is treated as 1 level higher whenever someone attempts to dispel one of your spells.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val scornedByMagic = TraitDef(
        id = "magic_scorned_by_magic",
        name = "Scorned by Magic",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Reduce the caster level of spells and spell-like abilities cast upon you by 1 for the purpose of attempting dispel checks and overcoming your spell resistance (if any).",
        source = "Pathfinder Player Companion: Quests & Campaigns",
    )
    val secondTongueOldCults = TraitDef(
        id = "magic_second_tongue_old_cults",
        name = "Second Tongue (Old Cults)",
        category = TraitCategory.MAGIC,
        description = "Any summoning or divination spell you cast to summon or contact a Great Old One or one of their minions is cast at +1 caster level.",
    )
    val selfTaughtScholar = TraitDef(
        id = "magic_self_taught_scholar",
        name = "Self-Taught Scholar",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Linguistics checks to decipher unfamiliar languages, and Linguistics is always a class skill for you. In addition, you gain a +1 trait bonus on Spellcraft checks made to decipher the writing on a scroll .",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val shroudedCasting = TraitDef(
        id = "magic_shrouded_casting",
        name = "Shrouded Casting",
        category = TraitCategory.MAGIC,
        description = "Choose one school of magic when you pick this trait. You can cast spells from that school as if you had the Eschew Materials feat.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val skeptic = TraitDef(
        id = "magic_skeptic",
        name = "Skeptic",
        category = TraitCategory.MAGIC,
        description = "You gain a +2 trait bonus on all saving throws against illusions.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val tarBaphonSWhisperWhisperingWay = TraitDef(
        id = "magic_tar_baphon_s_whisper_whispering_way",
        name = "Sotto Voce",
        category = TraitCategory.MAGIC,
        description = "You may cast sotto voce (spell not added yet) as a spell-like ability three times per day as a spell-like ability. This spell-like ability is cast at your highest caster level; if you have no caster level, it functions at CL 1st.",
    )
    val sparkOfCreationMagic = TraitDef(
        id = "magic_spark_of_creation_magic",
        name = "Spark of Creation",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +1 trait bonus on Craft checks, and the cost of creating magic items is reduced by 5%.",
    )
    val spiritualAttachmentMagic = TraitDef(
        id = "magic_spiritual_attachment_magic",
        name = "Spiritual Attachment",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : You gain a +4 trait bonus on checks to notice haunts, and when interacting with someone who is possessed by an incorporeal undead creature, you gain a +2 trait bonus on Bluff , Diplomacy , Intimidate , and Sense Motive checks against that target.",
        source = "Pathfinder Player Companion: Haunted Heroes Handbook",
    )
    val stormTouched = TraitDef(
        id = "magic_storm_touched",
        name = "Storm-Touched",
        category = TraitCategory.MAGIC,
        description = "You gain DR 1/— against creatures and attacks with the electricity type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val strengthForetold = TraitDef(
        id = "magic_strength_foretold",
        name = "Strength Foretold",
        category = TraitCategory.MAGIC,
        description = "Once per day as a free action , you gain a +1 trait bonus to the DC of the saving throw of one of your bonus bloodline spells.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val strengthOfTheLand = TraitDef(
        id = "magic_strength_of_the_land",
        name = "Strength of the Land (Dwarf)",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on caster level checks while touching the ground or unworked stone. This includes dispel checks and checks to overcome spell resistance .",
    )
    val sunBlessed = TraitDef(
        id = "magic_sun_blessed",
        name = "Sun-Blessed",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) Whenever you’re affected by a healing effect that would heal more hit points than your maximum hit point total, you gain the excess healing as temporary hit points . You can gain up to a number of temporary hit points per day equal to your character level in this way. These temporary hit points last for 1 minute.",
        source = "Pathfinder Player Companion: People of the Stars",
    )
    val tenaciousShifting = TraitDef(
        id = "magic_tenacious_shifting",
        name = "Tenacious Shifting",
        category = TraitCategory.MAGIC,
        description = "Any transmutation spell you cast upon yourself has its duration increased by 2 rounds. Transmutation spells with an instantaneous duration are not affected by this trait.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val theoreticalMagician = TraitDef(
        id = "magic_theoretical_magician",
        name = "Theoretical Magician",
        category = TraitCategory.MAGIC,
        description = "Join Our Discord!",
        source = "Pathfinder Chronicles – Cheliax: Empire of Devils",
    )
    val transmuterMagic = TraitDef(
        id = "magic_transmuter_magic",
        name = "Transmuter",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Whenever you cast a spell from the transmutation school, its effects manifest at +1 caster level . Additionally, select one of the following transmutation spells: bear’s endurance , bull’s strength , cat’s grace , eagle’s splendor , fox’s cunning , or owl’s wisdom . Once per day when you cast that spell, its duration is doubled. A spell affected by this trait cannot be modified further by the Extend Spell metamagic feat or similar abilities.",
    )
    val tricksterGnomeMagic = TraitDef(
        id = "magic_trickster_gnome_magic",
        name = "Trickster (Gnome)",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus to your caster level when determining the duration, range, and area of all spells from the illusion school.",
        source = "Pathfinder Companion: Gnomes of Golarion",
    )
    val twinnedPresence = TraitDef(
        id = "magic_twinned_presence",
        name = "Twinned Presence",
        category = TraitCategory.MAGIC,
        description = "You gain a +1 trait bonus on Intimidate checks, and Intimidate is always a class skill for you. In addition, if your eidolon is summoned and within 30 feet, and its size exceeds your own, use its size modifier on any Intimidate checks you make.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val twistedTattooMagic = TraitDef(
        id = "magic_twisted_tattoo_magic",
        name = "Twisted Tattoo",
        category = TraitCategory.MAGIC,
        description = "Benefit(s) : Once per day as you cast a spell whose casting time is 1 round or less, you can roll 1d4–2 (no minimum) and add the result to that spell’s effective caster level . In an area of primal magic, the minimum result of this roll is 0, not –1.",
        source = "Pathfinder Player Companion: People of the Wastes",
    )
    val twoWorldMagic = TraitDef(
        id = "magic_two_world_magic",
        name = "Two-World Magic",
        category = TraitCategory.MAGIC,
        description = "Select one 0-level spell from a class spell list other than your own. This spell is a 0-level spell on your class spell list (or a 1st-level spell if your class doesn’t have 0-level spells). For example, if you are a druid , you could select mage hand and thereafter prepare it as a 0-level druid spell; if you are a sorcerer , you could select know direction as a 0-level sorcerer spell known.",
    )
    val unscathed = TraitDef(
        id = "magic_unscathed",
        name = "Unscathed",
        category = TraitCategory.MAGIC,
        description = "Each type of energy resistance you have (if any) increases by 2 points.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val unseenButNotUndone = TraitDef(
        id = "magic_unseen_but_not_undone",
        name = "Unseen but Not Undone",
        category = TraitCategory.MAGIC,
        description = "Once per day, you can cast a bloodline spell as if you had the Still Spell feat. Using this trait does not modify the spell’s level.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val unstableMutagen = TraitDef(
        id = "magic_unstable_mutagen",
        name = "Unstable Mutagen",
        category = TraitCategory.MAGIC,
        description = "Once per day, you can create an unstable mutagen . It is like a normal mutagen in most ways, but also gains a single benefit or hindrance due to its instability. Roll 1d6 to determine the result of the instability.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val volatileConduit = TraitDef(
        id = "magic_volatile_conduit",
        name = "Volatile Conduit",
        category = TraitCategory.MAGIC,
        description = "Once per day as a free action , when you cast a spell that deals acid, cold, electricity, or fire damage, you can enhance that spell with volatile energy. When you do, it deals 1d4 points of extra damage of the same energy type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val waterTouched = TraitDef(
        id = "magic_water_touched",
        name = "Water-Touched",
        category = TraitCategory.MAGIC,
        description = "You gain DR 1/— against creatures and attacks with the water type.",
        source = "Pathfinder Roleplaying Game: Ultimate Campaign",
    )
    val winterSurvivorMagic = TraitDef(
        id = "magic_winter_survivor_magic",
        name = "Winter Survivor (Magic)",
        category = TraitCategory.MAGIC,
        description = "Prerequisite: Membership in an organization. Benefit(s) : You gain cold resistance 5 against the first cold damage you take each day, and gain a +2 bonus on saving throws against the fear effects of creatures with the cold subtype.",
        source = "Pathfinder Player Companion: Spymaster’s Handbook",
    )

    val all: List<TraitDef> = listOf(
        aeromanticAffinityMagicTrait, airTouched, alchemicalAdept, alchemicalIntuition, ancientAdherentMagic, arcaneResearcherMagicTrait,
        arcaneRevitalization, arcaneTemper, ascendantRecollection, balancerSBanishingMagic, beastOfTheSocietyDruidPathfinderSociety, bladedMagic,
        bountifulHerbLoreMagic, charlatanGnomeMagic, childOfTheMoonMagic, classicallySchooled, crossDisciplined, crossKnowledge,
        dangerouslyCurious, deepGuardianDwarfMagicTrait, demonblightResistanceMagic, desperateFocus, desperateResolve, desperateSpeed,
        diabolicalDabbler, distanceAptitude, domineering, draconicInfusionMagic, earthTouched, earthbound,
        eldritchAuditorMagic, eldritchDelver, eldritchSmith, elementalAccidentMagic, enduringMutagen, eyeForTheWondrousMagic,
        feyProtection, flameTouched, focusedBurn, focusedMind, fortunate, ghostSight,
        giftedAdept, greaterAdeptOfTheSocietyWizardPathfinderSociety, greaterLink, greaterPurpose, greenBloodedMagic, guidingSpiritMagic,
        havocOfTheSocietySorcererPathfinderSociety, hedgeMagician, horrifyingMindMagic, houseOfGreenMothersPupilMagic, insistentBenefactor, internalCompassMagic,
        inuredToDeath, keenAppraiser, kinBond, knowledgeableCaster, lamiasBaneMagic, linkedSurge,
        lucidDreamerVarisianWanderersWonderseekers, lunarBirth, magicCrafter, magicalFlair, magicalKnack, magicalLineage,
        magicalTalent, malleableMagic, mathematicalProdigy, mechanicalAptitudeMagicTrait, meticulousConcoction, mutantEye,
        naturallyGiftedGnomeMagic, outcastSIntuition, overwhelmingBeautyMagic, partialProtege, pathfinderSFocus, perfectionistSBrew,
        planarEscapeeMagic, possessed, pragmaticActivator, preciseTreatment, reluctantApprentice, resilientCaster,
        scornedByMagic, secondTongueOldCults, selfTaughtScholar, shroudedCasting, skeptic, tarBaphonSWhisperWhisperingWay,
        sparkOfCreationMagic, spiritualAttachmentMagic, stormTouched, strengthForetold, strengthOfTheLand, sunBlessed,
        tenaciousShifting, theoreticalMagician, transmuterMagic, tricksterGnomeMagic, twinnedPresence, twistedTattooMagic,
        twoWorldMagic, unscathed, unseenButNotUndone, unstableMutagen, volatileConduit, waterTouched,
        winterSurvivorMagic,
    )
}

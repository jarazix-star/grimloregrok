package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object RacialFeats {
    val adaptiveFortuneHalfling = FeatDef(
        id = "racial_adaptive_fortune_halfling",
        name = "Adaptive Fortune",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_fortunate_one_halfling"),
            Prerequisite.MinCharacterLevel(10),
        ),
        benefit = "Prerequisite: Fortunate One , adaptable luck racial trait, character level 10th, halfling . Increase the number of times per day you can use the adaptable luck racial trait by 1. Furthermore, when you use adaptable luck, increase the luck bonus for each type of use by 2.",
    )
    val agileTongueGrippli = FeatDef(
        id = "racial_agile_tongue_grippli",
        name = "Agile Tongue",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Grippli . You have a prehensile tongue with a range of 10 feet. You can pick up items weighing no more than 5 pounds, make Sleight of Hand checks, perform the steal or disarm combat maneuvers , or make melee touch attacks with your tongue.",
    )
    val airyStepSylph = FeatDef(
        id = "racial_airy_step_sylph",
        name = "Airy Step",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Sylph . You gain a +2 bonus on saving throws against effects with the air or electricity descriptors and effects that deal electricity damage. You may ignore the first 30 feet of any fall when determining falling damage.",
    )
    val angelWingsAasimar = FeatDef(
        id = "racial_angel_wings_aasimar",
        name = "Angel Wings",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_angelic_blood_aasimar"),
            Prerequisite.MinCharacterLevel(10),
        ),
        benefit = "Prerequisite: Angelic Blood , aasimar , character level 10th. You gain a pair of gleaming feathered wings that grant a fly speed of 30 feet (average maneuverability) if wearing light armor or unencumbered, or 20 feet (poor maneuverability) with a medium or heavy load or medium or heavy armor. Fly is a class skill for you.",
    )
    val angelicBloodAasimar = FeatDef(
        id = "racial_angelic_blood_aasimar",
        name = "Angelic Blood",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13, aasimar . You gain a +2 bonus on saving throws against effects with the evil descriptor and on Constitution checks to stabilize when you are reduced to negative hit points (but not dead ). Furthermore, each time you take bleed or blood drain damage, each undead creature or creature with the evil subtype that is currently adjacent to you also takes 1 point of damage.",
    )
    val angelicFleshAasimar = FeatDef(
        id = "racial_angelic_flesh_aasimar",
        name = "Angelic Flesh",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_angelic_blood_aasimar"),
        ),
        benefit = "Prerequisite: Angelic Blood , aasimar . You take a –2 penalty on Disguise and Stealth checks but gain one of the following benefits, depending on the metallic affinity of your flesh (choose one).",
    )
    val aquaticAncestryUndine = FeatDef(
        id = "racial_aquatic_ancestry_undine",
        name = "Aquatic Ancestry",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Undine . You gain the amphibious special quality. Your swim speed increases by +10 feet.",
    )
    val armorOfThePitTiefling = FeatDef(
        id = "racial_armor_of_the_pit_tiefling",
        name = "Armor of the Pit",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Tiefling . You gain a +2 natural armor bonus . If you have the scaled skin racial trait, you instead gain resistance 5 to two of the following energy types that you don’t have resistance to already: cold, electricity, and fire.",
    )
    val attunedToTheWildElf = FeatDef(
        id = "racial_attuned_to_the_wild_elf",
        name = "Attuned to the Wild",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Elf . Select one type of terrain from the ranger class’s favored terrain class feature (except urban). While you are in your selected terrain type, your natural healing rate (the amount of hit points and ability damage you heal from a full night’s rest) doubles. You can take this feat multiple times. Its effects do not stack. Each time you take it, it applies to a different terrain type.",
    )
    val beastRiderOrcHalfOrc = FeatDef(
        id = "racial_beast_rider_orc_half_orc",
        name = "Beast Rider",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(7),
        ),
        benefit = "Prerequisite: Animal companion or mount class feature, character level 7th, half-orc or orc . Select one of the following creature types: elephant , pteranodon , rhinoceros , stegosaurus , or triceratops . Add this creature type to your list of possible animal companions or mounts. When summoning a creature of the selected type to serve as a mount or companion, treat your effective druid level as if it were two levels higher (to a maximum of your character level). If the creature is large enough for you to ride, it gains the combat training general purpose (see Handle Animal ) at no cost.",
    )
    val bestowLuck = FeatDef(
        id = "racial_bestow_luck",
        name = "Bestow Luck",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_defiant_luck_human"),
            Prerequisite.HasFeat("racial_inexplicable_luck_human"),
        ),
        benefit = "Prerequisite: Defiant Luck , Inexplicable Luck , human . You gain an extra use per day of your Defiant Luck ability. You can also use your Inexplicable Luck ability to grant an ally that can see and hear its benefit as an immediate action .",
    )
    val blackCatCatfolk = FeatDef(
        id = "racial_black_cat_catfolk",
        name = "Black Cat",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Catfolk . Once per day as an immediate action , when you are hit by a melee attack, you can force the opponent who made the attack to reroll it with a –4 penalty. The opponent must take the result of the second attack roll . This is a supernatural ability. If you take this feat and don’t already have all black fur, your fur turns completely black when you takes this feat.",
    )
    val bloodDrinkerDhampir = FeatDef(
        id = "racial_blood_drinker_dhampir",
        name = "Blood Drinker",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Dhampir . Choose one humanoid subtype, such as “ goblinoid ” (this subtype cannot be “ dhampir ”). You have acquired a taste for the blood of creatures with this subtype. Whenever you drink fresh blood from such a creature, you gain 5 temporary hit points and a +1 bonus on checks and saves based on Constitution . The effects last 1 hour. If you feed multiple times, you continue to gain hit points to a maximum of 5 temporary hit points for every three Hit Dice you have, but the +1 bonus on Constitution -based skill checks and saving throws does not stack.",
    )
    val bloodFeasterDhampir = FeatDef(
        id = "racial_blood_feaster_dhampir",
        name = "Blood Feaster",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_blood_drinker_dhampir"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Blood Drinker , base attack bonus +6, dhampir . If you use your Blood Drinker feat to drain 4 or more points of Constitution from a living creature, you gain a +2 bonus on damage rolls and a +1 bonus on Strength -based skill checks. This bonus lasts for a number of rounds equal to 1/2 your Hit Dice .",
    )
    val bloodSalvageDhampir = FeatDef(
        id = "racial_blood_salvage_dhampir",
        name = "Blood Salvage",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_blood_drinker_dhampir"),
        ),
        benefit = "Prerequisite: Blood Drinker , dhampir . You can use your Blood Drinker feat on a dead creature of the appropriate humanoid subtype. The creature must have died less than 6 hours beforehand. You only benefit from the Blood Drinker feat if you consume fresh blood from a living creature.",
    )
    val bornAloneOrc = FeatDef(
        id = "racial_born_alone_orc",
        name = "Born Alone",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Orc . Whenever you kill or knock unconscious an opponent with a melee attack, you gain temporary hit points equal to your Constitution bonus (minimum 1) until your next turn. These temporary hit points do not stack. You do not gain this bonus if the opponent is helpless or has less than half your Hit Dice .",
    )
    val brewmasterDwarf = FeatDef(
        id = "racial_brewmaster_dwarf",
        name = "Brewmaster",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 1),
            Prerequisite.HasSkillRanks("profession", 1),
        ),
        benefit = "Prerequisite: Craft (alchemy) 1 rank, Profession (brewer) 1 rank, dwarf . You gain a +2 bonus on Craft (alchemy) and Profession (brewer) checks, and you add +1 to the DC of any ingested poison you create.",
    )
    val burnBurnBurnGoblin = FeatDef(
        id = "racial_burn_burn_burn_goblin",
        name = "Burn! Burn! Burn!",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("disable_device", 1),
        ),
        benefit = "Prerequisite: Disable Device 1 rank, Goblin . You deal an extra 1d4 points of fire damage when you attack with fire from an alchemical or non-magical source (such as with alchemical fire or torches) and gain a +4 competence bonus on Reflex saving throws made to avoid catching on fire or to put yourself out when on fire. Additional damage caused by this feat does not apply to magical attacks (such as an alchemist’s bomb) or to splash damage.",
    )
    val burrowingTeethRatfolk = FeatDef(
        id = "racial_burrowing_teeth_ratfolk",
        name = "Burrowing Teeth",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_sharpclaw_combat_ratfolk"),
            Prerequisite.HasFeat("racial_tunnel_rat_ratfolk"),
        ),
        benefit = "Prerequisite: Sharpclaw , Tunnel Rat , ratfolk . You gain a burrow speed equal to 1/2 your base speed. You can burrow through sand, dirt, clay, gravel, or similar materials, but not solid stone. You do not leave a hole behind, nor is your passage marked on the surface.",
    )
    val carrionFeederTengu = FeatDef(
        id = "racial_carrion_feeder_tengu",
        name = "Carrion Feeder",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Tengu . You gain a +2 racial bonus on saving throws against diseases and ingested poisons (but not other poisons). You receive a +2 bonus on Survival skill checks to find food for yourself (and only yourself ).",
    )
    val casualIllusionistGnome = FeatDef(
        id = "racial_casual_illusionist_gnome",
        name = "Casual Illusionist",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Gnome , gnome magic racial trait. As long as you have at least one spell-like ability unused from your gnome magic racial trait, you gain a +2 racial bonus on all Bluff , Disguise , and Sleight of Hand checks you make. At 10th level, these bonuses increase to +4. This feat counts as the Deceitful feat for the purposes of all prerequisites.",
    )
    val catfolkExemplarCatfolk = FeatDef(
        id = "racial_catfolk_exemplar_catfolk",
        name = "Catfolk Exemplar",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Catfolk . You can take the Aspect of the Beast feat even if you do not meet the normal prerequisites. Furthermore, your catlike nature manifests in one of the following ways. You choose the manifestation when you take this feat, and cannot change it later. You can take this feat multiple times. Its effects do not stack. Each time you select it, you must choose a different manifestation.",
    )
    val celestialServantAasimar = FeatDef(
        id = "racial_celestial_servant_aasimar",
        name = "Celestial Servant",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cavalier_mount"),
        ),
        benefit = "Prerequisite: Aasimar , animal companion , familiar , or mount class feature. Your animal companion , familiar , or mount gains the celestial template and becomes a magical beast , though you may still treat it as an animal when using Handle Animal , wild empathy , or any other spells or class abilities that specifically affect animals .",
    )
    val channelForceAasimar = FeatDef(
        id = "racial_channel_force_aasimar",
        name = "Channel Force",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Aasimar , channel energy 2d6. When you channel energy to deal damage, you may choose to affect only a single target within 30 feet. In addition to dealing damage, if that single target fails its saving throw, you may pull or push the target up to 5 feet for every 2d6 points of channel energy damage you are capable of dealing.",
    )
    val cloudGazerSylph = FeatDef(
        id = "racial_cloud_gazer_sylph",
        name = "Cloud Gazer",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Sylph . You can see through fog, mist, and clouds, without penalty, ignoring any cover or concealment bonuses from such effects. If the effect is created by magic, this feat instead triples the distance you can see without penalty.",
    )
    val courageousResolveHalfling = FeatDef(
        id = "racial_courageous_resolve_halfling",
        name = "Courageous Resolve",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Craven racial trait or fearless racial trait, halfling . If you have the fearless racial trait, your racial bonus on saving throws against fear effects increases to +4. If you have the craven racial trait, you still take the –2 penalty on fear saves, but you can gain the benefit of morale bonuses on saving throws against fear effects.",
    )
    val darkSightFetchling = FeatDef(
        id = "racial_dark_sight_fetchling",
        name = "Dark Sight",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_gloom_sight_fetchling"),
        ),
        benefit = "Prerequisite: Gloom Sight , fetchling You gain the ability to see up to 15 feet clearly in magical darkness, such as that created by the deeper darkness spell.",
    )
    val dauntlessDestinyHuman = FeatDef(
        id = "racial_dauntless_destiny_human",
        name = "Dauntless Destiny",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("racial_fearless_curiosity_human"),
            Prerequisite.HasSkillRanks("intimidate", 10),
        ),
        benefit = "Prerequisite: Cha 13, Fearless Curiosity , Intimidate 10 ranks, human . You gain a +1 bonus on saving throws against effects with the emotion descriptor; this bonus stacks with those granted by Fearless Curiosity and Intimidating Confidence . In addition, once per day you may reroll a natural 1 on a saving throw or an attack roll . If your reroll results in a successful saving throw or attack roll , as a free action you can make an Intimidate check to demoralize the target of your attack or the creature that forced you to make a saving throw, as long as the creature is within 30 feet and can see and hear you. This effect does not apply on saving throws against traps or other objects. This does not stack with other effects that allow you to reroll a saving throw or an attack roll . You may only make one reroll.",
    )
    val deafeningExplosionHobgoblin = FeatDef(
        id = "racial_deafening_explosion_hobgoblin",
        name = "Deafening Explosion",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_bomb"),
        ),
        benefit = "Prerequisite: Bomb class feature, Hobgoblin . You may reduce your bomb damage by one die to give it the ability to deafen the creature struck by it. The bomb must deal fire, force, or sonic damage. If a creature takes a direct hit from your bomb, it must make a saving throw against the bomb’s DC or be deafened for 1 minute. This deafening is in addition to any other effects the bomb would normally have.",
    )
    val defiantLuckHuman = FeatDef(
        id = "racial_defiant_luck_human",
        name = "Defiant Luck",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Human . Once per day, after you roll a natural 1 on a saving throw or a critical hit is confirmed against you, you can either reroll that saving throw, or force the creature that confirmed the critical hit against you to reroll the critical confirmation roll. This does not stack with other effects that allow you to reroll a saving throw or an attack roll . You may only make one reroll. If you are using the optional hero point system, you can also spend 1 hero point when a critical hit is confirmed against you to have the opponent reroll the critical hit confirmation roll.",
    )
    val discerningEyeHalfElf = FeatDef(
        id = "racial_discerning_eye_half_elf",
        name = "Discerning Eye",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Elf or half-elf , keen senses racial trait. You receive a +2 racial bonus on saving throws against illusion spells and effects and a +2 bonus on Linguistics checks to detect forgeries. You can use the Linguistics skill to detect forgeries untrained.",
    )
    val diversePalateDhampir = FeatDef(
        id = "racial_diverse_palate_dhampir",
        name = "Diverse Palate",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_blood_drinker_dhampir"),
        ),
        benefit = "Prerequisite: Blood Drinker , dhampir . Choose a humanoid subtype or the monstrous humanoid type. You may use your Blood Drinker feat on creatures of this subtype or type. You can take this feat multiple times. Each time you select it, choose a new humanoid subtype or the monstrous humanoid .",
    )
    val draconicAspectKobold = FeatDef(
        id = "racial_draconic_aspect_kobold",
        name = "Draconic Aspect",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Kobold . Your scales take on the color and some of the resistances of one of the chromatic dragons . Choose one of the following chromatic dragon types: black (acid), blue (electricity), green (acid), red (fire), or white (cold). Your scales take on the color of that dragon , and you gain resistance 5 to the dragon color’s corresponding energy type. If you have the dragon-scaled racial trait, your scale color does not change and you gain a +1 natural armor bonus instead.",
    )
    val draconicBreathKobold = FeatDef(
        id = "racial_draconic_breath_kobold",
        name = "Draconic Breath",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_draconic_aspect_kobold"),
        ),
        benefit = "Prerequisite: Draconic Aspect , kobold . You gain a +2 bonus against sleep and paralysis effects. You gain a breath weapon that is determined by your scale coloration by either the Draconic Aspect feat or the dragon -scaled racial trait. Using a breath weapon is a standard action that does not provoke attacks of opportunity . You can use your breath weapon once per day. Creatures within the area of your breath weapon who succeed at a Reflex saving throw (DC 10 + your character level + your Constitution modifier) take only half damage. Kobold sorcerers with either the Draconic or Kobold bloodline can use their Charisma modifier instead of their Constitution to determine the DC of this breath weapon .",
    )
    val draconicGlideKobold = FeatDef(
        id = "racial_draconic_glide_kobold",
        name = "Draconic Glide",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_draconic_aspect_kobold"),
        ),
        benefit = "Prerequisite: Draconic Aspect , kobold . You gain a +2 bonus against sleep and paralysis effects. You grow a pair of wings that you can use to fall and glide at a safe pace. You can make a DC 15 Fly check to fall safely from any height without taking falling damage, as if using feather fall . When falling safely, you may make an additional DC 15 Fly check to glide, moving 5 feet laterally for every 20 feet you fall. If you have the gliding wings racial trait, you don’t need to make a Fly check to glide, and you can move 10 feet laterally for every 20 feet you fall.",
    )
    val draconicParagonKobold = FeatDef(
        id = "racial_draconic_paragon_kobold",
        name = "Draconic Paragon",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_draconic_aspect_kobold"),
            Prerequisite.HasFeat("racial_draconic_breath_kobold"),
            Prerequisite.HasFeat("racial_draconic_glide_kobold"),
            Prerequisite.MinCharacterLevel(10),
        ),
        benefit = "Prerequisite: Draconic Aspect , Draconic Breath , Draconic Glide , character level 10th, kobold . You gain an additional +2 bonus against sleep and paralysis effects. You can use your breath weapon twice per day and your breath weapon damage increases to 4d6 points of energy damage. Your wings from the Draconic Glide feat grow stronger, granting you a fly speed of 20 feet (average maneuverability).",
    )
    val drowNobilityDrow = FeatDef(
        id = "racial_drow_nobility_drow",
        name = "Drow Nobility",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Able to use drow spell-like abilities, drow . You may use detect magic as a spell-like ability at will, and add feather fall and levitate to the spell-like abilities that you may use once each per day. Your caster level is equal to your character level.",
    )
    val dwarfBloodedOread = FeatDef(
        id = "racial_dwarf_blooded_oread",
        name = "Dwarf Blooded",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Oread . Your dwarven heritage manifests in two ways. First, your speed is never modified by armor or encumbrance, as the dwarf slow and steady racial trait. Second, you gain the stonecunning dwarf racial trait.",
    )
    val echoesOfStoneOread = FeatDef(
        id = "racial_echoes_of_stone_oread",
        name = "Echoes of Stone",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Oread . You gain a +4 racial bonus on Perception checks underground, and on Survival checks to avoid becoming lost in caverns and rocky areas.",
    )
    val eclectic = FeatDef(
        id = "racial_eclectic",
        name = "Eclectic",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Human . Choose an additional favored class and gain either +1 hit point or +1 skill point whenever you take a level in that class. If you choose a class in which you already have levels, the benefits of this feat are retroactive.",
    )
    val elementalJauntIfritOreadSylphUndine = FeatDef(
        id = "racial_elemental_jaunt_ifrit_oread_sylph_undine",
        name = "Elemental Jaunt",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(15),
        ),
        benefit = "Prerequisite: Character level 15th, Ifrit , Oread , Sylph , or Undine . Once per day, you can cast plane shift as a spell-like ability with a caster level equal to your level to transport yourself and willing targets to an elemental plane that is appropriate to your race ( ifrits to the Plane of Fire , oreads to the Plane of Earth , sylphs to the Plane of Air , and undines to the Plane of Water ). While on that plane, you (but not anyone transported with you) are treated as though under the effect of the spell planar adaptation .",
    )
    val elvenSpiritHalfElf = FeatDef(
        id = "racial_elven_spirit_half_elf",
        name = "Elven Spirit",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Half-elf . You possess the elven magic racial trait of the elves, granting you a +2 racial bonus on caster level checks made to overcome spell resistance . In addition, you receive a +2 racial bonus on Spellcraft checks made to identify the properties of magic items. Alternatively, you can instead gain any one racial trait that elves can exchange for the elven magic racial trait. You can only take this feat at 1st level. If you take this feat, you cannot take the Human Spirit feat.",
    )
    val exileSPathHalfElf = FeatDef(
        id = "racial_exile_s_path_half_elf",
        name = "Exile’s Path",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Half-elf . Once per day, when you fail a Will save against an enchantment spell or effect, you may reroll that saving throw, but must take the reroll result even if it’s worse.",
    )
    val expandedFiendishResistanceTiefling = FeatDef(
        id = "racial_expanded_fiendish_resistance_tiefling",
        name = "Expanded Fiendish Resistance",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Tiefling . Pick one of the following energy types that you do not already have resistance to: acid, cold, electricity, or fire. You gain resistance 5 to that energy type. You can take this feat multiple times. Each time you do, pick another energy type you do not have resistance to. You gain resistance 5 to that energy type.",
    )
    val expandedResistanceGnome = FeatDef(
        id = "racial_expanded_resistance_gnome",
        name = "Expanded Resistance",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Gnome , illusion resistance racial trait. Select one school of magic other than illusion . You gain a +2 racial bonus on saving throws against spells or effects from the selected school. You may select this feat more than once. Its effects do not stack. Each time you select it, it applies to a different school of magic.",
    )
    val extraElementalAssaultSuli = FeatDef(
        id = "racial_extra_elemental_assault_suli",
        name = "Extra Elemental Assault",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Suli . Your elemental assault ability lasts an additional 2 rounds per day. You can take this feat multiple times. Its effects stack.",
    )
    val fastLearnerHuman = FeatDef(
        id = "racial_fast_learner_human",
        name = "Fast Learner",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13, human . When you gain a level in a favored class, you gain both +1 hit point and +1 skill rank instead of choosing either one or the other benefit or you can choose an alternate class reward.",
    )
    val fearlessCuriosityHuman = FeatDef(
        id = "racial_fearless_curiosity_human",
        name = "Fearless Curiosity",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, human . You gain a +1 bonus on saving throws against effects with the emotion descriptor. In addition, for any round in which you begin your turn affected by a fear effect, you gain a new save at the beginning of your turn to reduce the severity of the fear effect, from panicked to frightened , frightened to shaken , and shaken to unaffected.",
    )
    val felineGraceCatfolk = FeatDef(
        id = "racial_feline_grace_catfolk",
        name = "Feline Grace",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Dexterity 13, catfolk . You gain a +2 bonus to your CMD against bull rush , grapple , overrun , repositioning, and trip combat maneuvers .",
    )
    val ferociousActionOrc = FeatDef(
        id = "racial_ferocious_action_orc",
        name = "Ferocious Action",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ferocity racial trait, orc . When you fall to 0 hit points or fewer, you lose 2 hit points each round, but you are not staggered . If you are in a rage (such as that caused by the barbarian rage class feature), you instead only lose 1 hit point per round.",
    )
    val ferociousResolveOrcHalfOrc = FeatDef(
        id = "racial_ferocious_resolve_orc_half_orc",
        name = "Ferocious Resolve",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13, half-orc , orc ferocity racial trait. You gain the ferocity universal monster ability, allowing you to continue fighting at negative hit points . When using this ability, you gain a +2 bonus on Intimidate checks. A half-orc with the orc ferocity racial trait can fight for 1 more round after he is brought below 0 hit points .",
    )
    val ferociousSummonsOrcHalfOrc = FeatDef(
        id = "racial_ferocious_summons_orc_half_orc",
        name = "Ferocious Summons",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("augment_summoning"),
        ),
        benefit = "Prerequisite: Augment Summoning , Spell Focus ( conjuration ), half-orc or orc . Creatures you summon gain the ferocity universal monster ability.",
    )
    val fiendSightTiefling = FeatDef(
        id = "racial_fiend_sight_tiefling",
        name = "Fiend Sight",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Darkvision 60 ft., tiefling . You gain low-light vision and your darkvision improves to 120 ft. You can take this feat twice. When you take it a second time, you gain the see in darkness universal monster ability.",
    )
    val fireTamerGoblin = FeatDef(
        id = "racial_fire_tamer_goblin",
        name = "Fire Tamer",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Goblin . You gain a +2 bonus on saves against spells with the fire descriptor. Additionally, your scars mark you as a talented fire tamer, granting you a +2 circumstance bonus on Diplomacy and Intimidate checks when dealing with other goblins .",
    )
    val firesightIfrit = FeatDef(
        id = "racial_firesight_ifrit",
        name = "Firesight",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ifrit . You can see through fire and smoke without penalty, ignoring any cover or concealment bonuses from fire and smoke. This does not allow you to see anything you could not otherwise see (for example, invisible creatures are still invisible ). You are immune to the dazzled condition.",
    )
    val flameHeartGoblin = FeatDef(
        id = "racial_flame_heart_goblin",
        name = "Flame Heart",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_fire_tamer_goblin"),
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Fire Tamer , character level 5th, goblin . You gain fire resistance 5. When casting spells with the fire descriptor or throwing alchemist bombs that deal fire damage, treat your caster level or alchemist level as if you were 1 level higher.",
    )
    val focusingBlowTeamworkHobgoblin = FeatDef(
        id = "racial_focusing_blow_teamwork_hobgoblin",
        name = "Focusing Blow",
        types = setOf(FeatType.RACIAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_hobgoblin_discipline_hobgoblin"),
        ),
        benefit = "Prerequisite: Hobgoblin Discipline , hobgoblin . An ally who also has this feat can deal damage to you in order to break an ongoing mind-affecting effect that allows a saving throw. The ally must cause at least 5 points of damage to you with an attack, spell, or other ability. You then reroll your saving throw, with a +1 bonus for every 5 additional points of damage the attack caused. If your save is successful, the mind-affecting effect ends. Only damage actually dealt counts for purposes of this feat; nonlethal damage and damage reduced or eliminated by damage reduction , resistances, and so on does not qualify.",
    )
    val fomentTheBloodOrc = FeatDef(
        id = "racial_foment_the_blood_orc",
        name = "Foment the Blood",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Channel energy class feature, orc . When you channel energy , instead of creating its normal effect, you can give orcs a bonus on weapon damage and critical hit confirmation rolls until your next turn. This bonus is equal to the number of dice your channeled energy normally heals or harms. Your channel has its normal effect on other creatures in the area.",
    )
    val fortunateOneHalfling = FeatDef(
        id = "racial_fortunate_one_halfling",
        name = "Fortunate One",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Adaptable luck racial trait, halfling . The number of times per day you can use the adaptable luck racial trait increases by 1.",
    )
    val giantStepsDuergar = FeatDef(
        id = "racial_giant_steps_duergar",
        name = "Giant Steps",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Duergar , slow and steady racial trait. When your size increases to Large or larger, your base speed increases by 20 feet. This increase applies only if the effect that changed your size does not alter your speed.",
    )
    val gloomSightFetchling = FeatDef(
        id = "racial_gloom_sight_fetchling",
        name = "Gloom Sight",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Fetchling You gain darkvision 90 ft., but gain the light sensitivity weakness.",
    )
    val goreFiendOrcHalfOrc = FeatDef(
        id = "racial_gore_fiend_orc_half_orc",
        name = "Gore Fiend",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Half-orc or orc , rage class feature. When you are raging and you confirm a critical hit with a melee weapon or a critical hit is confirmed on you (whether by a melee weapon, spell, or ranged weapon), you regain 1 round of rage (up to your maximum for the day). You can only gain this benefit once per round.",
    )
    val graspingTailTiefling = FeatDef(
        id = "racial_grasping_tail_tiefling",
        name = "Grasping Tail",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Tiefling . You can use your tail to grab stowed items. While you cannot wield weapons with your tail, you can use it to retrieve small, stowed objects carried on your person as a swift action . If you have the prehensile tail racial trait, you can use your tail to grab unattended items within 5 feet as a swift action as well as to grab stowed objects carried on your person; you can hold such objects with your tail, though you cannot manipulate them with your tail (other than to put them in your hand).",
    )
    val greaterChannelForceAasimar = FeatDef(
        id = "racial_greater_channel_force_aasimar",
        name = "Greater Channel Force",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_channel_force_aasimar"),
            Prerequisite.HasFeat("racial_improved_channel_force_aasimar"),
        ),
        benefit = "Prerequisite: Channel Force , Improved Channel Force , Aasimar , channel energy 6d6. When using Improved Channel Force , you can affect all creatures in a 30-foot-radius burst.",
    )
    val greaterDrowNobilityDrow = FeatDef(
        id = "racial_greater_drow_nobility_drow",
        name = "Greater Drow Nobility",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("racial_drow_nobility_drow"),
            Prerequisite.HasFeat("racial_improved_drow_nobility_drow"),
        ),
        benefit = "Prerequisite: Cha 13, Drow Nobility , Improved Drow Nobility , able to use drow spell-like abilities , drow . Your detect magic spell-like ability is now constant. You may use your dancing lights , deeper darkness , faerie fire , feather fall , and levitate spell-like abilities at will.",
    )
    val guardianOfTheWildElf = FeatDef(
        id = "racial_guardian_of_the_wild_elf",
        name = "Guardian of the Wild",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_attuned_to_the_wild_elf"),
        ),
        benefit = "Prerequisite: Attuned to the Wild , elf . When you are in a terrain type you have selected the Attuned to the Wild feat for, you gain a +2 dodge bonus to Armor Class . If you are in an area that qualifies as more than one kind of terrain, these bonuses do not stack; you receive the bonus for only one of the terrain types.",
    )
    val heavenlyRadianceAasimar = FeatDef(
        id = "racial_heavenly_radiance_aasimar",
        name = "Heavenly Radiance",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Aasimar , daylight spell-like ability , sufficiently high level (see below). You gain one additional use per day of daylight . Choose one spell from the table below; by expending a use of daylight , you may use this spell as a spell-like ability . To select a spell, you must meet the minimum character level for its listing in the table. The save DC for this spell is Charisma -based. You may take this feat multiple times. Each time you select it, you gain an additional use of daylight and may select another spell from the table.",
    )
    val heroicWillHuman = FeatDef(
        id = "racial_heroic_will_human",
        name = "Heroic Will",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will , base Will save +4, human . Once per day as a standard action , you may attempt a new saving throw against a harmful condition requiring a Will save that is affecting you. If you are dominated, controlled, or cannot take an action because of the effect against which you are trying to make a new saving throw, you can make this saving throw at the start of the turn as no action, but on a success, your turn ends. You cannot use this feat to remove instantaneous effects, effects that do not require a Will save, or effects that do not allow a saving throw.",
    )
    val hobgoblinDisciplineHobgoblin = FeatDef(
        id = "racial_hobgoblin_discipline_hobgoblin",
        name = "Hobgoblin Discipline",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, Hobgoblin . While you are within 30 feet of at least two other hobgoblins , you gain a +1 morale bonus on saving throws.",
    )
    val hordeChargeTeamworkOrcHalfOrc = FeatDef(
        id = "racial_horde_charge_teamwork_orc_half_orc",
        name = "Horde Charge",
        types = setOf(FeatType.RACIAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, half-orc or orc . When charging during the same round as an ally with this feat, you gain a +2 bonus on attack and damage rolls in addition to the normal bonus for charging. If you can make multiple attacks on a charge, this bonus only applies to the first attack.",
    )
    val humanSpiritHalfElf = FeatDef(
        id = "racial_human_spirit_half_elf",
        name = "Human Spirit",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Half-elf . You receive 1 bonus skill rank. Whenever you gain another Hit Die , you gain an additional skill rank. You cannot gain more than four skill ranks in this way. You can only take this feat at 1st level. If you take this feat, you cannot take the Elven Spirit feat.",
    )
    val huntmasterHuman = FeatDef(
        id = "racial_huntmaster_human",
        name = "Huntmaster",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 1),
            Prerequisite.HasClassFeature("cavalier_mount"),
        ),
        benefit = "Prerequisite: Handle Animal 1 rank; either the animal companion , divine bond (mount), or mount class feature; human . If you have the animal companion class feature, pick one of the following types of animal companions that this feat affects: bird, dog , small cat , or horse. If you have the divine bond (mount) or mount class feature, this feat always affects horses. You gain a +2 bonus on Handle Animal and Knowledge (nature) checks with creatures of that type of animal . Furthermore, you are treated as one level higher when determining the abilities of your animal companion or mount, as long as it is of the chosen type.",
    )
    val hydraulicManeuverUndine = FeatDef(
        id = "racial_hydraulic_maneuver_undine",
        name = "Hydraulic Maneuver",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Hydraulic push spell-like ability , undine . You may use hydraulic push to attempt a bull rush , disarm , dirty trick ( blind or dazzle ), or trip combat maneuver . Each time you use hydraulic push , you must decide which of the allowed combat maneuvers you want to perform. You may use this feat with your hydraulic push racial spell-like ability , your class-granted use of hydraulic push , or any hydraulic push spells you cast, but not with magic items or other external sources that use that spell. Hydraulic push can only be used to make a bull rush combat maneuver .",
    )
    val improvedChannelForceAasimar = FeatDef(
        id = "racial_improved_channel_force_aasimar",
        name = "Improved Channel Force",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_channel_force_aasimar"),
        ),
        benefit = "Prerequisite: Channel Force , Aasimar , channel energy 4d6. When using Channel Force , you can affect all creatures in a 60-foot line or a 30-foot cone-shaped burst. You must choose to either push or pull all creatures within the affected area that fail their saves.",
    )
    val improvedDarkSightFetchling = FeatDef(
        id = "racial_improved_dark_sight_fetchling",
        name = "Improved Dark Sight",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_dark_sight_fetchling"),
            Prerequisite.HasFeat("racial_gloom_sight_fetchling"),
        ),
        benefit = "Prerequisite: Dark Sight , Gloom Sight , fetchling You gain the see in darkness ability and lose the light sensitivity weakness, but gain the light blindness weakness.",
    )
    val improvedDrowNobilityDrow = FeatDef(
        id = "racial_improved_drow_nobility_drow",
        name = "Improved Drow Nobility",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("racial_drow_nobility_drow"),
        ),
        benefit = "Prerequisite: Cha 13, Drow Nobility , able to use drow spell-like abilities, drow . You may use your dancing lights , faerie fire , feather fall , and levitate spell-like abilities twice per day. Your darkness spell-like ability instead becomes deeper darkness , which you may use twice per day.",
    )
    val improvedImprovisationHuman = FeatDef(
        id = "racial_improved_improvisation_human",
        name = "Improved Improvisation",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("racial_fast_learner_human"),
            Prerequisite.HasFeat("racial_improvisation_human"),
        ),
        benefit = "Prerequisite: Int 13, Fast Learner , Improvisation , human . Your nonproficiency penalty with weapons, armor , and shields is halved. In addition, the bonus on all skill checks for skills you have no ranks in increases to +4 instead of +2.",
    )
    val improvedUmbralScionDrow = FeatDef(
        id = "racial_improved_umbral_scion_drow",
        name = "Improved Umbral Scion",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("racial_drow_nobility_drow"),
            Prerequisite.HasFeat("racial_greater_drow_nobility_drow"),
            Prerequisite.HasFeat("racial_improved_drow_nobility_drow"),
            Prerequisite.HasFeat("racial_umbral_scion_drow"),
        ),
        benefit = "Prerequisite: Cha 13, Wis 13, Drow Nobility , Greater Drow Nobility , Improved Drow Nobility , Umbral Scion , able to use drow spell-like abilities, drow . You may use dispel magic , divine favor , and suggestion once per day as spell-like abilities . Your caster level is equal to your character level.",
    )
    val improvisationHuman = FeatDef(
        id = "racial_improvisation_human",
        name = "Improvisation",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("racial_fast_learner_human"),
        ),
        benefit = "Prerequisite: Int 13, Fast Learner , human . You gain a +2 bonus on all skill checks for skills you have no ranks in. Furthermore, you can use all skills designated “trained only” untrained.",
    )
    val incrementalElementalAssaultSuli = FeatDef(
        id = "racial_incremental_elemental_assault_suli",
        name = "Incremental Elemental Assault",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Suli . You may use your elemental assault ability in 1-round increments, up to a maximum number of rounds per day equal to your character level. These rounds do not have to be consecutive. Activating the ability is a swift action ; ending it is a free action . You can use elemental assault once per day. It lasts a number of rounds equal to your class level.",
    )
    val inexplicableLuckHuman = FeatDef(
        id = "racial_inexplicable_luck_human",
        name = "Inexplicable Luck",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_defiant_luck_human"),
        ),
        benefit = "Prerequisite: Defiant Luck , human . Once per day, as a free action before a roll is made, you gain a +8 bonus on any single d20 roll. You can also use this ability after the roll is made, but if you do, this bonus is reduced to +4.",
    )
    val innerBreathSylph = FeatDef(
        id = "racial_inner_breath_sylph",
        name = "Inner Breath",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(11),
        ),
        benefit = "Prerequisite: Character level 11th, sylph . You no longer need to breathe. You are immune to effects that require breathing (such as inhaled poison ). This does not give you immunity to cloud or gas attacks that do not require breathing, such as cloudkill .",
    )
    val intimidatingConfidenceHuman = FeatDef(
        id = "racial_intimidating_confidence_human",
        name = "Intimidating Confidence",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("racial_fearless_curiosity_human"),
            Prerequisite.HasSkillRanks("intimidate", 5),
        ),
        benefit = "Prerequisite: Cha 13, Fearless Curiosity , Intimidate 5 ranks, human . You gain a +1 bonus on saving throws against effects with the emotion descriptor; this bonus stacks with the bonus granted by Fearless Curiosity . When you confirm a critical hit , as a free action you can make an Intimidate check to demoralize one creature you threaten. If you have the Dazzling Display feat, you can make Intimidate checks to demoralize all creatures you threaten instead. You gain a +2 bonus on this check if your weapon has a ×3 critical modifier, or +4 if it has a ×4 critical modifier.",
    )
    val koboldConfidence = FeatDef(
        id = "racial_kobold_confidence",
        name = "Kobold Confidence",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Charisma 13, kobold . You use your Charisma , Intelligence , or Wisdom in place of Constitution to determine your bonus to Fortitude saves and your maximum negative hit points before death. Once this choice has been made, it can’t be changed.",
    )
    val ledgeWalkerDwarf = FeatDef(
        id = "racial_ledge_walker_dwarf",
        name = "Ledge Walker",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Dex 13, dwarf , mountaineer or stability racial trait. You can move at full speed while using Acrobatics to balance on narrow surfaces, and you gain a +4 bonus on Climb checks to catch yourself or another creature while falling. You also gain a +4 bonus on saving throws against effects that would cause you to fall prone (such as earthquakes). This bonus does not apply to your CMD against bull rush or trip attacks.",
    )
    val lifeSBloodSamsaran = FeatDef(
        id = "racial_life_s_blood_samsaran",
        name = "Life’s Blood",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Samsaran . At will as a full-round action , you may perform a special bloodletting ritual through which you sacrifice some of your own vitality to heal another creature. When using this feat, you take 1d4 points of damage and apply your blood to the wounds of a living creature, healing it for a number of hit points equal to the amount of damage you took from the ritual. This is a supernatural ability. Only you can perform this bloodletting. A creature cannot be healed by this ability more than once per day.",
    )
    val lingeringInvisibilityDuergar = FeatDef(
        id = "racial_lingering_invisibility_duergar",
        name = "Lingering Invisibility",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Duergar . When your invisibility ends, you gain concealment for 1 round per minute of duration the invisibility effect had remaining (minimum 1 round). This only occurs if the invisibility is from your racial spell-like ability or a spell you cast. Effects that negate invisibility negate this concealment .",
    )
    val longNoseFormTengu = FeatDef(
        id = "racial_long_nose_form_tengu",
        name = "Long-Nose Form",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(3),
        ),
        benefit = "Prerequisite: Character level 3rd, tengu . Once per day, you can assume the form of a human whose nose is the length of your beak. This spell-like ability functions as alter self with a caster level equal to your level. While in this form you gain the scent ability and a +2 bonus to your Strength score. Because your long nose in this form clearly indicates you are not fully human , you do not gain the normal bonus to Disguise checks for using a polymorph effect (however, you could possibly explain the nose as an unfortunate curse or deformity, or hide it with an item such as a plague doctor’s mask).",
    )
    val luckyHealerHalfling = FeatDef(
        id = "racial_lucky_healer_halfling",
        name = "Lucky Healer",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Adaptive luck racial trait, halfling . When a magical healing effect (such as a spell with “cure” in the title or channel energy ) cures you, you can spend one use of your adaptable luck racial trait to reroll the amount of damage cured. You regain a number of hit points equal to the new roll or the original roll, whichever is greater. Other creatures healed by the effect do not gain this benefit.",
    )
    val mageOfTheWildElf = FeatDef(
        id = "racial_mage_of_the_wild_elf",
        name = "Mage of the Wild",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_attuned_to_the_wild_elf"),
        ),
        benefit = "Prerequisite: Attuned to the Wild , elf . When you are in a terrain type you have selected the Attuned to the Wild feat for, you gain a +2 bonus on caster level checks, concentration checks, and, Knowledge (arcana) and Spellcraft checks. If you are in an area that qualifies as more than one kind of terrain, these bonuses do not stack; you receive the bonus for only one of the terrain types.",
    )
    val magicalTailKitsune = FeatDef(
        id = "racial_magical_tail_kitsune",
        name = "Magical Tail",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Kitsune . You gain a new spell-like ability , each usable twice per day, from the following list, in order: You may select this feat up to eight times. Each time you take it, you gain an additional ability as described above.",
    )
    val mercilessMagic = FeatDef(
        id = "racial_merciless_magic",
        name = "Merciless Magic",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ability to cast spells, kobold . The DC to resist your spells increases by 1 for targets that are already afflicted with any of the following conditions: blinded , dying , entangled , exhausted , frightened , helpless , nauseated , panicked , paralyzed , or stunned .",
    )
    val mercilessPrecision = FeatDef(
        id = "racial_merciless_precision",
        name = "Merciless Precision",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("rogue_sneak_attack"),
        ),
        benefit = "Prerequisite: Sneak attack class feature, kobold . Your sneak attack damage increases by 1d6 against targets that are already afflicted with any of the following conditions: blinded , dying , entangled , exhausted , frightened , helpless , nauseated , panicked , paralyzed , or stunned .",
    )
    val metallicWingsAasimar = FeatDef(
        id = "racial_metallic_wings_aasimar",
        name = "Metallic Wings",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_angelic_blood_aasimar"),
            Prerequisite.HasFeat("racial_angelic_flesh_aasimar"),
            Prerequisite.HasFeat("racial_angel_wings_aasimar"),
            Prerequisite.MinCharacterLevel(11),
        ),
        benefit = "Prerequisite: Angelic Blood , Angelic Flesh , Angel Wings , Aasimar , character level 11th. You gain two wing attacks. These are secondary natural attacks that deal 1d4 points of slashing damage (or 1d3 if you are Small).",
    )
    val mixedScales = FeatDef(
        id = "racial_mixed_scales",
        name = "Mixed Scales",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Draconic Aspect or dragon-scaled racial trait, kobold . Choose an additional color for your Draconic Aspect feat or dragon-scaled racial trait. You gain the benefits of both this color and the color you originally chose. (If you have both Draconic Aspect and dragon-scaled, this benefit applies to both.) If you gain abilities that rely on scale color, choose which color gains the benefits.",
    )
    val motherSGiftChangeling = FeatDef(
        id = "racial_mother_s_gift_changeling",
        name = "Mother’s Gift",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Changeling . Your dark legacy manifests in one of the following ways. You choose the manifestation when you choose the feat, and once selected it cannot be changed. You can gain this feat up to three times. Its effects do not stack. Each time you take the feat, you must select a different manifestation.",
    )
    val multitalentedMasteryHalfElf = FeatDef(
        id = "racial_multitalented_mastery_half_elf",
        name = "Multitalented Mastery",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Character level 5th, half-elf , multi-talented racial trait. All of your classes are considered favored classes. You gain either +1 hit point or +1 skill point whenever you take a level in any class. Apply these bonuses retroactively for all class levels that have not yet gained one of these bonuses. Half-elves with the multi-talented racial trait have two favored classes.",
    )
    val murmursOfEarthOread = FeatDef(
        id = "racial_murmurs_of_earth_oread",
        name = "Murmurs of Earth",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_echoes_of_stone_oread"),
            Prerequisite.MinCharacterLevel(9),
        ),
        benefit = "Prerequisite: Echoes of Stone , character level 9th, oread . You gain a limited form of tremorsense . As a move action , you become aware of all creatures within 15 feet that are in contact with the ground at that moment.",
    )
    val naturalCharmerDhampir = FeatDef(
        id = "racial_natural_charmer_dhampir",
        name = "Natural Charmer",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 17),
        ),
        benefit = "Prerequisite: Cha 17, dhampir . You can take 20 on any Charisma -based skills to charm, convince, persuade, or seduce humanoids whose attitude is at least friendly to you. Taking 20 still requires 20 times the normal time to perform the skill. You cannot take 20 on any check where you incur penalties for failure.",
    )
    val neitherElfNorHumanHalfElf = FeatDef(
        id = "racial_neither_elf_nor_human_half_elf",
        name = "Neither Elf Nor Human",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_exile_s_path_half_elf"),
            Prerequisite.HasFeat("racial_seen_and_unseen_half_elf"),
            Prerequisite.MinCharacterLevel(11),
        ),
        benefit = "Prerequisite: Exile’s Path , Seen and Unseen , character level 11th, half-elf . You are not considered elven or human for the purpose of harmful spells or effects based on your type, like a bane weapon or a ranger’s favored enemy class feature.",
    )
    val nobleSpellResistanceDrow = FeatDef(
        id = "racial_noble_spell_resistance_drow",
        name = "Noble Spell Resistance",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("racial_greater_drow_nobility_drow"),
            Prerequisite.MinCharacterLevel(13),
        ),
        benefit = "Prerequisite: Cha 13, Wis 13, Greater Drow Nobility , character level 13th, drow . Your spell resistance is equal to 11 + your character level. You receive a +1 circumstance bonus on Diplomacy and Intimidate checks made against any drow .",
    )
    val oreadBurrowerOread = FeatDef(
        id = "racial_oread_burrower_oread",
        name = "Oread Burrower",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_stony_step_oread"),
            Prerequisite.MinCharacterLevel(9),
        ),
        benefit = "Prerequisite: Stony Step , character level 9th, oread . You gain a burrow speed equal to 1/2 your base speed. You can burrow through sand, dirt, clay, gravel, or similar materials, but not solid stone. You do not leave a hole behind, nor is your passage marked on the surface.",
    )
    val oreadEarthGliderOread = FeatDef(
        id = "racial_oread_earth_glider_oread",
        name = "Oread Earth Glider",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_oread_burrower_oread"),
            Prerequisite.HasFeat("racial_stony_step_oread"),
            Prerequisite.MinCharacterLevel(13),
        ),
        benefit = "Prerequisite: Oread Burrower , Stony Step , character level 13th, oread . You gain the earth glide universal monster ability and can use it to travel at your full base speed through sand, dirt, clay, gravel, or similar materials. If protected against fire damage, you can even burrow through lava. You can burrow through solid stone at 1/2 your base speed.",
    )
    val racialHeritage = FeatDef(
        id = "racial_racial_heritage",
        name = "Racial Heritage",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Human . Choose another humanoid race. You count as both human and that race for any effects related to race. For example, if you choose dwarf , you are considered both a human and a dwarf for the purpose of taking traits, feats, how spells and magic items affect you, and so on.",
    )
    val realisticLikenessKitsune = FeatDef(
        id = "racial_realistic_likeness_kitsune",
        name = "Realistic Likeness",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Kitsune . You can precisely mimic the physical features of any individual you have encountered. When you use your racial change shape ability, you can attempt to take the form of an individual, granting you a +10 circumstance bonus on Disguise checks made to fool others with your impersonation.",
    )
    val redeemedKobold = FeatDef(
        id = "racial_redeemed_kobold",
        name = "Redeemed Kobold",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Good alignment , kobold . Your scales take on a metallic sheen appropriate for that of a good-aligned metallic dragon who shares any existing energy affinity you possess, or whom you have chosen to emulate. You gain a +2 circumstance bonus on Diplomacy checks when interacting with good creatures. In addition, your Charisma is considered 2 points higher for the purposes of channeling positive energy.",
    )
    val resilientBruteOrcHalfOrc = FeatDef(
        id = "racial_resilient_brute_orc_half_orc",
        name = "Resilient Brute",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Half-orc or orc . Once per day, when a creature confirms a critical hit against you, you may treat half the damage as nonlethal damage . You cannot use this ability if you are immune to nonlethal damage . When your base attack bonus reaches +10, you may use this ability an additional time per day.",
    )
    val resoluteRagerOrc = FeatDef(
        id = "racial_resolute_rager_orc",
        name = "Resolute Rager",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Orc , rage class feature. While raging , when under the effect of a fear effect that allows a saving throw, you can make a new saving throw against that fear effect at the start of each of your turns before acting. If you make the new save, the fear effect ends.",
    )
    val scaledDisciple = FeatDef(
        id = "racial_scaled_disciple",
        name = "Scaled Disciple",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ability to spontaneously cast divine spells, kobold . You gain a +1 bonus to your caster level when casting spells included in the dragon domain * or subdomains. Your spontaneous divine spellcasting qualifies in place of arcane casting for the dragon disciple prestige class, and you may increase spellcasting in your spontaneous divine class as you progress in dragon disciple levels. Add the bonus spells gained from the blood of dragons ability to those you can cast as divine spells. 1st — magic fang 2nd — animal trance 3rd — greater magic fang , draconic reservoir 4th — poison , dragon’s breath , summon nature’s ally IV ( deinonychus or pteranodon only) 5th — animal growth *, beast shape III 6th — eyebite , form of the dragon I 7th — creeping doom (takes the form of Diminutive-sized snakes), summon nature’s ally VII ( brachiosaurus or tyrannosaurus only) 8th — animal shapes * 9th — shapechange",
    )
    val scavengerSEyeTengu = FeatDef(
        id = "racial_scavenger_s_eye_tengu",
        name = "Scavenger’s Eye",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Tengu . You gain a +2 bonus on Appraise checks. You may determine the most valuable item in a hoard as a standard action and gain an additional +2 bonus on the Appraise check to do so. In addition, if you fail an Appraise check by 5 or more, you treat the check as if you had failed by less than 5. Determining the most valuable object in a treasure hoard takes 1 full-round action .",
    )
    val seenAndUnseenHalfElf = FeatDef(
        id = "racial_seen_and_unseen_half_elf",
        name = "Seen and Unseen",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_exile_s_path_half_elf"),
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Exile’s Path , character level 5th, half-elf . You gain a +2 bonus on all saving throws against scrying or divination effects. Additionally, you gain a +2 bonus on all Stealth checks, and elves, half-elves , and humans take a –4 penalty on all efforts to track you through the Survival skill.",
    )
    val shadowCasterDrow = FeatDef(
        id = "racial_shadow_caster_drow",
        name = "Shadow Caster",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(1),
        ),
        benefit = "Prerequisite: Caster level 1st, drow . When you cast spells of the shadow subschool or spells with the darkness or shadow descriptor , you are considered two levels higher when determining the duration of those spells.",
    )
    val shadowGhostFetchling = FeatDef(
        id = "racial_shadow_ghost_fetchling",
        name = "Shadow Ghost",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Fetchling , shadow walk spell-like ability . You gain the ability to use shadow walk an additional time each day. You may select this feat multiple times. Its effects stack.",
    )
    val shadowWalkerFetchling = FeatDef(
        id = "racial_shadow_walker_fetchling",
        name = "Shadow Walker",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Fetchling , shadow walk spell-like ability . You can expend one use of your shadow walk spell-like ability to use dimension door as a spell-like ability . Your start and end locations for this ability must be in dim light or darkness.",
    )
    val shadowyDashWayang = FeatDef(
        id = "racial_shadowy_dash_wayang",
        name = "Shadowy Dash",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Wayang . Whenever you are in an area of dim light or darkness, you can move at full speed using Stealth without taking the normal –5 penalty for doing so. When moving at more than half your speed and up to your normal speed, you take a –5 penalty on Stealth checks.",
    )
    val sharedManipulationHalfElf = FeatDef(
        id = "racial_shared_manipulation_half_elf",
        name = "Shared Manipulation",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, half-elf . As a move action , you can grant all friendly creatures within 30 feet who can see or hear you a +2 bonus on Bluff or Intimidate checks (choose which skill to affect each time you use this ability) for a number of rounds equal to your Charisma modifier (minimum 1 round).",
    )
    val sleepVenomVishkanya = FeatDef(
        id = "racial_sleep_venom_vishkanya",
        name = "Sleep Venom",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Vishkanya . As a swift action , you may alter the effects of your venom so the target falls unconscious . This changes the initial and secondary effect of your venom to the following: initial effect staggered for 1d4 rounds; secondary effect unconsciousness for 1 minute. You must make the decision to alter your venom before you apply it to a weapon. Vishkanya venom deals Dexterity damage .",
    )
    val spiderClimberDrow = FeatDef(
        id = "racial_spider_climber_drow",
        name = "Spider Climber",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(3),
        ),
        benefit = "Prerequisite: Character level 3rd, drow . You can cast spider climb once per day as a spell-like ability , using your character level as the caster level . Furthermore, you gain a +4 bonus on saving throws against the web special attacks of spiders and the effects of web and other similar spells (such as the web cloud spell).",
    )
    val spiderSummonerDrow = FeatDef(
        id = "racial_spider_summoner_drow",
        name = "Spider Summoner",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ability to cast summon monster or summon nature’s ally spells, drow . When casting either a summon monster spell or a summon nature’s ally spell, your options increase.",
    )
    val spiritOfTheWildElf = FeatDef(
        id = "racial_spirit_of_the_wild_elf",
        name = "Spirit of the Wild",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_attuned_to_the_wild_elf"),
            Prerequisite.HasFeat("racial_guardian_of_the_wild_elf"),
        ),
        benefit = "Prerequisite: Attuned to the Wild , Guardian of the Wild , elf . When you are in a terrain type you have selected the Attuned to the Wild feat for, you gain a +4 bonus on Perception checks made to act in the surprise round of combat. If you act in the surprise round, you gain blindsense out to a range of 30 feet during the surprise round. If you are in an area that qualifies as more than one kind of terrain, these bonuses do not stack; you receive the bonus for only one terrain type.",
    )
    val steamCasterUndine = FeatDef(
        id = "racial_steam_caster_undine",
        name = "Steam Caster",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Undine . You may increase the casting time of a fire spell to a full-round action , infusing it with elemental power (spells with a casting time of 1 full-round action or longer do not have an increased casting time ). The spell is treated as if it had the water descriptor. All fire effects of the altered spell instead manifest as superheated steam. The altered spell works normally underwater without requiring a caster level check. Unlike fire, the steam cannot ignite objects or set creatures on fire. As the spell still deals fire damage, fire resistance or immunity still applies to the spell’s effects.",
    )
    val stoicPoseSvirfneblin = FeatDef(
        id = "racial_stoic_pose_svirfneblin",
        name = "Stoic Pose",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Svirfneblin . By spending 5 rounds finding a suitable location, you can hold yourself so still that you appear to be a Small object such as a pile of rocks. This allows you to make a Stealth check without cover or concealment , as long as you do not move or take any other actions.",
    )
    val stonyStepOread = FeatDef(
        id = "racial_stony_step_oread",
        name = "Stony Step",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Oread . Whenever you move, you may move through 5 feet of earth- or stone-based difficult terrain (rubble, stone stairs, and so on) each round as if it were normal terrain.",
    )
    val stretchedWingsStrix = FeatDef(
        id = "racial_stretched_wings_strix",
        name = "Stretched Wings",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
        ),
        benefit = "Prerequisite: Str 13, Skill Focus ( Fly ), strix , wing-clipped racial trait. Your strix racial fly speed increases to 60 feet (average). You ignore the wing-clipped trait’s Fly check requirement to fly upward.",
    )
    val sureAndFleetHalfling = FeatDef(
        id = "racial_sure_and_fleet_halfling",
        name = "Sure and Fleet",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Fleet of foot racial trait, halfling . You gain a +2 racial bonus on Acrobatics and Climb checks.",
    )
    val surgeOfSuccessHuman = FeatDef(
        id = "racial_surge_of_success_human",
        name = "Surge of Success",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Human . When you confirm a critical hit or roll a natural 20 on a saving throw, you gain a +2 circumstance bonus on a single attack roll , saving throw, skill check, or ability check of your choice before the end of your next turn. You must choose to use this bonus before you make the attack roll , saving throw, skill check, or ability check.",
    )
    val tenaciousSurvivorOrcHalfOrc = FeatDef(
        id = "racial_tenacious_survivor_orc_half_orc",
        name = "Tenacious Survivor",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Con 13, Diehard , Endurance , half-orc or orc . When you are killed by hit point damage, your soul lingers in your body for a number of rounds equal to your Constitution bonus. You are still dead , but a creature can make a DC 10 Heal check as a standard action to realize that you can still be saved. You can be healed by magic as if you were alive. If you are healed enough hit points that you would no longer be dead , you are alive again, but you gain one permanent negative level .",
    )
    val tenguRavenFormTengu = FeatDef(
        id = "racial_tengu_raven_form_tengu",
        name = "Tengu Raven Form",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_tengu_wings_tengu"),
            Prerequisite.MinCharacterLevel(7),
        ),
        benefit = "Prerequisite: Tengu Wings , character level 7th, tengu . Once per day, you can take the form of a Large black bird resembling a raven, granting you a fly speed of 60 feet (good maneuverability), a +4 size bonus to your Strength , a –2 penalty to your Dexterity , and a +4 natural armor bonus . This spell-like ability otherwise functions as beast shape II with a caster level equal to your level.",
    )
    val tenguWingsTengu = FeatDef(
        id = "racial_tengu_wings_tengu",
        name = "Tengu Wings",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Character level 5th, tengu . Once per day, you can sprout a pair of giant black crow’s wings, granting you a fly speed of 30 feet (average maneuverability). This spell-like ability otherwise functions as beast shape I (though you do not gain any other benefits of that spell) with a caster level equal to your level.",
    )
    val thrillOfTheKillOrcHalfOrc = FeatDef(
        id = "racial_thrill_of_the_kill_orc_half_orc",
        name = "Thrill of the Kill",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Half-orc or orc , rage class feature. When you are raging and your attack reduces an enemy to negative hit points or kills it, you regain 1 round of rage . You may only use this feat if the fallen enemy had at least as many Hit Dice as you. You can only gain this benefit once per round.",
    )
    val toxicRecoveryDwarf = FeatDef(
        id = "racial_toxic_recovery_dwarf",
        name = "Toxic Recovery",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Dwarf , hardy racial trait. Whenever you succeed at a saving throw against poison , you heal 1 point of ability damage of the type dealt by the poison . Whenever you heal ability damage naturally or magically, you heal 1 additional point of ability damage . This feat has no effect on penalties to ability scores or ability drain .",
    )
    val trapWreckerOrc = FeatDef(
        id = "racial_trap_wrecker_orc",
        name = "Trap Wrecker",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.HasSkillRanks("disable_device", 1),
        ),
        benefit = "Prerequisite: Power Attack , Disable Device 1 rank, orc . You can attempt to disarm a trap by striking it with a melee weapon instead of making a Disable Device check. As a full-round action , make a melee attack against an Armor Class equal to the trap’s Disable Device DC. If you miss, the trap activates. If you hit, roll damage. If this damage is at least half the trap’s Disable Device DC, you disable the trap . If this damage is less than half the trap’s Disable Device DC, the trap activates. You can only attempt this on non-magical traps. You must be able to reach some part of the trap with your attack in order to use this feat. At the GM’s discretion, some traps may not be susceptible to this feat.",
    )
    val tritonPortalUndine = FeatDef(
        id = "racial_triton_portal_undine",
        name = "Triton Portal",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Character level 5th, hydraulic push spell-like ability , undine . Once per day, you may expend your racial hydraulic push ability to instead cast summon nature’s ally III as a spell-like ability with a caster level equal to your character level. This use of the ability can only summon 1d3 Small water elementals , 1d4+1 dolphins , a shark , or an electric eel . Using this ability is a full-round action .",
    )
    val tunnelRatRatfolk = FeatDef(
        id = "racial_tunnel_rat_ratfolk",
        name = "Tunnel Rat",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Ratfolk , swarming racial trait. You count as one size smaller than normal for the purpose of squeezing.",
    )
    val umbralScionDrow = FeatDef(
        id = "racial_umbral_scion_drow",
        name = "Umbral Scion",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("racial_drow_nobility_drow"),
            Prerequisite.HasFeat("racial_greater_drow_nobility_drow"),
            Prerequisite.HasFeat("racial_improved_drow_nobility_drow"),
        ),
        benefit = "Prerequisite: Cha 13, Wis 13, Drow Nobility , Greater Drow Nobility , Improved Drow Nobility , able to use drow spell-like abilities, drow . Select one of the following: dispel magic , divine favor , or suggestion . You may use this spell once per day as a spell-like ability . Your caster level is equal to your character level.",
    )
    val unusualOriginRacialChangeling = FeatDef(
        id = "racial_unusual_origin_racial_changeling",
        name = "Unusual Origin",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Changeling . As long as you are within 30 feet of at least two other changelings , you gain a +2 bonus on concentration checks and dispel checks. If at least two of these changelings also have this feat, these bonuses increase to +4. This version of Unusual Origin is a teamwork feat.",
    )
    val unusualOriginRacialGillmen = FeatDef(
        id = "racial_unusual_origin_racial_gillmen",
        name = "Unusual Origin",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Gillman . Your divination spells and spell-like abilities manifest at 1 caster level higher. In addition, once per day while fully immersed in water, you can cast augury as a spell- like ability.",
    )
    val unusualOriginRacialFetchling = FeatDef(
        id = "racial_unusual_origin_racial_fetchling",
        name = "Unusual Origin",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Fetchling . Once per day while sleeping, you can create a magical sensor, as arcane eye except this sensor can view only your current location as it exists on the Shadow Plane . This effect lasts for 1 minute per character level, and can be used during any point while you sleep.",
    )
    val waterSkinnedUndine = FeatDef(
        id = "racial_water_skinned_undine",
        name = "Water Skinned",
        types = setOf(FeatType.RACIAL),
        benefit = "Prerequisite: Undine . As a standard action , you can extinguish a small non-magical fire with a touch, affecting anything up to the size of a large campfire. This ability does not affect fires with a total area greater than 5 square feet. Touching the fire in this way does not harm you.",
    )
    val wingsOfAirSylph = FeatDef(
        id = "racial_wings_of_air_sylph",
        name = "Wings of Air",
        types = setOf(FeatType.RACIAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("racial_airy_step_sylph"),
            Prerequisite.MinCharacterLevel(9),
        ),
        benefit = "Prerequisite: Airy Step , character level 9th, sylph . Your bonus on saves against effects with the air or electricity descriptors and effects that deal electricity damage increases to +4. In addition, you gain a supernatural fly speed equal to your base speed (good maneuverability). You may only fly with this ability when wearing light armor or no armor.",
    )

    val all: List<FeatDef> = listOf(
        adaptiveFortuneHalfling, agileTongueGrippli, airyStepSylph, angelWingsAasimar, angelicBloodAasimar, angelicFleshAasimar,
        aquaticAncestryUndine, armorOfThePitTiefling, attunedToTheWildElf, beastRiderOrcHalfOrc, bestowLuck, blackCatCatfolk,
        bloodDrinkerDhampir, bloodFeasterDhampir, bloodSalvageDhampir, bornAloneOrc, brewmasterDwarf, burnBurnBurnGoblin,
        burrowingTeethRatfolk, carrionFeederTengu, casualIllusionistGnome, catfolkExemplarCatfolk, celestialServantAasimar, channelForceAasimar,
        cloudGazerSylph, courageousResolveHalfling, darkSightFetchling, dauntlessDestinyHuman, deafeningExplosionHobgoblin, defiantLuckHuman,
        discerningEyeHalfElf, diversePalateDhampir, draconicAspectKobold, draconicBreathKobold, draconicGlideKobold, draconicParagonKobold,
        drowNobilityDrow, dwarfBloodedOread, echoesOfStoneOread, eclectic, elementalJauntIfritOreadSylphUndine, elvenSpiritHalfElf,
        exileSPathHalfElf, expandedFiendishResistanceTiefling, expandedResistanceGnome, extraElementalAssaultSuli, fastLearnerHuman, fearlessCuriosityHuman,
        felineGraceCatfolk, ferociousActionOrc, ferociousResolveOrcHalfOrc, ferociousSummonsOrcHalfOrc, fiendSightTiefling, fireTamerGoblin,
        firesightIfrit, flameHeartGoblin, focusingBlowTeamworkHobgoblin, fomentTheBloodOrc, fortunateOneHalfling, giantStepsDuergar,
        gloomSightFetchling, goreFiendOrcHalfOrc, graspingTailTiefling, greaterChannelForceAasimar, greaterDrowNobilityDrow, guardianOfTheWildElf,
        heavenlyRadianceAasimar, heroicWillHuman, hobgoblinDisciplineHobgoblin, hordeChargeTeamworkOrcHalfOrc, humanSpiritHalfElf, huntmasterHuman,
        hydraulicManeuverUndine, improvedChannelForceAasimar, improvedDarkSightFetchling, improvedDrowNobilityDrow, improvedImprovisationHuman, improvedUmbralScionDrow,
        improvisationHuman, incrementalElementalAssaultSuli, inexplicableLuckHuman, innerBreathSylph, intimidatingConfidenceHuman, koboldConfidence,
        ledgeWalkerDwarf, lifeSBloodSamsaran, lingeringInvisibilityDuergar, longNoseFormTengu, luckyHealerHalfling, mageOfTheWildElf,
        magicalTailKitsune, mercilessMagic, mercilessPrecision, metallicWingsAasimar, mixedScales, motherSGiftChangeling,
        multitalentedMasteryHalfElf, murmursOfEarthOread, naturalCharmerDhampir, neitherElfNorHumanHalfElf, nobleSpellResistanceDrow, oreadBurrowerOread,
        oreadEarthGliderOread, racialHeritage, realisticLikenessKitsune, redeemedKobold, resilientBruteOrcHalfOrc, resoluteRagerOrc,
        scaledDisciple, scavengerSEyeTengu, seenAndUnseenHalfElf, shadowCasterDrow, shadowGhostFetchling, shadowWalkerFetchling,
        shadowyDashWayang, sharedManipulationHalfElf, sleepVenomVishkanya, spiderClimberDrow, spiderSummonerDrow, spiritOfTheWildElf,
        steamCasterUndine, stoicPoseSvirfneblin, stonyStepOread, stretchedWingsStrix, sureAndFleetHalfling, surgeOfSuccessHuman,
        tenaciousSurvivorOrcHalfOrc, tenguRavenFormTengu, tenguWingsTengu, thrillOfTheKillOrcHalfOrc, toxicRecoveryDwarf, trapWreckerOrc,
        tritonPortalUndine, tunnelRatRatfolk, umbralScionDrow, unusualOriginRacialChangeling, unusualOriginRacialGillmen, unusualOriginRacialFetchling,
        waterSkinnedUndine, wingsOfAirSylph,
    )
}

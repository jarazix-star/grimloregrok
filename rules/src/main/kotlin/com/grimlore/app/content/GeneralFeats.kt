package com.grimlore.app.content

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType

object GeneralFeats {
    val aberrantTumor = FeatDef(
        id = "general_aberrant_tumor",
        name = "Aberrant Tumor",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Aberrant bloodline . You gain a tumor familiar , as the tumor familiar alchemist discovery, with an effective alchemist level equal to the level of the class that grants your aberrant bloodline for determining the tumor familiar’s abilities. If multiple classes grant you the aberrant bloodline, those class levels stack for determining your effective alchemist level.",
    )
    val absorbSpirit = FeatDef(
        id = "general_absorb_spirit",
        name = "Absorb Spirit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13, must have died at least once or been possessed by an undead creature. When an incorporeal undead with the rejuvenation special ability or a haunt is reduced to 0 or fewer hit points within 30 feet of you, you can attempt to absorb its spirit into your body as an immediate action . You must attempt a Will save with a DC equal to 5 + twice the CR of the undead creature or haunt . If you are a medium with the haunt channeler class feature, you receive a +2 bonus on this saving throw. If you succeed, you harbor the undead or haunt’s essence, and it cannot continue to rejuvenate or manifest until you release it. For every 24 hours that you harbor the entity, you must attempt a Constitution check (DC = 10 + the CR of the undead or haunt ). If you are a medium with the haunt channeler class feature, you receive a +2 bonus on this check. If you fail the check, you take 1d4 points of Constitution and Wisdom damage . If you succeed, you take 1 point of Constitution and Wisdom damage . No effect can prevent or reduce this ability damage , nor can the ability damage be healed or suppressed by any means until you release the spirit. You can release the spirit at any time as a standard action, at which point the spirit returns to its former location and begins rejuvenating or manifesting again as normal. If you die from the Constitution damage , the spirit is released, and if you become comatose from the Wisdom damage , the spirit gains control of your body (and can release itself whenever it desires). If you are using the sanity system and fail your Constitution check while harboring the spirit, you take sanity damage equal to 1/2 the spirit’s CR (minimum 1) instead of 1d4 points of Wisdom damage . If you succeed at the Constitution check, you take sanity damage equal to 1/4 the spirit’s CR instead of 1 point of Wisdom damage .",
    )
    val abundantRevelations = FeatDef(
        id = "general_abundant_revelations",
        name = "Abundant Revelations",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("oracle_mystery"),
        ),
        benefit = "Prerequisite: Mystery class feature. Choose one of your revelations that has a number of uses per day. You gain 1 additional use per day of that revelation. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new revelation.",
    )
    val accomplishedSneakAttacker = FeatDef(
        id = "general_accomplished_sneak_attacker",
        name = "Accomplished Sneak Attacker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("rogue_sneak_attack"),
        ),
        benefit = "Prerequisite: Sneak attack class feature. Your sneak attack damage increases by 1d6. Your number of sneak attack dice cannot exceed half your character level (rounded up).",
    )
    val accursedHex = FeatDef(
        id = "general_accursed_hex",
        name = "Accursed Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_hex"),
        ),
        benefit = "Prerequisite: Hex class feature When you target a creature with a hex that cannot target the same creature more than once per day, and that creature succeeds at its saving throw against the hex’s effect, you can target the creature with the same hex a second time before the end of your next turn. If the second attempt fails, you can make no further attempts to target that creature with the same hex for 1 day. You can only target a creature with these hexes once per day.",
    )
    val acrobaticSteps = FeatDef(
        id = "general_acrobatic_steps",
        name = "Acrobatic Steps",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("nimble_moves"),
        ),
        benefit = "Prerequisite: Dex 15, Nimble Moves . Whenever you move, you may move through up to 15 feet of difficult terrain each round as if it were normal terrain. The effects of this feat stack with those provided by Nimble Moves (allowing you to move normally through a total of 20 feet of difficult terrain each round).",
    )
    val acuteShot = FeatDef(
        id = "general_acute_shot",
        name = "Acute Shot",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("far_shot"),
            Prerequisite.HasFeat("precise_shot"),
        ),
        benefit = "Prerequisite: Far Shot , Precise Shot . Whenever you gain a magic bonus on an attack roll with a ranged weapon, you can deduct any range penalties from your damage roll, instead of your attack roll .",
    )
    val additionalTraits = FeatDef(
        id = "general_additional_traits",
        name = "Additional Traits",
        types = setOf(FeatType.GENERAL),
        benefit = "You gain two character traits of your choice. These traits must be chosen from different lists, and cannot be chosen from lists from which you have already selected a character trait. You must meet any additional qualifications for the character traits you choose — this feat cannot enable you to select a dwarf character trait if you are an elf , for example.",
    )
    val adeptChampion = FeatDef(
        id = "general_adept_champion",
        name = "Adept Champion",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_smite_evil"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Smite evil class feature, base attack bonus +5. While using your smite evil class feature, as a swift action at the start of your turn, you can forgo the bonus on damage rolls and instead gain half that bonus as a bonus on combat maneuver checks against the target of your smite. The effects of your smite evil feature return to normal at the start of your next turn.",
    )
    val adeptChannel = FeatDef(
        id = "general_adept_channel",
        name = "Adept Channel",
        types = setOf(FeatType.GENERAL),
        benefit = "You gain the channel energy class feature, as a cleric , usable 2 times per day. This ability otherwise functions like the cleric’s channel energy ability, except that your effective cleric level is equal to your divine spellcasting class level –3. Unlike a cleric , however, the number of times per day you may channel energy is not affected by your Charisma modifier.",
    )
    val advancedRangerTrap = FeatDef(
        id = "general_advanced_ranger_trap",
        name = "Advanced Ranger Trap",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("ranger", 5),
        ),
        benefit = "Prerequisite: Trap class feature, ranger level 5th. Add +1 to the Difficulty Class on all Perception and Disable Device skill checks to find or disable the traps you make with your trap class feature. Add a +1 to the Difficulty Class on all saving throws against the effects of the trap you make with your trap class feature.",
    )
    val agentOfFear = FeatDef(
        id = "general_agent_of_fear",
        name = "Agent of Fear",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Persuasive , frightening appearance class feature. When you target a creature with your frightening appearance or stunning appearance class feature, it does not become immune to the effects of those features for 24 hours, but does gain a +2 bonus on the saving throws against those class features for 24 hours. A creature targeted by frightening appearance or stunning appearance becomes immune to the feature’s effect for 24 hours.",
    )
    val agonizingObedience = FeatDef(
        id = "general_agonizing_obedience",
        name = "Agonizing Obedience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("heal", 3),
        ),
        benefit = "Prerequisite: 3 ranks in Heal . When you take this feat, select an agony. Obedience : Manipulate the scabs, scar tissue, and open wound of your amputated digit, preventing it from closing and forcing bits of metal and glass into the wound. Take a –2 penalty on Disable Device , Disguise , Escape Artist , and Sleight of Hand skill checks, as well as to your CMD against disarm maneuvers. When attempting to cast a spell with somatic components , succeed at a caster level check whose DC is equal to 5 + twice the spell level or lose the spell slot with no effect. Gain a +2 bonus on saving throws against transmutation spells; this bonus increases to +4 against spells in the polymorph subschool. Obedience : Scratch at your eyes with your fingernails, jagged metal shavings, and thorny branches, allowing the blood from your wounds to form thick scabs over your eyelids and tear ducts. Take a –4 penalty on vision-based Perception checks, and anytime you make an attack against a target benefiting from concealment , increase the miss chance by 10% (maximum 50%). Gain a +4 bonus on saving throws against illusions in the pattern subschool and against gaze attacks. Obedience : Remove a patch of your own skin measuring at least 3 square inches with a flensing knife, while carefully avoiding damage to the muscles, veins, and other tissues underneath. Leave this patch of exposed nerves uncovered by clothing or armor , allowing it to be exposed to the elements and displaying your sacrifice to all you meet.",
    )
    val alienMindpathsTeamwork = FeatDef(
        id = "general_alien_mindpaths_teamwork",
        name = "Alien Mindpaths",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Android , kasatha , lashunta , or triaxian . Whenever you’re adjacent to at least one other android , kasatha , lashunta , or triaxian ally who also has this feat, you gain a +4 circumstance bonus on saves against mind-affecting effects and divination ( scrying ) effects, unless the effect comes from an android , kasatha , lashunta , or triaxian .",
    )
    val alignEquipment = FeatDef(
        id = "general_align_equipment",
        name = "Align Equipment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_alignment_channel"),
            Prerequisite.HasFeat("general_bless_equipment"),
            Prerequisite.MinCasterLevel(3),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Alignment Channel , Bless Equipment , caster level 3rd, channel energy class feature. In addition to the blessings provided by Bless Equipment , you can imbue weapons, shields, and suits of armor with the special abilities listed in the following table. If a special ability is followed by an alignment set in parentheses, you must be able to channel energy capable of healing or harming outsiders of that alignment subtype with Alignment Channel . For example, a cleric must have Alignment Channel (good) to bless a weapon with the holy special ability, Alignment Channel (law) to bless a shield with the vigilant special ability, and so on. Aligned equipment blessings otherwise follow all the same rules as the equipment blessings granted by Bless Equipment .",
    )
    val alignedCrafting = FeatDef(
        id = "general_aligned_crafting",
        name = "Aligned Crafting",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("craft_magic_arms_and_armor"), Prerequisite.HasFeat("craft_wondrous_item"))),
        ),
        benefit = "Prerequisite: Craft Magic Arms and Armor or Craft Wondrous Item . When you craft a magic weapon, magic armor , a magic shield, or a wondrous item, you can infuse it with a bit of your convictions. Creatures that are more than one alignment step away from you are sickened while using or wearing this item. An item that has been infused with your alignment can never have an opposing special ability added to it later (for example, a longsword infused with your lawful good alignment cannot later gain the anarchic weapon special ability). Infusing the item with your alignment in this way increases the items total construction cost by 10%.",
    )
    val alignmentChannel = FeatDef(
        id = "general_alignment_channel",
        name = "Alignment Channel",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to channel energy. Instead of its normal effect, you can choose to have your ability to channel energy heal or harm outsiders of the chosen alignment subtype. You must make this choice each time you channel energy. If you choose to heal or harm creatures of the chosen alignment subtype, your channel energy has no effect on other creatures. The amount of damage healed or dealt and the DC to halve the damage is otherwise unchanged. You can gain this feat multiple times. Its effects do not stack. Each time you take this feat, it applies to a new alignment subtype. Whenever you channel energy, you must choose which type to effect.",
    )
    val alterBinaryMindscape = FeatDef(
        id = "general_alter_binary_mindscape",
        name = "Alter Binary Mindscape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13, ability to cast instigate psychic duel. When you cast instigate psychic duel and create a binary mindscape, the arena you create puts your enemy at a disadvantage. Your opponent must spend 1 more manifestation point than normal when creating any defensive manifestations.",
    )
    val altitudeAffinity = FeatDef(
        id = "general_altitude_affinity",
        name = "Altitude Affinity",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Endurance . You are automatically acclimated at high altitudes. In addition, you gain a +2 competence bonus on all Survival checks made at altitudes of 5,000 feet or higher.",
    )
    val amateurInvestigator = FeatDef(
        id = "general_amateur_investigator",
        name = "Amateur Investigator",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13, 1 rank in at least one Knowledge skill, no levels in a class that has the inspiration class feature. Like an investigator , you have the ability to augment your Knowledge , Linguistics , and Spellcraft skill checks. You gain a pool of inspiration equal to your Intelligence modifier. You can expend one use of inspiration as a free action to add 1d6 to the result of a Knowledge , Linguistics , or Spellcraft check, as long as you are trained in that skill (even if you take 10 or 20 on that check). You make this choice after the check is rolled and before the results of the roll are revealed. You can use inspiration only once per skill check. Your pool of inspiration refreshes each day, typically after you get a restful night’s sleep. If you gain levels in a class that has the inspiration class feature, you can immediately trade this feat for the Extra Inspiration feat.",
    )
    val amplifiedRadianceTeamwork = FeatDef(
        id = "general_amplified_radiance_teamwork",
        name = "Amplified Radiance",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Aasimar , daylight racial spell-like ability . Whenever you are within 15 feet of an aasimar ally who has both the daylight racial spell-like ability and this feat, you gain an aura of radiance. You and your ally must both have at least one use of your daylight racial spell-like ability available to gain this benefit. This aura functions as per the daylight spell, except that it’s a 10-foot-radius emanation centered on you without additional areas of weaker illumination. Creatures within this aura who take penalties in bright light double those penalties.",
    )
    val ancestralScorn = FeatDef(
        id = "general_ancestral_scorn",
        name = "Ancestral Scorn",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("intimidate", 5),
        ),
        benefit = "Prerequisite: Intimidate 5 ranks, tiefling . Whenever you successfully demoralize an outsider of the evil subtype with an Intimidate check, it becomes sickened for 1 round in addition to being affected by the normal effects of being demoralized. If you beat the DC by 5 or more, the creature is nauseated for 1 round instead. Demoralizing a foe with a successful Intimidate check causes it to become shaken for 1 round, +1 round for every 5 by which you beat the DC.",
    )
    val animalAlly = FeatDef(
        id = "general_animal_ally",
        name = "Animal Ally",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_nature_soul"),
            Prerequisite.MinCharacterLevel(4),
        ),
        benefit = "Prerequisite: Nature Soul , character level 4th, must not have an animal companion or mount that advances as an animal companion . You gain an animal companion as if you were a druid of your character level –3 from the following list: badger , bird, camel , cat (small), dire rat , dog , horse, pony , snake ( viper ), or wolf . If you later gain an animal companion through another source (such as the Animal domain , divine bond , hunter’s bond, mount, or nature bond class features), the effective druid level granted by this feat stacks with that granted by other sources.",
    )
    val animalCall = FeatDef(
        id = "general_animal_call",
        name = "Animal Call",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("knowledge_nature", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, Knowledge (nature) 1 rank. Pick one of the ranger’s favored terrains. You can use your Bluff skill to mimic the calls of animals native to that terrain. Creatures with ranks in Knowledge (nature) can use that skill in place of Sense Motive to detect your mimicry and realize that the sound is false. You can take this feat multiple times. Each time you do, select an additional favored terrain to which this feat applies.",
    )
    val animalDisguise = FeatDef(
        id = "general_animal_disguise",
        name = "Animal Disguise",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("disguise", 6),
            Prerequisite.HasSkillRanks("knowledge_nature", 6),
        ),
        benefit = "Prerequisite: Disguise 6 ranks, Knowledge (nature) 6 ranks. You can use Disguise to disguise yourself as an animal of your size category. You must have an appropriate pelt and any other animal parts needed to complete the disguise. You also gain a +2 bonus on Disguise checks when you disguise yourself as an animal. Creatures with ranks in Knowledge (nature) can use that skill in place of Sense Motive to detect this type of disguise.",
    )
    val animalSoul = FeatDef(
        id = "general_animal_soul",
        name = "Animal Soul",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Animal companion or mount class feature. You can choose not to allow spells and effects to affect you if they would not be capable of affecting both your original creature type and the animal creature type.",
    )
    val antagonize = FeatDef(
        id = "general_antagonize",
        name = "Antagonize",
        types = setOf(FeatType.GENERAL),
        benefit = "You can make Diplomacy and Intimidate checks to make creatures respond to you with hostility. No matter which skill you use, antagonizing a creature takes a standard action that does not provoke attacks of opportunity , and has a DC equal to 10 + the target’s Hit Dice + the target’s Wisdom modifier. You cannot make this check against a creature that does not understand you or has an Intelligence score of 3 or lower. Before you make these checks, you may make a Sense Motive check (DC 20) as a swift action to gain an insight bonus on these Diplomacy or Intimidate checks equal to your Charisma bonus until the end of your next turn. The benefits you gain for this check depend on the skill you use. This is a mind-affecting effect. Diplomacy : You fluster your enemy. For the next minute, the target takes a –2 penalty on all attacks rolls made against creatures other than you and has a 10% spell failure chance on all spells that do not target you or that have you within their area of effect. Intimidate : The creature flies into a rage. On its next turn, the target must attempt to make a melee attack against you, make a ranged attack against you, target you with a spell, or include you in the area of a spell. The effect ends if the creature is prevented from attacking you or attempting to do so would harm it (for example, if you are on the other side of a chasm or a wall of fire ). If it cannot attack you on its turn, you may make the check again as an immediate action to extend the effect for 1 round (but cannot extend it thereafter). The effect ends as soon as the creature attacks you. Once you have targeted a creature with this ability, you cannot target it again for 1 day.",
    )
    val arcaneBlast = FeatDef(
        id = "general_arcane_blast",
        name = "Arcane Blast",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(10),
        ),
        benefit = "Prerequisite: Arcane spellcaster, caster level 10th. As a standard action , you can sacrifice a prepared spell or unused spell slot of 1st level or higher and transform it into a ray, targeting any foe within 30 feet as a ranged touch attack . This attack deals 2d6 points of damage plus an additional 1d6 points of damage for every level of the spell or spell slot you sacrificed. 0-level spells may not be sacrificed in this manner.",
    )
    val arcaneInsight = FeatDef(
        id = "general_arcane_insight",
        name = "Arcane Insight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_arcane_shield"),
            Prerequisite.MinCasterLevel(10),
        ),
        benefit = "Prerequisite: Arcane Shield , arcane spellcaster, caster level 10th, worshiper of the god of magic or knowledge. Whenever you use Arcane Shield , you also gain a +1 insight bonus to AC for 1 round.",
    )
    val arcaneJinxer = FeatDef(
        id = "general_arcane_jinxer",
        name = "Arcane Jinxer",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Arcane spellcaster, Halfling Jinx alternate racial trait . When you attempt to jinx a creature, you can expend one of your prepared arcane spells or available arcane spell slots to give your target a penalty on its jinx save equal to the level of the expended spell or spell slot. This does not alter the effect of the jinx, only the saving throw to resist the jinx.",
    )
    val arcaneSchoolSpiritGeneral = FeatDef(
        id = "general_arcane_school_spirit_general",
        name = "Arcane School Spirit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, arcane school class feature, gnome. As a full-round action , you extol the virtues of your school of magic to one creature within 30 feet. Make a Bluff check opposed by a target’s Sense Motive check; if you win the check, the target takes a –2 penalty on saving throws made to resist the next spell of this school that you cast. If your chosen school is universalist, choose a specific school each time you use this ability. If your Bluff check succeeds, however, your lack of true commitment to the school means the target takes only a –1 penalty on its saving throw .",
    )
    val arcaneShield = FeatDef(
        id = "general_arcane_shield",
        name = "Arcane Shield",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(10),
        ),
        benefit = "Prerequisite: Arcane spellcaster, caster level 10th. As a immediate action , you can sacrifice a prepared spell or unused spell slot of 1st level or higher and gain a deflection bonus to AC equal to the level of the spell or spell slot you sacrificed for 1 round. 0-level spells may not be sacrificed in this manner.",
    )
    val arcaneTalent = FeatDef(
        id = "general_arcane_talent",
        name = "Arcane Talent",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 10),
        ),
        benefit = "Prerequisite: Cha 10; elf , half-elf , or gnome . Choose a 0-level spell from the sorcerer/wizard spell list. You can cast this spell three times per day as a spell-like ability . The caster level is equal to your character level. The save DC is 10 + your Charisma modifier.",
    )
    val arcaneVendettaLocal = FeatDef(
        id = "general_arcane_vendetta_local",
        name = "Arcane Vendetta",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 1),
        ),
        benefit = "Prerequisite: SpellCraft 1 rank You deal +2 damage with weapon attacks made against any target you have witnessed casting an arcane spell (not using a spell-like ability) in the last 5 rounds. You must have successfully identified the spell with a Spellcraft check to know without a doubt that the spell is arcane.",
    )
    val arcticAdaptation = FeatDef(
        id = "general_arctic_adaptation",
        name = "Arctic Adaptation",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain (cold) class feature. You treat cold environments as though they were one step less severe than they normally are. Additionally, you gain a +2 bonus on Perception checks against creatures that gain a racial bonus on Stealth checks in snowy conditions, and you gain a +4 bonus on saving throws and checks to avoid becoming blinded or dazzled by ice or snow glare.",
    )
    val areaJinx = FeatDef(
        id = "general_area_jinx",
        name = "Area Jinx",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("widen_spell"),
        ),
        benefit = "Prerequisite: Widen Spell , Halfling Jinx alternate racial trait . When you use your jinx, you create an instantaneous invisible burst with a maximum radius of 10 feet anywhere within the normal range of your jinx, affecting multiple targets. Any creature within this burst, regardless of whether or not you can see it, must make a saving throw to resist your jinx. If you use your jinx again, all of your current jinxes immediately end. You can gain this feat multiple times. Each time you do, the maximum area of your jinx burst increases by an additional 10 feet.",
    )
    val arithmancy = FeatDef(
        id = "general_arithmancy",
        name = "Arithmancy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasSkillRanks("spellcraft", 3),
        ),
        benefit = "Prerequisite: Int 13, Spell Focus (divination), Spellcraft 3 ranks. Immediately before casting a spell, as a swift action , you can attempt to augment a spell’s casting using Arithmancy. To do so, determine the digital root of the name of the spell you are casting.",
    )
    val aspectOfTheBeast = FeatDef(
        id = "general_aspect_of_the_beast",
        name = "Aspect of the Beast",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Wild shape class feature, see Special . Your bestial nature manifests itself in one of the following ways. You choose the manifestation when you choose the feat, and then you cannot change it. A character that has contracted lycanthropy can take this feat without having to meet the prerequisites. A ranger who selects the natural weapon combat style can take this feat without having to meet the prerequisites (even if he does not select Aspect of the Beast as a bonus feat).",
    )
    val associate = FeatDef(
        id = "general_associate",
        name = "Associate",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Maintain a positive relationship with an organization for at least 6 months or achieve a major accomplishment on behalf of an organization. Select a single organization with which you have a positive relationship. You gain a +4 circumstance bonus on Diplomacy checks to influence members of that group or when making gather information checks about the organization. In any settlement that is the size of a small town or larger, you can spend 1d4 hours to attempt to track down a representative of your organization to gain a minor resource or service for free (such as information), a place to stay, or transportation. If you succeed at a Diplomacy check (DC = 20 + the gp cost of the service requested [minimum 1 gp]), you successfully call in a favor and gain that service for free; otherwise, you must pay the normal fee. You can attempt this check once per week. You can take this feat multiple times. Each time you select this feat, you associate yourself with an additional organization.",
    )
    val auraFlare = FeatDef(
        id = "general_aura_flare",
        name = "Aura Flare",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13; aura, aura of good, or aura of evil class feature; channel energy 4d6; strong or overwhelming good or evil aura. Once per day, when you channel energy , you are also able to cause your divine aura to flare in a display of overwhelming force, affecting all good creatures within the aura (if you channel negative energy ) or all evil creatures in the aura (if you channel positive energy ). This effect is in addition to the normal effects of channeling energy. Strong : Affected creatures must succeed at a Fortitude save (DC = 10 + 1/2 your class level in the class granting you the channel energy ability + your Charisma bonus) or be fatigued for 1d4 rounds. Overwhelming : Affected creatures must succeed at a Fortitude save (DC = 10 + 1/2 your class level in the class granting you the channel energy ability + your Charisma bonus) or be staggered for 1d4 rounds.",
    )
    val aversionTolerance = FeatDef(
        id = "general_aversion_tolerance",
        name = "Aversion Tolerance",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Vampire . You gain a +2 bonus on saves made to resist aversions to objects, sounds, and materials appropriate to your vampire type (such as garlic , holy symbols, and mirrors for a moroi). When confronted with such things, you can attempt a saving throw immediately instead of after 1 round.",
    )
    val babblePeddlerGeneral = FeatDef(
        id = "general_babble_peddler_general",
        name = "Babble-Peddler",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("appraise", 5),
            Prerequisite.HasSkillRanks("bluff", 5),
        ),
        benefit = "Prerequisite: Appraise 5 ranks, Bluff 5 ranks, gnome . Make a Bluff check to praise the value and worth of an object in your hand while denigrating an object held by a nearby creature; this takes anywhere from 1 round to 1 minute depending on the appearance and nature of the items. If the creature fails its check, it agrees to exchange your object for its own. Obvious differences in the value between the exchanged items give your roll a +4 or –4 modifier, at the GM’s discretion (offering a clay cup for a jeweled dagger gives your roll a –4 penalty). The GM may rule that some items are too obviously valuable or worthless for this feat to apply (a king wouldn’t trade his crown for any item, and no normal person would trade an item for a piece of garbage). If you fail the check by 5 or more, the target is insulted and his attitude toward you worsens by one category.",
    )
    val banishPossessor = FeatDef(
        id = "general_banish_possessor",
        name = "Banish Possessor",
        types = setOf(FeatType.GENERAL),
        benefit = "Whenever you cast a spell or use a spell-like ability or supernatural ability that allows a creature that is being possessed by another creature to attempt a new saving throw to end the spell or effect (such as protection from evil ), the possessed creature can roll the new saving throw twice and take the better of the two results as the actual result.",
    )
    val basicHarmonyTeamwork = FeatDef(
        id = "general_basic_harmony_teamwork",
        name = "Basic Harmony",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Bardic performance or raging song. You can attempt a DC 10 Perform check to aid the Perform check of an ally who also has this feat. If you succeed, your ally gains a +1 bonus for each 5 points of your check result; a check result of 10 grants a +2 bonus, a result of 15 grants a +3 bonus, and so on. If you fail, the discord applies a –5 penalty on your ally’s check. Aid another checks grant a +2 bonus.",
    )
    val battleSingerGoblin = FeatDef(
        id = "general_battle_singer_goblin",
        name = "Battle Singer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bard_bardic_performance"),
        ),
        benefit = "Prerequisite: Goblin , bardic performance class feature. When using bardic performance to inspire courage in allies, you can choose to sing in Goblin—allies who do not speak Goblin gain no benefits from this performance. Allied goblins who hear your battle songs become more energetic and brave, and thus add the bonus granted by your inspire courage ability to all saving throws as a morale bonus .",
    )
    val believerSBoon = FeatDef(
        id = "general_believer_s_boon",
        name = "Believer’s Boon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13, alignment must be within one step of your deity’s. When you take this feat, choose one domain granted by your deity. You can use the 1st-level domain ability that clerics of that domain can use a number of times or rounds per day, but you can use it only once per day or 1 round per day, whichever is appropriate. Your effective cleric level in regard to this ability is 1st level. If the domain has a 1st-level ability that does not meet this specification, you cannot use it. You can take this feat twice. When you take it a second time, you choose another domain granted by your deity.",
    )
    val believerSHands = FeatDef(
        id = "general_believer_s_hands",
        name = "Believer’s Hands",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_believer_s_boon"),
        ),
        benefit = "Prerequisite: Believer’s Boon , must be lawful good. Once per day, you can use the paladin’s lay on hands ability. Your effective paladin level is equal to 1/2 your character level (minimum 1). If you already have (or later gain) the lay on hands ability, you instead gain one extra use of lay on hands each day. This feat counts as having the lay on hands ability for the purpose of qualifying for feats such as Extra Lay on Hands .",
    )
    val bestowHope = FeatDef(
        id = "general_bestow_hope",
        name = "Bestow Hope",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_channel"),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Improved Channel , channel energy class feature, worshiper of a good deity. When you heal a creature by channeling positive energy, you also relieve its fear. If a creature you heal is shaken , that condition ends. If the creature is frightened , it becomes shaken instead. If the creature is panicked , it becomes frightened instead.",
    )
    val betrayer = FeatDef(
        id = "general_betrayer",
        name = "Betrayer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("quick_draw"),
            Prerequisite.HasFeat("persuasive"),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Quick Draw , Persuasive , base attack bonus +3. When you succeed at a Diplomacy check to change a creature’s attitude, you can draw a weapon and make a single melee attack against that creature as an immediate action . If you changed your target’s attitude to friendly or better, your target is considered flat-footed against this attack. If the target survives, it takes a –2 penalty on its initiative check for this combat. Once you attack a creature, its attitude becomes hostile.",
    )
    val bewilderingKoanGeneral = FeatDef(
        id = "general_bewildering_koan_general",
        name = "Bewildering Koan",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Bluff 1 rank, ki pool class feature, gnome . As a swift action , spend 1 point from your ki pool and make a Bluff check by asking a creature one of the impossible questions you ponder when meditating.",
    )
    val blackMarketeer = FeatDef(
        id = "general_black_marketeer",
        name = "Black Marketeer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("appraise", 1),
            Prerequisite.HasSkillRanks("diplomacy", 1),
            Prerequisite.HasSkillRanks("knowledge_local", 1),
        ),
        benefit = "Prerequisite: Appraise 1 rank, Diplomacy 1 rank, Knowledge (Local) 1 rank. By utilizing your black market connections, you acquire a resource pool worth 100 gp. This can only be used on illegal or illicit items or services (note that something may be illegal or illicit in one area but perfectly acceptable in another).",
    )
    val blastingCharge = FeatDef(
        id = "general_blasting_charge",
        name = "Blasting Charge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(7),
            Prerequisite.HasClassFeature("bloodrager_bloodrage"),
        ),
        benefit = "Prerequisite: Base attack bonus +7, ability to cast 2nd-level bloodrager spells, bloodrage class feature. While you are bloodraging, at the end of a charge you can expend a bloodrager spell slot as a swift action to imbue your charge attack with extra power. You deal an additional 1d6 points of damage per level of the spell slot expended. This extra damage is force damage, and it’s not multiplied in the case of a critical hit .",
    )
    val blazingChannel = FeatDef(
        id = "general_blazing_channel",
        name = "Blazing Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("turn_undead"),
            Prerequisite.HasClassFeature("paladin_channel_positive_energy"),
        ),
        benefit = "Prerequisite: Turn Undead , channel positive energy class feature. When you use your Turn Undead feat, undead failing their saving throw are engulfed in holy fire. This functions identically to catching on fire, but the damage dealt is divine (like the divine damage from flame strike ) rather than fire. Water cannot extinguish this holy fire, but any negative energy effect that heals the creature of at least 5 points of damage extinguishes the flames instantly.",
    )
    val blessEquipment = FeatDef(
        id = "general_bless_equipment",
        name = "Bless Equipment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(3),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Caster level 3rd, channel energy class feature. As a standard action , you may expend uses of your channel energy ability to touch a single weapon, suit of armor , or shield and temporarily grant it one weapon, armor , or shield special ability. To bless a piece of equipment with a particular blessing, you must expend a number of uses of channel energy equal to the number listed in the table above, and your caster level must be equal to or greater than that listed for the selected blessing.",
    )
    val blessedStriker = FeatDef(
        id = "general_blessed_striker",
        name = "Blessed Striker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Base attack bonus +11, ability to cast divine spells, alignment must be within one step of your deity’s. All of your attacks are treated as having whatever alignment components you and your deity share for the purpose of overcoming damage reduction . If you grossly violate the code of conduct required by your deity or no longer worship your deity, you lose access to this feat. You can regain it once you atone for your misdeeds to your deity (see the atonement spell).",
    )
    val blightGuide = FeatDef(
        id = "general_blight_guide",
        name = "Blight Guide",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_blight_survivalist"),
        ),
        benefit = "Prerequisite: Blight Survivalist , Skill Focus ( Survival ). Your bonus on saving throws gained from the Blight Survivalist feat extends to your allies within 30 feet. Furthermore, once per day, if you would fail a saving throw against an environmental hazard or weather effect, you can reroll that save, but you must use the second result, even if it is lower.",
    )
    val blightSurvivalist = FeatDef(
        id = "general_blight_survivalist",
        name = "Blight Survivalist",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Skill Focus ( Survival ). You gain a +3 bonus on saving throws against environmental hazards and weather effects. If you have the favored terrain class feature and the blighted land being explored matches one of those terrains, you can choose to use your favored terrain bonus in place of the +3 bonus granted by this feat.",
    )
    val blindingLight = FeatDef(
        id = "general_blinding_light",
        name = "Blinding Light",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_inner_light"),
        ),
        benefit = "Prerequisite: Inner Light , aasimar , daylight spell-like ability . Whenever an enemy unsuccessfully attempts to counter or dispel your daylight spell-like ability , it must succeed at a Fortitude saving throw (DC 10 + 1/2 your character level + your Charisma modifier) or become blinded for 1 round as its mind is overwhelmed with celestial light. This is a supernatural mind-affecting effect.",
    )
    val bloatmageInitiate = FeatDef(
        id = "general_bloatmage_initiate",
        name = "Bloatmage Initiate",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus (any school). You learn the basics of the ancient art of hemotheurgy.",
    )
    val bloodDisciple = FeatDef(
        id = "general_blood_disciple",
        name = "Blood Disciple",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Associate (a temple). Once per day you can combine your own blood and a vial of unholy water to create a potion of cure light wounds or a potion of inflict light wounds as a full-round action . This blood loss deals 1 point of Constitution damage to you. In addition, in any settlement that is the size of a small town or larger, you can always find scrolls of the following spells available for purchase regardless of their legality: animate dead , control undead , create undead , detect undead , disrupt undead , false life , greater false life , ghoul touch , lesser animate dead , mass repair undead , repair undead , and undead anatomy I–IV .",
    )
    val bloodTiesGeneral = FeatDef(
        id = "general_blood_ties_general",
        name = "Blood Ties",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasClassFeature("bloodrager_bloodline"),
        ),
        benefit = "Prerequisite: Bluff 1 rank, bloodline class feature, gnome . When attempting a Diplomacy check to influence a creature with a plausible connection to your sorcerous bloodline, you may instead make a Bluff check. For example, a gnome sorcerer with the draconic bloodline may use this feat against dragons and their kin, but no other creatures.",
    )
    val bloodOfHeroes = FeatDef(
        id = "general_blood_of_heroes",
        name = "Blood of Heroes",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_hero_s_fortune"),
        ),
        benefit = "Prerequisite: Hero’s Fortune . Whenever you gain a level, you gain 2 hero points instead of 1. Whenever you gain a level, you gain 1 hero point. See Hero Points for full details.",
    )
    val bloodletting = FeatDef(
        id = "general_bloodletting",
        name = "Bloodletting",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Worship an evil god. Whenever you threaten a creature with a critical hit with a piercing or slashing weapon (regardless of whether you confirm the critical hit or not), you cause that creature to bleed , making it take 1 point of bleed damage at the beginning of each round thereafter. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : When you confirm a critical hit with a piercing or slashing weapon, you can spend up to 2 stamina points to increase the bleed damage dealt by Bloodletting by 1 per stamina point spent.",
    )
    val blusteringBluff = FeatDef(
        id = "general_blustering_bluff",
        name = "Blustering Bluff",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("intimidate", 1),
        ),
        benefit = "Prerequisite: Cha 13, Bluff 1 rank, Intimidate 1 rank. When using Bluff to fool a foe, you can bully that person to reduce the penalty for telling an unlikely or far-fetched lie by 5. If you do so and your check would not have succeeded otherwise, after 1d6×10 minutes, the person you fooled realizes you bullied him into believing a lie, treats you as unfriendly, and might report you or take other actions against you. The penalty for telling unlikely lies is –5, and the penalty for telling far-fetched lies is –10.",
    )
    val bolsterJinx = FeatDef(
        id = "general_bolster_jinx",
        name = "Bolster Jinx",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("great_fortitude"),
            Prerequisite.HasFeat("iron_will"),
            Prerequisite.HasFeat("lightning_reflexes"),
        ),
        benefit = "Prerequisite: Great Fortitude , Iron Will , or Lightning Reflexes ; Halfling Jinx alternate racial trait . A jinxed target’s penalty on Fortitude , Reflex , or Will saves increases by 2 if you have the Great Fortitude , Lightning Reflexes , or Iron Will feat, respectively. If you have more than one of these feats, the additional penalties apply to all of the corresponding saves.",
    )
    val bolsteredResilience = FeatDef(
        id = "general_bolstered_resilience",
        name = "Bolstered Resilience",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Damage reduction. As an immediate action , you can double your DR against a single attack, to a maximum of DR 20. The type of the DR remains unchanged. If the attack you are guarding against is not successful, the increased damage reduction persists until you are hit with an attack or until the start of your next turn, whichever happens first. At the start of your next turn, you become fatigued . You cannot use this feat while you are fatigued .",
    )
    val bondedMindTeamwork = FeatDef(
        id = "general_bonded_mind_teamwork",
        name = "Bonded Mind",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "As long as you can see each other, you and an ally who also has this feat can trade nonverbal messages. These function as the message spell, except that you don’t need to whisper or point, and you cannot be overheard.",
    )
    val bookishRogue = FeatDef(
        id = "general_bookish_rogue",
        name = "Bookish Rogue",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Minor magic rogue talent . By studying a spellbook for 10 minutes, you can change one spell you are able to cast using your minor magic or major magic rogue talent to one sorcerer/wizard spell of the same level contained in the spellbook. This change is permanent until you take the time to change it via this feat again.",
    )
    val boonCompanion = FeatDef(
        id = "general_boon_companion",
        name = "Boon Companion",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Animal companion class feature or familiar class feature. The abilities of your animal companion or familiar are calculated as though your class were 4 levels higher, to a maximum effective druid level equal to your character level. If you have more than one animal companion or familiar , choose one to receive this benefit. If you dismiss or lose an animal companion or familiar that has received this benefit, you can apply this feat to the replacement creature. You can select this feat more than once. The effects do not stack. Each time you take the feat, it applies to a different animal companion or familiar .",
    )
    val brandedForRetribution = FeatDef(
        id = "general_branded_for_retribution",
        name = "Branded for Retribution",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
        ),
        benefit = "Prerequisite: Bane class feature. As a standard action , expend 3 rounds of your bane class feature and make a melee touch attack with the weapon affected by bane . If you hit, your target takes no damage but is branded until the start of your next turn. While this brand remains, your allies’ weapons are considered to have the bane ability with which your weapon is imbued when they attack the branded creature.",
    )
    val braveryInAction = FeatDef(
        id = "general_bravery_in_action",
        name = "Bravery in Action",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bravery class feature, worshiper of a god of luck or drink. You can add the bonus from bravery to your initiative checks.",
    )
    val breadthOfExperience = FeatDef(
        id = "general_breadth_of_experience",
        name = "Breadth of Experience",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Dwarf , elf , or gnome ; 100+ years old. You get a +2 bonus on all Knowledge and Profession skill checks, and can make checks with those skills untrained.",
    )
    val brilliantPlanner = FeatDef(
        id = "general_brilliant_planner",
        name = "Brilliant Planner",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Int 13, character level 5th. You can prepare for future contingencies without defining what those preparations are until they are relevant. As a part of this preparation, while in a settlement for at least 24 hours, you can take 8 hours and spend up to 50 gp per character level, which becomes your brilliant plan fund. While you have a brilliant plan pending, you are always treated as carrying 20 additional pounds of weight, even before you define your brilliant plan.",
    )
    val brilliantSpellPreparation = FeatDef(
        id = "general_brilliant_spell_preparation",
        name = "Brilliant Spell Preparation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13, ability to prepare 3rd-level spells. Select one class for which you prepare spells of 3rd level or higher. Once you select a class, it can’t be changed. When you prepare spells for that class, you can leave one spell slot open as a special slot. The slot must be at least 2 levels lower than the highest-level spell you can cast. You can then prepare a spell in this special open slot as a standard action instead of it taking 15 minutes.",
    )
    val bullyBreed = FeatDef(
        id = "general_bully_breed",
        name = "Bully Breed",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 4),
            Prerequisite.HasSkillRanks("intimidate", 4),
        ),
        benefit = "Prerequisite: Handle Animal 4 ranks, Intimidate 4 ranks, animal companion or mount class feature. Your animal companion or mount gains Intimidate as a class skill. It can attempt to demoralize an opponent using the Intimidate skill as a move action on the same round that it damages an opponent with a natural attack . Your animal companion can select the Dazzling Display and Shatter Defenses feats if it meets the prerequisites. This feat does not allow your animal companion to use Intimidate to make a target friendly or gain their assistance. Animal companions and mounts with an Intelligence score of 2 or less must select feats from a limited list.",
    )
    val burnBurnBurnGoblin = FeatDef(
        id = "general_burn_burn_burn_goblin",
        name = "Burn! Burn! Burn!",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("disable_device", 1),
        ),
        benefit = "Prerequisite: Goblin , Disable Device 1 rank. You deal an extra 1d4 points of fire damage when you attack with fire from a non-magical or alchemical source (such as with torches or alchemical fire) and gain a +4 competence bonus on Reflex saving throws made to avoid catching on fire or putting yourself out when on fire. Additional damage caused by this feat does not apply to magical attacks or to splash damage.",
    )
    val burningAmplification = FeatDef(
        id = "general_burning_amplification",
        name = "Burning Amplification",
        types = setOf(FeatType.GENERAL),
        benefit = "Whenever you cast a spell with the fire descriptor , you can take a –1 penalty on the spells’ attack rolls and reduce the spell’s saving throw DC by 1 to cause any target that is dealt fire damage to catch on fire . The targets do not take burning damage for catching on fire until their next turn, and each target can attempt a Reflex saving throw to put out the fire before being damaged each round. Rather than the normal DC 15 Reflex saving throw to put the fire out, the target must succeed at a Reflex saving throw with a DC equal 10 + the spell’s level + the modifier of your spellcasting ability score). You must choose to use this feat before making an attack roll or before your targets attempt their saving throws. This feat has no effect on spells that neither allow a saving throw nor require an attack roll .",
    )
    val butterflySStingCritical = FeatDef(
        id = "general_butterfly_s_sting_critical",
        name = "Butterfly’s Sting",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Combat Expertise , worship of the associated deity. When you confirm a critical hit against a creature, you can choose to forgo the effect of the critical hit and grant a critical hit to the next ally who hits the creature with a melee attack before the start of your next turn. Your attack only deals normal damage, and the next ally automatically confirms the hit as a critical. Source PPC:WMH If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : When you confirm a critical hit , you can spend 10 stamina points to use Butterfly’s Sting without forgoing your own critical hit .",
    )
    val calculatingMind = FeatDef(
        id = "general_calculating_mind",
        name = "Calculating Mind",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_sacred_geometry"),
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Sacred Geometry , Knowledge (engineering) 5 ranks. Anytime you use the Sacred Geometry feat, you can use d8s instead of d6s when rolling your dice pool.",
    )
    val callTruce = FeatDef(
        id = "general_call_truce",
        name = "Call Truce",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
            Prerequisite.HasFeat("persuasive"),
            Prerequisite.HasSkillRanks("diplomacy", 5),
        ),
        benefit = "Prerequisite: Cha 15, Persuasive , Diplomacy 5 ranks. While in combat, as a 1-round action (as if it were a spell with a 1-round casting time , you can call for a truce with any creatures that have an Intelligence score of 4 or greater and can understand you. When doing so, you can’t be wielding a weapon or threatening implement, such as a charged spell, wand , or anything else the creatures you are entreating might consider threatening. You must also be in plain sight of most the creatures you are entreating. If the parley would inherently result in the opponents surrendering or losing, if the opponents are mind-controlled or fanatics, or if there are other appropriate circumstances at the GM’s discretion, you might not be able to use this feat. For instance, if the opponents’ main advantage over your group comes from a short-duration spell that would end during a parley (see Calling for a Cease-Fire), you cannot use this feat. Circumstances could potentially increase the check’s DC by 5, 10, or even up to 20.",
    )
    val camouflagedTrap = FeatDef(
        id = "general_camouflaged_trap",
        name = "Camouflaged Trap",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 4),
            Prerequisite.HasSkillRanks("survival", 4),
        ),
        benefit = "Prerequisite: Craft (traps) 4 ranks, Survival 4 ranks. When you craft and set a trap in a wilderness environment, you increase the DC of the Perception check required to find it by 5.",
    )
    val carefulFlyer = FeatDef(
        id = "general_careful_flyer",
        name = "Careful Flyer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("acrobatic"),
            Prerequisite.HasSkillRanks("fly", 5),
        ),
        benefit = "Prerequisite: Acrobatic , Fly 5 ranks. As long as you take a move action to fly, even when moving less than half your speed, you do not need to succeed at a Fly check to continue flying. When moving less than half your speed in a round, you also gain a +2 bonus on Acrobatics checks to avoid attacks of opportunity and a +2 bonus to your AC against attacks of opportunity you provoke because of movement. You must succeed at a Fly check to continue flying unless you move at least half your speed.",
    )
    val carefulReader = FeatDef(
        id = "general_careful_reader",
        name = "Careful Reader",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("linguistics", 3),
            Prerequisite.HasSkillRanks("spellcraft", 3),
        ),
        benefit = "Prerequisite: Linguistics 3 ranks, Spellcraft 3 ranks. You gain a +4 bonus on saving throws against written magical effects, including explosive runes , glyph of warding , illusory script , symbol of death , and similar magic, as well as against any form of curse, madness, possession, or similar effect—magical or not—that might occur from reading a book, inscription, scroll , or any other form of writing.",
    )
    val carefulSneak = FeatDef(
        id = "general_careful_sneak",
        name = "Careful Sneak",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasSkillRanks("stealth", 3),
        ),
        benefit = "Prerequisite: Dex 13, Stealth 3 ranks. You do not apply the armor check penalty for light and medium armor on Stealth skill checks as long as you move half your speed or less. You still cannot run or charge while using Stealth in this way.",
    )
    val carefulSpeakerLocal = FeatDef(
        id = "general_careful_speaker_local",
        name = "Careful Speaker",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Wisdom 13. You gain a +2 bonus on all Bluff checks made to fool someone or pass secret messages (but not to feint in combat), and a +2 bonus on all Will saves against attempts to scry upon you or read your mind.",
    )
    val cartogramancer = FeatDef(
        id = "general_cartogramancer",
        name = "Cartogramancer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_geography", 10),
        ),
        benefit = "Prerequisite: Knowledge (geography) 10 ranks, ability to cast greater teleport . If you cast greater teleport —or similar teleportation effects that require a reliable description of the location—but do not have a reliable description of the destination, you can attempt a DC 25 Knowledge (geography) check prior to casting the spell to gain a reliable description of some location within 100 miles of the destination. If you exceed the DC by 10, you gain a description of some location within 50 miles, and if you succeed the DC by 20, you gain a description of some location within 25 miles. Once you have attempted such a check for a specific location, you cannot attempt it again, and if you attempt to use greater teleport elsewhere in the same general area, the result is the same.",
    )
    val cartwheelDodge = FeatDef(
        id = "general_cartwheel_dodge",
        name = "Cartwheel Dodge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("ranger_evasion"),
            Prerequisite.HasClassFeature("ranger_improved_evasion"),
            Prerequisite.HasSkillRanks("acrobatics", 12),
        ),
        benefit = "Prerequisite: Evasion class feature, improved evasion class feature, acrobatics 12 ranks. When you successfully use improved evasion to avoid taking damage, you can move up to half your speed as an immediate action . This movement provokes attacks of opportunity as normal.",
    )
    val catSFall = FeatDef(
        id = "general_cat_s_fall",
        name = "Cat’s Fall",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasSkillRanks("acrobatics", 1),
        ),
        benefit = "Prerequisite: Dex 13, Acrobatics 1 rank. When you succeed at a DC 15 Acrobatics skill check to soften a fall, you ignore the first 20 feet of that fall and convert the damage from the next 10 feet of the fall to nonlethal damage . You land on your feet as long as you take less than 20 points of damage from the fall. A successful DC 15 Acrobatics check allows you to ignore the first 10 feet fallen, and you fall prone if you take any falling damage.",
    )
    val causticSlurGeneral = FeatDef(
        id = "general_caustic_slur_general",
        name = "Caustic Slur",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, favored enemy class feature, gnome . As a standard action , you can make a Bluff check against one sort of favored enemy . Any creature of that type within 60 feet of you must make a Will saving throw or become angered. If an affected creature attacks you, it’s treated as if it were using Power Attack (taking a penalty on attack rolls but gaining a bonus on damage rolls). If the creature already has the power attack feat, the attack penalty increases by 1 and the damage bonus increases by 2. These modifiers end when combat ends. This ability does not work on creatures that cannot understand you, though sometimes a simple gesture is sufficient for an intelligent opponent to catch your gist regardless of any language barrier.",
    )
    val cecaeliaFocusTattoo = FeatDef(
        id = "general_cecaelia_focus_tattoo",
        name = "Cecaelia Focus Tattoo",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Cecaelia . Select one of the cecaelia focus tattoos below; you gain its benefits while it is active. While you can have any number of focus tattoos, only one can be active at a time. You activate a focus tattoo by concentrating on its importance to you for 1 hour without interruption. Once a focus tattoo is active, it remains so until you activate a new tattoo.",
    )
    val celestialObedience = FeatDef(
        id = "general_celestial_obedience",
        name = "Celestial Obedience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
        ),
        benefit = "Prerequisite: Knowledge (planes) 3 ranks, must worship an empyreal lord. Each empyreal lord requires a different obedience, but all obediences take only 1 hour to perform. Once you’ve performed the obedience, you gain the benefit of a special ability or resistance as indicated in the “Obedience” entry for the empyreal lord.",
    )
    val chakraAdept = FeatDef(
        id = "general_chakra_adept",
        name = "Chakra Adept",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_chakra_initiate"),
        ),
        benefit = "Prerequisite: Chakra Initiate , ability to awaken the heart chakra. Your pool of serpent-fire ki increases to 4 points. When you maintain your chakras as a swift action without opening a new chakra, you can choose to attempt either the Fortitude save or the Will save instead of both.",
    )
    val chakraInitiate = FeatDef(
        id = "general_chakra_initiate",
        name = "Chakra Initiate",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to awaken the root chakra. You gain a pool that holds 3 points of serpentfire ki , which you can use only to open or maintain chakras.",
    )
    val chakraMandala = FeatDef(
        id = "general_chakra_mandala",
        name = "Chakra Mandala",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_ki_pool"),
        ),
        benefit = "Prerequisite: Ki pool class feature. If you fail the Fortitude saving throw to maintain your awakened chakras, you take only half the normal damage.",
    )
    val chakraMaster = FeatDef(
        id = "general_chakra_master",
        name = "Chakra Master",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_chakra_adept"),
            Prerequisite.HasFeat("general_chakra_initiate"),
        ),
        benefit = "Prerequisite: Chakra Adept , Chakra Initiate , ability to awaken the crown chakra. Your pool of serpent-fire ki increases to 5 points. You can spend 3 ki points instead of 1 when you open or maintain a chakra to gain the benefits of two chakras instead of one in that round. If you are opening or maintaining your crown chakra, this stacks with the crown chakra’s special power, allowing you to gain the benefits of three chakras in a round.",
    )
    val channelDeificEssence = FeatDef(
        id = "general_channel_deific_essence",
        name = "Channel Deific Essence",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_alignment_channel"),
            Prerequisite.HasClassFeature("inquisitor_domain"),
        ),
        benefit = "Prerequisite: Alignment Channel , channel energy 5d6, domain class feature, same alignment as patron deity. As a standard action , you can expend a use of channel energy to select a domain you have. You gain the ability associated with that domain from the invoke deity spell for a number of rounds equal to your number of channel energy dice. While this ability is active, taking actions directly opposed to your deity’s teachings or alignment causes you to take the penalties listed in invoke deity and ends this effect. You can gain only one ability from this feat at a time, and its effects do not stack with invoke deity.",
    )
    val channelRay = FeatDef(
        id = "general_channel_ray",
        name = "Channel Ray",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Channel energy class feature. When you channel energy , you can project a ray from your holy symbol instead of creating a burst. You must succeed at a ranged touch attack to hit an unwilling target; your target is then affected by the channeled energy as normal and receives a saving throw. You need not make an attack roll to affect a willing creature with the ray. The ray has a range of 30 feet per channel energy die, and its save DC is increased by 2.",
    )
    val channelSpirit = FeatDef(
        id = "general_channel_spirit",
        name = "Channel Spirit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("general_spirit_ridden"), Prerequisite.HasClassFeature("shaman_spirit"))),
        ),
        benefit = "Prerequisite: Spirit Ridden or spirit class feature. Select one of the spirit legends available to a medium . You can trade control of your body to a spirit of this type for power. You must perform a seance, taking 1 hour and requiring your concentration . At the end of the seance, you invite a spirit of the chosen type to inhabit your body. You do not require an appropriate location to channel the spirit. You gain the benefits of the spirit’s spirit bonus and seance boon, but no spirit powers. Your spirit bonus is +1, or equal to your spirit bonus from any medium class levels you have (whichever is higher). You don’t select a taboo and the spirit gains no influence over you. You can continue to gain the benefits of the spiritual possession for up to 1 hour per character level you have. At the end of the duration, the spirit takes over your body, and you become an NPC under the GM’s control for a duration equal to the amount of time the spirit possessed you. You can end the duration prematurely as a free action , but the spirit still takes over your body. If you have the spirit class feature, you can’t use this feat and act as a vessel for a second spirit simultaneously, but you gain spirit powers as normal for your medium level. You can gain this feat multiple times. Its effects do not stack. Each time you take this feat, you gain a new spirit you can channel.",
    )
    val channeledBlessing = FeatDef(
        id = "general_channeled_blessing",
        name = "Channeled Blessing",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("warpriest_blessings"),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Blessings class feature, channel energy class feature. When you channel energy to heal, you can instead deliver a warpriest’s blessing to a single willing creature (including yourself ) in the area that otherwise would have been healed by your channeled energy. The blessing must be one that requires a standard action and affects one or more creatures. If the blessing would normally affect multiple targets, you affect only a single target. The target receives the blessing in place of the healing and any other effects of the channeled energy. (This application doesn’t count toward your uses of blessings per day.)",
    )
    val channeledRevival = FeatDef(
        id = "general_channeled_revival",
        name = "Channeled Revival",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Channel energy 6d6 (positive energy). As a full-round action that provokes attacks of opportunity , you can expend three uses of your channel energy class feature to restore a dead creature to life as if you had cast the breath of life spell.",
    )
    val channeledShieldWall = FeatDef(
        id = "general_channeled_shield_wall",
        name = "Channeled Shield Wall",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Channel energy 3d6, proficiency with a shield. As a swift action , you can spend a use of your channel energy to grant yourself a +2 deflection bonus while using a shield. This bonus lasts 1 minute per cleric level or effective cleric level. While you benefit from this bonus, allies with shields also gain a +2 deflection bonus while they are adjacent to you.",
    )
    val channelingScourge = FeatDef(
        id = "general_channeling_scourge",
        name = "Channeling Scourge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
            Prerequisite.HasClassLevel("inquisitor", 1),
        ),
        benefit = "Prerequisite: Channel energy class feature, inquisitor level 1st. When you use channel energy to deal damage, your inquisitor levels count as cleric levels for determining the number of damage dice and the saving throw DC.",
    )
    val channelingVariance = FeatDef(
        id = "general_channeling_variance",
        name = "Channeling Variance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_domain"),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Domain class feature, channel energy class feature, must worship and receive spells from a deity. Choose one variant channeling ability. The chosen ability must match one of your deity’s domains, subdomains, or areas of concern. Three times per day when you channel energy , you can apply the modifications of the chosen variant channeling ability to your channeled energy, including reductions to the damage dealt or healing performed by your channeled energy. This feat can be selected twice. The second time you do, you can use Channeling Variance whenever you channel energy instead of just three times per day.",
    )
    val charmingPerformance = FeatDef(
        id = "general_charming_performance",
        name = "Charming Performance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("perform", 1),
        ),
        benefit = "Prerequisite: Cha 13, Perform (any) 1 rank, bardic performance or raging song. You can use Perform , rather than Diplomacy , to improve an NPC’s starting attitude toward you.",
    )
    val charnelSoldiers = FeatDef(
        id = "general_charnel_soldiers",
        name = "Charnel Soldiers",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Any teamwork feat , ability to control or create undead. When you create undead, they gain one teamwork feat you know as a bonus feat, though they gain its benefits only when cooperating with you or with other undead that you have created. If you control undead with the Command Undead feat or a spell like command undead , they likewise gain one teamwork feat you know as a bonus feat as long as they remain under your control. Intelligent undead gain no benefit from this feat.",
    )
    val childOfTwoFates = FeatDef(
        id = "general_child_of_two_fates",
        name = "Child of Two Fates",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_local", 5),
        ),
        benefit = "Prerequisite: Knowledge (local) 5 ranks, half-elf . Once per day, you can select a teamwork feat that a human or elf ally within 30 feet possesses. You can ignore any race, ethnicity, or racial trait prerequisites, but you must still meet any other prerequisites for that feat to gain this benefit. You’re treated as if you possess that feat for up to 1 minute, as long as you stay within 30 feet of the ally whose teamwork feat you have chosen to emulate.",
    )
    val childlike = FeatDef(
        id = "general_childlike",
        name = "Childlike",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, halfling . You can take 10 on Bluff checks to convince others you are telling the truth, so long as your story makes you appear innocent. You gain a +2 bonus on Disguise skill checks to pose as a human child, and ignore the check penalties for disguising yourself as a different race and age category while doing so.",
    )
    val chillingAmplification = FeatDef(
        id = "general_chilling_amplification",
        name = "Chilling Amplification",
        types = setOf(FeatType.GENERAL),
        benefit = "Whenever you cast a spell with the cold descriptor , you can take a –1 penalty on attack rolls made with the spell and reduce the spell saving throw’s DC by 1 to cause any target that is dealt cold damage by the spell to have its movement speed reduced by 5 feet and become unable to take 5-foot steps. This effect lasts for 1 round + 1 round per 3 spell levels of the spell. You must choose to use this feat before making an attack roll or before your targets attempt their saving throws. This feat has no effect on spells that neither allow a saving throw nor require an attack roll .",
    )
    val citySprinter = FeatDef(
        id = "general_city_sprinter",
        name = "City Sprinter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_street_smarts"),
        ),
        benefit = "Prerequisite: Street Smarts . You do not treat crowds as difficult terrain. You also gain an additional +2 bonus on Acrobatics checks to move along rooftops and on slippery sections of city streets and sewers.",
    )
    val clarityOfPain = FeatDef(
        id = "general_clarity_of_pain",
        name = "Clarity of Pain",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("improved_iron_will"),
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Con 13, Improved Iron Will , Iron Will . Three times per day, as an immediate action when you fail a saving throw against a charm or compulsion effect, you can inflict 1d6 points of slashing, piercing, or bludgeoning damage to yourself in order to reroll that saving throw. You can’t reroll the saving throw if you negate the damage, such as by having damage reduction greater than or equal to the damage you dealt to yourself; instead, you spend the immediate action and daily use of this feat but gain no benefit. You must take the result of the second roll, even if it is worse.",
    )
    val cleansingBurst = FeatDef(
        id = "general_cleansing_burst",
        name = "Cleansing Burst",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_channel_positive_energy"),
        ),
        benefit = "Prerequisite: Able to cast remove disease or the ability to cure disease with a mercy, channel positive energy class feature. When you channel positive energy to harm or turn undead creatures, any undead creatures in the area lose the ability to cause disease with their melee and ranged attacks for 1d4+1 rounds. If an undead creature successfully saves against your channeled energy, this duration is reduced to 1 round for that creature. Immunity to positive energy negates this ability.",
    )
    val cloudStep = FeatDef(
        id = "general_cloud_step",
        name = "Cloud Step",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_spider_step"),
            Prerequisite.HasClassLevel("monk", 12),
        ),
        benefit = "Prerequisite: Spider Step , monk level 12th. As a move action , you can air walk (as the spell) up to half your slow fall distance, maximum 50 feet. You must reach a solid, level surface by the end of your turn or you will fall.",
    )
    val combatAdvice = FeatDef(
        id = "general_combat_advice",
        name = "Combat Advice",
        types = setOf(FeatType.GENERAL),
        benefit = "As a move action , you can offer useful advice to an ally engaged in combat at just the right moment. Designate an enemy; your ally gains a +2 competence bonus on her next attack roll against that enemy. For your ally to benefit from this feat, you must be able to clearly see your ally and the designated enemy, and your ally must be able to hear you.",
    )
    val combatDistractionGoblin = FeatDef(
        id = "general_combat_distraction_goblin",
        name = "Combat Distraction",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 1),
            Prerequisite.HasSkillRanks("escape_artist", 1),
        ),
        benefit = "Prerequisite: Goblin , Acrobatics 1 rank, Escape Artist 1 rank. As a full-round action , you can choose to do something that seems to serve no useful purpose. Example actions could include laughing at another creature’s misfortune, rooting in your pockets for a snack, bending over to pick up what looks like a weird bug, or trying to fly into the air by flapping your arms like a sea gull. Although you’re acting like a lunatic, your unpredictable actions are distracting. Any creature other than a goblin within 5 feet of you takes a –2 penalty on Perception checks and concentration checks for as long as you continue to be a distraction and remain in range. This penalty stacks with other goblins performing combat distractions, as long as you’re both adjacent to the distracted target.",
    )
    val commandAnimals = FeatDef(
        id = "general_command_animals",
        name = "Command Animals",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Animal domain , channel energy class feature. As a standard action , you can use one of your daily uses of channel energy in an attempt to control animals within 30 feet. Animals can attempt a Will save (DC = 10 + half your class level + your Charisma modifier) to negate the effect. Animals that fail their saves fall under your control, obeying your commands to the best of their ability as if under the effects of a charm monster spell with a caster level equal to your class level. An affected animal can attempt a new saving throw each day to escape this effect. You can control any number of animals , so long as their total Hit Dice do not exceed your class level. If you use channel energy in this way, it has no other effect (it does not heal or harm nearby creatures). If an affected animal is controlled by or a companion of another creature, you must attempt an opposed Charisma check whenever your orders conflict.",
    )
    val commandPlants = FeatDef(
        id = "general_command_plants",
        name = "Command Plants",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Channel energy class feature, Plant domain . As a standard action , you can use one of your daily uses of channel energy to command plants within 30 feet of you. Plants can attempt a Will save (DC = 10 + half your class level + your Charisma modifier) to negate the effect. This functions as the command plants spell with a caster level equal to your class level. Each affected plant can attempt a new saving throw each day to escape this effect. You can control any number of plants, so long as their total Hit Dice do not exceed your class level. If you use channel energy in this way, it has no other effect (it does not heal or harm nearby creatures). If an affected plant creature is controlled by or a companion of another creature, you must attempt an opposed Charisma check whenever your orders conflict.",
    )
    val companionFigurine = FeatDef(
        id = "general_companion_figurine",
        name = "Companion Figurine",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 1),
        ),
        benefit = "Prerequisite: Handle Animal 1 rank, own a figurine of wondrous power . You may select the creature summoned by your figurine of wondrous power as an animal companion or familiar, or as appropriate. The figurine has the standard abilities of a familiar or animal companion of its type, plus additional abilities related to its figurine type (see below). The main advantage of this is that if your familiar or companion is killed in creature form, it merely reverts to statue form and can be used again later.",
    )
    val compellingHarmoniesTeamwork = FeatDef(
        id = "general_compelling_harmonies_teamwork",
        name = "Compelling Harmonies",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_basic_harmony_teamwork"),
            Prerequisite.HasSkillRanks("perform", 10),
        ),
        benefit = "Prerequisite: Basic Harmony , Perform (keyboard, percussion, sing, string, or wind) 10 ranks, bardic performance or raging song. As a standard action , you may expend one round of bardic performance to boost the effectiveness of the bardic performance of an ally within 60 feet who also has this feat. Until the beginning of your next turn, if that ally uses a bardic performance that allows a saving throw, increase that saving throw DC by 2.",
    )
    val concealScent = FeatDef(
        id = "general_conceal_scent",
        name = "Conceal Scent",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("stealth", 1),
            Prerequisite.HasSkillRanks("survival", 1),
        ),
        benefit = "Prerequisite: Stealth 1 rank, Survival 1 rank. Creatures cannot use the scent ability to track you (though they can still track you through standard means such as footprints). Creatures with scent can detect your presence by smell at half the normal distance, but cannot pinpoint your location with scent .",
    )
    val concealSpell = FeatDef(
        id = "general_conceal_spell",
        name = "Conceal Spell",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("disguise", 1),
            Prerequisite.HasSkillRanks("sleight_of_hand", 1),
        ),
        benefit = "Prerequisite: Deceitful , Bluff 1 rank, Disguise 1 rank, Sleight of Hand 1 rank. When you cast a spell or use a spell-like ability , you can attempt to conceal verbal and somatic components among other speech and gestures, and to conceal the manifestation of casting the spell, so others don’t realize you’re casting a spell or using a spell-like ability until it is too late. The attempt to hide the spell slows your casting slightly, such that spells that normally take a standard action to cast now take a full-round action , and spells that normally take longer than a standard action take twice as long. (Swift action spells still take a swift action .) To discover your ruse, a creature must succeed at a Perception , Sense Motive , or Spellcraft check (the creature receives an automatic check with whichever of those skills has the highest bonus) against a DC equal to 15 + your number of ranks in Bluff or Disguise (whichever is higher) + your Charisma modifier; the creature gains a bonus on its check equal to the level of the spell or spell-like ability you are concealing.",
    )
    val confabulist = FeatDef(
        id = "general_confabulist",
        name = "Confabulist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 9),
            Prerequisite.HasSkillRanks("sense_motive", 9),
        ),
        benefit = "Prerequisite: Bluff 9 ranks, Sense Motive 9 ranks. When you fail to deceive someone with a Bluff check, you can immediately attempt another version of the same basic deception against that creature at a –5 penalty by downplaying the failed Bluff and quickly moving on to another one. You cannot use this ability if the first Bluff was so egregious that further checks would have been impossible (as per the Bluff skill). If you fail the second attempt, you cannot retry the Bluff check and all further attempts to perpetrate that particular deception are impossible. When you fail a Bluff check against a creature, that creature is innately suspicious. You take a –10 penalty on future attempts to deceive that creature, or at the GM’s discretion, such attempts may be impossible.",
    )
    val contingentChanneling = FeatDef(
        id = "general_contingent_channeling",
        name = "Contingent Channeling",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("selective_channeling"),
        ),
        benefit = "Prerequisite: True healer class feature, Selective Channeling . You can use a standard action to touch an ally and expend one of your daily uses of channel energy to create a repository of positive energy within that ally. This repository contains the same number and type of dice as normal for your channel energy feature, and it lasts for 1 minute. An ally who has such a repository can use an immediate action to roll the repository’s dice and regain a number of hit points equal to the result. If an ally who has such a repository is reduced to negative hit points , the repository triggers, allowing the ally to heal without using an action.",
    )
    val conviction = FeatDef(
        id = "general_conviction",
        name = "Conviction",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13 When you present to a vampire a holy symbol or other object it is averse to, the DC for the creature to overcome such an aversion increases by 2.",
    )
    val cooperativeCounterspellingTeamwork = FeatDef(
        id = "general_cooperative_counterspelling_teamwork",
        name = "Cooperative Counterspelling",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Spellcraft 5 ranks, racial spell-like ability replicating a spell of 1st level or higher. When you and an ally who also has this feat both ready an action to counterspell , you can counter a spell if you both expend any spell of the same level and school as the spell you wish to counter. If you both attempt to counterspell with dispel magic , you each gain a +2 bonus on your caster level checks. If you have more than one ally readying an action to counterspell, you can select only one of those allies for the purpose of this feat, and that ally must also select you.",
    )
    val cooperativeCrafting = FeatDef(
        id = "general_cooperative_crafting",
        name = "Cooperative Crafting",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: 1 rank in any Craft skill, any item creation feat. You can assist another character in crafting mundane and magical items. You must both possess the relevant Craft skill or item creation feat, but either one of you can fulfill any other prerequisites for crafting the item. You provide a +2 circumstance bonus on any Craft or Spellcraft checks related to making an item, and your assistance doubles the gp value of items that can be crafted each day.",
    )
    val coordinatedBlastTeamwork = FeatDef(
        id = "general_coordinated_blast_teamwork",
        name = "Coordinated Blast",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Spellcraft 5 ranks, any racial spell-like ability . Whenever you use a spell or ability with an area (such as fireball or channel energy ), you can exclude any number of allies who also have this feat from that area of effect.",
    )
    val cosmopolitan = FeatDef(
        id = "general_cosmopolitan",
        name = "Cosmopolitan",
        types = setOf(FeatType.GENERAL),
        benefit = "You can speak and read two additional languages of your choice. In addition, choose two Intelligence -, Wisdom -, or Charisma -based skills. Those skills always count as class skills for you.",
    )
    val counterpointToInspirationTeamwork = FeatDef(
        id = "general_counterpoint_to_inspiration_teamwork",
        name = "Counterpoint to Inspiration",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_basic_harmony_teamwork"),
            Prerequisite.HasFeat("general_compelling_harmonies_teamwork"),
            Prerequisite.HasSkillRanks("perform", 10),
        ),
        benefit = "Prerequisite: Basic Harmony , Compelling Harmonies , Perform (keyboard, percussion, sing, string, or wind) 10 ranks, bardic performance or raging song. When an ally with this feat is within 60 feet and uses a bardic performance or raging song that grants allies a morale bonus or competence bonus , you may perform the same bardic performance or raging song to increase those bonuses by +1. This increase only lasts as long as you and your ally each maintain the same performance, and cannot be extended with effects like Lingering Performance .",
    )
    val covenCaster = FeatDef(
        id = "general_coven_caster",
        name = "Coven Caster",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Changeling . As a standard action , you can attempt a special aid another action (1d20 + your choice of your Intelligence or Charisma modifier; DC 10). If you succeed, you can increase an adjacent spellcaster’s caster level by 1 until the beginning of your next turn. If you also have the coven witch hex, you can apply this bonus to all members of your coven within 30 feet.",
    )
    val coverTracks = FeatDef(
        id = "general_cover_tracks",
        name = "Cover Tracks",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("survival", 3),
        ),
        benefit = "Prerequisite: Survival 3 ranks. You increase the DC of Survival checks to track you by 5 when moving at full speed and by 10 when moving at half speed. You can cover the tracks of a number of allies within 30 feet equal to your Wisdom modifier plus half your character level, increasing the DC to track them by 2 if they are moving at full speed or by 5 if they are moving at half speed. If you have the favored terrain class feature and you are in that terrain, you also add your favored terrain bonus to the DC to track you or your allies.",
    )
    val craftCybernetics = FeatDef(
        id = "general_craft_cybernetics",
        name = "Craft Cybernetics",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_technologist"),
            Prerequisite.HasSkillRanks("heal", 9),
        ),
        benefit = "Prerequisite: Technologist , Heal 9 ranks, Knowledge (engineering) 9 ranks Benefit: You can create cybernetic items . Creating a cybernetic item takes 1 day for every 1,000 gp in the item’s price. To create the object, you must use up raw materials costing half of this total price. You can build cyberware and install it in a creature’s body.",
    )
    val craftPharmaceutical = FeatDef(
        id = "general_craft_pharmaceutical",
        name = "Craft Pharmaceutical",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_technologist"),
            Prerequisite.HasSkillRanks("heal", 9),
            Prerequisite.HasSkillRanks("knowledge_nature", 9),
        ),
        benefit = "Prerequisite: Technologist , Heal 9 ranks, Knowledge (nature) 9 ranks You can create any pharmaceutical or poison . Creating a pharmaceutical takes 2 hours if its base price is 250 gp or less; otherwise, the creation of the pharmaceutical takes 1 day for every 1,000 gp in its price. To create the pharmaceutical or poison , you must use up raw materials costing half of this total price.",
    )
    val craftTechnologicalArmsAndArmor = FeatDef(
        id = "general_craft_technological_arms_and_armor",
        name = "Craft Technological Arms and Armor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_technologist"),
            Prerequisite.HasSkillRanks("craft", 7),
            Prerequisite.HasSkillRanks("knowledge_engineering", 7),
        ),
        benefit = "Prerequisite: Technologist , Craft (mechanical) 7 ranks, Knowledge (engineering) 7 ranks You can create technological weapons or armor. Creating a technological weapon or suit of armor takes 1 day for every 1,000 gp in the item’s price. To create the object, you must use up raw materials costing half of this total price.",
    )
    val craftTechnologicalItem = FeatDef(
        id = "general_craft_technological_item",
        name = "Craft Technological Item",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_technologist"),
            Prerequisite.HasSkillRanks("craft", 5),
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Technologist , Craft (mechanical) 5 ranks, Knowledge (engineering) 5 ranks You can create technological gear. Creating a piece of technological gear takes 1 day for every 1,000 gp in the item’s price. To create the object, you must use up raw materials costing half of this total price.",
    )
    val cranialAdjustment = FeatDef(
        id = "general_cranial_adjustment",
        name = "Cranial Adjustment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("deft_hands"), Prerequisite.HasFeat("general_trepanation"))),
        ),
        benefit = "Prerequisite: Deft Hands or Trepanation . You can perform the hypnotism occult skill unlock even if you can’t use psychic magic. If you can cast psychic spells or have the Psychic Sensitivity feat, you can use hypnotism one additional time per day.",
    )
    val cranialImplantation = FeatDef(
        id = "general_cranial_implantation",
        name = "Cranial Implantation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("self_sufficient"), Prerequisite.HasFeat("general_trepanation"))),
            Prerequisite.HasSkillRanks("heal", 7),
        ),
        benefit = "Prerequisite: Self-Sufficient or Trepanation , Heal 7 ranks. You can perform the phrenology occult skill unlock, though you must use needles or similar sharp implements rather than your fingertips, dealing 1d3 points of damage to the subject. If you can cast psychic spells or have the Psychic Sensitivity feat, you can use phrenology one additional time per day.",
    )
    val createEnhancedFirearm = FeatDef(
        id = "general_create_enhanced_firearm",
        name = "Create Enhanced Firearm",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("craft_magic_arms_and_armor"),
            Prerequisite.AnyOf(listOf(Prerequisite.HasSkillRanks("craft", 1), Prerequisite.HasFeat("general_gunsmithing"))),
        ),
        benefit = "Prerequisite: Craft Magic Arms and Armor ; Craft (weapons) 1 rank or Gunsmithing . When you craft a firearm or magical firearm , you can use reinforced components to make the weapon more reliable. This increases the item’s total construction cost by 10%. The misfire chance of the weapon is reduced by 1. This can never reduce a firearm’s misfire chance by more than 1.",
    )
    val createReliquaryArmsAndShields = FeatDef(
        id = "general_create_reliquary_arms_and_shields",
        name = "Create Reliquary Arms and Shields",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("craft_magic_arms_and_armor"),
        ),
        benefit = "Prerequisite: Craft Magic Arms and Armor , ability to cast consecrate or desecrate . When you craft a magic weapon, magic armor , or magic shield, you may add one casting of consecrate or desecrate as part of the item crafting process. This increases the item’s price by 250 gp.",
    )
    val createSanguineElixir = FeatDef(
        id = "general_create_sanguine_elixir",
        name = "Create Sanguine Elixir",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
            Prerequisite.HasFeat("brew_potion"),
            Prerequisite.HasSkillRanks("craft", 12),
            Prerequisite.HasClassLevel("sorcerer", 3),
        ),
        benefit = "Prerequisite: Cha 15, Brew Potion , Craft (alchemy) 12 ranks, sorcerer level 3rd. Once per day, when you clear your mind to regain spell slots, you can create a sanguine elixir. When you do, pick one of your bloodline powers. You transfer that power into a small potion that any creature can drink to temporarily gain the benefit of your bloodline power. Creating a sanguine elixir takes 1 hour, and requires special oils and distillates worth 100 gp, and when you make the sanguine elixir, you lose access to the bloodline power until the next time you clear your mind to regain spell slots. When a creature drinks a sanguine elixir, it can activate the bloodline power anytime before the end of its next turn, as if it had access to that bloodline power. A creature that drinks the elixir cannot gain the benefit if its character level does not equal or exceed the minimum level of the bloodline power. Any level-dependent effects use the character level of the creature that drinks the sanguine elixir, or your sorcerer level, whichever is lower. Drinking a sanguine elixir is just like drinking a potion . A sanguine elixir is treated as a magic item with your caster level .",
    )
    val criminalReputation = FeatDef(
        id = "general_criminal_reputation",
        name = "Criminal Reputation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("diplomacy", 5),
            Prerequisite.HasSkillRanks("intimidate", 5),
        ),
        benefit = "Prerequisite: Diplomacy 5 ranks, Intimidate 5 ranks. You gain a +2 bonus on Diplomacy and Intimidate checks when interacting with criminals, whether they’re individual thieves and cutpurses or criminal organizations.",
    )
    val crusaderSFlurry = FeatDef(
        id = "general_crusader_s_flurry",
        name = "Crusader’s Flurry",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
            Prerequisite.HasClassFeature("monk_flurry_of_blows"),
        ),
        benefit = "Prerequisite: Channel energy class feature, flurry of blows class feature, Weapon Focus with your deity’s favored melee weapon. You can use your deity’s favored weapon as if it were a monk weapon.",
    )
    val cuttingHumiliation = FeatDef(
        id = "general_cutting_humiliation",
        name = "Cutting Humiliation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("persuasive"),
            Prerequisite.HasSkillRanks("intimidate", 5),
        ),
        benefit = "Prerequisite: Persuasive , Intimidate 5 ranks. When you successfully demoralize a target by using a verbal Intimidate check in a social situation (rather than an Intimidate check you can make via an ability such as Dazzling Display or Enforcer ), you can instead humiliate the target, causing it to take a –2 penalty on Charisma -based skill checks and Charisma ability checks for 1 hour + 1 additional hour for every 5 by which the result of your check exceeds the DC. The target can remove the effect early by taking 10 minutes to compose herself. If you fail this check, any creature who witnessed the failure is immune to your humiliation from this feat for 24 hours.",
    )
    val cypherMagic = FeatDef(
        id = "general_cypher_magic",
        name = "Cypher Magic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 15),
            Prerequisite.HasFeat("scribe_scroll"),
        ),
        benefit = "Prerequisite: Int 15, Scribe Scroll . You cast spells from scrolls at 1 caster level higher than the scroll’s caster level . In addition, you gain a +2 bonus on caster level checks to activate a scroll with a higher caster level than your own.",
    )
    val cypherScript = FeatDef(
        id = "general_cypher_script",
        name = "Cypher Script",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 1),
            Prerequisite.HasSkillRanks("linguistics", 1),
            Prerequisite.HasSkillRanks("spellcraft", 1),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 1 rank, Linguistics 1 rank, Spellcraft 1 rank, spellbook class feature. Any spell you scribe in your spellbook costs half as much as normal and takes up only half the room it normally would (round all fractions up). It takes you only 10 minutes per spell level to scribe a spell into your spellbook (5 minutes for cantrips).",
    )
    val darkAdept = FeatDef(
        id = "general_dark_adept",
        name = "Dark Adept",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(3),
        ),
        benefit = "Prerequisite: Drow, character level 3rd. You gain three new spell-like abilities, each usable once per day. These spell-like abilities are detect magic , feather fall , and levitate . Your caster level for these spell-like abilities equals your total character level.",
    )
    val darknessTrick = FeatDef(
        id = "general_darkness_trick",
        name = "Darkness Trick",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Use Magic Device 5 ranks, ability to cast darkness . When wielding a magic weapon that sheds light or that features a luminescent quality, such as a flaming or brilliant energy weapon, you can deactivate that illumination as a swift action . You can reignite the illumination at any time as a free action . Any intrinsic magic properties that would force the weapon to shed light, such as the extra damage of a flaming weapon, do not function while the illumination is deactivated, and the “significant portion” of a brilliant energy weapon that is normally made of light ceases to exist.",
    )
    val deadlyDealer = FeatDef(
        id = "general_deadly_dealer",
        name = "Deadly Dealer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("arcane_strike"),
            Prerequisite.HasSkillRanks("sleight_of_hand", 5),
        ),
        benefit = "Prerequisite: Arcane Strike , Sleight of Hand 5 ranks. You can throw a card as though it were a dart , with the same damage, range, and other features. You must use the Arcane Strike feat when throwing a card in this way, or else the card lacks the magical force and precision to deal lethal damage. A card is destroyed when thrown in this way.",
    )
    val deadlyTrap = FeatDef(
        id = "general_deadly_trap",
        name = "Deadly Trap",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 8),
            Prerequisite.HasSkillRanks("survival", 8),
        ),
        benefit = "Prerequisite: Craft (traps) 8 ranks, Survival 8 ranks. If you craft a trap that requires an attack roll to hit, you can either increase the threat multiplier of the trap by 1 (×2 becomes ×3, and so on) or grant the trap’s attack a +4 bonus to confirm a critical hit .",
    )
    val deadlyTroupeTeamwork = FeatDef(
        id = "general_deadly_troupe_teamwork",
        name = "Deadly Troupe",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perform", 3),
        ),
        benefit = "Prerequisite: Perform (act) or Perform (dance) 3 ranks, human . When at least one ally who also has this feat is threatening a foe, you gain a +4 circumstance bonus against that foe on Bluff checks to feint , Bluff checks to create a diversion to hide, and Acrobatics checks to move through that foe’s threatened squares. You also gain a +2 circumstance bonus on steal and dirty trick combat maneuver checks made against that foe.",
    )
    val deathSHost = FeatDef(
        id = "general_death_s_host",
        name = "Death’s Host",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( necromancy ). Whenever you are possessed by an undead creature that you do not directly control, you gain a +4 bonus on saving throws against death effects. You don’t fall unconscious at negative hit points , and if you or the undead possessing you is forced to attempt a saving throw to resist ending the possession effect, you or your possessor gains a +4 bonus on the saving throw.",
    )
    val deceptiveExchange = FeatDef(
        id = "general_deceptive_exchange",
        name = "Deceptive Exchange",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("combat_expertise"),
            Prerequisite.HasFeat("improved_feint"),
        ),
        benefit = "Prerequisite: Int 13, Combat Expertise , Improved Feint . If you successfully feint an opponent, you can trick that opponent into accepting a one-handed object you are holding instead of denying that opponent its Dexterity bonus to AC against your next attack. The opponent must have appendages capable of holding the object you offer, and it must have one such appendage free to take the object. An alchemist who has the delayed bomb alchemist discovery can use this feat to hand an enemy a delayed bomb. Such a delayed bomb detonates at the end of the alchemist’s turn. If the bomb is in a creature’s square at the end of the alchemist’s turn, the bomb deals that creature a direct hit.",
    )
    val deepDiver = FeatDef(
        id = "general_deep_diver",
        name = "Deep Diver",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Endurance . You gain a +4 bonus on Acrobatics checks to reduce falling damage when diving into water and on Perception checks in dim light or darkness underwater. When attempting a Swim check to swim downward (at least 45 degrees down from the horizontal), on a successful check you can swim half your speed as a move action , or your speed as a full-round action . If you have a swim speed, it increases by 10 feet when you spend a move action to swim only downward.",
    )
    val deepDrinker = FeatDef(
        id = "general_deep_drinker",
        name = "Deep Drinker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasClassLevel("monk", 11),
        ),
        benefit = "Prerequisite: Con 13, monk level 11, drunken ki class feature. When you gain temporary ki from drunken ki, you gain 2 temporary ki rather than just 1.",
    )
    val deepsight = FeatDef(
        id = "general_deepsight",
        name = "Deepsight",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Darkvision 60 feet. Your darkvision has a range of 120 feet. Darkvision normally extends 60 or 90 feet.",
    )
    val defendingEidolon = FeatDef(
        id = "general_defending_eidolon",
        name = "Defending Eidolon",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Shield ally feature. Whenever you are adjacent to your eidolon, you can choose for the eidolon to take a –1 penalty on melee attack rolls and combat maneuver checks to gain a +1 dodge bonus to your Armor Class . When your eidolon’s base attack bonus reaches +5, and for every +5 thereafter, the penalty increases by –1 and the dodge bonus increases by +1. You must choose to use this feat when your eidolon is making an attack or full-attack action with melee or natural weapons , and its effect lasts until your eidolon’s next turn, or until you are no longer adjacent to the eidolon, whichever occurs first.",
    )
    val deftCatcher = FeatDef(
        id = "general_deft_catcher",
        name = "Deft Catcher",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Skill Focus ( Sleight of Hand ). Whenever you drop or are forced to drop an item you possess (other than by an effect that disarms or steals the item), you can attempt a DC 20 Sleight of Hand check as an immediate action to catch the item before it falls away. If you are targeted by an effect that would disarm or steal an item you’re holding, such as a disarm or steal combat maneuver or the effects of a spell like telekinesis , you can also attempt a Sleight of Hand check as an immediate action to maintain possession of the errant item (DC = 10 + the combat maneuver check result if there was a combat maneuver check, or 20 + the DC of the spell if there was no combat maneuver check). In either case, if you fail the Sleight of Hand check by 10 or more, you fall prone .",
    )
    val deificObedience = FeatDef(
        id = "general_deific_obedience",
        name = "Deific Obedience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 3),
        ),
        benefit = "Prerequisite: Knowledge (religion) 3 ranks, must worship a deity. Each deity requires a different daily obedience, but all obediences take no more than 1 hour per day to perform. Once you’ve performed the obedience, you gain the benefit of a special ability or resistance as indicated in the Obedience entry for the god to whom you performed the obedience.",
    )
    val delayBlast = FeatDef(
        id = "general_delay_blast",
        name = "Delay Blast",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(3),
            Prerequisite.HasClassFeature("kineticist_kinetic_blast"),
        ),
        benefit = "Prerequisite: Base attack bonus +3, kinetic blast class feature. When you use a kinetic blast, you can specify a number of rounds between 1 and 5. When that number of rounds has passed, the kinetic blast takes effect at the beginning of your turn. In the interim, you can take a standard action that provokes attacks of opportunity to cause the blast to take effect earlier than you initially selected. If you delay another blast while you already have a delayed blast pending, the previous delayed blast dissipates harmlessly.",
    )
    val demonicObedience = FeatDef(
        id = "general_demonic_obedience",
        name = "Demonic Obedience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
        ),
        benefit = "Prerequisite: 3 ranks in Knowledge (planes), must worship a demon lord . Each demon lord requires a different obedience, but all obediences take only an hour to perform. Once the obedience has been performed, you gain the benefit of a resistance to some element or attack associated with your demon lord, as indicated in the “Obedience” entry for the demon lord .",
    )
    val denyDeath = FeatDef(
        id = "general_deny_death",
        name = "Deny Death",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Ki pool, Endurance As long as you have 1 ki point in your ki pool, when you fail your Constitution check to stabilize, you do not lose 1 hit point. If you succeed at the check, you can spend 1 ki point to heal 1d6 hit points . If you roll a natural 20 on the check to stabilize, you can spend 1 ki point to heal 2d6 hit points of damage instead.",
    )
    val desertDweller = FeatDef(
        id = "general_desert_dweller",
        name = "Desert Dweller",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain (desert) class feature. You treat hot environments as though they were one step less severe; if you have a similar ability from another feat, such as Torrid Tolerance, the benefits stack and you treat hot conditions as if they were two steps less severe. You need to consume only half the normal amount of water for a creature of your size, and you gain a +4 bonus on Constitution checks to resist the effects of thirst. You also gain a +4 bonus on saving throws and checks to avoid becoming blinded or dazzled by glare or being deceived by a desert mirage.",
    )
    val destroyIdentity = FeatDef(
        id = "general_destroy_identity",
        name = "Destroy Identity",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Critical Focus , base attack bonus +11, worshiper of an evil god. Whenever you score a critical hit against an opponent, the target is so maimed that it takes 2 points of Charisma damage and becomes staggered for 1 round.",
    )
    val destructiveDispel = FeatDef(
        id = "general_destructive_dispel",
        name = "Destructive Dispel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(11),
        ),
        benefit = "Prerequisite: Ability to cast dispel magic or greater dispel magic , caster level 11th. When you successfully make a targeted dispel check against an opponent, that opponent must succeed at a Fortitude save (DC equals the DC of the spell used to dispel) or be stunned until the start of your next turn. If the save succeeds, the opponent is instead sickened until the start of your next turn.",
    )
    val detectExpertise = FeatDef(
        id = "general_detect_expertise",
        name = "Detect Expertise",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13; ability to cast detect chaos , detect evil , detect good , detect law , or detect magic . When you use any of the spells listed in this feat’s prerequisites to detect a creature’s alignment or its magic, you have a chance of detecting what spellcasting expertise it has. After you observe a creature with the detect spell for 3 rounds, it must make a Will save (DC 10 + 1/2 your caster level + your Intelligence modifier). If it fails the saving throw , you learn what bloodlines, domains, hexes, schools, or mysteries (if any) the creature possesses. If the creature makes its save, it is immune to the effects of this feat for 24 hours.",
    )
    val dieForYourMaster = FeatDef(
        id = "general_die_for_your_master",
        name = "Die for Your Master",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Tumor familiar alchemist discovery. If your tumor familiar is attached, and you would be reduced to 0 or fewer hit points by damage in combat (from a weapon or other blow, not a spell or special ability), the familiar throws itself in the way of the attack as an immediate action . If it makes a Reflex saving throw (DC = damage dealt), it takes all the damage from the attack; if it fails, it takes half damage and you take half damage.",
    )
    val dilettante = FeatDef(
        id = "general_dilettante",
        name = "Dilettante",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: 2 ranks each in 5 different Knowledge skills. You gain a +2 bonus on Knowledge checks if you have 1–5 ranks in that skill. This bonus does not stack with Skill Focus. You can make untrained Knowledge checks with DCs up to 15. You may only make untrained Knowledge checks for common knowledge (DC 10 or lower).",
    )
    val dimensionalAgility = FeatDef(
        id = "general_dimensional_agility",
        name = "Dimensional Agility",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to use the abundant step class feature or cast dimension door . After using abundant step or casting dimension door , you can take any actions you still have remaining on your turn. You also gain a +4 bonus on Concentration checks when casting teleportation spells.",
    )
    val dimensionalAssault = FeatDef(
        id = "general_dimensional_assault",
        name = "Dimensional Assault",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_dimensional_agility"),
        ),
        benefit = "Prerequisite: Ability to use the abundant step class feature or cast dimension door , Dimensional Agility . As a full-round action , you use abundant step or cast dimension door as a special charge . Doing so allows you to teleport up to double your current speed (up to the maximum distance allowed by the spell or ability) and to make the attack normally allowed on a charge .",
    )
    val dimensionalDervish = FeatDef(
        id = "general_dimensional_dervish",
        name = "Dimensional Dervish",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_dimensional_agility"),
            Prerequisite.HasFeat("general_dimensional_assault"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Ability to use the abundant step class feature or cast dimension door , Dimensional Agility , Dimensional Assault , base attack bonus +6. You can take a full-attack action, activating abundant step or casting dimension door as a swift action . If you do, you can teleport up to twice your speed (up to the maximum distance allowed by the spell or ability), dividing this teleportation into increments you use before your first attack, between each attack, and after your last attack. You must teleport at least 5 feet each time you teleport. A monk can use additional points from his ki pool to increase his speed before determining the total speed for this teleportation .",
    )
    val dimensionalManeuvers = FeatDef(
        id = "general_dimensional_maneuvers",
        name = "Dimensional Maneuvers",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_dimensional_agility"),
            Prerequisite.HasFeat("general_dimensional_assault"),
            Prerequisite.HasFeat("general_dimensional_dervish"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Ability to use the abundant step class feature or cast dimension door , Dimensional Agility , Dimensional Assault , Dimensional Dervish , base attack bonus +9. While using the Dimensional Dervish feat, you gain a +4 bonus on combat maneuver checks to bull rush , disarm , reposition , or trip an opponent.",
    )
    val dimensionalSavant = FeatDef(
        id = "general_dimensional_savant",
        name = "Dimensional Savant",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_dimensional_agility"),
            Prerequisite.HasFeat("general_dimensional_assault"),
            Prerequisite.HasFeat("general_dimensional_dervish"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Dimensional Agility , Dimensional Assault , Dimensional Dervish , ability to use the abundant step class feature or cast dimension door , base attack bonus +9. While using the Dimensional Dervish feat, you provide flanking from all squares you attack from. Flanking starts from the moment you make an attack until the start of your next turn. You can effectively flank with yourself and with multiple allies when using this feat.",
    )
    val diplomaticRuseTeamwork = FeatDef(
        id = "general_diplomatic_ruse_teamwork",
        name = "Diplomatic Ruse",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("diplomacy", 3),
        ),
        benefit = "Prerequisite: Diplomacy 3 ranks, human . Whenever you’re adjacent to an ally who also has this feat, you can perform a quick, seemingly courteous gesture when you make an initiative check. As part of the gesture, you can perform a single free action , such as dropping an item or entering rage . This feat can be used only when combat breaks out after a conversation, such as from failed negotiations.",
    )
    val disableDweomer = FeatDef(
        id = "general_disable_dweomer",
        name = "Disable Dweomer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("disable_device", 5),
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Disable Device 5 ranks, Use Magic Device 5 ranks, trapfinding . You can use Disable Device to suppress the magic of a non-artifact magic item for 1d4 rounds, after which the item recovers its magical properties. A suppressed item becomes non-magical for the duration of the suppression. Using Disable Device in this way takes 2d4 rounds, with a DC of 15 + the item’s caster level .",
    )
    val disciplinaryDevotee = FeatDef(
        id = "general_disciplinary_devotee",
        name = "Disciplinary Devotee",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("psychic_psychic_discipline"),
        ),
        benefit = "Prerequisite: Psychic discipline class feature. You gain a +1 bonus on caster level checks and concentration checks when casting spells from your psychic discipline, and you gain a +1 insight bonus on saving throws against spells from your discipline.",
    )
    val disconcertingKnowledge = FeatDef(
        id = "general_disconcerting_knowledge",
        name = "Disconcerting Knowledge",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bardic knowledge class ability or Knowledge domain , Knowledge (any two) 3 ranks each. You can use your knowledge to demoralize an enemy. When you use a standard action to Intimidate a creature with a base CR of 2 or greater, you can use a Knowledge skill that could be used to identify the creature’s type in place of Intimidate when attempting to demoralize that creature. The target creature must be intelligent and understand the language that you are using when conveying the disconcerting knowledge.",
    )
    val discordantVoice = FeatDef(
        id = "general_discordant_voice",
        name = "Discordant Voice",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bard_bardic_performance"),
            Prerequisite.HasSkillRanks("perform", 10),
        ),
        benefit = "Prerequisite: Bardic performance class feature, Perform (oratory or sing) 10 ranks. Whenever you are using bardic performance to create a spell-like or supernatural effect, allies within 30 feet of you deal an extra 1d6 points of sonic damage with successful weapon attacks. This damage stacks with other energy damage a weapon might deal. Projectile weapons bestow this extra damage on their ammunition, but the extra damage is dealt only if the projectile hits a target within 30 feet of you.",
    )
    val dislocate = FeatDef(
        id = "general_dislocate",
        name = "Dislocate",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13. As a swift action , you can deal 1d8 points of nonlethal damage to yourself as you pop your joints from their sockets, making yourself more flexible though suffering incredible pain. Any Escape Artist checks you attempt that would normally take 1 minute instead take 1 full-round action . If you have 7 Hit Dice or more, the damage you deal to yourself is decreased to 1d6. If you have 14 Hit Dice or more, you deal no damage to yourself, and any Escape Artist checks you attempt that normally take 1 full round instead take a move action . You can’t gain any benefits from this feat if you are immune to nonlethal damage .",
    )
    val disorientingManeuver = FeatDef(
        id = "general_disorienting_maneuver",
        name = "Disorienting Maneuver",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasSkillRanks("acrobatics", 5),
        ),
        benefit = "Prerequisite: Dodge , Acrobatics 5 ranks. If you successfully use Acrobatics to tumble through an opponent’s space, you gain a +2 circumstance bonus on attack rolls against that opponent until the start of your next turn. If you choose to make a trip attempt against that opponent, you gain a +4 circumstance bonus on your combat maneuver check. This bonus on trip also lasts until the start of your next turn.",
    )
    val dispelSynergy = FeatDef(
        id = "general_dispel_synergy",
        name = "Dispel Synergy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Spellcraft 5 ranks. If you successfully dispel an ongoing magical effect on an opponent, that opponent takes a –2 penalty on saving throws against your spells until the end of your next turn.",
    )
    val dispellingFist = FeatDef(
        id = "general_dispelling_fist",
        name = "Dispelling Fist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_unarmed_strike"),
            Prerequisite.MinBaseAttackBonus(11),
            Prerequisite.MinCasterLevel(7),
        ),
        benefit = "Prerequisite: Improved Unarmed Strike , base attack bonus +11, ability to cast dispel magic , caster level 7th. If you have dispel magic prepared or can cast it spontaneously, you can cast it as a swift action after hitting an opponent with an unarmed strike. Treat this as a targeted dispel against the opponent you hit.",
    )
    val disposableWeapon = FeatDef(
        id = "general_disposable_weapon",
        name = "Disposable Weapon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, proficient with weapon. Whenever you use a melee or thrown weapon with the fragile weapon special quality to score a critical threat against an opponent, you can give your weapon the broken condition to automatically confirm the critical hit .",
    )
    val disruptiveRecall = FeatDef(
        id = "general_disruptive_recall",
        name = "Disruptive Recall",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Spell recall class feature, Spellcraft 5 ranks. When you use a melee attack to successfully disrupt an arcane spellcaster’s spell, you can immediately use your spell recall class feature to regain a magus spell you have already cast. This ability functions as if you had expended a number of points from your arcane pool equal to the level of the spell you disrupted, up to the maximum level spell you can cast.",
    )
    val distantDelivery = FeatDef(
        id = "general_distant_delivery",
        name = "Distant Delivery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Phantom class feature, phantom with the deliver touch spells ability. The distance from you at which your phantom can deliver touch spells increases by 20 feet.",
    )
    val distantJinx = FeatDef(
        id = "general_distant_jinx",
        name = "Distant Jinx",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Halfling Jinx alternate racial trait . The range of your jinx increases by 30 feet. You can gain this feat multiple times. Its effects stack.",
    )
    val distantSpellLink = FeatDef(
        id = "general_distant_spell_link",
        name = "Distant Spell Link",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("enlarge_spell"), Prerequisite.HasFeat("metamagic_reach_spell_metamagic"))),
        ),
        benefit = "Prerequisite: Enlarge Spell or Reach Spell ; animal companion , eidolon , familiar , or other allied creature with the share spells ability. The range of your allied creature’s share spells ability increases to close (25 feet + 5 feet for every 2 levels) as long as you have line of effect to the creature when you cast the shared spell. If your allied creature has the deliver touch spells ability, you can designate your allied creature as the spell’s source when you cast a touch spell as long as you are within close range of it. The creature must still deliver the touch spell at its touch range. You must be adjacent to your familiar to share spells with it or designate touch spells for it to deliver.",
    )
    val diverseObedience = FeatDef(
        id = "general_diverse_obedience",
        name = "Diverse Obedience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_deific_obedience"),
            Prerequisite.HasSkillRanks("knowledge_religion", 5),
        ),
        benefit = "Prerequisite: Deific Obedience , Knowledge (religion) 5 ranks, alignment must match that of your worshiped deity. You are treated as though you had 2 more Hit Dice than you actually do for the purposes of determining what divine boons you gain as a result of performing your deity’s obedience. Diverse Obedience doesn’t allow access to divine boons granted through prestige classes early, as those boons are tied to prestige class levels gained, not overall Hit Dice . If you take levels in a prestige class or archetype that offers accelerated access to a boon, this benefit may be superfluous.",
    )
    val divinationGuide = FeatDef(
        id = "general_divination_guide",
        name = "Divination Guide",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(3),
        ),
        benefit = "Prerequisite: Caster level 3rd, ability to cast augury or divination , must worship a deity. Whenever you cast augury or divination , you receive further guidance from your deity’s agents. You gain a +1 sacred bonus if your worship a good deity or a +1 profane bonus if you worship an evil deity (if you worship a neutral deity the type of bonus is either determined by the type of energy you channel with the channel energy class feature or, if you don’t have that class ability, your choice upon taking this feat) on all saving throws for 1 minute per caster level of the augury or divination spell you cast.",
    )
    val divineCommunion = FeatDef(
        id = "general_divine_communion",
        name = "Divine Communion",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Wisdom 13, alignment must match that of your worshiped deity. Once per day as a swift action , you can ponder whether or not your deity would approve or disapprove of a particular course of action, and whether that action would impact your alignment . The GM decides if the action is one your deity would approve of, and if it is, you gain an insight bonus equal to your Wisdom modifier (minimum of +1) on any d20 roll made in association with that action during this round. For every 3 ranks you have in Knowledge (religion), you can use this ability an additional time per day, to a maximum of 6 times a day.",
    )
    val divineDeception = FeatDef(
        id = "general_divine_deception",
        name = "Divine Deception",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 5),
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Knowledge (religion) 5 ranks, Use Magic Device 5 ranks You gain a +5 bonus on Use Magic Device checks to use divine spell-trigger or spell completion items or to emulate a divine class feature.",
    )
    val divineDefiance = FeatDef(
        id = "general_divine_defiance",
        name = "Divine Defiance",
        types = setOf(FeatType.GENERAL),
        benefit = "You gain a +2 bonus on saving throws against divine spells and the spell-like abilities granted by levels in a divine casting class. In certain circumstances , some outsiders and creatures of other types might have a strong connection to a specific deity they work for as agents and servants. These creatures’ spells and spell-like abilities should likewise be affected by this feat, regardless of the creature’s planar origins or sources of magical power, subject to the GM’s discretion.",
    )
    val divineInterference = FeatDef(
        id = "general_divine_interference",
        name = "Divine Interference",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(10),
        ),
        benefit = "Prerequisite: Divine spellcaster, caster level 10th. As an immediate action , when an enemy within 30 feet hits an ally with an attack, you can sacrifice a prepared divine spell or (if you are a spontaneous caster) an unused spell slot and make the enemy reroll the attack roll . The second attack roll takes a penalty equal to the level of the spell you sacrifice. You must sacrifice a spell of 1st-level or higher to use this ability. Whether or not the second attack is successful, you cannot use this effect on the same creature again for 1 day.",
    )
    val divineProtection = FeatDef(
        id = "general_divine_protection",
        name = "Divine Protection",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("knowledge_religion", 5),
        ),
        benefit = "Prerequisite: Cha 13, Knowledge (religion) 5 ranks. Once per day as an immediate action before rolling a saving throw, you can add your Charisma modifier on that saving throw. As usual, this does not stack if you already apply your Charisma modifier to that saving throw. If you possess the charmed life class feature, you can instead apply Divine Protection’s bonus after rolling the saving throw but before the result is revealed.",
    )
    val divinersDelving = FeatDef(
        id = "general_diviners_delving",
        name = "Diviner’s Delving",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( divination ). You gain a +2 bonus on caster level checks with divinations to overcome spell resistance or effects that impede divination (for example, nondetection ). When using a divination spell that requires concentration , you gain information from the spell 1 round sooner than normal (so you gain information from the first 2 rounds with 1 round of concentration , and information from the third round in the second round of concentration ).",
    )
    val dogKillerHorseHunterGoblin = FeatDef(
        id = "general_dog_killer_horse_hunter_goblin",
        name = "Dog Killer, Horse Hunter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 1),
        ),
        benefit = "Prerequisite: Goblin , Handle Animal 1 rank. You gain a +2 morale bonus on all attack and damage rolls made against dogs and horses (including dog-like and horse-like targets such a nightmares or worgs ). Additionally, you gain a +2 bonus on rolls to confirm critical hits against these foes.",
    )
    val doubleBane = FeatDef(
        id = "general_double_bane",
        name = "Double Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Bane class feature , Two-Weapon Fighting . You can apply your bane to a second weapon you are wielding. While your bane class feature is active, at the start of each of your turns as a free action , you choose whether to apply the ability to one weapon or the other, or both. For each round you apply your bane class feature to two weapons, you expend 2 rounds of that feature.",
    )
    val draconicDefender = FeatDef(
        id = "general_draconic_defender",
        name = "Draconic Defender",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 17),
            Prerequisite.HasFeat("toughness"),
        ),
        benefit = "Prerequisite: Con 17, Toughness You have a knack for placing yourself between your enemies and those they wish to harm.",
    )
    val draconicDiscipline = FeatDef(
        id = "general_draconic_discipline",
        name = "Draconic Discipline",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 17),
        ),
        benefit = "Prerequisite: Wis 17, base Will save +10, any lawful alignment , dragon type If you are affected by a mind-affecting enchantment or necromancy effect and fail your saving throw, you can attempt it again 1 round later at the same DC. You get only this one extra chance to succeed on your saving throw.",
    )
    val dragonbaneAura = FeatDef(
        id = "general_dragonbane_aura",
        name = "Dragonbane Aura",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_aura_of_courage"),
            Prerequisite.MinCasterLevel(8),
        ),
        benefit = "Prerequisite: Aura of courage class feature, caster level 8th. When fighting dragons , your aura of courage expands to a 20-foot-radius emanation, and allies in the aura gain a morale bonus on saving throws against dragon breath equal to your aura of courage’s bonus against fear effects. The aura of courage is a 10-foot-radius emanation, and grants a +4 morale bonus on fear effects.",
    )
    val drunkardSRecovery = FeatDef(
        id = "general_drunkard_s_recovery",
        name = "Drunkard’s Recovery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13. If you are dying and a creature gives you at least a sip of alcohol (a standard action for an adjacent creature), you immediately stabilize .",
    )
    val dualEnhancement = FeatDef(
        id = "general_dual_enhancement",
        name = "Dual Enhancement",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("two_weapon_fighting"),
        ),
        benefit = "Prerequisite: Two-Weapon Fighting ; divine bond (weapon) or sacred weapon class feature. When you use divine bond or sacred weapon to improve your weapon, you can choose to enhance two weapons or both ends of a double weapon. All weapons affected must be in hand or otherwise wielded. Any enhancement bonus you add to one of your weapons gets added to both automatically, but weapon special abilities must be accounted for separately. For example, if you can enhance up to the equivalent of a +2 bonus, you could give both your weapons an additional +1 bonus and apply the keen special weapon ability to one of those weapons.",
    )
    val duckAndCoverTeamwork = FeatDef(
        id = "general_duck_and_cover_teamwork",
        name = "Duck and Cover",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Whenever you are adjacent to an ally who also has this feat, and both of you are required to make a reflex saving throw against a spell or effect, you may take the result of your die roll or that of your ally (your modifiers still apply to the roll, regardless of which result you take). If you take your ally’s result, you are knocked prone (or staggered on your next turn, if you are already prone or cannot be knocked prone ). In addition, you receive a +2 cover bonus to your AC against ranged attacks as long as your ally is wielding a shield.",
    )
    val eagleEyes = FeatDef(
        id = "general_eagle_eyes",
        name = "Eagle Eyes",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13, keen senses racial trait. You ignore up to –5 in penalties due to distance on visual Perception checks, allowing you to see accurately at much greater distances than most.",
    )
    val eagleEyed = FeatDef(
        id = "general_eagle_eyed",
        name = "Eagle-Eyed",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perception", 3),
        ),
        benefit = "Prerequisite: Perception 3 ranks. Your distance modifier to the DC of vision -based Perception checks is decreased to +1 per 50 feet in bright light or normal light, or +1 per 20 feet in dim light. You also gain a +2 circumstance bonus on ranged attacks against targets that are more than 100 feet away.",
    )
    val earthMagic = FeatDef(
        id = "general_earth_magic",
        name = "Earth Magic",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast 1st-level spells, favored terrain class feature. While you’re in your favored terrain , your effective caster level increases by 1 for the purpose of improving spell effects dependent on caster level . This increase in effective caster level doesn’t grant you access to more spells.",
    )
    val echoesOfTheFirstWorldTeamwork = FeatDef(
        id = "general_echoes_of_the_first_world_teamwork",
        name = "Echoes of the First World",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 2),
        ),
        benefit = "Prerequisite: Knowledge (nature) 2 ranks, gnome subtype. While you’re adjacent to an ally who has the gnome subtype and who also has this feat, you gain DR 2/ cold iron , and you count as fey instead of humanoid for the purposes of effects that target creatures by type. You still count as having the gnome subtype, however.",
    )
    val eclipseStrikeTeamwork = FeatDef(
        id = "general_eclipse_strike_teamwork",
        name = "Eclipse Strike",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Tiefling , darkness racial spell-like ability . You can attack with an eclipse strike as a standard action if you and an ally who also has this feat are both flanking the target. You and your ally must both have at least one use of your darkness racial spell-like ability available to make this attack. If your eclipse strike hits, your target is blinded for 1 round. Creatures that have the see in darkness ability are immune to the blindness that is caused by an eclipse strike.",
    )
    val efficientFocusShift = FeatDef(
        id = "general_efficient_focus_shift",
        name = "Efficient Focus Shift",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("occultist", 7),
        ),
        benefit = "Prerequisite: Occultist level 7th. Twice per day when you shift mental focus from one implement to another, you can add the same number of points to the latter implement that you removed from the former. By removing points of mental focus from one implement, you can add the same amount — 1 to another. You can take this feat multiple times. Its effects stack.",
    )
    val effortlessTrickery = FeatDef(
        id = "general_effortless_trickery",
        name = "Effortless Trickery",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Gnome . You can maintain concentration on one spell of the illusion school as a swift action . This has no effect on spells of other schools or on illusion spells with durations that don’t depend on your active concentration . While you may only maintain one spell as a swift action , you may take your move and standard actions to maintain other spells normally, if you wish. Concentrating to maintain a spell is a standard action that does not provoke attacks of opportunity.",
    )
    val eldritchAssault = FeatDef(
        id = "general_eldritch_assault",
        name = "Eldritch Assault",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("improved_initiative"),
        ),
        benefit = "Prerequisite: Blind-Fight , Improved Initiative . Whenever you attack from total concealment provided by a magical source (such as the displacement or invisibility spells), the first attack roll you make each round that is a critical threat is automatically confirmed as a critical hit .",
    )
    val eldritchEye = FeatDef(
        id = "general_eldritch_eye",
        name = "Eldritch Eye",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 4 ranks, ability to cast arcane spells. Once per day as a standard action , you can open an incandescent third eye upon your forehead. The eye can remain open for 1 minute, during which time you cast all divination spells at +1 caster level (as long as you begin casting the spell before the eye closes), gain darkvision 60 feet, and can use detect magic (as the spell of the same name). You gain a +8 bonus on Perception checks to notice invisible creatures while the eye is open as well.",
    )
    val eldritchHeritage = FeatDef(
        id = "general_eldritch_heritage",
        name = "Eldritch Heritage",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinCharacterLevel(3),
        ),
        benefit = "Prerequisite: Cha 13, Skill Focus with the class skill of bloodline selected for this feat (see below), character level 3rd. Select one sorcerer bloodline. You must have Skill focus in the class skill that bloodline grants to a sorcerer at 1st level (for example, Heal for the celestial bloodline). This bloodline cannot be a bloodline you already have. You gain the first-level bloodline power for the selected bloodline. For purposes of using that power, treat your sorcerer level as equal to your character level – 2, even if you have levels in sorcerer . You do not gain any of the other bloodline abilities.",
    )
    val elementalConversion = FeatDef(
        id = "general_elemental_conversion",
        name = "Elemental Conversion",
        types = setOf(FeatType.GENERAL),
        benefit = "Once per day, when you cast a spell that deals acid, cold, electricity, or fire damage, you can infuse the spell with primal magic and transform its elemental energy at random. After you cast the spell but before its effects are resolved, roll 1d4 to determine the new element (1 = acid, 2 = cold, 3 = electricity, 4 = fire). If you are in an area where primal magic is predominant, you can instead use this ability once per hour.",
    )
    val elementalFocus = FeatDef(
        id = "general_elemental_focus",
        name = "Elemental Focus",
        types = setOf(FeatType.GENERAL),
        benefit = "Choose one energy type (acid, cold, electricity, or fire). Add +1 to the Difficulty Class for all saving throws against spells that deal damage of the energy type you select. You can gain this feat multiple times. Its effects do not stack. Each time you take this feat, it applies to a new energy type.",
    )
    val elongatedCranium = FeatDef(
        id = "general_elongated_cranium",
        name = "Elongated Cranium",
        types = setOf(FeatType.GENERAL),
        benefit = "Your cranium has been tightly bound with boards and wrappings to change its shape and attune your mind to your psychic discipline. If you take this feat after 1st level, you must undergo a painful 6-month regimen of increased tightening and head binding, during which you take a —1 penalty on Intelligence , Wisdom , and Charisma checks and on Intelligence -, Wisdom -, and Charisma -based skill checks. Once the binding is completed, your skull takes on one of three shapes of your choosing, each with a specific benefit. Once chosen, this shape cannot be changed. Fronto-Occipital Elongation : Your head slopes severely in a high conical shape, tapering from your brow to the crown of your head. You take a —1 penalty on Intelligence and Wisdom checks and on Intelligence – and Wisdom-based skill checks, but gain a +2 bonus on Charisma checks and Charisma -based skill checks. In addition, once per day, you can extend the duration of a psychic spell you cast by 50% (minimum 0 additional rounds). Ovoid Compression : Your head takes on a larger, more bulbous appearance than normal. You take a —1 penalty on Charisma and Wisdom checks and on Wisdom – and Charisma -based skill checks, but gain a +2 bonus on Intelligence checks and Intelligence -based skill checks. Sagittal Elongation : Your head slopes back in a gentle, elongated curve. You take a —1 penalty on Intelligence and Charisma checks and on Intelligence – and Charisma-based skill checks, but gain a +2 bonus on Wisdom checks and Wisdom -based skill checks. In addition, once per day, You can increase the DC of a psychic spell you cast by 1.",
    )
    val emotionalConduit = FeatDef(
        id = "general_emotional_conduit",
        name = "Emotional Conduit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_shared_consciousness"),
        ),
        benefit = "Prerequisite: Shared consciousness class feature. You gain familiarity with a number of additional spells based on the emotional focus of your phantom. These spells are added to both your class spell list (if not already on that list) and your list of spells known; they are in addition to the normal number of spells known for your level. Anger : 1st— burst of adrenaline , 2nd— rage , 3rd— howling agony , 4th— telekinetic charge , 5th— vengeful outrage , 6th— transformation . Despair : 1st— touch of gracelessness , 2nd— death knell , 3rd— ray of exhaustion , 4th— crushing despair , 5th— suffocation , 6th— eyebite . Devotion : 1st— invisibility alarm , 2nd— spiritual weapon , 3rd— cure serious wounds , 4th— spell immunity , 5th— vampiric shadow shield , 6th— greater heroism . Fear : 1st— heightened awareness , 2nd— scare , 3rd— fear , 4th— feast on fear , 5th— nightmare , 6th— frightful aspect . Hatred : 1st— murderous command , 2nd— disfiguring touch , 3rd— bestow curse , 4th— debilitating portent , 5th— foster hatred , 6th— phantasmal revenge . Jealousy : 1st— compel hostility , 2nd— life pact , 3rd— ectoplasmic snare , 4th— entrap spirit , 5th— dominate person , 6th— unwilling shield . Remorse : Doom (5th), inflict pain (7th), stricken heart (9th), mind fog (16th). Source PPC:OO Zeal : 1st— delusional pride , 2nd— false life , 3rd— heroism , 4th— freedom of movement , 5th— joyful rapture , 6th— greater heroism .",
    )
    val empath = FeatDef(
        id = "general_empath",
        name = "Empath",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasSkillRanks("perception", 1), Prerequisite.HasSkillRanks("sense_motive", 1))),
        ),
        benefit = "Prerequisite: Psychic Sensitivity or ability to cast psychic spells, Perception 1 rank or Sense Motive 1 rank. You can use either Perception or Sense Motive when reading an emotion aura with the read aura occult skill unlock. Reading a creature’s emotion aura takes you only a full-round action instead of 10 minutes, and if you succeed at your check, you also determine whether that creature is currently affected by a fear or mind-affecting effect and the relative strength of that effect (minor, moderate, strong, as defined in detect magic ). You don’t learn the source of the effect or the actual effect.",
    )
    val energizedWildShape = FeatDef(
        id = "general_energized_wild_shape",
        name = "Energized Wild Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 19),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Wis 19, base attack bonus +6, wild shape class feature. When you assume a wild shape form, choose one of the following energy types: acid, cold, electricity, or fire. You gain resistance 10 to that energy type. Also, one of your natural attacks deals an additional 1d6 points of damage of the chosen energy type. If you choose a wild shape form that already has energy resistance of the same type you choose, it increases by 5 instead. If you choose a wild shape form that deals damage of the same energy type you choose, increase the energy damage you deal by one die size (1d6 becomes 1d8, and so on). You can take this feat more than once. Each time you take this feat, choose a different energy type.",
    )
    val energyChannel = FeatDef(
        id = "general_energy_channel",
        name = "Energy Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Channel energy class feature; Air , Earth , Fire , or Water domain or blessing. A swift action , you can expend one use of channel energy to grant your weapon attacks a bonus on damage rolls equal to twice the number of dice rolled for your channel energy . This additional damage is of an energy type determined by your domain or blessing: acid (Earth), cold (Water), electricity (Air), or fire (Fire). If you have more than one of those domains or blessings, you must choose one of those damage types when you use this ability. This effect lasts for your next three weapon attacks or until the end of combat, whichever comes first.",
    )
    val enhancedGnomeMagic = FeatDef(
        id = "general_enhanced_gnome_magic",
        name = "Enhanced Gnome Magic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
        ),
        benefit = "Prerequisite: Cha 13, Knowledge (nature) 3 ranks, gnome , gnome magic racial trait. Add one of the following to your gnome magic spell-like abilities : burning hands , corrosive touch , gentle breeze , icicle dagger , or shocking grasp . You can use this spell-like ability once per day.",
    )
    val eternalEnmity = FeatDef(
        id = "general_eternal_enmity",
        name = "Eternal Enmity",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Knowledge 3 ranks (see special), hatred racial trait. Your attacks deal an additional 1d6 points of precision damage against targets of your hatred racial trait. This bonus damage stacks with other sources of precision damage, such as sneak attack . If your hatred racial trait applies to two creature types or subtypes, you must choose one of them—this feat applies to targets of that type (and subtype, if applicable). Once made, this choice cannot be changed. The Knowledge skill used to qualify for this feat must be appropriate for identifying creatures of the chosen type.",
    )
    val evolvedCompanion = FeatDef(
        id = "general_evolved_companion",
        name = "Evolved Companion",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasClassFeature("hunter_animal_companion"),
        ),
        benefit = "Prerequisite: Cha 13, animal companion class feature. Select a 1-point evolution other than pounce or reach from those available to a summoner’s eidolon . Your animal companion gains this evolution. The animal companion must conform to any limitations of the evolution. For instance, only an animal companion of an appropriate size and base form can have the mount evolution. You can take this feat multiple times. Each time you do, select an additional 1-point evolution for your animal companion .",
    )
    val evolvedFamiliar = FeatDef(
        id = "general_evolved_familiar",
        name = "Evolved Familiar",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Int 13, Cha 13, familiar class feature. Select an evolution from the list of 1-point evolutions available to a summoner’s eidolon . Your familiar has this evolution. The familiar must conform to any limitations of the evolution. For instance, no familiars can benefit from the mount evolution and only familiars with wings can take the wing buffet evolution. You can gain this feat multiple times. Its effects stack, granting a new 1-point evolution to your familiar each time you gain this feat.",
    )
    val evolvedSummonedMonster = FeatDef(
        id = "general_evolved_summoned_monster",
        name = "Evolved Summoned Monster",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("augment_summoning"),
        ),
        benefit = "Prerequisite: Augment Summoning , Spell Focus ( conjuration ), ability to cast summon monster I . Each time you cast a summon monster spell, you can select a 1-point evolution other than pounce or reach from those available to a summoner’s eidolon . Your summoned creature gains this evolution. The summoned creature must conform to any limitations of the evolution. (For instance, only a creature with a reach of 10 feet or more can have the pull evolution.) Evolutions that grant additional attacks or enhance existing attacks can be applied only to Medium or larger summoned creatures. You can take this feat multiple times. Each time you do, select an additional 1–point evolution for one of your summoned creatures. If you summon more than one creature, you can choose to apply all the evolutions to a single summoned creature, or split them between the creatures summoned.",
    )
    val exorcisingMutilation = FeatDef(
        id = "general_exorcising_mutilation",
        name = "Exorcising Mutilation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
            Prerequisite.HasFeat("general_clarity_of_pain"),
            Prerequisite.HasFeat("improved_iron_will"),
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Con 15, Clarity of Pain†, Improved Iron Will , Iron Will . When you fail a saving throw to resist possession or a dominate spell, you can deal 4 points of Constitution damage to yourself and reroll your saving throw as an immediate action . You cannot reduce or negate this damage in any way, and the only way to heal the damage is through natural recovery; magical methods don’t work. You must take the result of the second roll, even if it is worse. If you succeed at the second saving throw, you also become immune to that spell or ability from that creature for 24 hours. You must be wielding a lethal piercing or slashing weapon, or possess a claw natural attack or some way to draw such a weapon reactively without using your immediate action , to use this ability.",
    )
    val exorcist = FeatDef(
        id = "general_exorcist",
        name = "Exorcist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will , can’t have a patron deity. As a full-round action , you can recite the Laws of Man with such force and dedication that you stagger those creatures that prey upon the bodies, minds, and souls of mortals. When you use this ability, you must target one creature within 30 feet to which you have line of sight. A successful Will save (DC = 10 + 1/2 your Hit Dice + your Charisma modifier) negates the effects of this feat.",
    )
    val exoticHeritage = FeatDef(
        id = "general_exotic_heritage",
        name = "Exotic Heritage",
        types = setOf(FeatType.GENERAL),
        benefit = "Choose a skill. You gain a +2 bonus on skill checks with that skill. If you have 10 or more ranks in the chosen skill, this bonus increases to +4. This bonus does not stack with that granted by Skill Focus . This feat counts as Skill Focus with the chosen skill for the purpose of meeting the prerequisites of the Eldritch Heritage feat. When you select Eldritch Heritage , if you use this feat as a prerequisite, you can choose a mutated version of your chosen bloodline as though you were a sorcerer with the wildblooded archetype . All other restrictions and requirements of Eldritch Heritage still apply.",
    )
    val expandedArcana = FeatDef(
        id = "general_expanded_arcana",
        name = "Expanded Arcana",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(1),
        ),
        benefit = "Prerequisite: Caster level 1st, see Special. Add one spell from your class’s spell list to your list of spells known. This is in addition to the number of spells normally gained at each new level in your class. You may instead add two spells from your class’s spell list to your list of spells known, but both of these spells must be at least one level lower than the highest level spell you can cast in that class. Once made, these choices cannot be changed. You can only take this feat if you possess levels in a class whose spellcasting relies on a limited list of spells known, such as the bard , oracle , and sorcerer . You can gain Expanded Arcana multiple times.",
    )
    val expandedMetakinesis = FeatDef(
        id = "general_expanded_metakinesis",
        name = "Expanded Metakinesis",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("kineticist_kinetic_blast"),
            Prerequisite.HasClassFeature("kineticist_metakinesis"),
        ),
        benefit = "Prerequisite: Kinetic blast class feature, metakinesis class feature. Select one of the following metamagic feats : Disruptive Spell , Ectoplasmic Spell , Furious Spell , Merciful Spell , or Piercing Spell . By accepting 1 point of burn, you can alter your kinetic blast as if using the selected metamagic feat . This feat can be chosen multiple times. Each time, you select a different metamagic feat .",
    )
    val expandedPhrenicPool = FeatDef(
        id = "general_expanded_phrenic_pool",
        name = "Expanded Phrenic Pool",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("psychic_phrenic_pool"),
        ),
        benefit = "Prerequisite: Phrenic pool class feature. Your phrenic pool total increases by 2 points.",
    )
    val expandedPreparation = FeatDef(
        id = "general_expanded_preparation",
        name = "Expanded Preparation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("arcanist", 1),
        ),
        benefit = "Prerequisite: Arcanist level 1st. You gain an extra spell prepared of the highest level you can currently cast as an arcanist when selecting this feat. This is in addition to the number of spells you can normally prepare from your spellbook . You can instead add two spells prepared, but both of these spells must be at least 1 level lower than the highest-level spell you can currently cast as an arcanist when selecting this feat. You must choose which benefit you gain when you take this feat, and the extra spells prepared do not change level when you gain access to higher-level spells.",
    )
    val expandedSummonMonster = FeatDef(
        id = "general_expanded_summon_monster",
        name = "Expanded Summon Monster",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast a summon monster spell. For each spell level 1–9, select two creatures from the list below. You then add these creatures to the summon monster table of the same level, allowing you to summon them with the appropriate summon monster spell. You can take this feat multiple times. Each time you do, you can select two more monsters from the table below to add to the summon monster table of the same level.",
    )
    val expansiveTrapAbility = FeatDef(
        id = "general_expansive_trap_ability",
        name = "Expansive Trap Ability",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to use ranger traps or land mines. You can designate any ranger trap or land mine you lay to occupy up to 4 contiguous squares of your choice.",
    )
    val expeditiousSleuth = FeatDef(
        id = "general_expeditious_sleuth",
        name = "Expeditious Sleuth",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perception", 3),
        ),
        benefit = "Prerequisite: Perception 3 ranks, inspiration or lore master class feature. You can take 20 on a Perception check in only 10 times the usual amount of time, and gain a +2 bonus on Perception checks when you take 20 . It takes 20 times as long to take 20 on a skill check.",
    )
    val experiencedVagabond = FeatDef(
        id = "general_experienced_vagabond",
        name = "Experienced Vagabond",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 2),
            Prerequisite.HasSkillRanks("knowledge_local", 2),
        ),
        benefit = "Prerequisite: Bluff 2 ranks, Knowledge (Local) 2 ranks, member of an underclass When dealing with criminals, vagabonds, unsavory characters, or other members of a country’s underclass, you gain a +1 bonus on Bluff , Diplomacy , Knowledge (Local) , and Sense Motive checks. When traveling with at least one other person who has this feat, you gain a +2 circumstance bonus on Perception checks to avoid being surprised at the start of combat.",
    )
    val expertCartographer = FeatDef(
        id = "general_expert_cartographer",
        name = "Expert Cartographer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 3),
        ),
        benefit = "Prerequisite: Craft (maps) 3 ranks. You gain a +4 bonus on Craft (maps) checks when creating a map, as well as 1 additional Discovery Point (see Discovery Points). If you succeed at the check by 5 or more, the list price of the map increases by 20%.",
    )
    val expertDriver = FeatDef(
        id = "general_expert_driver",
        name = "Expert Driver",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Skilled Driver with the selected vehicle type. You can make an accelerate, decelerate, or turn action as a move action instead of a standard action . Furthermore, when stopping a vehicle , you subtract 10 feet from the roll to determine how many feet the vehicle moves forward before it stops.",
    )
    val expertExplorer = FeatDef(
        id = "general_expert_explorer",
        name = "Expert Explorer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Knowledge (nature) or Survival 5 ranks. You gain a +2 bonus on skill checks when using the exploration rules to detect features in a territory. If you succeed at such a skill check by 5 or more, you gain an additional 1d4 Discovery Points.",
    )
    val expertSalvager = FeatDef(
        id = "general_expert_salvager",
        name = "Expert Salvager",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 2),
            Prerequisite.HasSkillRanks("spellcraft", 2),
        ),
        benefit = "Prerequisite: Craft (any) 2 ranks, Spellcraft 2 ranks. You gain a +4 bonus on Craft checks for Craft skills in which you have at least 2 ranks and Spellcraft checks when crafting items by foraging alchemical supplies and material components , salvaging raw crafting materials, and salvaging raw magical item materials.",
    )
    val exploitLore = FeatDef(
        id = "general_exploit_lore",
        name = "Exploit Lore",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_monster_lore"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Monster lore class feature, base attack bonus +11. Once per day, when you successfully identify all abilities and weaknesses of a creature using the appropriate Knowledge check, you gain a +2 bonus on attack and damage rolls against that creature for 1 minute. If you identify the abilities and weaknesses of numerous creatures, you must pick one creature to be the target of this effect.",
    )
    val exquisiteSneak = FeatDef(
        id = "general_exquisite_sneak",
        name = "Exquisite Sneak",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("general_careful_sneak"),
            Prerequisite.HasSkillRanks("stealth", 6),
        ),
        benefit = "Prerequisite: Dex 15, Careful Sneak , Stealth 6 ranks. You do not apply the armor check penalty for light and medium armor on Stealth skill checks no matter how fast you move. You still cannot use Stealth while running or charging.",
    )
    val extendResonantPower = FeatDef(
        id = "general_extend_resonant_power",
        name = "Extend Resonant Power",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(7),
            Prerequisite.HasClassFeature("occultist_mental_focus"),
        ),
        benefit = "Prerequisite: Caster level 7th, mental focus class feature. Select an implement school. When you place mental focus points into an implement of that school, You can choose to gain benefits from the resonant power as if you had placed only half as many points of mental focus into the implement. If you do, you can extend the same benefits to one additional ally within 30 feet at the time you invest mental focus. If the ally moves outside of the extended power’s range, the power is suppressed, but it resumes functioning once the ally moves within range again. You can spend 1 point of mental focus from your implement to pass the effect to a new target, so long as both the original target and the new one are within 30 feet. This feat can affect only one implement from a given school at a time, even if you have selected the same implement school more than once. You can take this feat multiple times. Each time you take the feat, select a different implement school.",
    )
    val extendedAnimalFocus = FeatDef(
        id = "general_extended_animal_focus",
        name = "Extended Animal Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("hunter_animal_focus"),
        ),
        benefit = "Prerequisite: Animal focus class feature. Add your Wisdom bonus (minimum 1) to the number of minutes per day that you can use your animal focus ability to assume the aspects of an animal.",
    )
    val extendedAspects = FeatDef(
        id = "general_extended_aspects",
        name = "Extended Aspects",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Shifter aspect class feature. Add your Wisdom bonus (minimum 1) to the number of minutes per day that you can use your shifter aspect ability to assume a minor form.",
    )
    val extendedBane = FeatDef(
        id = "general_extended_bane",
        name = "Extended Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
        ),
        benefit = "Prerequisite: Bane class feature. Add your Wisdom bonus to the number of rounds per day that you can use your bane ability.",
    )
    val extendedScrying = FeatDef(
        id = "general_extended_scrying",
        name = "Extended Scrying",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast a spell of the scrying subschool. Any scrying spell you cast lasts twice as long as normal, as if it were cast as an extended spell with the Extend Spell metamagic feat . Additionally, when you cast a scrying spell with a casting time of 10 minutes or longer, that casting time is halved.",
    )
    val extendedStare = FeatDef(
        id = "general_extended_stare",
        name = "Extended Stare",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("mesmerist_hypnotic_stare"),
        ),
        benefit = "Prerequisite: Hypnotic stare class feature. The range of your hypnotic stare increases by 10 feet. You can take this feat multiple times. Its effects stack.",
    )
    val extraAmplification = FeatDef(
        id = "general_extra_amplification",
        name = "Extra Amplification",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("psychic_phrenic_amplification"),
        ),
        benefit = "Prerequisite: Phrenic amplification class feature. You gain one additional phrenic amplification. This can’t be a major amplification. You can take this feat multiple times. Each time you do, you gain another phrenic amplification.",
    )
    val extraArcana = FeatDef(
        id = "general_extra_arcana",
        name = "Extra Arcana",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Magus arcana class feature. You gain one additional magus arcana. You must meet all the prerequisites for this magus arcana. You can gain this feat multiple times. Its effects stack, granting a new arcana each time you gain this feat.",
    )
    val extraArcanePool = FeatDef(
        id = "general_extra_arcane_pool",
        name = "Extra Arcane Pool",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Arcane pool class feature. Your arcane pool increases by 2. You can gain this feat multiple times. Its effects stack, granting you an increase to your arcane pool each time you take this feat.",
    )
    val extraArcanistExploit = FeatDef(
        id = "general_extra_arcanist_exploit",
        name = "Extra Arcanist Exploit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("arcanist_arcanist_exploit"),
        ),
        benefit = "Prerequisite: Arcanist exploit class feature. You gain one additional arcanist exploit . You must meet the prerequisites for this arcanist exploit . You can take this feat multiple times. Each time you do, you gain another arcanist exploit .",
    )
    val extraBane = FeatDef(
        id = "general_extra_bane",
        name = "Extra Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
        ),
        benefit = "Prerequisite: Bane class feature. You can use your bane ability for 3 additional rounds per day.",
    )
    val extraBombs = FeatDef(
        id = "general_extra_bombs",
        name = "Extra Bombs",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_bomb"),
        ),
        benefit = "Prerequisite: Bomb class feature . You can throw two additional bombs per day. You can gain Extra Bombs multiple times. Its effects stack.",
    )
    val extraCantripsOrOrisons = FeatDef(
        id = "general_extra_cantrips_or_orisons",
        name = "Extra Cantrips or Orisons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast cantrips or orisons. Add two cantrips to your cantrips known or two orisons to your orisons known. You can take this feat multiple times. Each time you do, add two cantrips or orisons to your spells known.",
    )
    val extraContingency = FeatDef(
        id = "general_extra_contingency",
        name = "Extra Contingency",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(19),
        ),
        benefit = "Prerequisite: Character level 19th. You can have two contingency effects active at one time. If they would both trigger on the same round, one (chosen randomly) does not trigger until 1 round later. You can benefit from only a single contingency active at a time.",
    )
    val extraDiscovery = FeatDef(
        id = "general_extra_discovery",
        name = "Extra Discovery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_discovery"),
        ),
        benefit = "Prerequisite: Discovery class feature . You gain one additional discovery. You must meet all of the prerequisites for this discovery. You can gain Extra Discovery multiple times.",
    )
    val extraEvolution = FeatDef(
        id = "general_extra_evolution",
        name = "Extra Evolution",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_eidolon"),
        ),
        benefit = "Prerequisite: Eidolon class feature. Your eidolon’s evolution pool increases by 1. This evolution* can be taken once at 1st level, and again at 5th, 10th, 15th, and 20th. Editor Note : This feat can be taken at the listed intervals.",
    )
    val extraFocusPower = FeatDef(
        id = "general_extra_focus_power",
        name = "Extra Focus Power",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("occultist_focus_power"),
        ),
        benefit = "Prerequisite: Focus power class feature. You gain one additional focus power from among those available from your chosen implement schools. You must select a power for which you normally qualify. You can choose this feat once for every implement school you know, up to a maximum of seven times at 18th level. Each time you do, you must choose a different focus power. If you have selected the same implement school more than once, you can select a focus power from that school once for each time you selected that school.",
    )
    val extraGnomeMagic = FeatDef(
        id = "general_extra_gnome_magic",
        name = "Extra Gnome Magic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, gnome . You gain an additional three uses per day of your gnome spell-like abilities ( dancing lights , ghost sound , prestidigitation ). You can use these in any combination; for example, you can use dancing lights four times in one day (taking all three additional uses for the same spell), or you can cast ghost sound twice, prestidigitation twice, speak with animals twice, and dancing lights once. If you have a feat, trait, or other ability that changes your racial 0-level spell-like abilities to other 0-level spells, this feat applies to them instead.",
    )
    val extraHex = FeatDef(
        id = "general_extra_hex",
        name = "Extra Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_hex"),
        ),
        benefit = "Prerequisite: Hex class feature. You gain one additional hex. You must meet the prerequisites for this hex. If you are a shaman, it must be a hex granted by your spirit rather than one from a wandering spirit. You can take this feat multiple times. Each time you do, you gain another hex.",
    )
    val extraInspiration = FeatDef(
        id = "general_extra_inspiration",
        name = "Extra Inspiration",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("general_amateur_investigator"), Prerequisite.HasClassFeature("investigator_inspiration"))),
        ),
        benefit = "Prerequisite: Amateur Investigator or inspiration class feature. You gain three extra use per day of inspiration in your inspiration pool. If you have levels in the investigator class, you can take this feat multiple times. Each time you do, you gain three extra uses of inspiration per day.",
    )
    val extraInvestigatorTalent = FeatDef(
        id = "general_extra_investigator_talent",
        name = "Extra Investigator Talent",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("investigator_investigator_talent"),
        ),
        benefit = "Prerequisite: Investigator talent class feature. You gain one additional investigator talent . You must meet the prerequisites for this investigator talent . You can take this feat multiple times. Each time you do, you gain another investigator talent .",
    )
    val extraMartialFlexibility = FeatDef(
        id = "general_extra_martial_flexibility",
        name = "Extra Martial Flexibility",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("brawler_martial_flexibility"),
        ),
        benefit = "Prerequisite: Martial flexibility class feature. You can use your martial flexibility ability three additional times per day.",
    )
    val extraMentalFocus = FeatDef(
        id = "general_extra_mental_focus",
        name = "Extra Mental Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("occultist_mental_focus"),
        ),
        benefit = "Prerequisite: Mental focus class feature. You gain 2 additional points of mental focus.",
    )
    val extraMesmeristTricks = FeatDef(
        id = "general_extra_mesmerist_tricks",
        name = "Extra Mesmerist Tricks",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("mesmerist_mesmerist_trick"),
        ),
        benefit = "Prerequisite: Mesmerist trick class feature. You can implant two additional mesmerist tricks per day. You can gain Extra Mesmerist Tricks multiple times. Its effects stack.",
    )
    val extraRagePower = FeatDef(
        id = "general_extra_rage_power",
        name = "Extra Rage Power",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage_power"),
        ),
        benefit = "Prerequisite: Rage power class feature . You gain one additional rage power. You must meet all of the prerequisites for this rage power. You can gain Extra Rage Power multiple times.",
    )
    val extraRangerTrap = FeatDef(
        id = "general_extra_ranger_trap",
        name = "Extra Ranger Trap",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Trap class feature. You can set ranger traps two additional times per day.",
    )
    val extraReservoir = FeatDef(
        id = "general_extra_reservoir",
        name = "Extra Reservoir",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("arcanist_arcane_reservoir"),
        ),
        benefit = "Prerequisite: Arcane reservoir class feature. You gain three more points in your arcane reservoir , and the maximum number of points in your arcane reservoir increases by that amount. You can take this feat multiple times. Its effects stack.",
    )
    val extraRevelation1 = FeatDef(
        id = "general_extra_revelation_1",
        name = "Extra Revelation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("oracle_revelation"),
        ),
        benefit = "Prerequisite: Revelation class feature . You gain one additional revelation. You must meet all of the prerequisites for this revelation. You can gain Extra Revelation multiple times.",
    )
    val extraRogueTalent = FeatDef(
        id = "general_extra_rogue_talent",
        name = "Extra Rogue Talent",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Rogue talent class feature . You gain one additional rogue talent. You must meet all of the prerequisites for this rogue talent. You can gain Extra Rogue Talent multiple times.",
    )
    val extraSlayerTalent = FeatDef(
        id = "general_extra_slayer_talent",
        name = "Extra Slayer Talent",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("slayer_slayer_talent"),
        ),
        benefit = "Prerequisite: Slayer talent class feature. You gain one additional slayer talent . You must meet the prerequisites for this slayer talent . You can take this feat multiple times. Each time you do, you gain another slayer talent .",
    )
    val extraSummons = FeatDef(
        id = "general_extra_summons",
        name = "Extra Summons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast summon monster as a spell-like ability, summoner 1st. You gain 1 additional use of your summon monster spell-like ability per day. You can take this feat multiple times, but it can only be taken once for every five summoner levels you possess.",
    )
    val extraTouchTreatment = FeatDef(
        id = "general_extra_touch_treatment",
        name = "Extra Touch Treatment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("mesmerist_touch_treatment"),
        ),
        benefit = "Prerequisite: Touch treatment class feature. You can use touch treatment two additional times per day.",
    )
    val extraVariance = FeatDef(
        id = "general_extra_variance",
        name = "Extra Variance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Channeling Variance or variant channeling ability, channel energy class feature. You gain one additional variant channeling ability that matches one of your deity’s domains, subdomains, or areas of concern. Three times per day, you can apply the modifications of this variant channel energy , reducing the damage dealt or healing performed by your channeled energy as normal. You cannot apply more than one variant channeling ability to your channeled energy at once. You can select this feat multiple times. Each time you do, you gain another variant channeling ability. If you have chosen Channeling Variance twice, you can use any variant channeling ability chosen with this feat whenever you channel energy .",
    )
    val extraWildTalent = FeatDef(
        id = "general_extra_wild_talent",
        name = "Extra Wild Talent",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("kineticist", 6),
        ),
        benefit = "Prerequisite: Kineticist level 6th. You gain a wild talent that’s at least 2 levels lower than the highest-level wild talent you can currently use. You can select an infusion or a non-infusion wild talent, but not a blast or defense wild talent. If you have the expanded element class feature, you can select a wild talent from any of your elements that’s at least 2 levels lower than the highest-level wild talent from your primary element that you can currently use. You can take this feat multiple times. Each time, you must choose a different wild talent.",
    )
    val extraplanarConjunctionTeamwork = FeatDef(
        id = "general_extraplanar_conjunction_teamwork",
        name = "Extraplanar Conjunction",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Any racial spell-like ability , outsider . Whenever you’re adjacent to an outsider ally who also has this feat, the DC of any racial spell-like abilities you use increases by 2 if your ally has the same racial spell-like ability . The proximity of multiple allies can’t increase the DC further.",
    )
    val eyeForIngredients = FeatDef(
        id = "general_eye_for_ingredients",
        name = "Eye for Ingredients",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("eschew_materials"),
            Prerequisite.HasSkillRanks("appraise", 6),
            Prerequisite.HasSkillRanks("spellcraft", 6),
        ),
        benefit = "Prerequisite: Eschew Materials , Appraise 6 ranks, Spellcraft 6 ranks. When in a large city or larger settlement, you can search the markets carefully for 4 hours in order to purchase material components for your spells at a 10% discount. You can purchase up to 1,000 gp worth of material components (which costs you 900 gp) each day.",
    )
    val eyesOfJudgment = FeatDef(
        id = "general_eyes_of_judgment",
        name = "Eyes of Judgment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_detect_alignment"),
            Prerequisite.MinCasterLevel(6),
        ),
        benefit = "Prerequisite: Detect alignment class feature, caster level 6th. When using your detect alignment class feature, you may spend 3 rounds studying a creature within 60 feet. You cannot take any other actions while doing this. After that time has passed, you learn the alignment of the creature.",
    )
    val eyesOfTheTwilight = FeatDef(
        id = "general_eyes_of_the_twilight",
        name = "Eyes of the Twilight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_sharp_senses"),
            Prerequisite.HasSkillRanks("perception", 7),
        ),
        benefit = "Prerequisite: Sharp Senses , Perception 7 ranks, keen senses racial trait, low-light vision . Creatures within an area of dim light don’t gain concealment from you. You’re still effectively blinded in an area of darkness. Creatures within an area of dim light gain concealment (20% miss chance in combat) from those without darkvision or the ability to see in darkness .",
    )
    val falseTrail = FeatDef(
        id = "general_false_trail",
        name = "False Trail",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("survival", 3),
        ),
        benefit = "Prerequisite: Survival 3 ranks. You can create a false trail in the wilderness via a combination of misleading footprints, discarded items, torn scraps of clothing, and other signs. When you create a false trail, you determine the direction it leads. A creature tracking you must succeed at a Perception or Survival check (DC = 10 + half your character level + your Wisdom modifier) to determine the trail is fake when first encountering it. On a success, the creature can continue to track you as normal. The effect of a failure to identify the trail as false depends on the time and effort spent making it.",
    )
    val familiarBond = FeatDef(
        id = "general_familiar_bond",
        name = "Familiar Bond",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will . You gain a familiar , as the wizard arcane bond class feature. You do not gain the special ability the familiar normally grants its master, and the familiar does not gain the deliver touch spells, scry on familiar, share spells, speak with animals of its kind, or spell resistance special abilities. Otherwise, your total Hit Dice are used as your wizard level for determining the familiar’s abilities. If you have (or later gain) levels in a class that grants a familiar , whenever you select a familiar , you can either base your familiar’s abilities on your total Hit Dice per this feat (including the restrictions on its special abilities), or choose to apply only your levels in classes that grant a familiar (and thus gain all the special abilities that familiar would grant based on those class levels). You can never have more than one familiar .",
    )
    val famineTolerance = FeatDef(
        id = "general_famine_tolerance",
        name = "Famine Tolerance",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Moroi or nosferatu . You can go without feeding for a number of days equal to twice your Hit Dice before having to make hunger saves. When you use your blood drain ability, you gain twice the normal amount of temporary hit points for each feeding. This feat is only for campaigns using the optional undead hunger rules from Pathfinder Player Companion: Blood of Night.",
    )
    val farRoamingFamiliar = FeatDef(
        id = "general_far_roaming_familiar",
        name = "Far-Roaming Familiar",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Intelligence 13, must have a familiar . You retain your empathic link to your familiar regardless of distance, though lead blocks the link at distances greater than 1 mile (similar to the way lead blocks detect magic effects).",
    )
    val fascinationJinx = FeatDef(
        id = "general_fascination_jinx",
        name = "Fascination Jinx",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bard_bardic_performance"),
        ),
        benefit = "Prerequisite: Bardic performance class feature, Halfling Jinx alternate racial trait . If you jinx a creature under the effect of a bard’s fascinate ability, it also takes a –10 penalty on initiative checks while affected by the jinx. A creature under the effect of your fascinate ability has a –2 penalty on its save against your jinx.",
    )
    val fastCrawl = FeatDef(
        id = "general_fast_crawl",
        name = "Fast Crawl",
        types = setOf(FeatType.GENERAL),
        benefit = "While prone , you can move at half speed. This movement provokes attacks of opportunity as normal. You can take a 5-foot step while crawling. This benefit does not stack with the rogue crawl talent. You can crawl 5 feet as a move action . You cannot take a 5-foot step while crawling.",
    )
    val fastDrinker = FeatDef(
        id = "general_fast_drinker",
        name = "Fast Drinker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 18),
        ),
        benefit = "Prerequisite: Con 18, drunken ki class feature. Drinking strong alcohol to gain temporary ki, takes a swift action rather than a standard action .",
    )
    val fastEmpathy = FeatDef(
        id = "general_fast_empathy",
        name = "Fast Empathy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 5),
            Prerequisite.HasClassFeature("ranger_wild_empathy"),
        ),
        benefit = "Prerequisite: Handle Animal 5 ranks, wild empathy class feature. Using wild empathy is a standard action for you. Using wild empathy requires 1 minute.",
    )
    val fastHealer = FeatDef(
        id = "general_fast_healer",
        name = "Fast Healer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Con 13, Diehard , Endurance . When you regain hit points by resting or through magical healing, you recover additional hit points equal to half your Constitution modifier (minimum +1).",
    )
    val favoredDefense = FeatDef(
        id = "general_favored_defense",
        name = "Favored Defense",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored enemy class feature. Choose one of your favored enemy types. You add half your favored enemy bonus to your CMD and as a dodge bonus to AC when attacked by a favored enemy . You can gain this feat multiple times. Its effects do not stack. Each time you take this feat, it applies to a new favored enemy type.",
    )
    val favoredEnemySpellcasting = FeatDef(
        id = "general_favored_enemy_spellcasting",
        name = "Favored Enemy Spellcasting",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast spells. When you select this feat, choose a creature type or a humanoid subtype from the ranger favored enemies table. When creatures of the chosen type attempt saving throws against your spells, they treat the spells’ DCs as 1 higher. If you also have the favored enemy class feature and the chosen type is already a favored enemy of yours, such creatures treat your spells’ DCs as 2 higher. You can take this feat multiple times. Each time you do, it applies to a different creature type.",
    )
    val favoredJudgment = FeatDef(
        id = "general_favored_judgment",
        name = "Favored Judgment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasClassFeature("inquisitor_judgment"),
        ),
        benefit = "Prerequisite: Wis 13, judgment class feature. Select a favored race from the ranger’s favored enemies chart. Any sacred or profane bonus you gain from a judgment is 1 higher for attacks you make against or take from creatures that match the selected favored enemy . You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a different favored enemy .",
    )
    val fearEater = FeatDef(
        id = "general_fear_eater",
        name = "Fear Eater",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Cha 13, Iron Will , have no immunity to fear effects. As a standard action , you can remove a fear effect from another creature by touching it. The fear effect is transferred from that creature to you, with the same remaining duration. If the fear effect has varying effects depending on the target (such as the effects of cause fear depending on the target’s Hit Dice ), it has the effect it had on the original creature or the effect it would have on you, whichever is more severe. When you choose to accept another creature’s fear , you don’t receive any saving throw, spell resistance , or other defenses you would normally have against the fear effect.",
    )
    val fearlessAura = FeatDef(
        id = "general_fearless_aura",
        name = "Fearless Aura",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_aura_of_courage"),
            Prerequisite.MinCasterLevel(8),
        ),
        benefit = "Prerequisite: Aura of courage class feature, caster level 8th. Your aura of courage expands to a 20-foot-radius emanation. Allies within the aura are immune to fear effects. The aura of courage affects each ally within 10 feet, and grants a +4 morale bonus on saving throws against fear effects.",
    )
    val feignCurse = FeatDef(
        id = "general_feign_curse",
        name = "Feign Curse",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasSkillRanks("bluff", 5),
            Prerequisite.HasSkillRanks("spellcraft", 1),
        ),
        benefit = "Prerequisite: Deceitful , Bluff 5 ranks, Spellcraft 1 rank. As a standard action , you can feign placing a curse on a target. The target must attempt a Sense Motive or Spellcraft check (whichever skill that target has a higher bonus with) against a DC equal to 15 + your number of ranks in Bluff + your Charisma modifier, with a bonus on his skill check equal to any conditional bonus he has on saving throws against hexes or curses (like from the spell hex ward ). If he fails, he becomes plagued by self-doubt and second-guesses himself. For his next two attack rolls , saving throws, skill checks, or ability checks, he rolls twice and takes the lower result; for every 5 ranks of Bluff you possess beyond 5, this ability affects an additional roll. This is a mind-affecting effect, and it doesn’t work if the target is immune to curses.",
    )
    val ferociousHordeTeamwork = FeatDef(
        id = "general_ferocious_horde_teamwork",
        name = "Ferocious Horde",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Orc , ferocity racial trait. Whenever you are at or below half of your full hit points and an orc ally within 30 feet who also has this feat is at or below half of her full hit points , you gain a +2 morale bonus on attack rolls .",
    )
    val feyFoundling = FeatDef(
        id = "general_fey_foundling",
        name = "Fey Foundling",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: You may only select this feat at 1st level. Whenever you receive magical healing, you heal an additional 2 points per die rolled. You gain a +2 bonus on all saving throws against death effects. Unfortunately, you also suffer +1 point of damage from cold iron weapons (although you can wield cold iron weapons without significant discomfort).",
    )
    val feyInsight = FeatDef(
        id = "general_fey_insight",
        name = "Fey Insight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasSkillRanks("knowledge_nature", 2),
        ),
        benefit = "Prerequisite: Wis 13; Knowledge (nature) or Knowledge (planes) 2 ranks. You gain a +2 bonus on Bluff , Diplomacy , and Sense Motive skill checks when interacting with creatures of the fey type. If you have 10 or more ranks in one of these skills, the bonus gained when interacting with creatures of the fey type increases to +4 for that skill.",
    )
    val feyPerformance = FeatDef(
        id = "general_fey_performance",
        name = "Fey Performance",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bardic performance class ability. You can enhance your performance with nature’s sights and sounds by expending an extra round of bardic performance at the start of the performance. The range of the performance increases by 30 feet. Furthermore, for the purposes of affecting blind and deaf creatures, this performance counts as having both audible and visible components . This feat doesn’t function in environments devoid of animal and plant life.",
    )
    val feySpellLore = FeatDef(
        id = "general_fey_spell_lore",
        name = "Fey Spell Lore",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("spellcraft", 1),
        ),
        benefit = "Prerequisite: Cha 13, Spellcraft 1 rank, ability to cast druid spells. Add the following spells to your druid spell list at the indicated levels: 0— dancing lights , 1st— lesser confusion , 2nd— charm person , 3rd— invisibility , 4th— bestow curse , 5th— charm monster , 6th— major curse , 7th— cloak of dreams , 8th— insanity , 9th— irresistible dance .",
    )
    val feySpellVersatility = FeatDef(
        id = "general_fey_spell_versatility",
        name = "Fey Spell Versatility",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("spellcraft", 1),
        ),
        benefit = "Prerequisite: Cha 13, Spellcraft 1 rank, ability to cast ranger spells. Choose a 1st-level spell, a 2nd-level spell, a 3rd-level spell, and a 4th-level spell from the bard , sorcerer/wizard , or witch spell list that is either from the enchantment or illusion school or a spell with the curse descriptor . Add those spells to your ranger spell list. Once chosen, these spells cannot be changed.",
    )
    val feyGuarded = FeatDef(
        id = "general_fey_guarded",
        name = "Fey-Guarded",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
        ),
        benefit = "Prerequisite: Knowledge (nature) or Knowledge (planes) 3 ranks. You gain a +2 morale bonus on saving throws against enchantment and illusion spells and spell-like abilities cast by creatures of the fey type.",
    )
    val fieldRepair = FeatDef(
        id = "general_field_repair",
        name = "Field Repair",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 4),
        ),
        benefit = "Prerequisite: Craft 4 ranks. If you are trained in a Craft skill appropriate to a broken item, you can repair that item with no raw material cost and no penalty on your Craft skill check for using improvised tools. If you spend a day, the item regains 1 hit point plus one-quarter of its original hit points . Alternatively, if the item gained the broken condition because it is a firearm that has misfired or a siege engine that suffered a mishap, or has the broken condition because it has the fragile weapon quality (or some similar quality), you can make a Craft check with the DC it takes to craft that item (see Table 2–2, below). If the check succeeds, the item loses the broken condition. Improvised tools impose a –2 penalty on Craft checks. Items require raw materials to repair.",
    )
    val fiendishDarkness = FeatDef(
        id = "general_fiendish_darkness",
        name = "Fiendish Darkness",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Darkness spell-like ability , tiefling . You can use darkness three times per day as a spell-like ability . Tieflings can use darkness once per day as a spell-like ability .",
    )
    val fiendishFacade = FeatDef(
        id = "general_fiendish_facade",
        name = "Fiendish Facade",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Must be taken at 1st level, tiefling . You gain a +5 racial bonus on Disguise checks when attempting to impersonate a particular race. You must select the race you are able to impersonate when you select this feat, and thereafter you cannot change the race you have chosen. That race must be Medium size.",
    )
    val fiendishHeritage = FeatDef(
        id = "general_fiendish_heritage",
        name = "Fiendish Heritage",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Tiefling, must be taken at 1st level. Your fiendish bloodline proves particularly strong, being tied to a specific race of fiends. Rather than taking a tiefling’s usual racial ability modifiers, choose one of the tiefling heritages presented on Table: Variant Tiefling Heritages . In addition, you may roll on Table: Variant Tiefling Abilities three times and choose the most favorable ability.",
    )
    val fiendishResilience = FeatDef(
        id = "general_fiendish_resilience",
        name = "Fiendish Resilience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasClassFeature("ranger_evasion"),
        ),
        benefit = "Prerequisite: Dex 13, evasion class feature, tiefling . Choose one of the following energy types that you have resistance to: cold, electricity, or fire. Anytime you make a Reflex saving throw against an attack that deals the selected type of energy damage and is subject to your evasion class feature, you gain a +4 competence bonus on the save. You can take this feat multiple times. Each time you take it, you select a different qualifying energy type.",
    )
    val fightOn = FeatDef(
        id = "general_fight_on",
        name = "Fight On",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13; dwarf , half-orc , or orc . Once per day, you can gain a number of temporary hit points equal to your Constitution modifier. You can activate this feat as an immediate action when reduced to 0 or fewer hit points . You can use this feat to prevent yourself from dying . These temporary hit points last for 1 minute. If your hit points drop below 0 due to the loss of these temporary hit points , you fall unconscious and are dying as normal. If you also have the ferocity racial trait, you can use that once you have lost the temporary hit points from this feat.",
    )
    val fireGodSBlessing = FeatDef(
        id = "general_fire_god_s_blessing",
        name = "Fire God’s Blessing",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Half-orc or orc , worshiper of a god of fire When in combat, if you deal fire damage to an enemy, you heal 1 hit point. You can only benefit from this healing once per round. Attacks that cause a target to catch on fire heal you each round the target takes fire damage.",
    )
    val fireMusic = FeatDef(
        id = "general_fire_music",
        name = "Fire Music",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Spellcraft 5 ranks, ability to cast bard spells, ability to cast an arcane fire spell from some other spellcasting class. When you cast a bard spell that deals damage, you may replace the spell’s normal damage with fire damage or split the spell’s damage so that half of it is the normal damage type and half is fire damage.",
    )
    val flexibleHex = FeatDef(
        id = "general_flexible_hex",
        name = "Flexible Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("shaman_wandering_hex"),
        ),
        benefit = "Prerequisite: Wandering hex class feature. Once per day as a swift action , you can change your wandering hex. When you change your hex, the new hex must be associated with the wandering spirit with which you are currently bonded. At 12th level, you can change either or both of your wandering hexes with the feat. Shamans select their hexes every day when they prepare their spells and cannot change them.",
    )
    val flexibleShadowJump = FeatDef(
        id = "general_flexible_shadow_jump",
        name = "Flexible Shadow Jump",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Shadow jump shadowdancer class feature. When you travel between shadows using the shadow jump ability, the minimum increment that you can jump is 5 feet, allowing you to split your shadow jumps into 5-foot increments instead of 10-foot increments. In addition, your shadow jump ability counts as the ability to cast dimension door for the purpose of meeting the prerequisites of the Dimensional Agility feat as well as any feat that lists that feat as a prerequisite, and your shadow jump benefits from such feats as if you were casting dimension door . Each shadow jump, no matter how small, counts as a 10-foot increment.",
    )
    val flexibleWizardry = FeatDef(
        id = "general_flexible_wizardry",
        name = "Flexible Wizardry",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("spell_mastery"),
            Prerequisite.HasClassLevel("wizard", 1),
        ),
        benefit = "Prerequisite: Spell Mastery , wizard level 1st. When you prepare your spells each day, you can choose to keep a number of spell slots equal to your Intelligence modifier (minimum 1) flexibly prepared. Instead of preparing a single spell within each of these slots, you can partially prepare two spells. Anytime after you prepare these flexible slots, you can spend a full-round action to finalize one slot, choosing one of the two spells to be finished and fully prepared in that slot.",
    )
    val flowOfElementsTeamwork = FeatDef(
        id = "general_flow_of_elements_teamwork",
        name = "Flow of Elements",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Ability to cast spells; ifrit , oread , sylph , or undine . Whenever you’re adjacent to an ifrit , oread , sylph , or undine ally who also has this feat, you can spontaneously replace or split a spell’s damage when casting it, as though the spell were affected by Elemental Spell (without using a higher-level spell slot). The type of energy damage depends on your ally’s race: acid for oread , electricity for sylph , fire for ifrit , or cold for undine .",
    )
    val focusedDisbelief = FeatDef(
        id = "general_focused_disbelief",
        name = "Focused Disbelief",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_divine_defiance"),
        ),
        benefit = "Prerequisite: Divine Defiance You gain spell resistance equal to 11 + your character level. This spell resistance applies only against spells and spell-like abilities covered by the Divine Defiance feat. You can lower this resistance for 1 round as a standard action.",
    )
    val focusedEidolon = FeatDef(
        id = "general_focused_eidolon",
        name = "Focused Eidolon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_shield_ally"),
        ),
        benefit = "Prerequisite: Shield ally class feature. While you are adjacent to your eidolon, you receive a +4 bonus on concentration checks.",
    )
    val focusedInspiration = FeatDef(
        id = "general_focused_inspiration",
        name = "Focused Inspiration",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("investigator_inspiration"),
            Prerequisite.HasClassFeature("investigator_keen_recollection"),
        ),
        benefit = "Prerequisite: Inspiration class feature, keen recollection class feature. Choose two skills that you either are trained in or can otherwise use untrained. You must be able to use inspiration on these skills. When you use inspiration with those skills, roll a d8 instead of a d6, or a d10 if you would normally roll a d8. If you have the true inspiration class feature, you roll twice as many such dice (2d8 or 2d10) as normal.",
    )
    val focusedPhantom = FeatDef(
        id = "general_focused_phantom",
        name = "Focused Phantom",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_spiritual_interference"),
        ),
        benefit = "Prerequisite: Spiritual interference class feature. While you are adjacent to your phantom or your phantom is within your consciousness, you receive a +4 bonus on concentration checks.",
    )
    val foebaneMagic = FeatDef(
        id = "general_foebane_magic",
        name = "Foebane Magic",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast 1st-level spells, favored enemy class feature. Your favored enemies take a –1 penalty on saving throws against spells you cast. Furthermore, you gain your favored enemy bonus on Spellcraft checks to identify spells cast by favored enemies .",
    )
    val foolMagic = FeatDef(
        id = "general_fool_magic",
        name = "Fool Magic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasSkillRanks("disguise", 1),
            Prerequisite.HasSkillRanks("use_magic_device", 1),
        ),
        benefit = "Prerequisite: Deceitful , Disguise 1 rank, Use Magic Device 1 rank. When you are in disguise as a member of a particular race or a person of a particular alignment , you can use your Disguise bonus instead of your Use Magic Device bonus to emulate that race and alignment for the purpose of attempting to activate a magic item.",
    )
    val forceDash = FeatDef(
        id = "general_force_dash",
        name = "Force Dash",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4, ability to cast 2nd-level arcane spells, ability to cast at least one arcane force spell. As a swift action , you can sacrifice a prepared arcane force spell (or if you are a spontaneous caster, a spell slot of the same level as an arcane force spell you know) to give yourself an enhancement bonus to speed. The bonus gained is equal to 10 feet × the level of the spell sacrificed. The bonus applies to all forms of movement, and it lasts 1 round. If you charge while this bonus is in effect, you do not take the normal –2 penalty to AC until the start of your next turn.",
    )
    val formulaRecollection = FeatDef(
        id = "general_formula_recollection",
        name = "Formula Recollection",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
            Prerequisite.HasClassFeature("investigator_keen_recollection"),
        ),
        benefit = "Prerequisite: Spellcraft 5 ranks, keen recollection class feature. Once per day, you can record the formula for a spell that you saw being cast and identified with Spellcraft in the past 24 hours. This spell must be on the alchemist formula list.",
    )
    val fortuneTeller = FeatDef(
        id = "general_fortune_teller",
        name = "Fortune Teller",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast divination spells. Upon taking this feat, choose a focus item for your divination magic—a crystal ball, runes, a harrow deck, or some such item. Whenever you cast a spell from the divination school, you may use this focus item instead of the spell’s material component, as long as the cost of the material component is no more than 1,000 gp. If you choose to perform the spell using your focus item and the spell’s normal material component (regardless of that component’s cost), you cast the spell at +1 caster level. Cold Readings : A cold reading is when you decide to plunge into a fortune-telling situation without much—if any—preparation. This might occur because the players suddenly seek out a fortune-teller or because it suddenly seems right in your campaign. True Randomness : With this method of fortunetelling you let the sticks, dice, cards, or stones fall as they may. Then it is up to you to interpret the results in a way that is useful and potentially meaningful for your players. This method works best if you write down a few possible results for each player. You can do this by listing several positive and negative results (say, having the upper numbers on dice tell something positive and the lower numbers mean a negative future). Doing so allows you to create a few vague and optional fates that work with your campaign and your characters’ abilities, but still afford the excitement of leaving the results up to chance. False Randomness : Many fortune-telling methods can be made to look random while allowing you to remain in total control of the outcome. This is easiest to do with a prop like a spirit board, but can also be done easily with cards. The advantage to false randomness is that it allows you to give players specific information you want to impart about their futures. By spelling out words on a spirit board or stacking a deck so certain cards are revealed, you can impart meanings specific to the needs of your game. The disadvantage of this technique is that, if you mess up, players know you rigged the results and don’t feel as excited or as invested in the results as they might otherwise. Cards : These can be used either as single cards drawn from a deck or in more complicated fortune-telling spreads. You should have an idea of what each card means in fortune-telling or in your world before doing such a reading, as being able to interpret each card off the top of your head or with only a quick reference of your notes goes a long way to increasing the verisimilitude of the experience. The Harrow Deck offers cards designed specifically for use in the Pathfinder RPG, dealing with RPG-related themes, and can be useful in shortening your research time to convert real-world answers to your fantasy world. Dice, Sticks, or Stones : Dice are something every Gamemaster has readily available. Many also have shiny stones of different colors and types. The GM reveals fortunes using thse props by interpreting either marks on their surfaces or how they fall in relation to one another. While such items typically prove vague enough that only the “fortune-teller” can decipher them, they offer little in the way of thematic suggestions, and thus prove difficult to ad-lib with unless the GM already has an idea of how he wants the prophecy to play out. They do, however, lend an air of action, mysticism, and randomness that simple palm reading or staring into a crystal ball does not. Crystal Ball, Fire, Foci : When using a crystal ball , fire, or any other prop that offers no visible result, you need to use a more theatrical style. These readings tend to be more scripted (see Fortune-Telling as Theater), although you can still add player interaction into such encounters by asking the players questions, such as “What animal comes to mind as you stare into the fire?” You must then be ready to assign a meaning to the animal or whatever other factors you decide have relevance. Source : Gamemastery Guide",
    )
    val foxShape = FeatDef(
        id = "general_fox_shape",
        name = "Fox Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinBaseAttackBonus(3),
        ),
        benefit = "Prerequisite: Cha 13, base attack bonus +3, kitsune . A kitsune may select this feat any time she would gain a feat. You can take the form of a fox whose appearance is static and cannot be changed each time you assume this form. Your bite attack’s damage is reduced to 1d3 points of damage on a hit, but you gain a +10 racial bonus on Disguise checks made to appear as a fox. Changing from kitsune to fox shape is a standard action . This ability otherwise functions as beast shape II , and your ability scores change accordingly.",
    )
    val freeSpirit = FeatDef(
        id = "general_free_spirit",
        name = "Free Spirit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, any chaotic alignment. You gain a +2 morale bonus on saving throws made against mind-affecting effects and on all Escape Artist or grapple checks made to escape a grapple or to escape from bonds.",
    )
    val friendlySwitch = FeatDef(
        id = "general_friendly_switch",
        name = "Friendly Switch",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1. As part of your movement or as a 5-foot-step, you can move into the space occupied by an ally of your size or smaller, which displaces the ally into the space you just left. Your ally must be willing and able to move and able to occupy the space you were in. This movement does not provoke attacks of opportunity. This does not count toward your ally’s movement on his next turn.",
    )
    val frightfulShape = FeatDef(
        id = "general_frightful_shape",
        name = "Frightful Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 19),
            Prerequisite.MinBaseAttackBonus(9),
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Wis 19, base attack bonus +9, wild shape class feature. When you use wild shape , it is supernaturally ferocious and disquieting in appearance, such that when you attack a creature, you can use this ferocity to frighten observers. Opponents within 30 feet of you when you attack must succeed at a Will save (DC = 10 + half your character level + your Charisma modifier) to resist being affected by your frightful shape. On a failed save, creatures with fewer Hit Dice than you become shaken , or panicked if they have 4 Hit Dice or fewer; in either case, the effect lasts for a number of rounds equal to your character level. An opponent that succeeds at its saving throw is immune to your frightful shape for 24 hours. This is a mind-affecting fear effect.",
    )
    val furiousFinish = FeatDef(
        id = "general_furious_finish",
        name = "Furious Finish",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
            Prerequisite.HasFeat("vital_strike"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Rage class feature, Vital Strike , base attack bonus +6. While raging, when you use the Vital Strike feat, you can choose not to roll your damage dice and instead deal damage equal to the maximum roll possible on those damage dice. If you do, your rage immediately ends, and you are fatigued (even if you would not normally be).",
    )
    val galleySlave = FeatDef(
        id = "general_galley_slave",
        name = "Galley Slave",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("profession", 1),
        ),
        benefit = "Prerequisite: Profession (sailor) 1 rank, current or former galley slave You get a +2 circumstance bonus on Profession (sailor) made while aboard a ship with oars and rowers. When fighting on a ship, your first hit each battle gets a +2 damage bonus.",
    )
    val gazeReflection = FeatDef(
        id = "general_gaze_reflection",
        name = "Gaze Reflection",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 10),
        ),
        benefit = "Prerequisite: Spellcraft 10 ranks, bold stare and mesmerist tricks class features. When you avert your eyes from a creature with a gaze attack (including one produced by a spell like eyebite or burning gaze or by a magic item), you can roll twice and select the better result when checking to see whether you are exposed to that gaze attack and when rolling your miss chance on attacks made against that creature (the latter doesn’t stack with Blind-Fight ). In addition, as a swift action , you can expend one mesmerist trick to make yourself immune to that creature’s gaze until the beginning of your next turn. If you expend two mesmerist tricks instead, you gain immunity to that creature’s gaze and also reflect its gaze back at it, affecting it with its own gaze . A mesmerist’s hypnotic stare, a witch’s or hag’s evil eye , and a vampire’s dominate ability are treated as gaze attacks for the purpose of this feat, as are abilities that are triggered when looking at a creature, such as a nymph’s blinding beauty or a sea hag’s horrific appearance.",
    )
    val generalFeatsFilter = FeatDef(
        id = "general_general_feats_filter",
        name = "General Feats",
        types = setOf(FeatType.GENERAL),
        benefit = "If you have problems with the embedded version, please click here to open in a new window.",
    )
    val glidingSteps = FeatDef(
        id = "general_gliding_steps",
        name = "Gliding Steps",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasFeat("nimble_moves"),
        ),
        benefit = "Prerequisite: Dodge , Mobility , Nimble Moves , ki pool. If you have at least one ki point in your ki pool, when you move you do not provoke attacks of opportunity when leaving the first square of that movement. You can spend 1 ki point to avoid provoking attacks of opportunity during that entire move.",
    )
    val gloriousHeat = FeatDef(
        id = "general_glorious_heat",
        name = "Glorious Heat",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(5),
        ),
        benefit = "Prerequisite: Ability to cast divine spells, caster level 5th. When you cast a divine spell with the [fire] descriptor, choose a single ally within 30 feet that you can see. That ally heals a number of hit points equal to the level of the spell cast and gains a +1 morale bonus on attack rolls until the end of its next turn (see Editor’s Note at right.)",
    )
    val gnomeTrickster = FeatDef(
        id = "general_gnome_trickster",
        name = "Gnome Trickster",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, gnome , gnome magic racial trait. In addition to your normal gnome spell-like abilities , you also gain the following spell-like abilities : 1/day— mage hand and prestidigitation .",
    )
    val goUnnoticed = FeatDef(
        id = "general_go_unnoticed",
        name = "Go Unnoticed",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Dex 13, Small size or smaller. During the first round of combat, flat-footed opponents are considered not to have noticed you yet for the purposes of Stealth skill checks, allowing you to make a Stealth check that round to hide from them.",
    )
    val godlessHealing = FeatDef(
        id = "general_godless_healing",
        name = "Godless Healing",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Cannot have a patron deity. Once per day when you have half your total hit points or fewer, you may heal yourself of an amount of damage equal to 1d8 plus your total Hit Dice as a move action. This is a supernatural ability. You can take this feat more than once. Each time you do, you may heal yourself one additional time per day.",
    )
    val grantInitiative = FeatDef(
        id = "general_grant_initiative",
        name = "Grant Initiative",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_cunning_initiative"),
        ),
        benefit = "Prerequisite: Cunning initiative class feature. At the start of each encounter, you can either choose to keep the bonus granted to you by your Wisdom modifier on initiative checks or choose to give that bonus to one of your allies that you can see. You must make this choice before you or the ally you are granting the bonus to makes the initiative check.",
    )
    val grappledCaster = FeatDef(
        id = "general_grappled_caster",
        name = "Grappled Caster",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_casting"),
        ),
        benefit = "Prerequisite: Combat Casting . You gain a +4 bonus on concentration checks to cast spells while grappled . This bonus stacks with the bonus granted by Combat Casting .",
    )
    val graspingTail = FeatDef(
        id = "general_grasping_tail",
        name = "Grasping Tail",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: You must have a tail. You can use your tail to grab stowed items. While you cannot wield weapons with your tail, you can use it to retrieve small, stowed objects carried on your person as a swift action . If you have the prehensile tail tiefling racial trait, you can use your tail to grab unattended items within 5 feet or stowed objects carried on your person as a swift action ; you can hold such objects with your tail, though you cannot manipulate them with it (other than to put them in your hand).",
    )
    val greaterBlessEquipment = FeatDef(
        id = "general_greater_bless_equipment",
        name = "Greater Bless Equipment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_bless_equipment"),
            Prerequisite.HasFeat("general_improved_bless_equipment"),
            Prerequisite.MinCasterLevel(12),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Bless Equipment , Improved Bless Equipment , caster level 12th, channel energy class feature. The duration of your equipment blessings doubles. In addition, as a standard action you may bless up to two pieces of equipment within range with a single blessing, expending uses of channeled energy as if you had only blessed one item.",
    )
    val greaterChannelSmite = FeatDef(
        id = "general_greater_channel_smite",
        name = "Greater Channel Smite",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
            Prerequisite.HasFeat("channel_smite"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Channel energy class feature, Channel Smite , base attack bonus +8. Before making any melee attacks on your turn, you can use a swift action to expend one daily use of your channel energy class feature. The dice from your channel energy feature form a pool of damage dice you can access to further damage creatures normally harmed by the energy you are channeling— undead for positive energy, living creatures for negative energy. Prior to making each melee attack, allocate dice from the pool to be used as extra damage dice if you hit. Your target can make a Will save, as normal, to halve this extra damage. This extra damage is not multiplied when you score a critical hit . If you miss, the extra damage dice remain in your pool, but any dice left unexpended at the end of your turn are wasted.",
    )
    val greaterDirgeOfDoom = FeatDef(
        id = "general_greater_dirge_of_doom",
        name = "Greater Dirge of Doom",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_improved_dirge_of_doom"),
        ),
        benefit = "Prerequisite: Improved Dirge of Doom , ability to perform dirge of doom . The effect of your dirge of doom lingers with a target for 2 rounds after the creature leaves the dirge’s area of effect. If you use your dirge on a creature that is shaken , it becomes frightened . If you use it on a creature that is frightened , it becomes panicked . Once affected by this feat, a creature cannot be affected by it again for 24 hours. Fear effects on a creature end immediately once it leaves the area of dirge of doom . A fear effect cannot be made more extreme by dirge of doom and can be changed only to the frightened condition by the Improved Dirge of Doom feat.",
    )
    val greaterEldritchHeritage = FeatDef(
        id = "general_greater_eldritch_heritage",
        name = "Greater Eldritch Heritage",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 17),
            Prerequisite.HasFeat("general_eldritch_heritage"),
            Prerequisite.HasFeat("general_improved_eldritch_heritage"),
            Prerequisite.MinCharacterLevel(17),
        ),
        benefit = "Prerequisite: Cha 17, Eldritch Heritage , Improved Eldritch Heritage , character level 17th. You gain an additional power from the bloodline you selected with the Eldritch Heritage feat. You gain a 15th-level (or lower) sorcerer bloodline power that you do not already have. For purposes of using that power, treat your character level as your sorcerer level for all your sorcerer bloodline powers granted by this feat, Eldritch Heritage , and Improved Eldritch Heritage .",
    )
    val greaterElementalFocus = FeatDef(
        id = "general_greater_elemental_focus",
        name = "Greater Elemental Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_elemental_focus"),
        ),
        benefit = "Prerequisite: Elemental Focus. Add +1 to the Difficulty Class for all saving throws against spells that deal damage of the energy type you select. This bonus stacks with the bonus from Elemental Focus. You can gain this feat multiple times. Its effects do not stack. Each time you take this feat, it applies to a new energy type to which you have already applied the",
    )
    val greaterMercy = FeatDef(
        id = "general_greater_mercy",
        name = "Greater Mercy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasClassFeature("paladin_lay_on_hands"),
            Prerequisite.HasClassFeature("paladin_mercy"),
        ),
        benefit = "Prerequisite: Cha 13, lay on hands class feature, mercy class feature. When you use your lay on hands ability and the target of that ability does not have any conditions your mercies can remove, it instead heals an additional +1d6 points of damage.",
    )
    val greaterSkaldSVigor = FeatDef(
        id = "general_greater_skald_s_vigor",
        name = "Greater Skald’s Vigor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_skald_s_vigor"),
            Prerequisite.HasSkillRanks("perform", 10),
        ),
        benefit = "Prerequisite: Skald’s Vigor , Perform (song) 10 ranks. Your allies share in the fast healing granted by your Skald’s Vigor , starting in the round when you begin your performance. They must be able to hear the performance. If you stop maintaining the song, the fast healing ends immediately, even if other effects of your song linger.",
    )
    val greaterSpellSpecialization = FeatDef(
        id = "general_greater_spell_specialization",
        name = "Greater Spell Specialization",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("spell_focus"),
            Prerequisite.HasFeat("general_spell_specialization"),
        ),
        benefit = "Prerequisite: Int 13, Spell Focus , Spell Specialization , able to prepare 5th-level spells. By sacrificing a prepared spell of the same or higher level than your specialized spell, you may spontaneously cast your specialized spell. The specialized spell is treated as its normal level, regardless of the spell slot used to cast it. You may add a metamagic feat to the spell by increasing the spell slot and casting time , just like a cleric spontaneously casting a cure or inflict spell with a metamagic feat.",
    )
    val greaterWildEmpathy = FeatDef(
        id = "general_greater_wild_empathy",
        name = "Greater Wild Empathy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
            Prerequisite.HasClassFeature("ranger_wild_empathy"),
        ),
        benefit = "Prerequisite: Knowledge (nature) 5 ranks, wild empathy class feature. You gain a +2 insight bonus on wild empathy checks, and you may use wild empathy to duplicate an Intimidate check rather than a Diplomacy check. In addition, choose one of the following kinds of creatures: elementals , fey , lycanthropes , plants , or vermin . You may influence creatures of that type with wild empathy , if their Intelligence score is 1 or 2, or they do not possess an Intelligence score. Once you choose the type of creature, it cannot be changed. You may select this feat more than once. Each time, you may choose an additional creature type to influence.",
    )
    val greenFaithAcolyte = FeatDef(
        id = "general_green_faith_acolyte",
        name = "Green Faith Acolyte",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Follower of the Green Faith. Spells you cast that deal damage, channel negative energy, or otherwise harm life do not hurt normal or magical plants. In addition, whenever you cast a spell that utilizes, heals, or enhances normal or magical plants (such as entangle or plant growth), you cast the spell at +1 caster level.",
    )
    val groundling = FeatDef(
        id = "general_groundling",
        name = "Groundling",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, gnome , gnome magic racial trait. You can use speak with animals as a spell-like ability at will, but only to communicate with burrow ing animals like gophers, moles, and the like. You can still use your gnome speak with animals ability once per day to speak with any animal , as usual.",
    )
    val groupDeliverTouchSpellsTeamwork = FeatDef(
        id = "general_group_deliver_touch_spells_teamwork",
        name = "Group Deliver Touch Spells",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_group_shared_spells_teamwork"),
        ),
        benefit = "Prerequisite: Group Shared Spells , must have a familiar with the share spells and deliver touch spells abilities. You and any allies with this feat can cast spells through one another’s familiars as though each ally had the share spells ability with each other familiar . This feat otherwise functions as the share spells ability.",
    )
    val groupSharedSpellsTeamwork = FeatDef(
        id = "general_group_shared_spells_teamwork",
        name = "Group Shared Spells",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Familiar with the share spells ability. You and any of your allies with this feat can cast spells with a target of “you” on each other’s familiars as touch spells. Both the target familiar and that familiar’s master must be willing for the spell to take effect. You can cast spells on each other’s familiars even if the spells would not normally affect creatures of the targeted familiar’s type.",
    )
    val guidedHand = FeatDef(
        id = "general__guided_hand",
        name = "Guided Hand",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
            Prerequisite.HasFeat("channel_smite"),
        ),
        benefit = "Prerequisite: Channel energy class feature, Channel Smite , proficiency with your deity’s favored weapon. With your deity’s favored weapon, you can use your Wisdom modifier instead of your Strength or Dexterity modifier on attack rolls .",
    )
    val guildPartner = FeatDef(
        id = "general_guild_partner",
        name = "Guild Partner",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Associate (a guild). Whenever you are in a settlement that is the size of small town or larger, you can purchase (but not sell) items through your contacts. Treat your current settlement as though it were a metropolis to determine its base value and available magic items. You pay a 5% markup for such items, and orders take 3d6 days to be delivered through guild channels. You can pay an additional 1,000 gp to have your item magically delivered in 1d3 days instead.",
    )
    val gunslinger = FeatDef(
        id = "general_gunslinger",
        name = "Gunslinger",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Base attack bonus +4, Weapon Focus (any firearm), proficiency with any firearm. When you attack with a firearm, you do not provoke attacks of opportunity. Attacking with any kind of ranged weapon in a threatened square provokes attacks of opportunity.",
    )
    val gunsmithing = FeatDef(
        id = "general_gunsmithing",
        name = "Gunsmithing",
        types = setOf(FeatType.GENERAL),
        benefit = "If you have access to a gunsmith’s kit , you can create and restore firearms, craft bullets, and mix black powder for all types of firearms. You do not need to make a Craft check to create firearms and ammunition or to restore firearms. If you are a gunslinger , this feat grants the following additional benefit. You can use this feat to repair and restore your initial, battered weapon. It costs 300 gp and 1 day of work to upgrade it to a masterwork firearm of its type.",
    )
    val handSAutonomy = FeatDef(
        id = "general_hand_s_autonomy",
        name = "Hand’s Autonomy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_possessed_hand"),
        ),
        benefit = "Prerequisite: Possessed Hand . You reduce the penalties for fighting with two weapons (including fighting with double weapons or when throwing weapons from each hand) by 2, to a minimum penalty of –1. This benefit stacks with the Two-Weapon Fighting feat. When you are unconscious , paralyzed , asleep, or stunned , your possessed hand can still act on your behalf in a limited fashion. The hand uses your statistics when performing any action in this manner. The hand can’t take attacks of opportunity , but can draw attacks of opportunity from actions it takes. The hand can perform the following actions each turn on your initiative count.",
    )
    val handSDetachment = FeatDef(
        id = "general_hand_s_detachment",
        name = "Hand’s Detachment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_hand_s_autonomy"),
            Prerequisite.HasFeat("general_possessed_hand"),
        ),
        benefit = "Prerequisite: Hand’s Autonomy , Possessed Hand . You can remove your possessed hand, allowing the possessing spirit to animate and control its motion.",
    )
    val handSKnowledge = FeatDef(
        id = "general_hand_s_knowledge",
        name = "Hand’s Knowledge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_possessed_hand"),
        ),
        benefit = "Prerequisite: Possessed Hand . Select one Knowledge skill; this skill becomes a class skill for you. Additionally, select one of the following skills: Disable Device , Escape Artist , Heal , Sleight of Hand , or Use Magic Device . This skill becomes a class skill for you and you can attempt checks with the skill untrained.",
    )
    val handSSight = FeatDef(
        id = "general_hand_s_sight",
        name = "Hand’s Sight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_possessed_hand"),
        ),
        benefit = "Prerequisite: Possessed Hand . While your possessed hand isn’t carrying anything, you gain darkvision with a range of 60 feet and cannot be flanked .",
    )
    val harmonicSage = FeatDef(
        id = "general_harmonic_sage",
        name = "Harmonic Sage",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bard_bardic_performance"),
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Bardic performance class feature, Knowledge (engineering) 5 ranks. While inside an artificial structure, you can spend a free action to make a DC 15 Knowledge (engineering) check when you begin your bardic performance . Success on this check allows you to do one of the following. A bardic performance lasts only as long as you maintain it.",
    )
    val harmonicSpell = FeatDef(
        id = "general_harmonic_spell",
        name = "Harmonic Spell",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bardic performance ability. Whenever you cast a 1st or higher level spell while you are maintaining a bardic performance , you can maintain the bardic performance for that round without expending one of your rounds of performance for the day. In addition, you can switch from one bardic performance to another as a swift action when you cast a spell while maintaining a bardic performance.",
    )
    val harrowed = FeatDef(
        id = "general_harrowed",
        name = "Harrowed",
        types = setOf(FeatType.GENERAL),
        benefit = "You get a +1 bonus on all Will saves made to resist enchantment effects. Once per day, you may draw a card from a Harrow deck you own. At any one time for the rest of that day, you may apply a +2 bonus on any d20 roll modified by the card’s suit. For example, if you drew a card from the suit of Dexterity, you could apply this +2 bonus on an Initiative check, a Reflex save, a Dexterity-based skill check, or a ranged attack roll. You may assign this +2 bonus after you make the roll, but you must do so before you know whether the roll was a success or not.",
    )
    val harrowedSummoning = FeatDef(
        id = "general_harrowed_summoning",
        name = "Harrowed Summoning",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_harrowed"),
        ),
        benefit = "Prerequisite: Harrowed . When you cast a conjuration ( summoning ) spell or use a spell-like ability to summon one or more creatures, you can draw two random cards from a complete harrow deck you own. Doing so adds both a somatic component (if the spell does not already have one) and a focus component (the harrow deck) to the spell, but does not increase the spell’s casting time .",
    )
    val haruspicy = FeatDef(
        id = "general_haruspicy",
        name = "Haruspicy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 3),
        ),
        benefit = "Prerequisite: Knowledge (religion) 3 ranks. If you perform a successful coup de grace , you gain a +2 circumstance bonus on skill checks attempted as part of a single occult ritual or occult skill unlock performed within the next minute. Alternatively, you can instead gain a +1 caster level bonus on a single divination or necromancy spell. The ritual or spell must begin within 1 minute of the coup de grace .",
    )
    val hellknightAegis = FeatDef(
        id = "general_hellknight_aegis",
        name = "Hell Knight Aegis",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Heavy Armor Proficiency , base attack bonus +5, must swear allegiance to a Hell Knight order . Once per day as a full-round action , you can give your Hell Knight armor the broken condition. Upon doing so, you are affected by one of the following spells (your choice), using your character level as your caster level : break enchantment , neutralize poison , remove disease , or remove paralysis . Once you have used this benefit, your armor must be repaired as normal to restore its full bonus to your Armor Class and return its armor check penalty to normal.",
    )
    val hellknightObedience = FeatDef(
        id = "general_hellknight_obedience",
        name = "Hell Knight Obedience",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
        ),
        benefit = "Prerequisite: Knowledge (planes) 3 ranks, must swear allegiance to a single Hell Knight order . Upon taking this feat, you gain proficiency in all of your Hell Knight order ’s favored weapons. Additionally, by meditating and inflicting strenuous reckonings upon yourself, you unlock the power behind your order’s doctrine. Each Hell Knight order has its own unique reckoning—a trial of obedience and pain (described in Hell Knight order ). When coupled with the necessary reflection and meditation, this reckoning takes 1 hour per day to perform. Once you have performed your order’s reckoning, you gain the benefit of a special ability as indicated in the Reckoning entry for the Hell Knight order to which you’ve sworn allegiance. If you have at least 12 Hit Dice , you also gain the first boon granted by the Hell Knight order . If you have at least 16 Hit Dice , you also gain the Hell Knight order ’s second boon. If you have 20 Hit Dice or more, you also gain the Hell Knight order ’s third boon. Unless a specific duration or number of uses per day is listed in a boon’s description, the boon’s effects are constant.",
    )
    val hellknightObsession = FeatDef(
        id = "general_hellknight_obsession",
        name = "Hell Knight Obsession",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_hellknight_obedience"),
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
        ),
        benefit = "Prerequisite: Hell Knight Obedience , Knowledge (planes) 3 ranks, must swear allegiance to a single Hell Knight order . During your hour-long reckoning, if you choose to deal lethal damage to yourself, you reach a state of fantastic focus. Once during the next 24 hours, you can draw upon this focus to gain the benefits of any one of the following effects. To activate the ability, you must deal 1 point of lethal damage to yourself as a swift action (unless otherwise noted). Members of the Order of the Nail often install a sharp barb within their armor that deals this damage when the wearer is subject to a critical hit ; if you’re struck by a critical hit while wearing such armor , using this ability doesn’t require a swift action .",
    )
    val hellcatStealth = FeatDef(
        id = "general_hellcat_stealth",
        name = "Hellcat Stealth",
        types = setOf(FeatType.GENERAL),
        benefit = "You are difficult to see in the light.",
    )
    val helplessPrisonerGeneral = FeatDef(
        id = "general_helpless_prisoner_general",
        name = "Helpless Prisoner",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 5),
            Prerequisite.HasSkillRanks("escape_artist", 1),
        ),
        benefit = "Prerequisite: Bluff 5 ranks, Escape Artist 1 rank, gnome . When you are restrained or imprisoned, you can make a Bluff check against any one creature within 30 feet in which you emphasize both your own harmlessness and the pain or inconvenience of your current condition. If the creature knows you are dangerous, it adds a +4 bonus to its Sense Motive check. If you win the check, the target does something intended to make you a little more comfortable—or at least shut you up—that gives you a +5 bonus on your next Escape Artist check. At the GM’s discretion, an especially evil or cruel creature may gain a +2 bonus to its Sense Motive check to resist this ability. If it succeeds, it does something to make your bindings even more secure and less comfortable, giving you a –5 penalty on all Escape Artist checks made in those particular bonds.",
    )
    val heroicDefiance = FeatDef(
        id = "general_heroic_defiance",
        name = "Heroic Defiance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Diehard , Endurance , base Fortitude save +8. Once per day as an immediate action you can delay the onset of one harmful condition or affliction (such as panicked , paralyzed , stunned , and so on), including permanent and instantaneous conditions. Activating this feat delays the onset of the condition until the end of your next turn, after which time the condition takes its normal effect. This feat has no effect on hit point damage or ability damage .",
    )
    val heroicRecovery = FeatDef(
        id = "general_heroic_recovery",
        name = "Heroic Recovery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Diehard , Endurance , base Fortitude save +4. Once per day as a standard action you may attempt a new saving throw against a harmful condition or affliction requiring a Fortitude save that is affecting you. If this save against the affliction fails, there is no additional effect, but a successful save counts toward curing an affliction such as poison or disease . You cannot use this feat to recover from instantaneous effects, effects that do not allow a saving throw , or effects that do not require a Fortitude save.",
    )
    val heroSFortune = FeatDef(
        id = "general_hero_s_fortune",
        name = "Hero’s Fortune",
        types = setOf(FeatType.GENERAL),
        benefit = "You gain a hero point. The maximum number of hero points you can have at any one time is increased to 5. You can have no more than 3 hero points at one time. NPCs who take this Feat receive 1 hero point and can have up to 3 (not 5). See Hero Points for full details.",
    )
    val hiddenPresence = FeatDef(
        id = "general_hidden_presence",
        name = "Hidden Presence",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Int or Cha 17, ability to cast possession or greater possession . While possessing another creature, you can hide yourself from divinations and pass through wards such as magic circle against evil or the effects of a forbiddance spell. You must attempt a Will save against the spell (even if it doesn’t normally allow a saving throw). If you succeed, the spell treats you as if you were your host (for instance, divinations would reveal only the host’s alignment , and forbiddance keyed to the host’s alignment wouldn’t damage you). If your saving throw fails, the spell functions against you as normal; if the spell normally allows a save, your previous failure doesn’t count as a failed save against the spell’s normal effects.",
    )
    val hideWorker = FeatDef(
        id = "general_hide_worker",
        name = "Hide Worker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 3),
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
        ),
        benefit = "Prerequisite: Craft (armor) 3 ranks, Knowledge (nature) 3 ranks. You gain a +4 bonus on Craft (armor) checks to create armor or shields from the hides of living creatures (such as dragonhide ). If you succeed at a Craft (armor) check to create armor or shields from the hides of living creatures by 5 or more, you also decrease the cost to make the item by 10%.",
    )
    val hideOut = FeatDef(
        id = "general_hide_out",
        name = "Hide-Out",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Associate (an assassins guild). Anyone attempting Diplomacy or Survival checks to locate you takes a –10 penalty, and anyone attempting to scry upon you or magically divine your location must first succeed at a caster level check (DC = 15 + your character level). You can stay in your hide-out for up to 1 day per character level before you are forced to vacate.",
    )
    val highMagicFocusTeamwork = FeatDef(
        id = "general_high_magic_focus_teamwork",
        name = "High Magic Focus",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 7),
        ),
        benefit = "Prerequisite: Any metamagic feat , Spellcraft 7 ranks, ability to cast 2nd-level spells, human . With the help of allies who also have this feat, you can spontaneously apply metamagic feats to your spells without using a higher-level slot or increasing the casting time . Each ally must ready an action to cast the same spell you intend to cast. For each other ally within 30 feet who does so, you reduce the cost of the spontaneous metamagic feat by 1 level (to a minimum of 0, and you must have at least one ally assist you, even if the metamagic feat is normally a +0 adjustment). The allies don’t need to have the metamagic feat you choose to apply, and the effective level of the spell (after applying the metamagic feat ) can’t be higher than the highest level of spells you can cast.",
    )
    val hindranceDismissal = FeatDef(
        id = "general_hindrance_dismissal",
        name = "Hindrance Dismissal",
        types = setOf(FeatType.GENERAL),
        benefit = "You can dismiss any pit spell (such as create pit , hungry pit , spiked pit , and similar spells with ‘pit’ in their names) or wall spell (such as wall of fire , wall of ice , and similar spells with ‘wall’ in their names) you cast. The spells must have a duration of at least 1 round. This ability follows the normal rules for dismissing spells, allowing you to dismiss conjured pits and walls as a standard action . Several pit and wall spells cannot be dismissed without the use of this feat.",
    )
    val hymnSinger = FeatDef(
        id = "general_hymn_singer",
        name = "Hymn Singer",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bardic performance , good alignment , worshiper of a good deity. When using bardic performance , you may choose to play, recite, or sing a religious song or piece of scripture of your faith. Each round of bardic performance you spend in this way, you count as presenting a holy symbol , chanting prayers, or ringing a hand bell for the purpose of keeping vampires at bay.",
    )
    val iceClimber = FeatDef(
        id = "general_ice_climber",
        name = "Ice Climber",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("general_arctic_adaptation"), Prerequisite.HasFeat("general_mountaineer"))),
            Prerequisite.HasSkillRanks("climb", 2),
        ),
        benefit = "Prerequisite: Arctic Adaptation or Mountaineer ; Climb 2 ranks. When moving across a slippery surface (including but not limited to icy surfaces), you gain a +5 bonus on Climb checks and on Acrobatics checks to maintain your balance. If you fail a Climb check, you fall only if you fail the check by 10 or more. You also gain a +5 bonus on Perception checks to notice an avalanche and a +2 circumstance bonus on Reflex saves to avoid an avalanche.",
    )
    val imperialConscript = FeatDef(
        id = "general_imperial_conscript",
        name = "Imperial Conscript",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Imperial serf in service to a lord When wielding a farm implement (such as a hand axe, pick, pitchfork, or scythe) as a weapon, you get a +1 bonus on damage rolls. When fighting alongside other conscripts you get a +1 bonus on initiative checks.",
    )
    val imperialKnight = FeatDef(
        id = "general_imperial_knight",
        name = "Imperial Knight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Base attack bonus +6, heavy armor proficiency , proficient in a martial weapon You gain a cohort as if you had selected the Leadership feat; this cohort is a human or halfling commoner, expert, or warrior with the Imperial Squire feat. When within 10 feet of your squire, you get a +2 bonus on initiative checks and a +1 dodge bonus to AC.",
    )
    val imperialSquire = FeatDef(
        id = "general_imperial_squire",
        name = "Imperial Squire",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, proficient in a martial weapon When within 50 feet of a mounted ally with the Mounted Combat feat, you get a +2 bonus on initiative . If this ally is injured, you gain a +1 dodge bonus on AC as long as you are within 10 feet of him.",
    )
    val implantBomb = FeatDef(
        id = "general_implant_bomb",
        name = "Implant Bomb",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("heal", 5),
        ),
        benefit = "Prerequisite: Heal 5 ranks, delayed bomb alchemist discovery. You may implant a bomb in a willing or helpless creature (a mindless creature under your control, such as a zombie , counts as willing for this purpose). This takes 1 hour and expends 1 use of your bomb ability for the day. When the implanted creature dies or is destroyed, the bomb detonates in the creature’s square as if it were a delayed bomb set by you (though you can set the bomb’s damage to less than your normal bomb damage). You can use any bomb-affecting discoveries on this implanted bomb (acid bomb, frost bomb, smoke bomb, and so on) as normal. The bomb automatically detonates 24 hours after you implant it in the creature.",
    )
    val implementFocus = FeatDef(
        id = "general_implement_focus",
        name = "Implement Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("occultist", 3),
        ),
        benefit = "Prerequisite: Occultist level 3rd. Select one of your implement schools. When you spend generic focus to activate focus powers with one of that school’s implements, the focus powers cost their listed amount of mental focus. Any focus power activated with generic focus costs twice as much focus to use and maintain. You can take this feat multiple times. Each time, you must select a different implement school.",
    )
    val improvedBlessEquipment = FeatDef(
        id = "general_improved_bless_equipment",
        name = "Improved Bless Equipment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_bless_equipment"),
            Prerequisite.MinCasterLevel(9),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Bless Equipment , caster level 9th, channel energy class feature. The number of uses of channeled energy you must expend to bless a piece of equipment using Bless Equipment and Align Equipment decreases by one (to a minimum of one use of channel energy per blessing).",
    )
    val improvedConcealSpell = FeatDef(
        id = "general_improved_conceal_spell",
        name = "Improved Conceal Spell",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_conceal_spell"),
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasSkillRanks("bluff", 5),
            Prerequisite.HasSkillRanks("disguise", 5),
            Prerequisite.HasSkillRanks("sleight_of_hand", 10),
        ),
        benefit = "Prerequisite: Conceal Spell , Deceitful , Bluff 5 ranks, Disguise 5 ranks, Sleight of Hand 10 ranks, ability to cast 3rd-level spells or use a 3rd-level spell-like ability . When you use Conceal Spell , creatures no longer gain a bonus equal to the level of the spell or spell-like ability on their checks to notice the hidden spell. Creatures attempting to notice a spell hidden with Conceal Spell gain a bonus equal to the level of the spell or spell-like ability on their Perception , Sense Motive , and Spellcraft checks.",
    )
    val improvedDirgeOfDoom = FeatDef(
        id = "general_improved_dirge_of_doom",
        name = "Improved Dirge of Doom",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to perform dirge of doom . The range of your dirge of doom ability is extended to 60 feet. Additionally, if a creature is shaken from another effect, the effect of your dirge of doom is changed to frightened for that specific creature. This benefit cannot cause a creature to become panicked , even if a target is already frightened from another effect. Once affected by this feat, a creature cannot be affected by it again for 24 hours. The range of dirge of doom is 30 feet. A creature that is already shaken cannot become frightened by dirge of doom .",
    )
    val improvedDuckAndCoverTeamwork = FeatDef(
        id = "general_improved_duck_and_cover_teamwork",
        name = "Improved Duck and Cover",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_duck_and_cover_teamwork"),
        ),
        benefit = "Prerequisite: Duck and Cover . Whenever you use Duck and Cover , your ally has evasion or improved evasion , and your ally’s saving throw roll succeeds, half of the damage you would have taken is transferred to your ally. (This damage is not reduced by the ally’s evasion or improved evasion .)",
    )
    val improvedEldritchHeritage = FeatDef(
        id = "general_improved_eldritch_heritage",
        name = "Improved Eldritch Heritage",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
            Prerequisite.HasFeat("general_eldritch_heritage"),
            Prerequisite.MinCharacterLevel(11),
        ),
        benefit = "Prerequisite: Cha 15, Eldritch Heritage , character level 11th. You gain either the 3rd-level or the 9th-level power (your choice) of the bloodline you selected with the Eldritch Heritage feat. For purposes of using that power, treat your sorcerer level as equal to your character level – 2, even if you have levels in sorcerer . You do not gain any of the other bloodline abilities. You may select this feat multiple times. Its effects do not stack. Each time you select the feat, it applies to a different bloodline power for that bloodline available at sorcerer level 3 or 9.",
    )
    val improvedFamiliarBond = FeatDef(
        id = "general_improved_familiar_bond",
        name = "Improved Familiar Bond",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_familiar_bond"),
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Familiar Bond , Iron Will . Your familiar gains all the normal abilities available to a familiar of a wizard with a level equal to your total Hit Dice . You also gain the special ability normally gained by a master of your type of familiar .",
    )
    val improvedFiendishDarkness = FeatDef(
        id = "general_improved_fiendish_darkness",
        name = "Improved Fiendish Darkness",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_fiendish_darkness"),
            Prerequisite.MinCasterLevel(3),
        ),
        benefit = "Prerequisite: Fiendish Darkness , darkness spell-like ability , caster level 3rd, tiefling . You gain a +2 bonus to your effective caster level when using your darkness spell-like ability . In addition, whenever you cast a spell with the [evil] descriptor that targets another creature, you can spend a swift action to apply the effects of your darkness spell-like ability to the spell cast, with the darkness effect centered on the spell’s target. Using the darkness spell-like ability in this way expends all three uses of it for the day, and it cannot be used if fewer than three uses of it remain for that day.",
    )
    val improvedFiendishSorcery = FeatDef(
        id = "general_improved_fiendish_sorcery",
        name = "Improved Fiendish Sorcery",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Fiendish sorcery racial trait, tiefling . If you are a sorcerer and possess the rakshasa bloodline or shadow bloodline , treat your Charisma score as 2 points higher for all sorcerer class abilities.",
    )
    val improvedFlexibleWizardry = FeatDef(
        id = "general_improved_flexible_wizardry",
        name = "Improved Flexible Wizardry",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_flexible_wizardry"),
            Prerequisite.HasFeat("spell_mastery"),
            Prerequisite.HasClassLevel("wizard", 8),
        ),
        benefit = "Prerequisite: Flexible Wizardry , Spell Mastery , wizard level 8th. When you use Flexible Wizardry , you can flexibly prepare a number of spell slots equal to your Intelligence modifier + 4. Furthermore, you can finalize one of these slots with a standard action instead of a full-round action .",
    )
    val improvedLegendaryInfluence = FeatDef(
        id = "general_improved_legendary_influence",
        name = "Improved Legendary Influence",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_legendary_influence"),
        ),
        benefit = "Prerequisite: Legendary Influence , lesser spirit power and propitiation class features. For each spirit you can channel, choose a second feat other than an item creation feat. Whenever you allow a spirit to gain 1 point of influence over you to gain that spirit’s associated feat via Legendary Influence , you can allow that spirit to gain 1 additional point of influence over you to gain the second feat.",
    )
    val improvedMonsterLore = FeatDef(
        id = "general_improved_monster_lore",
        name = "Improved Monster Lore",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_monster_lore"),
        ),
        benefit = "Prerequisite: Monster lore class feature. You gain a sacred bonus on all skill checks to identify the abilities and weaknesses of creatures equal to 1/2 your level in classes that grant you the monster lore class feature.",
    )
    val improvedNaturalPoisonHarvester = FeatDef(
        id = "general_improved_natural_poison_harvester",
        name = "Improved Natural Poison Harvester",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_natural_poison_harvester"),
            Prerequisite.HasSkillRanks("craft", 9),
            Prerequisite.HasSkillRanks("survival", 9),
        ),
        benefit = "Prerequisite: Natural Poison Harvester, Craft (alchemy) 9 ranks, Survival 9 ranks. When you successfully harvest poison from a hazard or dead creature, you gain an additional 1d4 doses of poison .",
    )
    val improvedPlaneShift = FeatDef(
        id = "general_improved_plane_shift",
        name = "Improved Plane Shift",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("wizard", 9),
        ),
        benefit = "Prerequisite: Wizard level 9th. Add plane shift to your spell list and to your spellbook as a 5th-level wizard spell. The time required for you to identify a portal’s destination is reduced to 1 round. A wizard can select this as a wizard bonus feat. Plane shift is a 7th-level wizard spell.",
    )
    val improvedShareSpells = FeatDef(
        id = "general_improved_share_spells",
        name = "Improved Share Spells",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 10),
        ),
        benefit = "Prerequisite: Spellcraft 10 ranks, ability to acquire an animal companion, eidolon, familiar, or special mount. Any non-instantaneous spell (but not any spell-like ability ) you cast on yourself can also affect a creature bonded to you (such as an animal companion, eidolon, familiar, or special mount). The creature must be within 5 feet of you at the time of casting to receive the benefit. The spell’s duration is halved between you and your bonded creature (for example, a spell with a duration of 1 hour has a duration of 30 minutes for both you and your bonded creature).",
    )
    val improvedSpellSharingTeamwork = FeatDef(
        id = "general_improved_spell_sharing_teamwork",
        name = "Improved Spell Sharing",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Ability to acquire an animal companion , eidolon , familiar , or special mount. When you are adjacent to or sharing a square with your companion creature and that companion creature has this feat, you can cast a spell on yourself and divide the duration evenly between yourself and the companion creature. You can use this feat only on spells with a duration of at least 2 rounds. For example, you could cast bull’s strength on yourself, and instead of the spell lasting 1 minute per level on yourself, it lasts 5 rounds per level on yourself and 5 rounds per level on your companion.",
    )
    val improvedStalwart = FeatDef(
        id = "general_improved_stalwart",
        name = "Improved Stalwart",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
            Prerequisite.HasFeat("general_stalwart"),
            Prerequisite.MinBaseAttackBonus(11),
        ),
        benefit = "Prerequisite: Diehard , Endurance , Stalwart , base attack bonus +11. Double the DR you gain from Stalwart, to a maximum of DR 10/—.",
    )
    val improvedStonecunning = FeatDef(
        id = "general_improved_stonecunning",
        name = "Improved Stonecunning",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13, dwarf , stonecunning racial trait. You receive a +4 bonus on Perception checks to notice unusual stonework. This bonus replaces the stonecunning ability’s normal bonus on Perception checks.",
    )
    val improvedStudiedCombatant = FeatDef(
        id = "general_improved_studied_combatant",
        name = "Improved Studied Combatant",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("general_amateur_investigator"),
            Prerequisite.HasFeat("general_studied_combatant"),
            Prerequisite.MinBaseAttackBonus(8),
        ),
        benefit = "Prerequisite: Int 13, Amateur Investigator , Studied Combatant , base attack bonus +8, 1 rank in at least one Knowledge skill, no levels in a class that has the inspiration class feature. Your bonuses for Studied Combatant increase to a +4 insight bonus on melee attack rolls and a +4 bonus on damage rolls. This feat otherwise works like the Studied Combatant feat.",
    )
    val improvisationalHealer = FeatDef(
        id = "general_improvisational_healer",
        name = "Improvisational Healer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("heal", 1),
        ),
        benefit = "Prerequisite: Heal 1 rank. When attempting a Heal check that normally requires a healer’s kit , you don’t take a penalty on the check for not having a healer’s kit . When you use a healer’s kit , you can augment it with improvised supplies, gaining an additional +2 circumstance bonus on your check. Finally, you can treat any potion of cure light wounds , potion of cure moderate wounds , or potion of cure serious wounds you drink yourself or administer to another character as though its caster level were equal to the number of ranks you have in the Heal skill. The spell’s normal limitations apply; for example, a potion of cure light wounds can cure a maximum of 1d8+5 points of damage, even if you have more than 5 ranks in the Heal skill.",
    )
    val incorporealIntuition = FeatDef(
        id = "general_incorporeal_intuition",
        name = "Incorporeal Intuition",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_spirit_sense"),
        ),
        benefit = "Prerequisite: Psychic Sensitivity or the ability to cast psychic spells, Spirit Sense. You can sense the presence and movement of incorporeal creatures though solid walls, as long as that incorporeal creature is adjacent to you. When you sense a creature in this way, you can attempt a Knowledge (religion) check to identify the creature and its special powers or vulnerabilities , with a –5 penalty. When you sense an incorporeal creature with this ability and use a readied action to attack it when it attacks from inside the wall, it doesn’t gain cover against your attack. Incorporeal creatures are silent unless they choose to make a sound and are thus almost impossible to detect when inside a solid wall. When readying to attack an incorporeal creature in a solid wall, it gains cover against your attack.",
    )
    val infectiousWeapons = FeatDef(
        id = "general_infectious_weapons",
        name = "Infectious Weapons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cause disease with a natural weapon via an extraordinary or supernatural ability. Creatures damaged by your ranged and melee weapon attacks have a chance to contract disease , as though they were damaged with your disease -spreading natural weapon .",
    )
    val innerLight = FeatDef(
        id = "general_inner_light",
        name = "Inner Light",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Aasimar , daylight spell-like ability . Whenever you cast your daylight spell-like ability , you do so as if your caster level were one higher.",
    )
    val insightfulAdvice = FeatDef(
        id = "general_insightful_advice",
        name = "Insightful Advice",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perform", 3),
        ),
        benefit = "Prerequisite: Perform (oratory) 3 ranks. You can attempt a skill check to aid an ally within 30 feet with a skill in which you are trained. This takes 1 minute, and during that time, you need only speak and be heard by your chosen ally to offer this aid. The bonus you grant is +2, regardless of any other effects that would alter your aid another bonus. This bonus applies to all checks the ally attempts with that skill for 1 day and does not stack with any other aid another bonus. Whether you succeed at or fail the skill check to aid another , you can attempt to use this ability only once per day for each ally.",
    )
    val insightfulDelivery = FeatDef(
        id = "general_insightful_delivery",
        name = "Insightful Delivery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_poison_use"),
        ),
        benefit = "Prerequisite: Poison use class feature, studied strike +4d6. When you use a poisoned weapon to attempt an attack in conjunction with studied strike , the DC to resist the poison increases by half the number of your studied strike dice.",
    )
    val insightfulGaze = FeatDef(
        id = "general_insightful_gaze",
        name = "Insightful Gaze",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_stern_gaze"),
            Prerequisite.HasSkillRanks("sense_motive", 5),
        ),
        benefit = "Prerequisite: Stern gaze class feature, Sense Motive 5 ranks. Whenever you make a Sense Motive check to oppose someone’s Bluff check, you can roll two dice and take the higher result.",
    )
    val inspiredAlchemy = FeatDef(
        id = "general_inspired_alchemy",
        name = "Inspired Alchemy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_alchemy"),
            Prerequisite.HasClassFeature("investigator_inspiration"),
        ),
        benefit = "Prerequisite: Ability to create 2nd-level extracts, alchemy class feature, inspiration class feature. You can recreate an extract that you consumed during the past hour. You must spend 10 minutes and expend a number of uses of inspiration equal to the level of the extract’s formula to do so. When you recreate an extract in this way, it does not count toward the number of extracts you can prepare in a day.",
    )
    val inspiredStrike = FeatDef(
        id = "general_inspired_strike",
        name = "Inspired Strike",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("investigator_studied_combat"),
        ),
        benefit = "Prerequisite: Studied combat class feature. When you damage a creature by using the studied combat class feature, you can expend one use of inspiration to roll an inspiration die and increase the damage by the number rolled.",
    )
    val inspiredByFear = FeatDef(
        id = "general_inspired_by_fear",
        name = "Inspired by Fear",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to perform dirge of doom . Allies in the area of your dirge of doom receive a +4 morale bonus on saving throws against fear effects. At least one enemy must be in the dirge’s area and become shaken by the dirge for you and your allies to receive this bonus.",
    )
    val inspiringMentor = FeatDef(
        id = "general_inspiring_mentor",
        name = "Inspiring Mentor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, inspire competence bardic performance . Inspire competence now affects all allies within 30 feet who can hear your performance, as long as they are attempting the skill you’ve selected. Inspire competence only affects one ally.",
    )
    val inspiringTalentTeamwork = FeatDef(
        id = "general_inspiring_talent_teamwork",
        name = "Inspiring Talent",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Half-elf, adaptability or ancestral arms racial trait. Whenever you are within 30 feet of an ally who also has this feat, you gain the following benefits. If the ally has a Skill Focus feat, you also count as having that feat for the purpose of the following skill uses: Acrobatics checks to move through threatened squares, Bluff checks to feint , Escape Artist checks to escape a grapple , Intimidate checks to demoralize, Knowledge checks to identify a monster, and Perception checks to notice a creature using Stealth .",
    )
    val instantJudgment = FeatDef(
        id = "general_instant_judgment",
        name = "Instant Judgment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_second_judgment"),
        ),
        benefit = "Prerequisite: Second judgment class feature. You can spend an immediate action to pronounce a judgment or change an active judgment . Pronouncing or changing a judgment requires a swift action .",
    )
    val intimidatingBane = FeatDef(
        id = "general_intimidating_bane",
        name = "Intimidating Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
            Prerequisite.HasFeat("dazzling_display"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.MinCharacterLevel(8),
        ),
        benefit = "Prerequisite: Bane class feature, Dazzling Display , Weapon Focus , character level 8th. Whenever you use Dazzling Display while your bane feature is active, you gain a +2 bonus on the Intimidate check that Dazzling Display allows against creatures of the type your bane weapon currently affects. Such creatures remain shaken while your bane feature is still active and effective against their creature type.",
    )
    val intimidatingGaze = FeatDef(
        id = "general_intimidating_gaze",
        name = "Intimidating Gaze",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_stern_gaze"),
            Prerequisite.HasSkillRanks("intimidate", 5),
        ),
        benefit = "Prerequisite: Cha 13+, stern gaze class feature, Intimidate 5 ranks. Once per day, as a free action , when making an Intimidate skill check, you can roll two dice and take the higher result.",
    )
    val intimidatingPerformance = FeatDef(
        id = "general_intimidating_performance",
        name = "Intimidating Performance",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to start a performance (or raging song ) as a move action , bardic performance or raging song class feature. When you start a performance (or a raging song ) as a move or swift action , you can use a standard action to demoralize a foe, attempting a Perform check appropriate to your performance in place of the Intimidate check. Your performance must be one with an audible component.",
    )
    val intoxicatingFlattery = FeatDef(
        id = "general_intoxicating_flattery",
        name = "Intoxicating Flattery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deceitful"),
            Prerequisite.HasSkillRanks("bluff", 5),
        ),
        benefit = "Prerequisite: Deceitful , Bluff 5 ranks. You can flatter a creature in a protracted interaction (taking at least 1 minute) to bestow in them an inflated sense of self worth that muddles their judgment .",
    )
    val intrusivePresence = FeatDef(
        id = "general_intrusive_presence",
        name = "Intrusive Presence",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_hidden_presence"),
            Prerequisite.HasFeat("general_manipulative_presence"),
        ),
        benefit = "Prerequisite: Int or Cha 21, Hidden Presence , Manipulative Presence , ability to cast possession or greater possession . You can use detect thoughts at will as a spell-like ability against a host creature you possess. The host receives no saving throw, and the effect functions as if you had concentrated for 3 rounds. You can also use seek thoughts on your host as a spell-like ability once during the possession. The host can attempt a Will save with a DC equal to the DC of the original possession effect.",
    )
    val invokePrimalInstinctGeneral = FeatDef(
        id = "general_invoke_primal_instinct_general",
        name = "Invoke Primal Instinct",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Bluff 1 rank, wild shape class feature, gnome . As a standard action , you can pantomime or describe predator- or prey-like behavior, expend one of your uses of wild shape , and make a Bluff check. All creatures within 30 feet that fail a Will save against your Bluff check DC regard you as a figure of either fear or contempt (your choice applies to all affected creatures). If you choose fear, the targets are frightened for 1 round per druid level. If you choose contempt, the targets consider you harmless for 1 minute, ignoring you unless you attack them or take a threatening action.",
    )
    val ironcladLogic = FeatDef(
        id = "general_ironclad_logic",
        name = "Ironclad Logic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 19),
            Prerequisite.HasSkillRanks("diplomacy", 3),
        ),
        benefit = "Prerequisite: Int 19, Diplomacy 3 ranks. You gain a +4 bonus on Diplomacy checks whenever you add your Charisma modifier on those checks.",
    )
    val ironguts = FeatDef(
        id = "general_ironguts",
        name = "Ironguts",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13; dwarf , half-orc , or orc . You gain a +2 racial bonus on saving throws against any effect causing the nauseated or sickened conditions and against all ingested poisons (but not other poisons). In addition, you receive a +2 bonus on Survival skill checks to find food for yourself (and only yourself ).",
    )
    val ironhide = FeatDef(
        id = "general_ironhide",
        name = "Ironhide",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13; dwarf , half-orc , or orc . You gain a +1 natural armor bonus due to your unusually tough hide.",
    )
    val hermeanBlood = FeatDef(
        id = "general_hermean_blood",
        name = "Island Blood",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: You may only gain this feat at 1st level. Though you may not know it, the blood of greatness flows in your veins. Pick two skills that share the same associated ability score. Those skills are always considered class skills for you. It’s possible that Island agents may come looking for you, either to evaluate you for an invitation or to cover up an embarrassing dalliance, as determined by the GM’s whim.",
    )
    val jinxAlchemy = FeatDef(
        id = "general_jinx_alchemy",
        name = "Jinx Alchemy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("alchemist_swift_alchemy"),
        ),
        benefit = "Prerequisite: Swift alchemy class feature, Halfling Jinx alternate racial trait . A jinxed creature cannot benefit from the effects of potions , elixirs, or any other substance that he must ingest in order to activate . This includes alchemical substances such as antitoxin, but not extracts, mutagens, or other alchemist class abilities that only affect the alchemist . A jinxed creature still takes any penalties and detrimental effects from ingested compounds or poisons.",
    )
    val judgmentSurge = FeatDef(
        id = "general_judgment_surge",
        name = "Judgment Surge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_judgment"),
        ),
        benefit = "Prerequisite: Judgment class feature Once per day, you can treat your class level for your judgment class feature as if it were 3 higher than normal. If you have multiple judgments active at the same time, this benefit applies to all of them.",
    )
    val jujuWayTeamwork = FeatDef(
        id = "general_juju_way_teamwork",
        name = "Juju Way",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 3),
        ),
        benefit = "Prerequisite: Knowledge (religion) 3 ranks, human . You can cast spells with the range of “touch” at a range of 20 feet if the recipient is a willing ally who also has this feat.",
    )
    val jungleSurvivalist = FeatDef(
        id = "general_jungle_survivalist",
        name = "Jungle Survivalist",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain (jungle) class feature. You gain a +2 bonus on saving throws against diseases, poisons, and the distraction ability of creatures with the swarm subtype. You also gain a +2 bonus on Acrobatics and Climb checks when climbing trees and a +2 bonus on Perception checks against creatures that gain a racial bonus on Stealth checks in vegetation.",
    )
    val keenScent = FeatDef(
        id = "general_keen_scent",
        name = "Keen Scent",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13, half-orc or orc . You gain the scent special ability.",
    )
    val keifEuphoria = FeatDef(
        id = "general_keif_euphoria",
        name = "Keif Euphoria",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Sahir-Afiyun or keif addict. When you take a dose of keif, in addition to its normal initial effect, you gain a +2 bonus on saves against emotion and fear effects. Once per day, if you fail a saving throw against an emotion or fear effect while you are under the initial effect of keif, you can attempt another saving throw 1 round later at the same DC.",
    )
    val keifHealing = FeatDef(
        id = "general_keif_healing",
        name = "Keif Healing",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Sahir-Afiyun or keif addict. When you take a dose of keif, in addition to its normal initial effect, you gain a number of temporary hit points equal to your total Hit Dice for 1 hour. Temporary hit points gained from additional doses of keif do not stack.",
    )
    val keifMagic = FeatDef(
        id = "general_keif_magic",
        name = "Keif Magic",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Able to cast 2nd-level spells, keif user, and Spell Focus ( enchantment ) or Spell Focus ( necromancy ). You can easily recognize all forms of keif, including tainted or false forms, and gain a +5 competence bonus to Appraise checks made to determine the value of keif or realize that a substance is not the real thing. You gain a +1 bonus on Fortitude saving throws and a +2 bonus on saving throws against poison . This feat counts as the Endurance feat for the purpose of qualifying for the Diehard feat. “Keif” is a fictional drug much like cannabis.",
    )
    val keifRejuvenation = FeatDef(
        id = "general_keif_rejuvenation",
        name = "Keif Rejuvenation",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Sahir-Afiyun or keif addict. If you are brought to 0 or fewer hit points while under the initial effect of keif, you can end the drug’s initial effect as an immediate action . If you do, you gain a number of temporary hit points equal to your Constitution score.",
    )
    val kiStand = FeatDef(
        id = "general_ki_stand",
        name = "Ki Stand",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ki pool. While you have at least 1 ki point in your ki pool, you can stand up as a swift action that provokes attacks of opportunity .",
    )
    val kineticCounter = FeatDef(
        id = "general_kinetic_counter",
        name = "Kinetic Counter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("kineticist_kinetic_blast"),
        ),
        benefit = "Prerequisite: Cold simple blast, fire simple blast, or water simple blast; kinetic blast class feature. You can ready an action to use your blast to counter an opponent’s elemental abilities. If you ready a fire simple blast, you can counter any spell or activated extraordinary, supernatural , or spell-like ability that has the water or ice descriptor, and if you ready a cold or water simple blast, you can counter any spell or activated extraordinary, supernatural , or spell-like ability that has the fire descriptor . In order to successfully counter the effect, you must succeed at a caster level check with a DC equal to either 11 + the opponent’s caster level (for spells and spell-like abilities ) or 11 + the opponent’s Hit Dice (for extraordinary and supernatural abilities). Against spells and spell-like abilities , treat a success as if you had counterspelled the effect using dispel magic . Against activated supernatural and extraordinary abilities , a successful kinetic counter negates the ability’s effect entirely while still expending the ability. For example, if a pyrokineticist succeeds at her caster level check against a white dragon’s breath weapon, she negates the breath weapon’s effect in the entire area, and the dragon must wait 1d4 rounds to use its breath weapon again.",
    )
    val kineticLeap = FeatDef(
        id = "general_kinetic_leap",
        name = "Kinetic Leap",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 3),
            Prerequisite.HasClassFeature("kineticist_kinetic_blast"),
        ),
        benefit = "Prerequisite: Acrobatics 3 ranks, kinetic blast class feature. Once per day as a swift action , you can conjure a burst of energy from your kinetic blast to help you jump a long distance, adding a +10 bonus on your Acrobatics check to jump; if you have at least 10 ranks in Acrobatics , the bonus increases to +20. By accepting 1 point of burn, you can use this ability at will until your burn is removed.",
    )
    val kinslayer = FeatDef(
        id = "general_kinslayer",
        name = "Kinslayer",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Knowledge 3 ranks (see special), evil alignment . Your attacks deal an additional 1d6 points of precision damage against creatures that have the same creature type (and subtype, if applicable) as you. This bonus damage stacks with other sources of precision damage, such as sneak attack . If you have more than one subtype, you must choose one of them—this feat applies only to targets of that subtype. Once made, this choice can’t be changed. The Knowledge skill used to qualify for this feat must be appropriate for identifying creatures of your type.",
    )
    val knockoutArtist = FeatDef(
        id = "general_knockout_artist",
        name = "Knockout Artist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("rogue_sneak_attack"),
            Prerequisite.HasFeat("improved_unarmed_strike"),
        ),
        benefit = "Prerequisite: Sneak attack class feature, Improved Unarmed Strike . When you use your unarmed strike to deal nonlethal damage and sneak attack damage to an opponent denied his Dexterity bonus to AC, you gain a +1 bonus on the damage roll per each sneak attack damage die you roll.",
    )
    val layOfTheLand = FeatDef(
        id = "general_lay_of_the_land",
        name = "Lay of the Land",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("hunter_animal_focus"),
            Prerequisite.HasClassFeature("ranger_wild_empathy"),
        ),
        benefit = "Prerequisite: Animal focus class feature, wild empathy class feature. You gain a favored terrain as the ranger ability of the same name, though the favored terrain bonuses you receive do not increase with your level. This ability counts as the favored terrain class feature for the purposes of prerequisites and other effects. You can select this feat up to four times. Each time you take it, you apply it to a different terrain. Unlike with the ranger’s favored terrain class feature, the bonuses you gain for previously chosen terrains do not increase.",
    )
    val leafSinger = FeatDef(
        id = "general_leaf_singer",
        name = "Leaf Singer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasClassFeature("bard_bardic_performance"),
        ),
        benefit = "Prerequisite: Cha 13, bardic performance class feature, elf or half-elf . When you use bardic performance with audible components in a forest, the range or area of your chosen performance is doubled. In addition, the DC for saving throws against your bardic performance is increased by +2 for creatures of the fey type, regardless of where the performance occurs.",
    )
    val learnRangerTrap = FeatDef(
        id = "general_learn_ranger_trap",
        name = "Learn Ranger Trap",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("survival", 5),
        ),
        benefit = "Prerequisite: Survival 5 ranks. Select one ranger trap . You may use this trap a number of times per day equal to your Wisdom bonus (minimum 1). The DC for your trap is equal to 10 + 1/2 your character’s level + your Wisdom bonus, and it lasts 1 day per two character levels. A ranger may use ranger traps a number of times per day equal to 1/2 his ranger level plus his Wisdom bonus.",
    )
    val legendaryInfluence = FeatDef(
        id = "general_legendary_influence",
        name = "Legendary Influence",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Lesser spirit power class feature. Immediately select one feat (other than an item creation feat) for each spirit you can channel. Whenever you perform a seance to channel a spirit, you can allow the spirit to gain 1 point of influence over you to gain access to that spirit’s Legendary Influence feat for as long as you channel that spirit. You can use this bonus feat as a prerequisite for any feats granted by a spirit power (such as the champion’s legendary champion ability), but not for any other feats.",
    )
    val letterFuryGoblin = FeatDef(
        id = "general_letter_fury_goblin",
        name = "Letter Fury",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Goblin , rage class feature. If someone reads or writes in your presence (including casting spells like glyph of warding or symbol) you can, as an immediate action , choose to activate your rage class ability for 1 round. This round of rage does not count toward the total number of rounds which you can rage each day, but if you wish to continue your rage beyond that single round you must expend rounds from your daily rage allotment as normal. Once you use this feat you must wait at least 1 minute after you cease raging before you can use it again.",
    )
    val lieLow = FeatDef(
        id = "general_lie_low",
        name = "Lie Low",
        types = setOf(FeatType.GENERAL),
        benefit = "If you have been prone since the end of your last turn, the penalty on Perception checks for others to notice you increases by 1 for every 20 feet between you and the observer, to a maximum increase of 5 at 100 feet.",
    )
    val lifeLure = FeatDef(
        id = "general_life_lure",
        name = "Life Lure",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_channel_positive_energy"),
        ),
        benefit = "Prerequisite: Channel positive energy class feature. As a standard action , you can channel positive energy to fascinate all undead within 30 feet for a number of rounds equal to your Charisma modifier (minimum of 1). Undead that succeed at a Will save (DC 10 + 1/2 your cleric level + your Charisma modifier) are unaffected. Channeling energy for this purpose does not heal or harm creatures.",
    )
    val lifeDominantSoul = FeatDef(
        id = "general_life_dominant_soul",
        name = "Life-Dominant Soul",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Dhampir You are healed by channeled positive energy used to heal living creatures and channeled negative energy used to heal undead , but both only heal half the normal amount. You still take damage from positive energy used to harm undead , such as that from channeled energy and lay on hands .",
    )
    val lifelessGaze = FeatDef(
        id = "general_lifeless_gaze",
        name = "Lifeless Gaze",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
            Prerequisite.HasSkillRanks("bluff", 5),
        ),
        benefit = "Prerequisite: Iron Will , Bluff 5 ranks. Your haunting gaze grants horrifying insights to the darker places of your inner psyche. You gain a +2 insight bonus on Will saving throws against emotion effects and a +2 insight bonus on Bluff checks. Additionally, if a humanoid creature attempts to read your mind using an ability like detect thoughts , it is shaken for 2d4 rounds regardless of whether the mind-reading attempt succeeds. If a humanoid fails a Diplomacy check against you by 5 or more, it becomes shaken for 2d4 rounds by your emotionless gaze .",
    )
    val lightStep = FeatDef(
        id = "general_light_step",
        name = "Light Step",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_acrobatic_steps"),
            Prerequisite.HasFeat("nimble_moves"),
        ),
        benefit = "Prerequisite: Acrobatic Steps , Nimble Moves , elf . You can ignore the effects of difficult terrain in natural environments, as if it were normal terrain.",
    )
    val lingeringPerformance = FeatDef(
        id = "general_lingering_performance",
        name = "Lingering Performance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bard_bardic_performance"),
        ),
        benefit = "Prerequisite: Bardic performance class feature. The bonuses and penalties from your bardic performance continue for 2 rounds after you cease performing. Any other requirement, such as range or specific conditions, must still be met for the effect to continue. If you begin a new bardic performance during this time, the effects of the previous performance immediately cease.",
    )
    val liveOffTheLand = FeatDef(
        id = "general_live_off_the_land",
        name = "Live Off the Land",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain class feature. You (and any allies whom you assist with the Survival skill) can move at full speed while using Survival to gather food and water, and you gain a +4 bonus on Survival checks to do so. If you cast create food and drink, create water , or any similar spell that creates edible and potable provisions while you are in your favored terrain , your caster level increases by an amount equal to half your favored terrain bonus.",
    )
    val livingFortressTeamwork = FeatDef(
        id = "general_living_fortress_teamwork",
        name = "Living Fortress",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Dwarf , hardy racial trait. Whenever you fight defensively and you’re adjacent to an ally who also has this feat, your racial bonus on saving throws against spells and spell-like abilities increases by 2.",
    )
    val loyalToTheDeathTeamwork = FeatDef(
        id = "general_loyal_to_the_death_teamwork",
        name = "Loyal To The Death",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Human . Whenever an opponent makes a melee or ranged attack against one of your allies who is adjacent to you and who also has this feat, you can spend an immediate action to shield the ally with your own body. You become the target of the attack, and the opponent gains a +4 bonus on her attack roll . For the purpose of determining distance, cover and concealment , you count as being in your ally’s square when the attack is resolved. If the attack misses you due to concealment , blink , or a similar effect, it instead targets your ally as if you had not used this feat’s ability.",
    )
    val lucidDreamer = FeatDef(
        id = "general_lucid_dreamer",
        name = "Lucid Dreamer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
        ),
        benefit = "Prerequisite: Cha 13, Knowledge (planes) 3 ranks. You have greater control of the highly morphic qualities and wild magic of the Dimension of Dreams.",
    )
    val luckOfHeroes = FeatDef(
        id = "general_luck_of_heroes",
        name = "Luck of Heroes",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_hero_s_fortune"),
        ),
        benefit = "Prerequisite: Hero’s Fortune . Whenever you spend a hero point to reroll a die roll or to grant yourself a bonus before a die roll is made, there is a chance that the hero point is not spent. Whenever you spend a hero point, roll a d20. If the result is greater than 15, the hero point is not spent. You cannot use this Feat when you use the cheat death Hero Point option. See Hero Points for full details.",
    )
    val luckyHalfling = FeatDef(
        id = "general_lucky_halfling",
        name = "Lucky Halfling",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Halfling . Once per day, when one of your allies within 30 feet makes a saving throw , you may roll the same saving throw as if you were the one subject to the effect requiring it. You may use this ability after your ally has rolled, but before the GM declares if the roll was a success or failure. Your ally may choose to use your saving throw in place of his own.",
    )
    val lungingSpellTouch = FeatDef(
        id = "general_lunging_spell_touch",
        name = "Lunging Spell Touch",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 6),
        ),
        benefit = "Prerequisite: Spellcraft 6 ranks. You can increase the reach of your spells’ melee touch attacks by 5 feet until the end of your turn by taking a –2 penalty to your AC until your next turn. You must decide to use this ability before you attempt any attacks on your turn.",
    )
    val magesTattoo = FeatDef(
        id = "general_mages_tattoo",
        name = "Mage’s Tattoo",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("spell_focus"),
        ),
        benefit = "Prerequisite: Spell Focus . Select a school of magic (other than divination ) in which you have Spell Focus —you cast spells from this school at +1 caster level. Additionally, you gain a single spell-like ability usable up to three times per day. The spell-like ability gained are as follows:",
    )
    val majorSpellExpertise = FeatDef(
        id = "general_major_spell_expertise",
        name = "Major Spell Expertise",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_minor_spell_expertise"),
        ),
        benefit = "Prerequisite: Minor Spell Expertise , ability to cast 9th-level spells. Choose one spell that you know of 5th level or lower. You may cast that spell twice per day as a spell-like ability. The caster level for this spell-like ability is equal to your caster level in the class from whose spell list the spell is taken. The spell-like ability’s save DC is Charisma -based. If the spell has an expensive focus or material component, it may not be chosen for this feat. You cannot apply metamagic feats to this spell. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new spell.",
    )
    val maliciousEye = FeatDef(
        id = "general_malicious_eye",
        name = "Malicious Eye",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Evil eye witch hex, Halfling Jinx trait. When a creature fails its save against your evil eye hex, add the effect of your jinx to the effect of the hex. The save penalties from the hex and jinx stack. Using your jinx on another creature does not end the hex or the jinx effect on the hexed target.",
    )
    val manifestedBlood = FeatDef(
        id = "general_manifested_blood",
        name = "Manifested Blood",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13; draconic or elemental bloodline . Once per day, you can surround yourself with the element associated with your bloodline . For a number of rounds equal to your Charisma modifier (minimum 1), you gain resistance 5 to that energy type, and all creatures that attempt a natural weapon attack or an unarmed strike against you take 2 points of damage of that same energy type. If you already have resistance to that energy type, the resistance increases by 5. You can take this feat multiple times. Each time you do, you gain an additional daily use of this feat.",
    )
    val manipulativeAgility = FeatDef(
        id = "general_manipulative_agility",
        name = "Manipulative Agility",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("sleight_of_hand", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, Sleight of Hand 1 rank. You can use Sleight of Hand in place of Bluff for checks to feint in combat, as well as for checks to pass secret messages without being noticed (by using gestures and body language). In both cases, the effects become visual and don’t work if the target or recipient is blind or cannot see you. In the case of secret messages, the limitations of hand gestures and body language might impact what sorts of messages you can pass, at the GM’s discretion.",
    )
    val manipulativePresence = FeatDef(
        id = "general_manipulative_presence",
        name = "Manipulative Presence",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_hidden_presence"),
        ),
        benefit = "Prerequisite: Int or Cha 19, Hidden Presence , ability to cast possession or greater possession . Upon completion of your possession, you can alter up to 5 minutes of your host’s memories as you see fit. This functions as the modify memory spell. Your host’s awareness of the possession doesn’t impact this ability, and if your control of the host lasted less than 5 minutes, You can cause it to forget the possession entirely. The host can attempt a Will save with a DC equal to that of the original possession effect to resist this alteration.",
    )
    val masterAlchemist = FeatDef(
        id = "general_master_alchemist",
        name = "Master Alchemist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 5),
        ),
        benefit = "Prerequisite: Craft (alchemy) 5 ranks. You receive a +2 bonus on Craft (alchemy) checks, and you may create mundane alchemical items much more quickly than normal. When making poisons, you can create a number of doses equal to your Intelligence modifier (minimum 1) at one time. These additional doses do not increase the time required, but they do increase the raw material cost.",
    )
    val masterOfFalconryLocal = FeatDef(
        id = "general_master_of_falconry_local",
        name = "Master of Falconry",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("animal_affinity"),
            Prerequisite.HasClassFeature("hunter_animal_companion"),
        ),
        benefit = "Prerequisite: Charisma 13, Animal Affinity, Animal companion class feature. You improve your affinity with birds of prey, such as eagles, falcons, hawks, and owls. You gain a +2 bonus on Handle Animal checks made to train or control birds of prey. In addition, if you have a bird of prey as an animal companion, your animal companion gains one of the following bonuses chosen at the time this animal companion is gained: a +1 dodge bonus to AC, a +1 morale bonus on all attack rolls, or a +2 morale bonus on all Will saves.",
    )
    val masterOfWonders = FeatDef(
        id = "general_master_of_wonders",
        name = "Master of Wonders",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will , member of a faction, gnome . When you activate a rod of wonder, roll d% to determine what effect the rod would create. If you desire to do so, you can roll d% again and use this second result. You can only use this ability once per round.",
    )
    val masterOfTheLedger = FeatDef(
        id = "general_master_of_the_ledger",
        name = "Master of the Ledger",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("appraise", 6),
            Prerequisite.HasSkillRanks("profession", 6),
        ),
        benefit = "Prerequisite: Appraise 6 ranks, Profession (any one) 6 ranks You get a +2 bonus on Appraise checks, a +2 bonus on any one Profession skill, and when dealing with anyone of your profession, you get a +4 bonus on Sense Motive checks when using the hunch task (see the Sense Motive skill). Your ability to accurately and carefully invest money gives you insight into the movements of coin though the marketplace. If you have access to a marketplace in a settlement of village size or larger, you may invest up to 100 gp in that market; the exact nature of your investments isn’t important but is usually divided among several businesses. Once invested, you do not have access to this money for at least 1 month.",
    )
    val maximizedSpellstrike = FeatDef(
        id = "general_maximized_spellstrike",
        name = "Maximized Spellstrike",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Maximized magic magus arcana, weapon expertise class feature or Quick Draw . When you make a melee attack and successfully use your spellstrike ability against an opponent denied his Dexterity bonus to AC, you can spend 3 points from your arcane pool to maximize the spell delivered through your spellstrike as if using the Maximize Spell metamagic feat.",
    )
    val menacingBane = FeatDef(
        id = "general_menacing_bane",
        name = "Menacing Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
        ),
        benefit = "Prerequisite: Bane class feature. You can use your bane class feature to imbue a melee weapon with the menacing special weapon ability instead of bane . You can spend a swift action to switch between the two special weapon abilities. Doing so otherwise works according to your bane class feature. If you have the Double Bane feat, you can imbue each weapon you wield with either bane or menacing. No single weapon can have both.",
    )
    val mercenaryCompanyTattoos = FeatDef(
        id = "general_mercenary_company_tattoos",
        name = "Mercenary Company Tattoos",
        types = setOf(FeatType.GENERAL),
        benefit = "You have an impressive collection of tattoos, which are visible unless you wear concealing clothing or succeed at a DC 10 Disguise check. You can take 10 on Intimidate checks against creatures able to see your tattoos, even when stress or distractions would normally prevent you from doing so.",
    )
    val mercifulBane = FeatDef(
        id = "general_merciful_bane",
        name = "Merciful Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
        ),
        benefit = "Prerequisite: Bane class feature. While a weapon you wield is under the effect of your bane class feature, you can spend a swift action to switch between dealing lethal or nonlethal damage with bane . While your bane effect allows you to deal nonlethal damage in this way, you take no penalty on your attack roll for using a lethal weapon to deal nonlethal damage . When using a lethal weapon to deal nonlethal damage , you take a –4 penalty on attack rolls .",
    )
    val minorSpellExpertise = FeatDef(
        id = "general_minor_spell_expertise",
        name = "Minor Spell Expertise",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast 4th-level spells. Choose one 1st-level spell that you know. You may cast that spell twice per day as a spell-like ability . The caster level for this spell-like ability is equal to your caster level in the class from whose spell list the spell is taken. The spell-like ability’s save DC is Charisma -based. If the spell has an expensive focus or material component, it may not be chosen for this feat. You cannot apply metamagic feats to this spell. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a new spell.",
    )
    val minotaurSCharge = FeatDef(
        id = "general_minotaur_s_charge",
        name = "Minotaur’s Charge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_bull_rush"),
        ),
        benefit = "Prerequisite: Strength 13, Improved Bull Rush , powerful charge . When you hit an opponent with a charge attack, you might also initiate a bull rush as a free action. This does not require you to move into your opponent’s square and does not provoke an attack of opportunity. If you successfully push your opponent 15 feet or more, he is also knocked prone .",
    )
    val mirrorKinTeamwork = FeatDef(
        id = "general_mirror_kin_teamwork",
        name = "Mirror Kin",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 8),
        ),
        benefit = "Prerequisite: Bluff 8 ranks, gnome , gnome magic racial trait. Whenever you’re adjacent to any gnome allies who also have this feat, your appearance and mannerisms change into an amalgam of the features of you and your allies, making you and your allies look exactly alike.",
    )
    val mischievousTail = FeatDef(
        id = "general_mischievous_tail",
        name = "Mischievous Tail",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("general_grasping_tail"),
        ),
        benefit = "Prerequisite: Dex 15, Grasping Tail , you must have a tail. You can use your tail for all purposes as though it were a free hand, though you cannot effectively wield weapons or shields with it (you can still carry such objects with your tail, as long as such an object could also be comfortably carried in a hand normally). In addition, you gain a +2 bonus on disarm and steal combat maneuvers and Sleight of Hand checks performed using only your tail, and combat maneuvers performed this way do not provoke attacks of opportunity .",
    )
    val monstrousCompanion = FeatDef(
        id = "general_monstrous_companion",
        name = "Monstrous Companion",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 7),
        ),
        benefit = "Prerequisite: Handle Animal 7 ranks; class feature that functions as the druid animal companion ability (including animal companion , divine bond [mount], hunter’s bond [ animal companion ], nature’s bond [ animal companion ], and the mount class feature) with an effective druid level of 7. You can select a magical beast as a cohort in place of your animal companion class feature. Table: Effective Cohort Level determines the effective cohort level for your monstrous companion based on your effective druid level. In addition to the magical beasts listed in Table: Bestial Cohorts above, this feat can be used to gain an ahuizotl , aranea , blink dog , dragon horse , dragonne , giant eagle , giant owl , giant vulture , griffon , kirin , leucrotta , manticore , pegasus , sea cat , shedu , sleipnir , worg , or xanthos . This feat counts as the Leadership feat for the purposes of prerequisites. A character cannot have both Leadership and Monstrous Companion.",
    )
    val monstrousMask = FeatDef(
        id = "general_monstrous_mask",
        name = "Monstrous Mask",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Tiefling , must be taken at 1st level. You get a +5 racial bonus on Intimidate checks made against all creatures of the humanoid type.",
    )
    val moonlightSummons = FeatDef(
        id = "general_moonlight_summons",
        name = "Moonlight Summons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus (conjuration), able to cast summon nature’s ally . Creatures you summon shed light as a light spell. They are immune to confusion and sleep effects, and their natural weapons are treated as silver for the purposes of overcoming damage reduction .",
    )
    val moontouched = FeatDef(
        id = "general_moontouched",
        name = "Moontouched",
        types = setOf(FeatType.GENERAL),
        benefit = "At night when at least part of the moon is showing and you can see it, you gain a +2 bonus on Fortitude and Reflex saves but take a –2 penalty on Will saves.",
    )
    val mountaineer = FeatDef(
        id = "general_mountaineer",
        name = "Mountaineer",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain (mountains) class feature. You gain a +2 bonus on Climb checks on natural stone surfaces and a +4 bonus on Fortitude saves to avoid high-altitude fatigue and altitude sickness. If you spend 24 hours at a dangerous altitude, you treat that altitude as if it were one category lower. If you spend at least 1 week at that altitude, you are immune to altitude fatigue or sickness. If you go to a lower altitude for more than 1 week, you lose this acclimation.",
    )
    val mutatedShape = FeatDef(
        id = "general_mutated_shape",
        name = "Mutated Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 19),
            Prerequisite.MinBaseAttackBonus(6),
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Wis 19, base attack bonus +6, wild shape class feature. When you use wild shape , you grow an additional appendage of your choice that can be used to make one of the following attacks: bite, claw, gore, slam, sting, or talons. The appendage can be used as part of a full attack using your highest base attack bonus , and it deals damage as described in Table 3–2: Mutated Shape Appendage Attacks. This appendage lasts for as long as you stay in the same form with this use of wild shape .",
    )
    val mutilatingRitualist = FeatDef(
        id = "general_mutilating_ritualist",
        name = "Mutilating Ritualist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
            Prerequisite.HasSkillRanks("knowledge_religion", 4),
            Prerequisite.HasSkillRanks("spellcraft", 4),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 4 ranks, Knowledge (religion) 4 ranks, Spellcraft 4 ranks. Once during the casting of an occult ritual, you can inflict 1d6 hit points of damage per 2 Hit Dice and 1d4 Constitution damage (or Charisma damage if you’re undead ) to yourself as an immediate action with a piercing or slashing weapon.",
    )
    val mysticStride = FeatDef(
        id = "general_mystic_stride",
        name = "Mystic Stride",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 15),
            Prerequisite.HasFeat("nimble_moves"),
            Prerequisite.HasClassFeature("ranger_woodland_stride"),
        ),
        benefit = "Prerequisite: Dex 15, Nimble Moves , woodland stride class feature. You can move at full speed even through thorns, briars, and overgrown areas that are enchanted or magically manipulated to impede motion, even if those areas confer the entangled condition. Woodland stride does not apply to thorns, briars, and overgrowth areas that are enchanted or magically manipulated.",
    )
    val naturalPoisonAntitoxin = FeatDef(
        id = "general_natural_poison_antitoxin",
        name = "Natural Poison Antitoxin",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_natural_poison_harvester"),
            Prerequisite.HasSkillRanks("craft", 8),
            Prerequisite.HasSkillRanks("survival", 8),
        ),
        benefit = "Prerequisite: Natural Poison Harvester, Craft (alchemy) 8 ranks, Survival 8 ranks. When you succeed at a Craft (alchemy) check to create an antitoxin using a dose of a natural poison you harvested, you increase the duration of the antitoxin to an amount equal to 4 hours plus an additional hour for every 5 by which your result exceeds the DC.",
    )
    val naturalPoisonHarvester = FeatDef(
        id = "general_natural_poison_harvester",
        name = "Natural Poison Harvester",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 6),
            Prerequisite.HasSkillRanks("survival", 6),
        ),
        benefit = "Prerequisite: Craft (alchemy) 6 ranks, Survival 6 ranks. You gain a +2 bonus on Craft (alchemy) checks when creating poison harvested from poisonous monsters. When you successfully craft such poisons, the DC of the poison increases by 2.",
    )
    val natureMagic = FeatDef(
        id = "general_nature_magic",
        name = "Nature Magic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 1),
        ),
        benefit = "Prerequisite: Knowledge (nature) 1 rank. You gain know direction as a constant spell-like ability , and can choose another druid orison you can cast as a spell-like ability once per day. Your caster level for both of these spell-like abilities is equal to your character level.",
    )
    val natureSoul = FeatDef(
        id = "general_nature_soul",
        name = "Nature Soul",
        types = setOf(FeatType.GENERAL),
        benefit = "You get a +2 bonus on all Knowledge (nature) checks and Survival checks. If you have 10 or more ranks in one of these skills, the bonus increases to +4 for that skill.",
    )
    val naturesFreedom = FeatDef(
        id = "general_natures_freedom",
        name = "Nature’s Freedom",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Animal or Plant domain ; channel energy class feature. When you expend one additional use when you channel energy , you enable affected creatures to move freely through undergrowth as per the druid’s woodland stride class feature. This effect lasts a for number of minutes equal to your Charisma modifier (minimum 1). Multiple uses of this feat extend the duration of the woodland stride effect.",
    )
    val necromanticAffinity = FeatDef(
        id = "general_necromantic_affinity",
        name = "Necromantic Affinity",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
        ),
        benefit = "Prerequisite: Con 15. You gain a +2 bonus on saving throws made to resist spells and effects that utilize negative energy, cause negative levels, or cause ability damage, ability drain, or ability penalties. In addition, damage caused by inflict spells heals you as if you were an undead creature, but you also take damage from cure spells.",
    )
    val nerveRackingNegotiator = FeatDef(
        id = "general_nerve_racking_negotiator",
        name = "Nerve-Racking Negotiator",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Persuasive . When you successfully use the Intimidate skill to force an opponent to act friendly toward you, the target must attempt a Will save once the intimidation wears off. The target of a successful Intimidate check is unfriendly to you and potentially reports you to the authorities after the duration ends.",
    )
    val nightSkyHex = FeatDef(
        id = "general_night_sky_hex",
        name = "Night Sky Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_hex"),
        ),
        benefit = "Prerequisite: Hex class feature; moon, stars, or winter patron. When you gain this feat, choose one hex that you can use to affect no more than one opponent. When you are in view of the night sky and use that hex, increase the save DC of that hex by 2.",
    )
    val nimbleNaturalSummons = FeatDef(
        id = "general_nimble_natural_summons",
        name = "Nimble Natural Summons",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(6),
        ),
        benefit = "Prerequisite: Augmented Summoning , Spell Focus ( conjuration ), ability to cast summon nature’s ally , caster level 6th, worshiper of a good deity. Creatures you summon with summon nature’s ally can move through any sort of undergrowth (such as natural thorns, briars, and similar terrain) at their normal speeds without taking damage or suffering other impairment. Thorns, briars, and undergrowth areas that have been magically manipulated to impede motion, however, still affect summoned creatures.",
    )
    val nobleScion = FeatDef(
        id = "general_noble_scion",
        name = "Noble Scion",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, must be taken at 1st level. You gain a +2 bonus on all Knowledge (nobility) checks, and that chosen Knowledge skill is always considered a class skill for you. Source PPC:HotHC A : You gain one of the following languages as a bonus language: Dwarven, Elven, Giant, Gnome, Halfling, or Orc. You gain a +1 bonus on Diplomacy checks when interacting with a creature that shares this bonus language. B : You gain a +2 bonus on Bluff checks against other nobles or members of a noble court. C : You gain a +1 bonus on Knowledge (planes) checks and treat your caster level as 1 higher when attempting to bind or call a devil . D : Choose either Sleight of Hand or Stealth . While you are in a small city or larger settlement, you can take 10 with the chosen skill, even while rushed or threatened . E : You use your Constitution modifier instead of your Charisma modifier for the purpose of the Leadership feat. F : You reduce the amount of nonlethal damage you take from exposure to cold by 4 (minimum 0). G : Once per day, you can reroll a save against a psychic spell and gain a +2 bonus on that reroll. H : Once per day, you can attempt a Diplomacy check to reduce the cost of an item by 10% (DC = 15, + 1 for every 500 gp of the item’s base cost). The item must have a market value of 5,000 gp or less. I : You use your Dexterity modifier instead of your Charisma modifier for the purpose of the Leadership feat. J : You gain low-light vision . If you already have low-light vision , you instead gain a +2 bonus on Perception checks in areas of dim light. K : You gain a +1 bonus on skill checks when interacting with technology and a +2 bonus on damage rolls against creatures of the robot subtype. L : You reduce the amount of nonlethal damage you take from heat exposure by 2 (minimum 0). Additionally, you require only a gallon of water per day to avoid dehydration in hot climates. M : Once per day, when attempting to negate an attack with Mounted Combat , you can roll twice and take the better result. Ride is a class skill for you. N : Whenever you take 10 on Handle Animal , Knowledge (nature), Perception , Ride , or Survival checks, treat the result as if you had rolled a 13 instead of a 10. O : You gain a +2 bonus on Charisma -based checks when interacting with nobles or members of a noble court. P : Once per day as a free action , you can suppress any fear effects affecting you for a number of rounds equal to half your Hit Dice (minimum 1) even if you could not normally take actions due to your fear . Knowledge (religion) is a class skill for you.",
    )
    val omnipresentMentor = FeatDef(
        id = "general_omnipresent_mentor",
        name = "Omnipresent Mentor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 17),
            Prerequisite.HasFeat("general_inspiring_mentor"),
        ),
        benefit = "Prerequisite: Cha 17, Inspiring Mentor , inspire competence bardic performance . By expending 4 rounds of your bardic performance at the start of the day, you can instill one ally with your inspiring words. Select one skill in which you possess ranks. Your ally gains the benefits of your inspire competence bardic performance , regardless of distance, until the next time you replenish rounds of bardic performance . This doesn’t count as an active performance, so the effects don’t end if you start another performance.",
    )
    val oneEyeOpen = FeatDef(
        id = "general_one_eye_open",
        name = "One Eye Open",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("alertness"),
        ),
        benefit = "Prerequisite: Wis 13, Alertness . The DCs of your Perception checks don’t increase when you are asleep. If you succeed at a Perception check to notice something dangerous while asleep, you can wake up to confront the danger. The DC for a Perception check attempted by a sleeping creature increases by 10.",
    )
    val oneMindTeamwork = FeatDef(
        id = "general_one_mind_teamwork",
        name = "One Mind",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
            Prerequisite.HasSkillRanks("sense_motive", 3),
        ),
        benefit = "Prerequisite: Alertness , Sense Motive 3 ranks, human . Whenever you’re adjacent to an ally who also has this feat, if your ally is not flat-footed , you’re also not considered flat-footed before you act in combat (you might become flat-footed in other ways, however).",
    )
    val oneWithTheLand = FeatDef(
        id = "general_one_with_the_land",
        name = "One with the Land",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain class feature. In your favored terrain , you require only half the normal amount of food, water, and sleep, and your rate of natural healing is doubled. You add half your favored terrain bonus as a bonus on saving throws and Constitution checks to stave off the effects of cold exposure, heat exposure, starvation, and thirst in your favored terrain .",
    )
    val openConduit = FeatDef(
        id = "general_open_conduit",
        name = "Open Conduit",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Knowledge (planes) 5 ranks or outsider with the native subtype. Select a conduit feat you have. When determining the uses per day or the amount of time per day you can use this conduit feat, you are treated as though you had an additional 5 ranks in Knowledge (planes). This does not offer any other benefit or affect other uses of Knowledge (planes). You can select this feat more than once. Its effects do not stack. Each time you select it, choose another conduit feat to gain its benefits.",
    )
    val oracularIntuition = FeatDef(
        id = "general_oracular_intuition",
        name = "Oracular Intuition",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("oracle_mystery"),
        ),
        benefit = "Prerequisite: Mystery class feature You get a +2 bonus on Sense Motive checks and Spellcraft checks. If you have 10 or more ranks in one of these skills, the bonus increases to +4 for that skill.",
    )
    val orator = FeatDef(
        id = "general_orator",
        name = "Orator",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Skill Focus ( Linguistics ). You can use a Linguistics check in place of a Bluff check to tell a falsehood or conceal information, in place of a Diplomacy check to change the attitude of a creature, or in place of an Intimidate check to force a creature to cooperate. You must deliver your attempt in a language the target understands.",
    )
    val orderedMind = FeatDef(
        id = "general_ordered_mind",
        name = "Ordered Mind",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(7),
        ),
        benefit = "Prerequisite: Caster level 7th, lawful alignment , worship of the associated deity. You are able to modify more of your spells to use as counterspells. The DC of the Spellcraft check you must succeed at to identify an opponent’s spell is equal to 20 + the spell level of the opponent’s spell (instead of 15 + the spell level), but you are able to cast as your counterspell any spell from the same school of the foe’s spell (instead of the same spell). The level of the spell used to counterspell must be of a level equal to or higher than your foe’s spell.",
    )
    val overwhelmingPhantom = FeatDef(
        id = "general_overwhelming_phantom",
        name = "Overwhelming Phantom",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
            Prerequisite.HasClassLevel("spiritualist", 15),
        ),
        benefit = "Prerequisite: Phantom class feature, spiritualist level 15th. Three times per day, as a standard action while it is fully manifested, your phantom can attempt to enter and take control of a living creature; doing so provokes an attack of opportunity . A creature can resist this influence with a successful Will save (DC = 1/2 the phantom’s Hit Dice + the phantom’s Charisma modifier). A phantom can maintain this control for 1 minute per spiritualist level you have, but the victim is allowed a new saving throw each minute.",
    )
    val painfulAnchor = FeatDef(
        id = "general_painful_anchor",
        name = "Painful Anchor",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Anchoring aura class feature. When an evil outsider uses a calling, summoning, or teleportation effect, or any ability that physically transports a creature to or from another plane (such as blink or etherealness ) within your anchoring aura, it takes damage equal to 4d8 + your Charisma modifier. This damage comes from holy power and is not subject to damage reduction , energy immunities, or energy resistances.",
    )
    val parrySpell = FeatDef(
        id = "general_parry_spell",
        name = "Parry Spell",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 15),
            Prerequisite.HasFeat("improved_counterspell"),
        ),
        benefit = "Prerequisite: Spellcraft 15 ranks, Improved Counterspell . Whenever you successfully counter a spell, it returns back to its caster. This works exactly like the spell turning spell.",
    )
    val partingBlast = FeatDef(
        id = "general_parting_blast",
        name = "Parting Blast",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("kineticist_kinetic_blast"),
        ),
        benefit = "Prerequisite: Kinetic blast class feature. You can accept 1 point of burn to prepare a kinetic blast that automatically triggers upon your death.",
    )
    val passForHuman = FeatDef(
        id = "general_pass_for_human",
        name = "Pass For Human",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Half-elf , half-orc , or halfling (see Special). You receive a +10 bonus on Disguise checks to disguise yourself as a human , and do not receive the penalty for disguising yourself as a member of another race when you do so. In areas largely populated or settled by humans, you can take 10 on your Disguise check, meaning most people tend to assume you are human unless given a reason to think otherwise. A halfling may take this feat, but must have the Childlike feat as a prerequisite. The benefits of the two feats stack.",
    )
    val persuasiveBribery = FeatDef(
        id = "general_persuasive_bribery",
        name = "Persuasive Bribery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Persuasive . You gain a +2 bonus on Diplomacy checks when attempting to bribe someone and on Diplomacy or Charisma checks to bargain with a conjured creature (such as with planar ally or planar binding ), in addition to any bonus granted by the bribe itself. The first time someone refuses a bribe you offer, that person’s attitude toward you doesn’t worsen, even if the offer would normally offend the person.",
    )
    val pestilent = FeatDef(
        id = "general_pestilent",
        name = "Pestilent",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cause disease via a spell, spell-like ability , or supernatural means. When you successfully use a spell, spell-like ability , or supernatural ability to cause a creature to contract a disease , you gain a +2 bonus on attack rolls with natural weapons and unarmed strikes against that creature. In addition, such attacks deal an additional 1d6 points of negative energy damage. If you have the supernatural ability to cause a single disease (such as mummy rot), you gain these bonuses against any creature that has contracted the same disease , even if it did not contract it from you.",
    )
    val phantomAlly = FeatDef(
        id = "general_phantom_ally",
        name = "Phantom Ally",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Phantom class feature. The abilities of your phantom are calculated as though you were 4 class levels higher, to a maximum effective spiritualist level equal to your character level.",
    )
    val phantomFighter = FeatDef(
        id = "general_phantom_fighter",
        name = "Phantom Fighter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Phantom class feature, phantom with the magic attacks ability. Your phantom’s natural weapons are treated as having the ghost touch property. In addition, when you cast a touch spell to be delivered by your phantom, you can modify the spell as if you possessed the Ectoplasmic Spell metamagic feat .",
    )
    val phantomFortification = FeatDef(
        id = "general_phantom_fortification",
        name = "Phantom Fortification",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Phantom class feature, phantom with the incorporeal flight ability. Your phantom has a 50% chance of ignoring critical hits and precision-based damage when fully manifested in its ectoplasmic form, as if wearing armor with the moderate fortification special ability. This doesn’t stack with other similar effects, and doesn’t apply against attacks made with ghost touch weapons or weaponlike constructs made of force (such as a clenched fist , mage’s sword , or spiritual weapon ).",
    )
    val plainsNomad = FeatDef(
        id = "general_plains_nomad",
        name = "Plains Nomad",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain (plains) class feature. You and a mount you are riding gain a +2 bonus on Constitution checks to avoid damage and fatigue from hustling or a forced march. In plains terrain, this bonus is doubled and also applies on Survival checks to avoid getting lost, to find food and water, to protect yourself from severe weather, and to predict the weather.",
    )
    val planarHeritage = FeatDef(
        id = "general_planar_heritage",
        name = "Planar Heritage",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Human . Choose one type of native outsider (such as ganzi ). You cannot select Planar Heritage if you already have an ability or feat (like Racial Heritage ) that adjusts your heritage in this way.",
    )
    val planarHunter = FeatDef(
        id = "general_planar_hunter",
        name = "Planar Hunter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 5),
        ),
        benefit = "Prerequisite: Knowledge (planes) 5 ranks, favored terrain (any plane) class feature. When you are on one of the planes you’ve selected as a favored terrain , you gain a +2 bonus on weapon attack rolls against outsiders native to that plane. You also ignore up to 5 points of damage reduction when making weapon attacks against outsiders native to that plane, except for damage reduction without a type (such as DR 10/—). In addition, you gain this bonus against extraplanar creatures you encounter and identify as being from one of your planar favored terrains, such as with a successful Knowledge (planes) check, regardless of what plane you or they are on. You may select this feat multiple times. Each time you take it, you apply it to a different qualifying favored terrain .",
    )
    val planarPreservationist = FeatDef(
        id = "general_planar_preservationist",
        name = "Planar Preservationist",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Preservationist alchemist archetype. For every summon nature’s ally extract you know, you learn the equivalent summon monster spell as an extract. If you later learn other summon nature’s ally extracts, you automatically learn the equivalent summon monster spell as an extract.",
    )
    val planarSurvivor = FeatDef(
        id = "general_planar_survivor",
        name = "Planar Survivor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
            Prerequisite.HasSkillRanks("survival", 3),
        ),
        benefit = "Prerequisite: Knowledge (planes) 3 ranks, Survival 3 ranks. You gain a +2 bonus on Survival checks on planes other than the Material Plane and a +2 bonus on saving throws against hazards encountered in such environments.",
    )
    val planarWanderer = FeatDef(
        id = "general_planar_wanderer",
        name = "Planar Wanderer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_cartogramancer"),
            Prerequisite.HasSkillRanks("knowledge_geography", 10),
            Prerequisite.HasSkillRanks("knowledge_planes", 10),
        ),
        benefit = "Prerequisite: Cartogramancer , Knowledge (geography) 10 ranks, Knowledge (planes) 10 ranks, ability to cast greater teleport and plane shift . When researching a plane to which you intend to plane shift , you can attempt a DC 25 Knowledge (planes) check as you cast the spell. If you succeed at the check, you’re able to more precisely target your planar transport, allowing you to arrive 5d20 miles away from your intended destination instead of 5d% miles away. If you exceed the DC by 10 or more, you arrive 5d10 miles away instead, and if you exceed the DC by 20 or more, you arrive 5d6 miles away.",
    )
    val planarWildShape = FeatDef(
        id = "general_planar_wild_shape",
        name = "Planar Wild Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
            Prerequisite.HasSkillRanks("knowledge_planes", 5),
        ),
        benefit = "Prerequisite: Wild shape class feature, Knowledge (planes) 5 ranks. When you use wild shape to take the form of an animal , you can expend an additional daily use of your wild shape class feature to add the celestial template or fiendish template to your animal form. (Good druids must use the celestial template, while evil druids must use the fiendish template.) If your form has the celestial template and you score a critical threat against an evil creature while using your form’s natural weapons , you gain a +2 bonus on the attack roll to confirm the critical hit . The same bonus applies if your form has the fiendish template and you score a critical threat against a good creature.",
    )
    val playToTheCrowd = FeatDef(
        id = "general_play_to_the_crowd",
        name = "Play to the Crowd",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 19),
            Prerequisite.HasFeat("general_ironclad_logic"),
            Prerequisite.HasSkillRanks("diplomacy", 5),
            Prerequisite.HasSkillRanks("sense_motive", 5),
        ),
        benefit = "Prerequisite: Int 19, Ironclad Logic , Diplomacy 5 ranks, Sense Motive 5 ranks. When you use Diplomacy to change the attitude of a character, you can first attempt a Sense Motive check against that NPC to get a hunch, to determine whether the character is under the influence of an enchantment , to use Sense Assumptions, or to determine biases for a verbal duel. If you succeed at the Sense Motive check, you gain a +2 bonus on the Diplomacy check, and if you learned any biases for a verbal duel, you learn one additional bias of your choice. You do not worsen an NPC’s attitude if you fail a Diplomacy check by 5 or more.",
    )
    val possessedHand = FeatDef(
        id = "general_possessed_hand",
        name = "Possessed Hand",
        types = setOf(FeatType.GENERAL),
        benefit = "You attract a ghost , spirit, or outsider with personal motivations to possess your hand. This usually involves some sort of mutually beneficial pact or agreement. Your possessed hand helps you in numerous ways, but its periodic, uncontrolled antics are distracting; you take a permanent –2 penalty on concentration checks once you gain this feat.",
    )
    val potentHolySymbol = FeatDef(
        id = "general_potent_holy_symbol",
        name = "Potent Holy Symbol",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Good alignment , worshiper of a good deity. Any round in which you use your holy symbol as a divine focus for the casting of a spell or to channel positive energy , you count as presenting a holy symbol , chanting prayers, or ringing a hand bell for the purpose of keeping vampires at bay.",
    )
    val powerfulShape = FeatDef(
        id = "general_powerful_shape",
        name = "Powerful Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
            Prerequisite.HasClassLevel("druid", 8),
        ),
        benefit = "Prerequisite: Wild shape class feature, druid level 8th. When in wild shape , treat your size as one category larger for the purpose of calculating CMB , CMD , carrying capacity , and any size-based special attacks you use or that are used against you (such as grab , swallow whole , and trample ).",
    )
    val practicedLeadership = FeatDef(
        id = "general_practiced_leadership",
        name = "Practiced Leadership",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("leadership"),
        ),
        benefit = "Prerequisite: Leadership , membership in the same organization as your cohort . As long as you and your cohort maintain membership in good standing within the same organization, your cohort gains a +4 morale bonus on Will saves against enchantment spells and effects. Additionally, your cohort is treated as though she possessed the same teamwork feats you do for the purpose of determining whether you receive a bonus from your teamwork feats.",
    )
    val practicedRitualist = FeatDef(
        id = "general_practiced_ritualist",
        name = "Practiced Ritualist",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Knowledge (arcana, history, planes, and religion) 1 rank. You gain a +2 bonus on skill checks to perform occult rituals, and on Intelligence checks to learn the method of casting an occult ritual. If you are a ritual’s primary caster, the DC for saving throws against the ritual’s effects is 2 higher. If the ritual has a minimum number of required secondary casters, that number is decreased by 1.",
    )
    val practicedTactician = FeatDef(
        id = "general_practiced_tactician",
        name = "Practiced Tactician",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cavalier_tactician"),
        ),
        benefit = "Prerequisite: Tactician class feature. You can use your tactician ability to grant allies a teamwork feat one additional time per day. You can gain Practiced Tactician multiple times. Its effects stack.",
    )
    val preferredSpell = FeatDef(
        id = "general_preferred_spell",
        name = "Preferred Spell",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 5),
            Prerequisite.HasFeat("heighten_spell"),
        ),
        benefit = "Prerequisite: Spellcraft 5 ranks, Heighten Spell . Choose one spell which you have the ability to cast. You can cast that spell spontaneously by sacrificing a prepared spell or spell slot of equal or higher level. You can apply any metamagic feats you possess to this spell when you cast it. This increases the minimum level of the prepared spell or spell slot you must sacrifice in order to cast it but does not affect the casting time . You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a different spell.",
    )
    val primalKineticist = FeatDef(
        id = "general_primal_kineticist",
        name = "Primal Kineticist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("kineticist", 1),
        ),
        benefit = "Prerequisite: Kineticist level 1st. When using a simple kinetic blast in an area where primal magic is either predominant or very common, you can accept 1 point of burn to cause your blast to become one of the following simple blasts instead. Roll 1d10 to determine the simple blast: 1 = air, 2 = cold, 3 = earth, 4 = electric, 5 = fire, 6 = gravity*, 7 = negative*, 8 = telekinetic, 9 = water, 10 = wood*. You can apply any of your form or substance infusions that are allowed as choices for the random blast, accepting the typical burn cost.",
    )
    val prodigy = FeatDef(
        id = "general_prodigy",
        name = "Prodigy",
        types = setOf(FeatType.GENERAL),
        benefit = "Choose two Craft , Perform , or Profession skills in any combination (two Craft skills, a Craft skill and a Perform skill, and so on). You receive a +2 bonus on checks with these skills. If you have 10 or more ranks in any one of these skills, the bonus increases to +4 for that skill. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to two new skills.",
    )
    val profaneStudies = FeatDef(
        id = "general_profane_studies",
        name = "Profane Studies",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasSkillRanks("knowledge_planes", 4),
        ),
        benefit = "Prerequisite: Int 13, Knowledge (planes) 4 ranks, ability to cast a summon monster spell. You gain a +5 bonus on Knowledge (planes) checks involving evil outsiders . Additionally, when you cast a summon monster spell to summon an evil outsider , treat your caster level as 2 levels higher for the purpose of determining the duration.",
    )
    val propheticVisionary = FeatDef(
        id = "general_prophetic_visionary",
        name = "Prophetic Visionary",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("oracle_mystery"),
        ),
        benefit = "Prerequisite: Mystery class feature. Once per day, you can enter a deep trance to receive a vision of the future. The trance lasts for 10 minutes, during which time you can take no other actions. If you are interrupted, you must begin again. When you come out of the trance, you know whether a particular action in the immediate future will bring good or bad results, as an augury spell with a 70% chance of success.",
    )
    val protectorSStrike = FeatDef(
        id = "general_protector_s_strike",
        name = "Protector’s Strike",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(5),
            Prerequisite.HasClassFeature("paladin_smite_evil"),
        ),
        benefit = "Prerequisite: Base attack bonus +5, smite evil class feature. When you choose the target of your smite evil ability, you also choose one creature other than you within line of sight. While your smite is in effect, the additional creature you chose gains a deflection bonus to AC equal to your Charisma modifier against attacks made by the target of the smite . This bonus ends when the smite ends. You do not gain the deflection bonus to AC normally granted by smite evil . While smite evil is in effect, the paladin gains a deflection bonus to her AC equal to her Charisma bonus (if any) against attacks made by the target of her smite attack.",
    )
    val proxySummoning = FeatDef(
        id = "general_proxy_summoning",
        name = "Proxy Summoning",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(5),
        ),
        benefit = "Prerequisite: Ability to cast conjuration ( summoning ) spells or a conjuration ( summoning ) spell-like ability , caster level 5th. Whenever you cast a touch spell while adjacent to a creature you summoned (including an eidolon ), you can have the summoned creature carry the spell’s charge. Once the spell is cast, you and any creature you summon gain the share spells ability. This feat doesn’t qualify you for feats or other rules options that require you to have an animal companion , familiar , or similar allied creature with the share spells ability.",
    )
    val psychicAdept = FeatDef(
        id = "general_psychic_adept",
        name = "Psychic Adept",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 11),
            Prerequisite.HasFeat("general_psychic_sensitivity"),
        ),
        benefit = "Prerequisite: Int 11, Psychic Sensitivity . You gain the ability to cast a 0-level knack from the psychic class’s spell list. You can cast this spell three times per day as a spell-like ability . The caster level for this ability is equal to your character level, and the save DC is equal to 10 + your Intelligence modifier. You can choose this feat multiple times, choosing a different knack each time.",
    )
    val psychicDefender = FeatDef(
        id = "general_psychic_defender",
        name = "Psychic Defender",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.MinCharacterLevel(3),
        ),
        benefit = "Prerequisite: Int 13, Psychic Sensitivity or the ability to cast psychic spells or use psychic spell-like abilities , character level 3rd. Each time you enter a psychic duel, you gain a number of temporary hit points equal to your manifesting level (see Psychic Duels). These temporary hit points last until the end of the psychic duel.",
    )
    val psychicDisciple = FeatDef(
        id = "general_psychic_disciple",
        name = "Psychic Disciple",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("general_psychic_adept"),
            Prerequisite.HasFeat("general_psychic_sensitivity"),
        ),
        benefit = "Prerequisite: Int 13, Psychic Adept , Psychic Sensitivity . You gain the ability to cast a 1st-level psychic spell from the psychic class’s spell list. You can cast this spell twice per day as a spell-like ability . The caster level for this ability is equal to your character level, and the save DC is equal to 11 + your Intelligence modifier. You can take this feat multiple times, choosing a different spell each time.",
    )
    val psychicHealing = FeatDef(
        id = "general_psychic_healing",
        name = "Psychic Healing",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 11),
            Prerequisite.HasSkillRanks("heal", 3),
        ),
        benefit = "Prerequisite: Cha 11, Psychic Sensitivity or the ability to cast psychic spells, Heal 3 ranks. As an additional use of the faith healing skill unlock, you can attempt to manipulate a creature’s psychic form to heal damage to its physical form. This works as the treat deadly wounds use of the Heal skill, but also grants the creature a number of temporary hit points equal to the amount of damage healed. These temporary hit points last for 1 hour. Psychic healing doesn’t require a healer’s kit . A creature can benefit from psychic healing only once per day, and can’t benefit from both this ability and treat deadly wounds in the same day.",
    )
    val psychicMaestro = FeatDef(
        id = "general_psychic_maestro",
        name = "Psychic Maestro",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Psychic Sensitivity or the ability to cast psychic spells. Choose two occult skill unlocks. You can use each of those one additional time per day (or per week, in the case of automatic writing). You must have at least 1 rank in the skills associated with the chosen occult skill unlocks.",
    )
    val psychicSensitivity = FeatDef(
        id = "general_psychic_sensitivity",
        name = "Psychic Sensitivity",
        types = setOf(FeatType.GENERAL),
        benefit = "You gain access to occult skill unlocks for any skills in which you have ranks. If you have no ranks in the appropriate skill, you can’t use the occult skill unlock, even if that skill can be used untrained. You must have the ability to cast psychic spells in order to use occult skill unlocks.",
    )
    val psychicVirtuoso = FeatDef(
        id = "general_psychic_virtuoso",
        name = "Psychic Virtuoso",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Psychic Sensitivity or ability to cast psychic spells. You gain a +2 bonus on checks to use occult skill unlocks. If you have more than 10 ranks in the base skill, this bonus increases to +4. This bonus doesn’t apply on other checks using the base skills—only on checks for occult skill unlocks.",
    )
    val pureFaith = FeatDef(
        id = "general_pure_faith",
        name = "Pure Faith",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_divine_health"),
        ),
        benefit = "Prerequisite: Divine health class feature. You gain a +4 sacred bonus to saving throws against poison .",
    )
    val purgingEmesis = FeatDef(
        id = "general_purging_emesis",
        name = "Purging Emesis",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("great_fortitude"),
        ),
        benefit = "Prerequisite: Great Fortitude . As a full-round action that provokes attacks of opportunity , you can attempt to end an ingested poison effect by making yourself vomit. If you succeed at a new saving throw against the initial effect, you gain the nauseated condition for 1 round but end the poison effect as if you had succeeded at the requisite saving throws. Your vomiting causes one adjacent square to become slippery until your vomit is cleaned (usually taking 1 full round) or dries up (usually 1 hour). Once you use this feat, you must wait at least 1 hour and consume food or drink before you can use it again.",
    )
    val putridSummons = FeatDef(
        id = "general_putrid_summons",
        name = "Putrid Summons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( conjuration ); ability to cast summon monster or summon nature’s ally. When you cast a summon monster or summon nature’s ally spell, you can choose to summon a single creature that exudes a putrid odor or befouls the water surrounding it, granting it the stench universal monster ability. The duration of the sickened condition created by this stench is a number of rounds equal to the spell’s level. When performing a putrid summon , you summon a creature from the next lower list than the spell you are casting. For instance, if you cast summon monster IV , you summon a creature from the summon monster III list.",
    )
    val quahBondTeamwork = FeatDef(
        id = "general_quah_bond_teamwork",
        name = "Quah Bond",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_totem_spirit"),
        ),
        benefit = "Prerequisite: Totem Spirit , human . If at least one ally who also has this feat is within 30 feet, double your benefits from the Totem Spirit feat.",
    )
    val quickChannel = FeatDef(
        id = "general_quick_channel",
        name = "Quick Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 5),
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Knowledge (religion) 5 ranks, channel energy class feature. You may channel energy as a move action by spending 2 daily uses of that ability.",
    )
    val quickFavor = FeatDef(
        id = "general_quick_favor",
        name = "Quick Favor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Persuasive . Once per day, you can decrease the time required for a Diplomacy check to gather information to 4d10 minutes when you use Diplomacy to gather information again just after you previously gathered information there (whether or not the previous attempt was successful). You must spend 1d4 hours to gather information using Diplomacy .",
    )
    val quickWildShape = FeatDef(
        id = "general_quick_wild_shape",
        name = "Quick Wild Shape",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
            Prerequisite.MinCasterLevel(8),
        ),
        benefit = "Prerequisite: Wild shape class feature, caster level 8th. You can wild shape as a move action or a swift action . However, you are limited to forms available to a druid two levels lower when changing form as a move action , or four levels lower as a swift action .",
    )
    val quickenBlessing = FeatDef(
        id = "general_quicken_blessing",
        name = "Quicken Blessing",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("warpriest_blessings"),
        ),
        benefit = "Prerequisite: Access to a blessing’s major power, blessings class feature. Choose one of your blessings that normally requires a standard action to use. You can expend two of your daily uses of blessings to deliver that blessing (regardless of whether it’s a minor or major effect) as a swift action instead. You can take this feat multiple times. Each time you do, you choose a different blessing.",
    )
    val radiantCharge = FeatDef(
        id = "general_radiant_charge",
        name = "Radiant Charge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_lay_on_hands"),
        ),
        benefit = "Prerequisite: Lay on hands class feature. When you hit with a charge attack, you can expend all of your remaining uses of lay on hands to deal extra damage equal to 1d6 per use of lay on hands expended + your Charisma bonus. This damage comes from holy power and is not subject to damage reduction , energy immunities, or energy resistances.",
    )
    val rageCasting = FeatDef(
        id = "general_rage_casting",
        name = "Rage Casting",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bloodrager_blood_casting"),
        ),
        benefit = "Prerequisite: Blood casting class feature. When you cast a bloodrager spell, as a swift action you can sacrifice some of your life force to augment the spell’s potency. You can opt to take up to 1d6 points of damage per spell level of the spell you are casting, choosing the amount of dice before rolling. You cannot overcome this damage in any way, and it cannot be taken from temporary hit points . For each of these damage dice you roll, the DC of the spell you are casting increases by 1.",
    )
    val ragingAbsorption = FeatDef(
        id = "general_raging_absorption",
        name = "Raging Absorption",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bloodrager_bloodrage"),
        ),
        benefit = "Prerequisite: Ability to cast 2nd-level bloodrager spells, bloodrage class feature. While you are bloodraging, if you successfully save against a damaging arcane spell that either targets you or includes you in its area, and you take no damage from that spell, you can absorb a portion of its arcane energy to replenish your bloodrage. You regain 1 round of bloodrage for every 2 levels of the spell you successfully saved against. You cannot use this feat to regain more rounds of bloodrage each day than your daily maximum number of rounds, nor can you ever exceed your maximum number of rounds.",
    )
    val ragingBlood = FeatDef(
        id = "general_raging_blood",
        name = "Raging Blood",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Eldritch Heritage or sorcerer bloodline class feature. You gain the 1st-level bloodrager bloodline power for your bloodline . In addition, you gain the ability to enter a state similar to (but less powerful than) a bloodrager ‘s bloodrage. You can enter this lesser bloodrage twice per day, for up to 4 rounds. During this lesser bloodrage, you gain a +2 morale bonus to Strength and Constitution , and no morale bonus on Will saving throws. Otherwise, this benefit is the same as the bloodrage class feature.",
    )
    val ragingBrutality = FeatDef(
        id = "general_raging_brutality",
        name = "Raging Brutality",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.HasClassFeature("barbarian_rage"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(12),
        ),
        benefit = "Prerequisite: Str 13, rage class feature, Power Attack , base attack bonus +12. While raging and using Power Attack , you can spend 3 additional rounds of your rage as a swift action to add your Constitution bonus on damage rolls for melee attacks or thrown weapon attacks you make on your turn. If you are using the weapon two-handed, instead add 1-1/2 times your Constitution bonus. This bonus damage is not multiplied on a critical hit .",
    )
    val ragingConcentration = FeatDef(
        id = "general_raging_concentration",
        name = "Raging Concentration",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("bloodrager_blood_casting"),
        ),
        benefit = "Prerequisite: Blood casting class feature. While in a bloodrage, you gain a bonus on concentration checks equal to the morale bonus granted to your Constitution by the bloodrage.",
    )
    val ragingDeathblow = FeatDef(
        id = "general_raging_deathblow",
        name = "Raging Deathblow",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_greater_rage"),
        ),
        benefit = "Prerequisite: Greater rage class feature. While raging, whenever your attack reduces an opponent of a CR greater than or equal to your character level to –1 or fewer hit points , you gain 1 extra round of rage for that day. If that attack was a critical hit , you gain 1 additional extra round of rage for that day. Whenever you rest to renew your total number of rounds of rage per day, any extra rounds you still have from this feat are lost.",
    )
    val ragingHurler = FeatDef(
        id = "general_raging_hurler",
        name = "Raging Hurler",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
            Prerequisite.HasFeat("throw_anything"),
        ),
        benefit = "Prerequisite: Rage class feature , Throw Anything . While raging, you can throw a two-handed weapon as a standard action , and you double the range increment for weapons you throw. If you also have the Quick Draw feat, you can throw two-handed weapons at your full normal rate of attacks. Further, you can pick up an unattended object that you can use as a improvised weapon within your reach as part of the attack action to throw that item.",
    )
    val ragingThrow = FeatDef(
        id = "general_raging_throw",
        name = "Raging Throw",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasClassFeature("barbarian_rage"),
            Prerequisite.HasFeat("improved_bull_rush"),
            Prerequisite.HasFeat("power_attack"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Str 13, Con 13, rage class feature, Improved Bull Rush , Power Attack , base attack bonus +6. While raging, when you attempt a bull rush combat maneuver , you can spend 1 additional round of your rage as a swift action to add your Constitution bonus on your combat maneuver check to the bull rush . Further, if you bull rush an opponent into a square another creature occupies or into a solid object, the opponent and the creature or object take bludgeoning damage equal to your Strength modifier + your Constitution modifier.",
    )
    val ragingVitality = FeatDef(
        id = "general_raging_vitality",
        name = "Raging Vitality",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Con 15, rage class feature. Whenever you are raging, the morale bonus to your Constitution increases by +2. Your rage does not end if you become unconscious . While unconscious you must still expend rounds of rage per day each round.",
    )
    val rallyingBlow = FeatDef(
        id = "general_rallying_blow",
        name = "Rallying Blow",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Aura of courage . When you confirm a critical hit against an enemy, any fear effect affecting allies within 30 feet is reduced by one step. Panicked becomes frightened , frightened becomes shaken , and shaken is removed. In addition, any ally suffering other effects from a failed save against a fear effect, such as the paralysis from a mummy ‘s despair aura, receives a new save against the effect at the original DC.",
    )
    val rangedDisable = FeatDef(
        id = "general_ranged_disable",
        name = "Ranged Disable",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("far_shot"),
            Prerequisite.HasFeat("point_blank_shot"),
            Prerequisite.HasFeat("weapon_focus"),
            Prerequisite.HasSkillRanks("disable_device", 9),
        ),
        benefit = "Prerequisite: Far Shot , Point-Blank Shot , Weapon Focus , Disable Device 9 ranks. As a full-round action , you can attempt a Disable Device check with a ranged weapon you have chosen with Weapon Focus . You can use this ability against only a simple device (one that would normally take a full-round action to disable), and you can’t use it if the device has any cover or concealment . This use of the ranged weapon deals no damage to the device, but it allows you to attempt a Disable Device check instead. You treat the ranged attack as if you were using tools inappropriate for the job, taking a –4 penalty on your Disable Device check. You also apply any range penalty for the weapon to the Disable Device check, but you do not gain any bonuses that would normally apply on attack rolls on the Disable Device check.",
    )
    val rangedStudy = FeatDef(
        id = "general_ranged_study",
        name = "Ranged Study",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("investigator_studied_combat"),
        ),
        benefit = "Prerequisite: Weapon Focus with the chosen weapon, studied combat class feature. Choose one kind of ranged weapon. You gain the bonuses for studied combat with your chosen weapon and can use studied strike with your chosen weapon as long as the target of your studied strike is within 30 feet of you. You gain the bonuses for studied combat and can use studied strike only with melee weapons.",
    )
    val rapidFocusShift = FeatDef(
        id = "general_rapid_focus_shift",
        name = "Rapid Focus Shift",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(5),
        ),
        benefit = "Prerequisite: Caster level 5th, mental focus class ability. Once per day, you can take a full-round action to shift mental focus from one implement to another. You must be undisturbed and able to concentrate. If you take any damage during the transfer, you must succeed at a concentration check (DC = 10 + the number of points of damage taken) to complete the transfer. If you fail this check, you lose the points of mental focus instead of moving them from one implement to the other. Shifting focus between two implements takes 1 minute of quiet contemplation. You can take this feat multiple times. Each time you do, you gain an additional daily use of Rapid Focus Shift.",
    )
    val razortusk = FeatDef(
        id = "general_razortusk",
        name = "Razortusk",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Half-orc. You can make a bite attack for 1d4 points of damage, plus your Strength modifier. You’re considered proficient in this attack and can apply feats or effects appropriate to natural attacks to it. If used as part of a full attack action, the bite is considered a secondary attack and is made at your full base attack bonus –5, and adds half your Strength modifier to damage.",
    )
    val reactiveArcaneShield = FeatDef(
        id = "general_reactive_arcane_shield",
        name = "Reactive Arcane Shield",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_arcane_shield"),
            Prerequisite.MinCasterLevel(12),
        ),
        benefit = "Prerequisite: Arcane Shield , arcane spellcaster, caster level 12th. If you are aware of an attack against you that has already been declared and you choose to use the Arcane Shield feat, the immediate action to activate the feat occurs before the attack roll against you is resolved. In addition, all adjacent allies also gain the feat’s deflection bonus to AC for 1 round.",
    )
    val reactiveHealing = FeatDef(
        id = "general_reactive_healing",
        name = "Reactive Healing",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("general_quick_channel"), Prerequisite.HasFeat("quicken_spell"))),
        ),
        benefit = "Prerequisite: Quick Channel or Quicken Spell ; channel energy or lay on hands class feature. When the damage from an attack or an effect would reduce you to 0 or fewer hit points , you can expend one use of channel energy (of a form that would heal you) or lay on hands as an immediate action to heal yourself. The healing affects only you, even if it would normally affect others.",
    )
    val readSpellTraces = FeatDef(
        id = "general_read_spell_traces",
        name = "Read Spell Traces",
        types = setOf(FeatType.GENERAL),
        benefit = "When using identify or any spell of a higher level that normally allows you to detect the school and aura strength of an active spell, if you exceed the DC by 10 or more, you also learn the exact spell. If the spell you are using would already allow you to learn the exact spell from its aura, you can attempt to identify the spell from the traces in a lingering aura, though you take a –10 penalty on such an attempt. When using greater detect magic to attempt to identify unique magical signatures, you receive a +2 bonus on your Knowledge (arcana) checks.",
    )
    val readyForBattle = FeatDef(
        id = "general_ready_for_battle",
        name = "Ready for Battle",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("mesmerist_mesmerist_trick"),
        ),
        benefit = "Prerequisite: Mesmerist trick class feature. When you implant a trick, the subject gains a +2 morale bonus on initiative checks until the trick is triggered or its duration ends.",
    )
    val readyForPain = FeatDef(
        id = "general_ready_for_pain",
        name = "Ready for Pain",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("mesmerist_mesmerist_trick"),
        ),
        benefit = "Prerequisite: Mesmerist trick class feature. When you implant a trick, you can grant the subject DR 1/— against nonlethal damage until the trick is triggered or its duration ends. This DR increases by 1 for every 5 mesmerist levels you possess.",
    )
    val recklessRage = FeatDef(
        id = "general_reckless_rage",
        name = "Reckless Rage",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("power_attack"),
        ),
        benefit = "Prerequisite: Power Attack ; rage or raging song class feature. When you use Power Attack while raging or while using raging song , you take an additional –1 penalty on melee attack rolls and combat maneuver checks, and you gain an additional +2 bonus on melee damage rolls. Modify this damage bonus appropriately based on the type of weapon you are using, as normal for Power Attack .",
    )
    val recoveredRage = FeatDef(
        id = "general_recovered_rage",
        name = "Recovered Rage",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Rage or raging song class feature. Whenever you reduce a foe to 0 or fewer hit points while you are raging or using raging song , you regain 1 round of rage or raging song (your choice if you have both abilities), as long as the number of Hit Dice that foe possesses are equal to or greater than 1/2 your character level. You cannot use this feat to regain more rounds of rage or raging song each day than your daily maximum number of rounds, nor can you ever exceed your maximum number of rounds.",
    )
    val recruits = FeatDef(
        id = "general_recruits",
        name = "Recruits",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Cha 13, character level 5th. You gain a number of cohorts (as the Leadership feat) that represent NPCs you are responsible for instructing and overseeing. You have a number of such cohorts equal to half your character level. Unlike normal cohorts, these minor cohorts must be at least 4 levels lower than your character level. Since these students must spend most of their time studying and gaining experience, you can only have one minor cohort travel with you at a time (though they all gain experience at the same rate, as those not present are assumed to be studying and growing independently). Whenever you are in a major town or city, you may exchange your current minor cohort for a different member of your recruits. Recruits counts as the Leadership feat for purposes of prerequisites. A character cannot have both Leadership and Recruits. A character with Recruits that later qualifies for Leadership may exchange this feat for Leadership immediately upon qualifying (selecting one minor cohort to become a full cohort , while the rest move on).",
    )
    val reinforceCrafting = FeatDef(
        id = "general_reinforce_crafting",
        name = "Reinforce Crafting",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("craft_magic_arms_and_armor"),
        ),
        benefit = "Prerequisite: Craft Magic Arms and Armor , ability to cast make whole or mending . When you craft a magic weapon, magic armor , or magic shield, you can add a fortifying element to the item. A broken weapon imposes a –2 penalty on attack and damage rolls. The bonus a broken suit of armor or a broken shield grants to AC is halved.",
    )
    val rejectPoison = FeatDef(
        id = "general_reject_poison",
        name = "Reject Poison",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasClassFeature("alchemist_poison_use"),
        ),
        benefit = "Prerequisite: Dex 13, poison use class feature, worshiper of an evil god. Whenever a creature attempts to poison you with a poison you have previously used or undergone the effects of, you have a 20% chance of naturally rejecting the poison’s effects on you, negating its effects and wasting its use.",
    )
    val relentlessCheerTeamwork = FeatDef(
        id = "general_relentless_cheer_teamwork",
        name = "Relentless Cheer",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Halfling , fearless and halfling luck racial traits. Adjacent allies who also have this feat gain a +1 morale bonus on all saving throws. This bonus increases to +3 on saving throws against fear .",
    )
    val remoteBomb = FeatDef(
        id = "general_remote_bomb",
        name = "Remote Bomb",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Delayed bomb discovery . The maximum delay for your delayed bombs increases to a number of minutes equal to your level.",
    )
    val researcher = FeatDef(
        id = "general_researcher",
        name = "Researcher",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Associate (an archive or library). In any settlement that is the size of a small town or larger, you can spend 1d4 hours researching notes to gain a +4 circumstance bonus on a single Knowledge check.",
    )
    val resilientArmor = FeatDef(
        id = "general_resilient_armor",
        name = "Resilient Armor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("warpriest_sacred_armor"),
        ),
        benefit = "Prerequisite: Divine bond (armor or shield), or sacred armor class feature. While your armor or shield is under the effect of your divine bond or your sacred armor ability, you gain an amount of damage reduction equal to your armor’s enhancement bonus (including the bonus from your divine bond or sacred armor) against the first attack to strike you in each round. An adamantine weapon overcomes this damage reduction , but any attack against you made with such a weapon does not count against this effect’s duration.",
    )
    val resilientEidolon = FeatDef(
        id = "general_resilient_eidolon",
        name = "Resilient Eidolon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_eidolon"),
        ),
        benefit = "Prerequisite: Eidolon class feature. If you are knocked unconscious , fall asleep, or are killed, your eidolon remains for a number of rounds equal to your summoner level before it is banished. If you are brought back to consciousness before this duration expires, your eidolon is not banished. If the duration expires before you are brought back to consciousness, your eidolon is banished normally. An eidolon is immediately banished when its summoner is unconscious , asleep, or killed.",
    )
    val respectfulPrey = FeatDef(
        id = "general_respectful_prey",
        name = "Respectful Prey",
        types = setOf(FeatType.GENERAL),
        benefit = "A number of times per day equal to 3 + your Wisdom modifier, you can prepare a special offering.",
    )
    val reveredGuidance = FeatDef(
        id = "general_revered_guidance",
        name = "Revered Guidance",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Aasimar , must be taken at 1st level. Select one of the following creature subtypes: dwarf , elf , gnome , halfling , human , or orc . You gain a +4 racial bonus on Diplomacy checks made to influence creatures of the selected subtype.",
    )
    val rewardOfGrace = FeatDef(
        id = "general_reward_of_grace",
        name = "Reward of Grace",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_lay_on_hands"),
        ),
        benefit = "Prerequisite: Lay on hands class feature. Each time you use your lay on hands ability, you gain a +1 sacred bonus on all attack rolls for 1 round.",
    )
    val rewardOfLife = FeatDef(
        id = "general_reward_of_life",
        name = "Reward of Life",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_lay_on_hands"),
        ),
        benefit = "Prerequisite: Lay on hands class feature. Each time you use your lay on hands ability to heal a creature other than yourself, you heal a number of hit points equal to your Charisma bonus. This ability has no effect if you use lay on hands to harm undead .",
    )
    val rewardOfTheFaithful = FeatDef(
        id = "general_reward_of_the_faithful",
        name = "Reward of the Faithful",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_religion", 1),
        ),
        benefit = "Prerequisite: Knowledge (religion) 1 rank, alignment must match that of your worshiped deity. Whenever you are the only target of a divine spell cast by a follower of your chosen deity other than you, the spell’s caster level is treated as though it were 2 higher than it actually is. Additionally, whenever you regain hit points as a result of a worshiper of your deity other than you channeling energy or casting a cure spell, you regain 1 additional hit point per die rolled for the healing gained.",
    )
    val rhabdomancy = FeatDef(
        id = "general_rhabdomancy",
        name = "Rhabdomancy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
            Prerequisite.HasSkillRanks("survival", 3),
        ),
        benefit = "Prerequisite: Knowledge (nature) 3 ranks, Survival 3 ranks. You can perform the dowsing occult skill unlock even if you can’t use psychic magic. If you can cast psychic spells or have the Psychic Sensitivity feat, you can use dowsing one additional time per day.",
    )
    val rhetoricalFlourish = FeatDef(
        id = "general_rhetorical_flourish",
        name = "Rhetorical Flourish",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Cha 13, Persuasive . When using the Diplomacy skill to make a request or change a creature’s attitude, you can use verbal misdirection. To do so, make a Bluff check against that creature. If you succeed, you gain a +4 bonus on your next Diplomacy check against that creature if the check is made within the next minute. If you fail by 5 or more, you instead take a –2 penalty on your next Diplomacy check against that creature.",
    )
    val ricochetSplashWeapon = FeatDef(
        id = "general_ricochet_splash_weapon",
        name = "Ricochet Splash Weapon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("throw_anything"),
        ),
        benefit = "Prerequisite: Dex 13, Throw Anything . Whenever your splash weapon misses and the misdirection roll indicates it lands in a square occupied by a creature, you may make an attack roll (at a -5 penalty) as if you had thrown the splash weapon at that creature. If this attack roll succeeds, the splash weapon hits and the creature takes full damage instead of splash damage. Squares adjacent to this creature still take splash damage as normal. A thrown splash weapon that misses deals splash damage in the square where it lands and in adjacent squares.",
    )
    val righteousHealing = FeatDef(
        id = "general_righteous_healing",
        name = "Righteous Healing",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_judgment"),
        ),
        benefit = "Prerequisite: Judgment class feature. If you cast a cure spell while you have a judgment active, each target regains 1 extra hit point from the cure spell + 1 hit point per three inquisitor levels you possess.",
    )
    val ritualHex = FeatDef(
        id = "general_ritual_hex",
        name = "Ritual Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
            Prerequisite.HasSkillRanks("knowledge_history", 4),
            Prerequisite.HasClassFeature("witch_hex"),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 4 ranks, Knowledge (history) 4 ranks, hex class feature. You learn to perform a special occult ritual known as Beseeching the Patron, which temporarily grants you a hex you don’t already know how to use. You always believe that your ritual is a success, so the GM should roll the required skill checks in secret, revealing the result only when you try to use your newly acquired hex. School divination ; Level 4 Casting Time 40 minutes Components V, F (a book of occult lore worth at least 150 gp) Skill Checks Knowledge (arcana) DC 20, 2 successes; Knowledge (history) DC 20, 2 successes Range personal Duration 24 hours Saving Throw no; Spell Resistance no Backlash The caster is fatigued for 1 hour. Failure All of the caster’s spells suffer a 10% spell failure chance for 24 hours.",
    )
    val robotSBane = FeatDef(
        id = "general_robot_s_bane",
        name = "Robot’s Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Knowledge (engineering) 5 ranks You gain a +1 bonus on attack and damage rolls against creatures with the robot subtype . Additionally, you gain a +1 dodge bonus to your AC and a +1 bonus on saving throws against attacks and effects from robots . If you have at least 11 ranks in Knowledge (engineering), these bonuses increase to +2. If you have at least 17 ranks in Knowledge (engineering), these bonuses increase to +3. If you have constructs as a favored enemy , you can use your favored enemy bonus toward constructs in place of the bonus granted by this feat if it’s larger. These bonuses do not stack with those granted by other abilities that allow you to add your favored enemy bonus to AC or on saving throws.",
    )
    val rouseEmotions = FeatDef(
        id = "general_rouse_emotions",
        name = "Rouse Emotions",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("general_charming_performance"),
            Prerequisite.HasSkillRanks("perform", 5),
        ),
        benefit = "Prerequisite: Cha 13, Charming Performance , Perform (any) 5 ranks, bardic performance or raging song. You can use Charming Performance on all creatures within 60 feet. In addition to swaying the crowd’s starting attitude toward a single person, you may choose to sway the crowd’s attitude toward a well-defined group with which they are familiar (such as a specific nation, organization, or religion). An attempt to rouse emotions about a group takes a –5 penalty due to the difficulty of creating strong feelings toward an entire group rather than a specific individual. The DC for this check is 30 + 1 for every five people in the crowd to be affected. You can’t use Rouse Emotions to change a crowd’s attitude by more than one step, or to make it helpful or hostile.",
    )
    val ruggedNortherner = FeatDef(
        id = "general_rugged_northerner",
        name = "Rugged Northerner",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasSkillRanks("survival", 1),
        ),
        benefit = "Prerequisite: Con 13, Survival 1 rank. You treat extreme cold conditions as severe cold, and severe cold as cold weather conditions. You are not impacted at all by normal cold weather conditions. In addition, you do not become fatigued by frostbite or hypothermia. This feat is unaffiliated-a character need not be affiliated with the Mammoth Lords to select this feat.",
    )
    val sabotageMagicItem = FeatDef(
        id = "general_sabotage_magic_item",
        name = "Sabotage Magic Item",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("magical_aptitude"),
            Prerequisite.HasSkillRanks("disable_device", 5),
            Prerequisite.HasSkillRanks("use_magic_device", 5),
        ),
        benefit = "Prerequisite: Magical Aptitude , Disable Device 5 ranks, Use Magic Device 5 ranks. You can attempt a Use Magic Device check to sabotage a magic item rather than to activate it, with the same DC as activating it blindly. If you succeed at the check, you define a condition under which the magic item will suffer a mishap, either dealing 2d6 points of damage to the creature attempting to use the magic item and failing to perform its desired function or else affecting the wrong target. The condition must be either an audible or a visual trigger, as defined by the magic mouth spell. If you fail the check, you suffer a mishap instead, just as if you had failed to activate the item blindly by 10 or more.",
    )
    val sabotageSpecialist = FeatDef(
        id = "general_sabotage_specialist",
        name = "Sabotage Specialist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deft_hands"),
            Prerequisite.HasSkillRanks("disable_device", 5),
        ),
        benefit = "Prerequisite: Deft Hands , Disable Device 5 ranks. When you use the Disable Device skill to rig simple or tricky devices (such as a saddle or wagon wheel) to work normally for a while and then fail or fall off some time later, you can designate the time the device will fail, up to 60 minutes after you successfully sabotaged it. The device fails 1d6–3 rounds after the designated time (a result of –1 or –2 means it fails 1 round or 2 rounds before the designated time). You can use the Disable Device skill to rig simple devices such as saddles or wagon wheels to work normally for a while and then fail or fall off some time later (usually after 1d4 rounds or minutes of use).",
    )
    val sacredGeometry = FeatDef(
        id = "general_sacred_geometry",
        name = "Sacred Geometry",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasSkillRanks("knowledge_engineering", 2),
        ),
        benefit = "Prerequisite: Int 13, Knowledge (engineering) 2 ranks When you take this feat, select two metamagic feats you do not yet have. When casting a spell, you can perform the steps below to spontaneously apply the effects of either or both of these metamagic feats , as well as any other metamagic feats you have, to the spell without expending a higher-level spell slot. Using a feat in this way increases the spell’s casting time to the casting time it would take if the character were a sorcerer or bard ( sorcerers and bards using this ability increase the spell’s casting time by two categories); applying the Quicken Spell metamagic effect negates the increased casting time but still contributes to the modified spell’s effective spell level. You can take this feat more than once; each time, select two additional metamagic feats , adding their effects to the list of possible effects you can apply to spells with this ability.",
    )
    val sacredSummons = FeatDef(
        id = "general_sacred_summons",
        name = "Sacred Summons",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("warpriest_aura"),
        ),
        benefit = "Prerequisite: Aura class feature, ability to cast summon monster . When using summon monster to summon creatures whose alignment subtype or subtypes exactly match your aura, you may cast the spell as a standard action instead of with a casting time of 1 round.",
    )
    val sacrificialAdept = FeatDef(
        id = "general_sacrificial_adept",
        name = "Sacrificial Adept",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
            Prerequisite.HasSkillRanks("knowledge_planes", 4),
            Prerequisite.HasSkillRanks("knowledge_religion", 4),
            Prerequisite.HasSkillRanks("spellcraft", 4),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 4 ranks, Knowledge (planes) 4 ranks, Knowledge (religion) 4 ranks, Spellcraft 4 ranks, ability to cast 3rd-level spells, evil alignment . By partaking in a heinous ritual that takes at least 10 minutes to complete and which requires you to perform a successful coup de grace upon a sacrifice, you can enhance the power of a single spell you know or have prepared for the next 24 hours, regardless of how many times you cast it within that period. Your sacrifice must be a sentient creature with a total number of Hit Dice greater than or equal to your caster level , and it must die from your coup de grace ; if it doesn’t die or comes back to life, you lose all benefits related to that sacrifice.",
    )
    val sacrificialRitualist = FeatDef(
        id = "general_sacrificial_ritualist",
        name = "Sacrificial Ritualist",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_mutilating_ritualist"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 4),
            Prerequisite.HasSkillRanks("knowledge_religion", 4),
            Prerequisite.HasSkillRanks("spellcraft", 4),
        ),
        benefit = "Prerequisite: Mutilating Ritualist , Knowledge (arcana) 4 ranks, Knowledge (religion) 4 ranks, Spellcraft 4 ranks. You can improve your ability to cast an occult ritual by powering it with the blood of creatures. When you begin the occult ritual with the death of a sentient creature (or number of sentient creatures with a total number of Hit Dice equal to twice the effective level of the ritual), you and all secondary casters gain a +4 bonus on all skill checks necessary to complete the occult ritual. This feat’s sacrifices are in addition to any sacrifices normally required to complete the ritual.",
    )
    val scaleAndSkin = FeatDef(
        id = "general_scale_and_skin",
        name = "Scale and Skin",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
        ),
        benefit = "Prerequisite: Con 13. Whenever a transmutation spell or spell-like ability affects you, your natural armor bonus increases by 1. If you have no natural armor bonus to Armor Class , treat your natural armor bonus as 0 for the purposes of this feat. The bonus to your natural armor bonus increases by 2 if the caster level of the effect is 10th or higher.",
    )
    val scavengerSLuck = FeatDef(
        id = "general_scavenger_s_luck",
        name = "Scavenger’s Luck",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_engineering", 1),
        ),
        benefit = "Prerequisite: Knowledge (engineering) 1 rank When your check for using a piece of timeworn technology results in a glitch, you can roll again. You must choose to reroll before determining the specific glitch, and must take the second result, even if it’s worse. When you use timeworn technology, it doesn’t automatically glitch on a natural 1.",
    )
    val scholar = FeatDef(
        id = "general_scholar",
        name = "Scholar",
        types = setOf(FeatType.GENERAL),
        benefit = "Pick any two Knowledge skills. You gain a +2 bonus on checks with these two skills. If you have 10 or more ranks in one of these Knowledge skills, the bonus increases to +4 for that skill. Pick any two Knowledge skills. You gain a +2 bonus on these two skills. If you have 10 or more ranks in one of these Knowledge skills, the bonus increases to +4 for that skill.",
    )
    val schooledReserve = FeatDef(
        id = "general_schooled_reserve",
        name = "Schooled Reserve",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bravery class feature You add your bravery bonus on Will saves against mind-affecting spells and effects from vampires . This does not stack with the normal bravery bonus on saves against fear effects.",
    )
    val scrutinizeSpell = FeatDef(
        id = "general_scrutinize_spell",
        name = "Scrutinize Spell",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 1),
        ),
        benefit = "Prerequisite: Spellcraft 1 rank. When you witness a creature casting a spell, you can attempt a Spellcraft check to determine what sort of spellcaster the target is—specifically, what the target’s class is. The DC of this skill check is equal to 10 + the spellcaster’s Hit Dice . If the target has levels in multiple spellcasting classes, succeeding at this check reveals what class spell list the spell came from. If the result of the check is high enough that it would identify the spell being cast (DC = 15 + the spell’s level), you also identify the spell.",
    )
    val seaLegs = FeatDef(
        id = "general_sea_legs",
        name = "Sea Legs",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("profession", 5),
        ),
        benefit = "Prerequisite: Profession (sailor) 5 ranks. You gain a +2 bonus on Acrobatics , Climb , and Swim checks.",
    )
    val secretLanguageTeamwork = FeatDef(
        id = "general_secret_language_teamwork",
        name = "Secret Language",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("linguistics", 1),
            Prerequisite.HasSkillRanks("sense_motive", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank, Linguistics 1 rank, Sense Motive 1 rank. You gain a +5 circumstance bonus on Bluff checks made to pass secret messages to other characters that have this feat, and can communicate as much information as you could normally say in one round as a swift action .",
    )
    val secretSignsLocal = FeatDef(
        id = "general_secret_signs_local",
        name = "Secret Signs",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13. You gain a +4 bonus on Bluff checks made to pass secret messages. In addition, you are adept at hiding the somatic components of spellcasting. If you cast a spell that has only somatic components, an observer must make a Perception check opposed by your Sleight of Hand check to notice your spellcasting. Spellcraft checks made to identify any spell you cast that has somatic components take a –2 penalty.",
    )
    val senseAssumptions = FeatDef(
        id = "general_sense_assumptions",
        name = "Sense Assumptions",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("sense_motive", 3),
        ),
        benefit = "Prerequisite: Sense Motive 3 ranks. You can attempt a Sense Motive check to intuit some of another person’s assumptions after 1 minute of conversation. The DC equals 20, or 10 + the target’s Bluff modifier, whichever is higher. If you succeed, you learn whether or not a falsehood of your choice related to the topic of conversation would impose a penalty on Bluff checks to convince the target of that falsehood’s truth.",
    )
    val senseLink = FeatDef(
        id = "general_sense_link",
        name = "Sense Link",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_bond_senses"),
        ),
        benefit = "Prerequisite: Bond senses class feature. When sharing the senses of your eidolon , you gain a +4 competence bonus on Perception checks for the duration of your bond senses ability.",
    )
    val senseLoyalties = FeatDef(
        id = "general_sense_loyalties",
        name = "Sense Loyalties",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nobility", 1),
            Prerequisite.HasSkillRanks("knowledge_religion", 1),
        ),
        benefit = "Prerequisite: Knowledge (nobility) 1 rank, Knowledge (religion) 1 rank. After 1 hour or more of interaction, you can attempt a DC 20 Sense Motive check to get a hunch in order to intuit what god, government, leader, or patron a creature is loyal to or worships. You must understand the language the creature is speaking, and if it’s of a different type than you, you take a –5 penalty on the check. If the creature is attempting to conceal its loyalties, it attempts a Bluff check.",
    )
    val senseRelationships = FeatDef(
        id = "general_sense_relationships",
        name = "Sense Relationships",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_street_smarts"),
        ),
        benefit = "Prerequisite: Street Smarts . After 1 minute or more of interaction or observation, you can attempt a DC 20 Sense Motive check to get a hunch in order to intuit the relationship between any two creatures interacting with one another.",
    )
    val shadeOfTheUskwood = FeatDef(
        id = "general_shade_of_the_uskwood",
        name = "Shade of the Woodlands",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Neutral evil , patron deity is an evil god. Add the following spells to your druid spell list. As part of this feat, you create a personal token that ties your soul and your doings to the fell power of the dark forest. This potent object is treated as a wooden unholy symbol that radiates faint necromancy magic. If your token is ever destroyed, your connection to the shadowy heart of the forest is severed and all benefits of this feat are lost until another is created. This process requires a journey to the same forest and an atonement spell cast by a fellow worshiper of your dark god.",
    )
    val shadowDodge = FeatDef(
        id = "general_shadow_dodge",
        name = "Shadow Dodge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
        ),
        benefit = "Prerequisite: Dex 13, worshiper of an evil god. You are able to use the light around you to move back and forth from shadow to light again, and your sudden shifting dazzles your enemies’ eyes. By spending a number of feet (in 10-foot increments) when you use this feat to move from one square to another and back again, you gain a Dodge bonus to your AC. This bonus is equal to +1 for every 10 feet you spend moving like this. You do not provoke an attack of opportunity while using this ability. Enemies who do not use sight in order to pinpoint your location or who are otherwise able to locate you more precisely (such as creatures that possess blindsight , tremorsense , or true seeing ) ignore this AC bonus. Likewise, this feat is ineffective in areas of darkness or bright light, where one cannot readily shift between light and shadow.",
    )
    val shadowGambit = FeatDef(
        id = "general_shadow_gambit",
        name = "Shadow Gambit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(5),
        ),
        benefit = "Prerequisite: Spell Focus ( illusion ), caster level 5th. As a standard action , you can draw upon energies from the Plane of Shadow to cause an ongoing figment spell you cast to damage a foe as if the illusion were real. The illusion must be one you retain ongoing control of, such as minor image , and the target must be both visible to you and within or adjacent to the area of your illusion . Using this feat immediately ends the figment’s duration.",
    )
    val shakeItOffTeamwork = FeatDef(
        id = "general_shake_it_off_teamwork",
        name = "Shake It Off",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "When you are adjacent to one or more allies who also have this feat, you gain a +1 bonus on saving throws per such ally (maximum +4).",
    )
    val shapeshifterFoil = FeatDef(
        id = "general_shapeshifter_foil",
        name = "Shapeshifter Foil",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 5),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 5 ranks or Knowledge (nature) 5 ranks, ability to use any polymorph effect. A creature you deal damage to has difficulty using or maintaining polymorph effects until the end your next turn. To use a polymorph effect it must make a concentration check (DC 15 + twice the level of the effect). If you deal damage to an opponent under a polymorph effect, that opponent must succeed at a Will saving throw (DC 10 + 1/2 your character level + your Wisdom modifier) or be forced back to its original form. If you score a critical hit against such an opponent, no saving throw is allowed.",
    )
    val shapeshiftingHunter = FeatDef(
        id = "general_shapeshifting_hunter",
        name = "Shapeshifting Hunter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Favored enemy class feature, wild shape class feature. Your levels of druid stack with your ranger levels for determining when you select your next favored enemy . Also, your ranger levels stack with your druid levels in determining the number of times per day you can use your wild shape class feature, up to a maximum of eight times per day.",
    )
    val shapingFocus = FeatDef(
        id = "general_shaping_focus",
        name = "Shaping Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Wild shape class feature, Knowledge (nature) 5 ranks. If you are a multiclassed druid , your wild shape ability is calculated as though your druid level were four higher, to a maximum level equal to your character level. This feat has no effect if you are not a multiclassed druid .",
    )
    val shareHealingTeamwork = FeatDef(
        id = "general_share_healing_teamwork",
        name = "Share Healing",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Ability to acquire an animal companion , eidolon , familiar , or special mount. When you and your companion creature have this feat, your companion creature is adjacent to you or sharing your square, and you receive the benefit of a healing spell (whether from yourself or another source), you can divide the hit points healed evenly between yourself and your companion creature.",
    )
    val sharedInsight = FeatDef(
        id = "general_shared_insight",
        name = "Shared Insight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13, half-elf . As a move action , you can grant all friendly creatures within 30 feet who can see or hear you a +2 bonus on Perception checks for a number of rounds equal to your Wisdom modifier (minimum 1 round).",
    )
    val sharedJudgment = FeatDef(
        id = "general_shared_judgment",
        name = "Shared Judgment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_second_judgment"),
        ),
        benefit = "Prerequisite: Second judgment class feature. You can pronounce a single judgment and extend its effects to one adjacent ally instead of pronouncing a second judgment . Similarly, once you have the third judgment class feature, you can pronounce a single judgment and extend its effects to two adjacent allies instead of pronouncing a second and third judgment . Alternatively, once you have the third judgment class feature, you can pronounce two judgments and extend the effects of one judgment to one adjacent ally instead of pronouncing a third judgment . Once an ally has gained the effects of your judgment , he need not remain adjacent to you to continue gaining that benefit. You can spend a free action to end this benefit for one or both allies. If your judgment bonus is suspended for you, it is suspended for all allies, but when it resumes, it does so for all allies.",
    )
    val sharedSoul = FeatDef(
        id = "general_shared_soul",
        name = "Shared Soul",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_shared_consciousness"),
        ),
        benefit = "Prerequisite: Shared consciousness class feature. While your phantom is confined within your consciousness, you gain a +2 bonus on saving throws against death effects, energy drain , and possession.",
    )
    val sharpSenses = FeatDef(
        id = "general_sharp_senses",
        name = "Sharp Senses",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Keen senses racial trait. You receive a +4 racial bonus on Perception skill checks. This replaces the normal bonus from the keen senses racial trait. The keen senses trait normally grants a +2 racial bonus on Perception skill checks.",
    )
    val shatterResolve = FeatDef(
        id = "general_shatter_resolve",
        name = "Shatter Resolve",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Channel negative energy class feature, worshiper of an evil god. When you damage a creature by channeling negative energy, you fill it with fear. A creature that is affected by your channel negative energy ability and fails its Will save to halve the damage also becomes shaken for a number of rounds equal to the number of dice used to calculate the damage caused by the channel energy ability (so if you deal 1d6 points of damage, the condition lasts 1 round; if 2d6 points of damage, then 2 rounds, and so on).",
    )
    val shockingAmplification = FeatDef(
        id = "general_shocking_amplification",
        name = "Shocking Amplification",
        types = setOf(FeatType.GENERAL),
        benefit = "Whenever you cast a spell with the electricity descriptor that targets one or more creatures, you can take a –1 penalty on attack rolls made with the spell and reduce the spell’s saving throw DC by 1 to cause the target closest to you that is dealt electricity damage by the spell to become fatigued for 1 round. This cannot cause a creature that is already fatigued to become exhausted . You must choose to use this feat before making an attack roll or before your target attempts its saving throw. This feat has no effect on spells that neither allow a saving throw nor require an attack roll .",
    )
    val shroudedInMystery = FeatDef(
        id = "general_shrouded_in_mystery",
        name = "Shrouded In Mystery",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 1),
            Prerequisite.HasSkillRanks("disguise", 1),
        ),
        benefit = "Prerequisite: Bluff 1 rank; Disguise 1 rank; kitsune , nagaji , samsaran , tengu , or wayang . You gain a +2 insight bonus on Will saves against mind-affecting spells and effects and a +3 insight bonus on Bluff checks. Both benefits apply only against humanoid creatures of races other than your own.",
    )
    val signiferArmorTraining = FeatDef(
        id = "general_signifer_armor_training",
        name = "Signifer Armor Training",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("arcane_armor_mastery"),
            Prerequisite.HasFeat("arcane_armor_training"),
            Prerequisite.MinCasterLevel(7),
        ),
        benefit = "Prerequisite: Arcane Armor Mastery , Arcane Armor Training , Heavy Armor Proficiency , caster level 7th, must swear allegiance to a single Hell Knight order . As a swift action , you can reduce the arcane spell failure chance due to the armor you are wearing by 30% for any spells you cast this round. This benefit applies only if you are wearing armor with “Hell Knight” in its name. This bonus replaces, and does not stack with, the bonuses granted by Arcane Armor Mastery , Arcane Armor Training , and similar feats and effects.",
    )
    val sinSeer = FeatDef(
        id = "general_sin_seer",
        name = "Sin Seer",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Detect undead paladin class feature. You gain the detect evil class feature. You may use it or the detect undead class feature, but not at the same time.",
    )
    val skaldSVigor = FeatDef(
        id = "general_skald_s_vigor",
        name = "Skald’s Vigor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("skald_raging_song"),
        ),
        benefit = "Prerequisite: Raging song class feature. While maintaining a raging song, you gain fast healing equal to the Strength bonus your song provides, starting in the round after you begin the song. If you stop maintaining your song, the fast healing ends, even if the effects of your song persist.",
    )
    val skeletonSummoner = FeatDef(
        id = "general_skeleton_summoner",
        name = "Skeleton Summoner",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( necromancy ), ability to cast summon monster . Add “ human skeleton ” to the list of creatures you can summon with summon monster I and “ human skeletal champion ” to the list of creatures you can summon with summon monster III . Once per day, when you cast summon monster , you may summon a skeletal version of one of the creatures on that spell’s summoning list (apply the skeleton template to that creature to create this monster).",
    )
    val skilledDriver = FeatDef(
        id = "general_skilled_driver",
        name = "Skilled Driver",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: none You gain a +4 bonus on driving checks with your chosen vehicle .",
    )
    val skilledRager = FeatDef(
        id = "general_skilled_rager",
        name = "Skilled Rager",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("barbarian_rage"),
        ),
        benefit = "Prerequisite: Rage class feature. Choose one Charisma -, Dexterity -, or Intelligence -based skill. While you are raging , you can use this skill. You can take this feat multiple times. Each time you do, it applies to a different skill.",
    )
    val slayerSKnack = FeatDef(
        id = "general_slayer_s_knack",
        name = "Slayer’s Knack",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Favored enemy class feature, base attack bonus +6. When you take this feat, choose one of your favored enemy types. Against enemies of that type, the threat range of any weapon you wield is doubled. This effect does not stack with any other effect that expands a weapon’s threat range. You can take this feat multiple times. Each time you take it, you choose a different favored enemy type.",
    )
    val slowFaller = FeatDef(
        id = "general_slow_faller",
        name = "Slow Faller",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasSkillRanks("acrobatics", 5), Prerequisite.HasClassFeature("monk_slow_fall"))),
        ),
        benefit = "Prerequisite: Acrobatics 5 ranks or slow fall class feature. When you are within arm’s reach of a wall, you can slow your descent, as long as you are not in heavy armor. You take damage as if the fall were 10 feet shorter than it actually is. This ability stacks with the slow fall class feature. You can take this feat multiple times. Each time you do, you take damage as if the fall were an additional 10 feet shorter.",
    )
    val sluggishJinx = FeatDef(
        id = "general_sluggish_jinx",
        name = "Sluggish Jinx",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Halfling Jinx alternate racial trait . Your jinx’s penalty on saving throws also applies to the target’s initiative and attack rolls .",
    )
    val slyDraw = FeatDef(
        id = "general_sly_draw",
        name = "Sly Draw",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("quick_draw"),
        ),
        benefit = "Prerequisite: Quick Draw When you draw a light weapon, you may make a Sleight of Hand check instead of a Bluff check to feint in combat. Other feats and abilities that affect a feint still apply to your feint.",
    )
    val smallButDeadly = FeatDef(
        id = "general_small_but_deadly",
        name = "Small But Deadly",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Weapon Focus or natural weapon , Small size or smaller. You ignore your Strength penalty to damage when making attacks with your racial natural weapons and weapons for which you have the Weapon Focus feat.",
    )
    val smellFear = FeatDef(
        id = "general_smell_fear",
        name = "Smell Fear",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_keen_scent"),
        ),
        benefit = "Prerequisite: Keen Scent, half-orc or orc . You receive a +4 bonus on Perception checks to detect creatures with the shaken , frightened , or panicked conditions using scent . You can substitute your Perception skill for Sense Motive skill checks if the subject has one of the previous conditions or is attempting to cover up their fear in some way.",
    )
    val sneakingPrecision = FeatDef(
        id = "general_sneaking_precision",
        name = "Sneaking Precision",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("critical_focus"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Sneak attack +6d6, Critical Focus , any critical feat , base attack bonus +9. Whenever you successfully sneak attack an opponent for a second time on your turn, you can spend a swift action to apply the effects of one critical feat you know to that opponent.",
    )
    val sneakyVagabond = FeatDef(
        id = "general_sneaky_vagabond",
        name = "Sneaky Vagabond",
        types = setOf(FeatType.GENERAL),
        benefit = "You get a +2 bonus on Stealth checks when others are actively trying to find you. In crowds, this bonus increases to +4. Additionally, you gain a +2 circumstance bonus on Diplomacy and Knowledge (Local) checks when trying to find a place to hide.",
    )
    val sociable = FeatDef(
        id = "general_sociable",
        name = "Sociable",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, half-elf . As a move action , you grant all friendly creatures within 30 feet who can see or hear you (including yourself ) a +2 bonus on Diplomacy checks for a number of rounds equal to your Charisma modifier (minimum 1 round).",
    )
    val sorcerousBloodstrike = FeatDef(
        id = "general_sorcerous_bloodstrike",
        name = "Sorcerous Bloodstrike",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, sorcerer bloodline class feature. Once per day, as an immediate action upon reducing a creature to 0 or fewer hit points with one of your sorcerer spells, you can regain one usage of a sorcerer bloodline power that has a limited number of uses per day. The slain creature must have at least half as many Hit Dice as your sorcerer level. You cannot use this feat to gain another usage of a bloodline power that you have not yet used today.",
    )
    val spearDancer = FeatDef(
        id = "general_spear_dancer",
        name = "Spear Dancer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("perform", 4),
        ),
        benefit = "Prerequisite: Weapon Focus (any two-handed reach weapon), Perform (dance) 4 ranks. Each time you hit a creature with a two-handed reach weapon that you have Weapon Focus in, the creature is dazzled for 1 round. If using the optional Stamina Pool rules , the following trick may be used with this feat. Combat Trick : When you inflict the dazzled condition on an opponent using the Spear Dancer feat, you can spend up to 5 stamina points to increase the duration of the effect by 1 round per stamina point spent.",
    )
    val spectrumSight = FeatDef(
        id = "general_spectrum_sight",
        name = "Spectrum Sight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
            Prerequisite.HasSkillRanks("perception", 5),
        ),
        benefit = "Prerequisite: Alertness , Perception 5 ranks. You can perform the read aura occult skill unlock even if you can’t use psychic magic. If you can cast psychic spells or have the Psychic Sensitivity feat, you can use read aura one additional time per day. If you have a ki pool , you can expend 1 point from your ki pool as a swift action to gain one additional daily use of the read aura occult skill unlock.",
    )
    val spellBane = FeatDef(
        id = "general_spell_bane",
        name = "Spell Bane",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_bane"),
        ),
        benefit = "Prerequisite: Bane class feature. While your bane class feature is affecting a creature type, the saving throw’s DCs for your spells increase by +2 for creatures of that type.",
    )
    val spellBluff = FeatDef(
        id = "general_spell_bluff",
        name = "Spell Bluff",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("bluff", 5),
            Prerequisite.HasSkillRanks("spellcraft", 5),
        ),
        benefit = "Prerequisite: Bluff 5 ranks, Spellcraft 5 ranks. If another spellcaster tries to counterspell your casting, she adds +4 to her Spellcraft DC when trying to determine your spell.",
    )
    val spellHex = FeatDef(
        id = "general_spell_hex",
        name = "Spell Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_major_hex"),
        ),
        benefit = "Prerequisite: Major hex class feature. Select one 1st-level spell in the class that grants you the major hex class feature. You can learn that spell as a hex , and can use that hex three times per day. This is a spell-like ability . You use your class level in the major-hex-granting class as your caster level for the spell hex . The spell hex uses your hex DC instead of its original spell DC.",
    )
    val spellPerfection = FeatDef(
        id = "general_spell_perfection",
        name = "Spell Perfection",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("spellcraft", 15),
        ),
        benefit = "Prerequisite: Spellcraft 15 ranks, at least three metamagic feats. Pick one spell which you have the ability to cast. Whenever you cast that spell you may apply any one metamagic feat you have to that spell without affecting its level or casting time , as long as the total modified level of the spell does not use a spell slot above 9th level. In addition, if you have other feats which allow you to apply a set numerical bonus to any aspect of this spell (such as Spell Focus , Spell Penetration , Weapon Focus [ray], and so on), double the bonus granted by that feat when applied to this spell.",
    )
    val spellSpecialization = FeatDef(
        id = "general_spell_specialization",
        name = "Spell Specialization",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("spell_focus"),
        ),
        benefit = "Prerequisite: Int 13, Spell Focus . Select one spell of a school for which you have taken the Spell Focus feat. Treat your caster level as being two higher for all level-variable effects of the spell. You can gain this feat multiple times. Its effects do not stack. Each time you take the feat, it applies to a different spell.",
    )
    val spellDrinker = FeatDef(
        id = "general_spell_drinker",
        name = "Spell-Drinker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("great_fortitude"),
            Prerequisite.HasFeat("iron_will"),
            Prerequisite.HasFeat("lightning_reflexes"),
        ),
        benefit = "Prerequisite: Con 13; Great Fortitude , Iron Will , or Lightning Reflexes . Once per hour, as an immediate action after you succeed at a saving throw against a creature’s spell or spell-like ability , you gain a number of temporary hit points equal to 1d6 plus the spell’s level for 1 minute. While these temporary hit points last, you gain a +2 bonus on saving throws against spells and spell-like abilities cast by that creature. If you have 10 or more Hit Dice , the number of temporary hit points you gain from this feat doubles. These temporary hit points stack with those gained from other sources, but not with each other.",
    )
    val spellsong = FeatDef(
        id = "general_spellsong",
        name = "Spellsong",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, bardic performance class ability, able to cast 1st-level spells. You can combine your bardic performance and your spellcasting in two ways. First, you can conceal the activity of casting a bard spell by masking it in a performance. As a swift action , you may combine your casting time of a spell with a Perform check. Observers must make a Perception or Sense Motive check opposed by your Perform check to realize you are also casting a spell. This uses 1 round of your bardic performance ability, regardless of the spell’s casting time .",
    )
    val spiderStep = FeatDef(
        id = "general_spider_step",
        name = "Spider Step",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("acrobatics", 6),
            Prerequisite.HasSkillRanks("climb", 6),
            Prerequisite.HasClassLevel("monk", 6),
        ),
        benefit = "Prerequisite: Acrobatics 6 ranks, Climb 6 ranks, monk level 6th. As a move action , you can move up to half your slow fall distance (maximum 50 feet) across a wall or ceiling or across ropes, branches, or even water or other surfaces that cannot support your weight. You must reach a solid, level surface by the end of your turn or you will fall.",
    )
    val spiritAlly = FeatDef(
        id = "general_spirit_ally",
        name = "Spirit Ally",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(8),
        ),
        benefit = "Prerequisite: Caster level 8th. You gain the assistance of an invisible shapeless spirit. This acts as a constant unseen servant spell, using your character level as your effective caster level . For every 4 character levels you have, the spirit ally’s effective Strength score increases by 2 (to a maximum of 12 at 20th level). If the spirit ally dissipates or is dispelled, it returns after 24 hours.",
    )
    val spiritFocus = FeatDef(
        id = "general_spirit_focus",
        name = "Spirit Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("medium_spirit_bonus"),
        ),
        benefit = "Prerequisite: Spirit bonus class feature. Select a legend of spirits. Your spirit bonus from spirits of that legend increases by 1.",
    )
    val spiritOniMaster = FeatDef(
        id = "general_spirit_oni_master",
        name = "Spirit Oni Master",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_planes", 3),
        ),
        benefit = "Prerequisite: Knowledge (planes) 3 ranks; Lawful neutral, lawful evil, or neutral evil. Whenever you wear a specially crafted oni mask (which costs 50 gp), you gain a primary gore attack dealing 1d4 points of damage. If you have poison use, you can apply poison to this gore attack as a move action . Applying poison to a weapon is a standard action .",
    )
    val spiritRidden = FeatDef(
        id = "general_spirit_ridden",
        name = "Spirit Ridden",
        types = setOf(FeatType.GENERAL),
        benefit = "You can perform a seance once per day, taking 1 hour and requiring your concentration , calling out to any nearby spirit with the skill you seek. At the end of the hour, you invite the spirit to inhabit your body. The spirit grants you ranks in a skill of your choice equal to your character level, and you treat the skill as a class skill. These effects persist for 1 hour per character level. You cannot have more ranks in a skill than your total number of Hit Dice . While you’re possessed, the spirit influences your personality.",
    )
    val spiritSense = FeatDef(
        id = "general_spirit_sense",
        name = "Spirit Sense",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Psychic Sensitivity or ability to cast psychic spells. You gain a +5 bonus on checks to notice haunts. Corporeal spells and effects that don’t deal damage have only a 50% chance of affecting an incorporeal creature.",
    )
    val spiritSpeaker = FeatDef(
        id = "general_spirit_speaker",
        name = "Spirit Speaker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("general_absorb_spirit"),
            Prerequisite.HasSkillRanks("diplomacy", 5),
        ),
        benefit = "Prerequisite: Cha 13, Con 13, Absorb Spirit†, Diplomacy 5 ranks, must have died at least once or been possessed by an undead creature. When you absorb a spirit with the Absorb Spirit feat, you can converse with it through an internal dialogue in your mind. While conversing with the spirit, you can attempt Diplomacy checks to change its attitude toward you, as a normal use of that skill. If you are a medium with the haunt channeler class feature, you gain a +4 bonus on these Diplomacy checks. Once the spirit’s attitude is indifferent or better, you can request to know what must be done to lay the spirit to rest, though the DC to do so is the DC to change its current attitude + 15. This takes into account the circumstance modifiers for the request in a typical situation, though it could be higher or lower in an unusual circumstance. If you are using the optional sanity rules , when you attempt a Diplomacy check using this ability, you take 1d6 points of sanity damage instead of 1 point of Wisdom damage . No effect can prevent or reduce the damage, nor can the damage be healed or suppressed by any means until you release the spirit.",
    )
    val spiritSymbiosis = FeatDef(
        id = "general_spirit_symbiosis",
        name = "Spirit Symbiosis",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Ability to cast speak with dead , phantom class feature. When you cast speak with dead , you can choose not to gain any of the normal effects of the spell, instead temporarily merging the summoned spirit into your phantom, exchanging your phantom’s current emotional focus and all related abilities for a new emotional focus of your choice. This new emotional focus persists for 10 minutes per class level you have, after which your phantom’s original emotional focus returns.",
    )
    val spiritTalker = FeatDef(
        id = "general_spirit_talker",
        name = "Spirit Talker",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_hex"),
            Prerequisite.HasClassLevel("shaman", 6),
        ),
        benefit = "Prerequisite: Hex class feature; shaman level 6th or witch level 6th. Once per day, you can spend 10 minutes communing with a shaman spirit of your choice. When you do, you gain the temporary use of one hex from its list of hexes . This hex is added to your list of available hexes for the next hour, after which you immediately lose all benefits of that hex.",
    )
    val spiritualBalance = FeatDef(
        id = "general_spiritual_balance",
        name = "Spiritual Balance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("monk_ki_pool"),
            Prerequisite.HasClassFeature("monk_still_mind"),
        ),
        benefit = "Prerequisite: Ki pool class feature, still mind class feature. The saving throw bonus from your still mind class feature applies against possession effects, and as an immediate action you can spend 1 point from your ki pool to double the saving throw bonus provided by still mind . Your still mind class feature applies only against enchantment spells and effects.",
    )
    val spiritualGuardian = FeatDef(
        id = "general_spiritual_guardian",
        name = "Spiritual Guardian",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("shaman_spirit_magic"),
        ),
        benefit = "Prerequisite: Ability to cast spiritual weapon or spiritual ally , spirit magic class feature. Whenever you cast spiritual weapon , spiritual ally , or a similar spell that grants you a spiritual guardian, that guardian uses your shaman level instead of your base attack bonus to determine its base attack bonus , potentially granting it multiple attacks. Additionally, it gains a +2 bonus on caster level checks to overcome spell resistance as well as on damage rolls.",
    )
    val spiritualTraining = FeatDef(
        id = "general_spiritual_training",
        name = "Spiritual Training",
        types = setOf(FeatType.GENERAL),
        benefit = "You gain a +2 competence bonus on Knowledge checks to identify creatures with the incorporeal subtype, and can attempt Knowledge checks dealing with incorporeal creatures untrained. When affected by a dominate person , magic jar , or possession spell or a similar ability, your mind and soul remain aware within your body, at war with the invading consciousness. While dominated or possessed, you can attempt a Will save as a swift action to temporarily regain control over your body.",
    )
    val spiritualistSCall = FeatDef(
        id = "general_spiritualist_s_call",
        name = "Spiritualist’s Call",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Phantom class feature. Whenever you summon your phantom, you can give it a +2 enhancement bonus to its Strength , Dexterity , or Charisma . This bonus lasts for 10 minutes after the summoning ritual is complete.",
    )
    val spiritSGift = FeatDef(
        id = "general_spirit_s_gift",
        name = "Spirit’s Gift",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Animal companion class feature or familiar class feature. At the start of the day, you can choose to commune with a single shaman spirit. (Although a shaman would need an hour of preparation, this takes you no time.) Once during the next 24 hours, you can spend a standard action to grant your animal companion or familiar that shaman spirit’s spirit animal ability for 1 minute per level in the class that grants your animal companion or familiar .",
    )
    val splashWeaponMastery = FeatDef(
        id = "general_splash_weapon_mastery",
        name = "Splash Weapon Mastery",
        types = setOf(FeatType.GENERAL),
        benefit = "You are adept at increasing the range, area, and accuracy of splash weapons.",
    )
    val splinteringWeapon = FeatDef(
        id = "general_splintering_weapon",
        name = "Splintering Weapon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(1),
        ),
        benefit = "Prerequisite: Base attack bonus +1, proficient with weapon, weapon made of primitive material . Whenever you use a melee or thrown weapon with the fragile weapon feature or similar quality and hit an opponent, you can give your weapon the broken condition to deal that opponent 1d4 points of bleed damage.",
    )
    val splitHex = FeatDef(
        id = "general_split_hex",
        name = "Split Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("witch", 10),
        ),
        benefit = "Prerequisite: Witch level 10th. When you use one of your hexes (not a major hex or a grand hex ) that targets a single creature, you can choose another creature within 30 feet of the first target to also be targeted by the hex .",
    )
    val splitMajorHex = FeatDef(
        id = "general_split_major_hex",
        name = "Split Major Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_split_hex"),
            Prerequisite.MinCasterLevel(18),
        ),
        benefit = "Prerequisite: Split hex , caster level 18th. When you use one of your major hexes (not a grand hex ) that targets a creature, you can choose another creature within 30 feet of the first target to also be targeted by the major hex .",
    )
    val spontaneousMetafocus = FeatDef(
        id = "general_spontaneous_metafocus",
        name = "Spontaneous Metafocus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, one metamagic feat , able to spontaneously cast spells. Pick a single spell that you are able to cast spontaneously. When you apply metamagic feats to that spell, you can cast the spell using the normal casting time instead of at the slower casting time . You can take this feat multiple times. Each time you select this feat, choose a new spell that you can cast spontaneously; the feat applies to that spell.",
    )
    val spontaneousNatureSAlly = FeatDef(
        id = "general_spontaneous_nature_s_ally",
        name = "Spontaneous Nature’s Ally",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Knowledge (nature) 5 ranks, ability to spontaneously cast cure or inflict spells, Animal or Plant domain . You can “lose” a prepared spell in order to cast any summon nature’s ally spell of the same level or lower, instead of casting a cure spell or an inflict spell as you normally would. For the purpose of this feat only, the summon nature’s ally spells of the appropriate spell levels count as being on your spell list at the same spell level as for a druid .",
    )
    val squashFlat = FeatDef(
        id = "general_squash_flat",
        name = "Squash Flat",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_bull_rush"),
        ),
        benefit = "Prerequisite: Improved Bull Rush , Merciless Rush, worshiper of an evil god. Whenever you make a bull rush attack and your check exceeds the target’s CMD by 5 or more, you can choose to expend one of the increments of 5 feet you would normally move the target back to instead attempt to trip the target as a part of your bull rush action. This does not provoke an attack of opportunity .",
    )
    val squire = FeatDef(
        id = "general_squire",
        name = "Squire",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(3),
        ),
        benefit = "Prerequisite: Character level 3rd, proficient with all martial weapons. This feat acts similarly to the Leadership feat, with several exceptions. You can only attract a 1st-level cohort (referred to hereafter as a squire) with this feat, and cannot recruit followers until you have the Leadership feat. You determine your Leadership score according to the rules presented in the Leadership feat, but your squire is always at least three or more levels lower than yourself. Graduation : When you reach 7th level, this feat automatically upgrades to the Leadership feat (meaning that you effectively lose this feat and replace it with Leadership ). Graduation Benefits : You gain all the normal benefits of the Leadership feat, except that your squire must remain at least three levels lower than you and must continue to take levels in her first class. In order for your squire to be able to be two levels lower than you, your squire must be at least 4th level, and you must witness her as she singlehandedly defeats a creature with Hit Dice equal to or greater than her own. Upon the creature’s defeat, your squire graduates to full knighthood and acts as a normal cohort ; she may begin taking levels in other classes if she so chooses, and she may increase in level to up to two levels lower than yourself.",
    )
    val stalkerSFocus = FeatDef(
        id = "general_stalker_s_focus",
        name = "Stalker’s Focus",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
            Prerequisite.HasSkillRanks("survival", 3),
        ),
        benefit = "Prerequisite: Knowledge (nature) 3 ranks, Survival 3 ranks, no levels in a class that has the animal focus class feature. Choose a single type of animal to emulate from the hunter’s animal focus class feature. Once per day, you or your animal companion (if you have one) can gain the benefit of that animal focus for 1 minute. Treat your character level as your hunter level for the purpose of determining the benefits granted by your chosen animal focus . If you gain levels in a class that has the animal focus class feature, when you gain that feature you gain 1 additional minute of use each day of your animal focus class feature.",
    )
    val stalwart = FeatDef(
        id = "general_stalwart",
        name = "Stalwart",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Diehard , Endurance , base attack bonus +4. While using the total defense action, fighting defensively action, or Combat Expertise , you can forgo the dodge bonus to AC you would normally gain to instead gain an equivalent amount of DR, to a maximum of DR 5/—, until the start of your next turn. This damage reduction stacks with DR you gain from class features, such as the barbarian’s , but not with DR from any other source. If you are denied your Dexterity bonus to AC, you are also denied this DR.",
    )
    val starInitiate = FeatDef(
        id = "general_star_initiate",
        name = "Star Initiate",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 1),
            Prerequisite.HasSkillRanks("knowledge_nature", 1),
            Prerequisite.HasSkillRanks("knowledge_planes", 1),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 1 rank, Knowledge (nature) 1 rank, Knowledge (planes) 1 rank. Gain a +3 bonus on skill checks to detect an astrological event. All bonuses you gain from astrological events are increased by 1, and any penalties are decreased by 1 (to a minimum penalty of –1).",
    )
    val starScholar = FeatDef(
        id = "general_star_scholar",
        name = "Star Scholar",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_star_initiate"),
            Prerequisite.HasSkillRanks("knowledge_arcana", 5),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
            Prerequisite.HasSkillRanks("knowledge_planes", 5),
        ),
        benefit = "Prerequisite: Star Initiate , Knowledge (arcana) 5 ranks, Knowledge (nature) 5 ranks, Knowledge (planes) 5 ranks. You increase the duration of effects caused by astrological events. The duration of effects that last less than a day is increased by 50%, while those that last 24 hours or longer last 1 additional day.",
    )
    val starlightSummons = FeatDef(
        id = "general_starlight_summons",
        name = "Starlight Summons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( conjuration ), able to cast summon nature’s ally . Creatures you summon gain the Blind-Fight feat, a +5 bonus to Perception and Stealth checks in dim light or darkness, and their natural weapons are treated as cold iron for overcoming damage reduction .",
    )
    val steadfastPersonality = FeatDef(
        id = "general_steadfast_personality",
        name = "Steadfast Personality",
        types = setOf(FeatType.GENERAL),
        benefit = "Add your Charisma modifier instead of your Wisdom bonus on Will saves against mind-affecting effects . If you have a Wisdom penalty, you must apply both your Wisdom penalty and your Charisma modifier.",
    )
    val steelSoul = FeatDef(
        id = "general_steel_soul",
        name = "Steel Soul",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Dwarf , hardy racial trait. You receive a +4 racial bonus on saving throws against spells and spell-like abilities . This replaces the normal bonus from the dwarf’s hardy racial trait. Dwarves normally receive a +2 racial bonus on saving throws against spells and spell-like abilities .",
    )
    val stoic = FeatDef(
        id = "general_stoic",
        name = "Stoic",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will . You gain a +1 bonus on all saving throws against fear effects. If you successfully save against any fear effect, you are immune to further fear effects from that source for 24 hours.",
    )
    val stoneRead = FeatDef(
        id = "general_stone_read",
        name = "Stone Read",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_dungeoneering", 4),
        ),
        benefit = "Prerequisite: Knowledge (dungeoneering) 4 ranks You gain a +3 bonus on Perception checks in underground or mountainous environments. If you have 10 or more ranks in Knowledge (dungeoneering), this bonus increases to + 6.",
    )
    val stoneSense = FeatDef(
        id = "general_stone_sense",
        name = "Stone Sense",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_improved_stonecunning"),
            Prerequisite.HasSkillRanks("perception", 10),
        ),
        benefit = "Prerequisite: Improved Stonecunning, Perception 10 ranks. You gain tremorsense to a range of 10 feet.",
    )
    val stoneSinger = FeatDef(
        id = "general_stone_singer",
        name = "Stone Singer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasClassFeature("bard_bardic_performance"),
        ),
        benefit = "Prerequisite: Cha 13, bardic performance class feature, dwarf . When you use bardic performance with audible components underground, the range or area of your chosen performance is doubled, and you can affect deaf creatures if they possess tremorsense and are in your new range. In addition, the DC for saving throws against your bardic performance is increased by +2 for creatures of the earth subtype, regardless of where the performance occurs.",
    )
    val stoneFaced = FeatDef(
        id = "general_stone_faced",
        name = "Stone-Faced",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Dwarf . You receive a +4 bonus on Bluff checks to lie or conceal your feelings or true motives, but not to feint in combat or deliver secret messages. In addition, the DC for Sense Motive checks to get a hunch about you is 25 rather than 20.",
    )
    val stormSurvivor = FeatDef(
        id = "general_storm_survivor",
        name = "Storm Survivor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 2),
            Prerequisite.HasSkillRanks("survival", 2),
        ),
        benefit = "Prerequisite: Knowledge (nature) 2 ranks, Survival 2 ranks. When you are in a storm of any type, you gain a +2 circumstance bonus on Perception checks, Survival checks, and saving throws regarding adverse effects from the storm itself. If you have 10 or more ranks in one of these skills, this bonus increases to +4.",
    )
    val stormLashed = FeatDef(
        id = "general_storm_lashed",
        name = "Storm-Lashed",
        types = setOf(FeatType.GENERAL),
        benefit = "You can ignore many of the effects of severe weather. In rainy conditions, your visibility is reduced by only one-quarter (not by half ) and you take only a -2 penalty on Perception checks. You are treated as if you were one size category larger for the purpose of wind effects, and halve any penalty on Perception checks caused by high winds. Finally, you gain a +2 bonus on saving throws against effects with the electricity descriptor or that deal electricity damage.",
    )
    val stouthearted = FeatDef(
        id = "general_stouthearted",
        name = "Stouthearted",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("skald_raging_song"),
        ),
        benefit = "Prerequisite: Raging song class feature. While you are maintaining a raging song , if you fail a saving throw against a fear effect, you can expend a round of performing to reroll your saving throw as an immediate action . You must keep this second result, even if it lower.",
    )
    val streetSmarts = FeatDef(
        id = "general_street_smarts",
        name = "Street Smarts",
        types = setOf(FeatType.GENERAL),
        benefit = "You get a +2 bonus on Knowledge (local) and Sense Motive checks, and Knowledge (local) is always a class skill for you. If you have 10 or more ranks in one of these skills, the bonus increases to +4 for that skill. The bonus on Sense Motive checks doesn’t stack with Alertness .",
    )
    val strongComeback = FeatDef(
        id = "general_strong_comeback",
        name = "Strong Comeback",
        types = setOf(FeatType.GENERAL),
        benefit = "Whenever you are allowed to reroll an ability check, a skill check, or a saving throw, you gain a +2 circumstance bonus on the reroll",
    )
    val strongImplementLink = FeatDef(
        id = "general_strong_implement_link",
        name = "Strong Implement Link",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("occultist_implements"),
        ),
        benefit = "Prerequisite: Implements class feature. When you are within 30 feet of your implement, You don’t need to attempt a concentration check to cast spells associated with that implement. When you are at a greater distance, the DC for the concentration check is equal to 15 + the spell’s level. Anytime you attempt to cast a spell using an implement that’s not in your possession, you must succeed at a concentration check with a DC equal to 20 + the spell’s level in order to cast the spell. You can take this feat multiple times. Its effects don’t stack. Each time you take the feat, you gain the benefits for a different school of implements. If you have more than one implement of a single school, you can select that school multiple times and apply the benefits to another one of those implements each time you take this feat and select that school.",
    )
    val stubbornCurse = FeatDef(
        id = "general_stubborn_curse",
        name = "Stubborn Curse",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast a spell or spell-like ability with the curse descriptor , or a special ability with a curse effect. Any curse effect you create is difficult to remove.",
    )
    val studiedCombatant = FeatDef(
        id = "general_studied_combatant",
        name = "Studied Combatant",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasFeat("general_amateur_investigator"),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Int 13, Amateur Investigator , base attack bonus +6, 1 rank in at least one Knowledge skill, no levels in a class that has the inspiration class feature. You can expend one use of inspiration as a move action to study a single enemy that you can see. When you do so, you gain a +2 insight bonus on melee attack rolls and a +2 bonus on damage rolls for a number of rounds equal to your Intelligence modifier. The bonus on damage rolls is precision damage, and is not multiplied on a critical hit . Once affected by this feat, a target cannot be affect by your use of it again for 24 hours.",
    )
    val studiedExpertise = FeatDef(
        id = "general_Studied_Expertise",
        name = "Studied Expertise",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Inspirational expertise investigator talent . You can spend one use of inspiration as a swift action to grant allies within 30 feet that can hear you a +4 insight bonus on attack rolls against one type of monster for 1 round, provided you succeeded at a Knowledge check to identify that type of monster’s special powers or vulnerabilities no more than 1 minute earlier.",
    )
    val subconsciousUsurpation = FeatDef(
        id = "general_subconscious_usurpation",
        name = "Subconscious Usurpation",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Base Will save bonus +2. You can attempt to force yourself to act normally while your conscious mind is impaired. At the start of any turn that you are under the effects of a compulsion , confusion , or possession effect, you can attempt a Will saving throw (DC = the original effect’s save DC). If your saving throw is successful, you can perform one purely mental action (such as casting a psychic spell) as though you weren’t under the effects of a compulsion , confusion , or possession effect. This mental action must be a free action , a swift action , a move action , or a standard action .",
    )
    val subjectiveMobility = FeatDef(
        id = "general_subjective_mobility",
        name = "Subjective Mobility",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13. You automatically succeed at Wisdom checks to set a new direction of gravity. When you set a new direction of gravity, you can reduce your falling speed by up to two-thirds (to a minimum of 50 feet on the first round and 100 feet per round thereafter) or increase it to a maximum of twice normal (300 feet on the first round and 600 feet per round thereafter). These effects only apply on planes with subjective directional gravity.",
    )
    val subtleEnchantments = FeatDef(
        id = "general_subtle_enchantments",
        name = "Subtle Enchantments",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deceitful"),
        ),
        benefit = "Prerequisite: Deceitful , Spell Focus ( enchantment ). When you cast an enchantment spell or use an enchantment spell-like ability to influence a creature’s attitude or actions and the foe negates the spell with a successful Will save, she has a 50% chance not to notice that she just succeeded at a saving throw (she still can attempt to identify your spell or spell-like ability as normal). If the foe fails the saving throw or is otherwise affected by the spell, the Sense Motive DC to notice she is under the effects of an enchantment increases by 5. Anyone who successfully saves against a spell notices the mental intrusion automatically.",
    )
    val summonEvilMonster = FeatDef(
        id = "general_summon_evil_monster",
        name = "Summon Evil Monster",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Evil alignment . When casting summon monster , you also have access to the list of evil monsters on this page. When summoning a creature from this list, your debased nature allows you to cast the spell as a standard action . The summoned creature appears as normal for the spell but can’t act until next your next turn. It is not flat-footed , however, and it can make attacks of opportunity as normal. These effects don’t apply for creatures from the standard list that aren’t also on this list. If you possess the Sacred Summons feat , you can apply it to a creature on this list whose alignment (as opposed to its subtype or subtypes) matches your aura.",
    )
    val summonGoodMonster = FeatDef(
        id = "general_summon_good_monster",
        name = "Summon Good Monster",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Good alignment. When casting summon monster , you also gain access to the list of good monsters listed here. Your righteous determination grants these summoned creatures the Diehard feat. You may still summon creatures from the standard list, but without the Diehard feat.",
    )
    val summonNeutralMonster = FeatDef(
        id = "general_summon_neutral_monster",
        name = "Summon Neutral Monster",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Chaotic neutral, lawful neutral, or neutral alignment . When casting a summon monster spell, you gain access to the list of neutral creatures at right. You may also summon creatures from the standard summon monster list and apply the counterpoised creature simple template to applicable creatures instead of the celestial or fiendish template .",
    )
    val summonerSCall = FeatDef(
        id = "general_summoner_s_call",
        name = "Summoner’s Call",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_eidolon"),
        ),
        benefit = "Prerequisite: Eidolon class feature . Whenever you summon your eidolon, it is more powerful for a brief period of time. You may give it a +2 enhancement bonus to its Strength , Dexterity , or Constitution . This bonus lasts 10 minutes after the summoning ritual is complete.",
    )
    val sunlightSummons = FeatDef(
        id = "general_sunlight_summons",
        name = "Sunlight Summons",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( conjuration ), able to cast summon nature’s ally . Creatures that you summon shed light as a light spell. They are immune to blinding or dazzling effects, and their natural weapons are treated as magical for overcoming damage reduction .",
    )
    val sunlitStrike = FeatDef(
        id = "general_sunlit_strike",
        name = "Sunlit Strike",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("arcane_strike"),
        ),
        benefit = "Prerequisite: Arcane Strike , daylight spell-like ability . Whenever you successfully hit an enemy that is vulnerable to light (such as by the light blindness , light sensitivity , or sunlight powerlessness universal monster rules) with a melee weapon you’ve imbued with your Arcane Strike feat, you deal an additional 1d6 points of damage to the target of your attack. The struck creature must also succeed at a Fortitude saving throw (DC 10 + 1/2 your character level + your Strength modifier) or become staggered for 1 round.",
    )
    val superiorScryer = FeatDef(
        id = "general_superior_scryer",
        name = "Superior Scryer",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( divination ), the ability to cast at least one spell of the scrying subschool. When casting a scrying spell, you see through the spell’s sensor with darkvision 60 feet, whether or not you possess darkvision normally and whether or not the spell normally allows you to see with darkvision . If the spell sends back sensory information only within 10 feet of the sensor (such as with scrying and greater scrying ), this feat doesn’t increase that range. You receive a +2 bonus on Perception checks to notice things through a scrying sensor, and your prying eyes and insect spies also receive a +2 bonus on Perception checks.",
    )
    val superiorSummoning = FeatDef(
        id = "general_superior_summoning",
        name = "Superior Summoning",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("augment_summoning"),
            Prerequisite.MinCasterLevel(3),
        ),
        benefit = "Prerequisite: Augment Summoning , caster level 3rd. Each time you cast a summoning spell that conjures more than one creature, add one to the total number of creatures summoned.",
    )
    val supernalFeast = FeatDef(
        id = "general_supernal_feast",
        name = "Supernal Feast",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
        ),
        benefit = "Prerequisite: Con 15, aasimar . Whenever you are adjacent to a good outsider that takes bleed or blood drain damage, you gain 1 temporary hit point as you bathe in the celestial being’s gore. Furthermore, as a full-round action , you can feast on the fallen body of a good outsider that has been dead no longer than 24 hours. When you do, you regain 1 temporary hit point per Hit Die the outsider possessed at a rate of 1 hit point per minute. Temporary hit points gained from this feat last 1d4 hours.",
    )
    val suppressBlight = FeatDef(
        id = "general_suppress_blight",
        name = "Suppress Blight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("great_fortitude"),
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Great Fortitude , Iron Will . Once per day as a standard action , when you are suffering from a curse or disease effect, you can suppress the effects (as delay poison ) for 1 hour per 3 character levels (minimum 1 hour). While the affliction is suppressed, you gain a number of temporary hit points equal to the suppressed affliction’s save DC, which last as long as the affliction’s effects are suppressed. At the end of this duration, the effects return and all subsequent saving throw DCs against the affliction (including the DC to permanently end the effect) are increased by 2, to a maximum increase of half your Hit Dice ; you can’t suppress an affliction whose save DC has already been increased to its maximum.",
    )
    val sureGrasp = FeatDef(
        id = "general_sure_grasp",
        name = "Sure Grasp",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("climb", 1),
        ),
        benefit = "Prerequisite: Climb 1 rank. Roll twice while climbing or when making a Reflex save to avoid falling, and take the higher result.",
    )
    val surpriseManeuver = FeatDef(
        id = "general_surprise_maneuver",
        name = "Surprise Maneuver",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_expertise"),
        ),
        benefit = "Prerequisite: Combat Expertise ; sneak attack +3d6 or studied strike +3d6. If you have sneak attack , when you attempt a combat maneuver check against a creature that you are flanking or that is denied its Dexterity bonus to AC against your attack, you gain a bonus on the combat maneuver check that’s equal to the number of sneak attack dice you roll.",
    )
    val survivor = FeatDef(
        id = "general_survivor",
        name = "Survivor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Con 13, Diehard , Endurance . You gain a +5 bonus on all Constitution checks made to stabilize while dying . Once per day, if you are struck by a critical hit or sneak attack , you can spend an immediate action to negate the critical or the sneak attack damage, making the attack a normal hit.",
    )
    val swamper = FeatDef(
        id = "general_swamper",
        name = "Swamper",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Favored terrain (swamp) class feature. You gain a +2 bonus on Climb checks, Swim checks, and Acrobatics checks to maintain your balance when moving across a slippery surface, and you can move at full speed through shallow and deep bog terrain. You can see twice as far as normal in fog, mist, murky water, vegetation, and similarly obscuring conditions, and creatures adjacent to you never gain concealment from fog, mist, murky water, or vegetation.",
    )
    val swiftKitsuneShapechanger = FeatDef(
        id = "general_swift_kitsune_shapechanger",
        name = "Swift Kitsune Shapechanger",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinBaseAttackBonus(6),
        ),
        benefit = "Prerequisite: Dex 13, base attack bonus +6, kitsune . A kitsune may select this feat any time she would gain a feat. You can assume human or kitsune form as a swift action . If you have the Fox Shape feat, you can assume fox form as a swift action as well. A kitsune’s change shape ability is a standard action .",
    )
    val swordOath = FeatDef(
        id = "general_sword_oath",
        name = "Sword Oath",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinBaseAttackBonus(4),
        ),
        benefit = "Prerequisite: Proficient in longsword, Weapon Focus (longsword), base attack bonus +4. You may select longsword-related feats as if you were a 4th-level fighter . For example, you may select Weapon Specialization (longsword) as a feat. If you ever use a melee or ranged weapon other than a longsword in combat, you lose the benefits of this feat until you receive an atonement spell. You may still use spells that act as weapons (such as flame blade and spiritual weapon ) without affecting your oath.",
    )
    val sycophant = FeatDef(
        id = "general_sycophant",
        name = "Sycophant",
        types = setOf(FeatType.GENERAL),
        benefit = "As a standard action , you can attempt to force an enemy to show you mercy by succeeding at a Diplomacy check (DC = 15 + the target’s Will saving throw bonus) If you succeed, your target’s next successful attack against you deals nonlethal damage (the target does not take the usual attack penalty for dealing nonlethal damage ).",
    )
    val talentedMagician = FeatDef(
        id = "general_talented_magician",
        name = "Talented Magician",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Major magic rogue talent , minor magic rogue talent . You gain an additional daily use of each of your minor magic and major magic rogue talents . You can take this feat multiple times. Each time you do, you gain an additional daily use of each talent.",
    )
    val taunt = FeatDef(
        id = "general_taunt",
        name = "Taunt",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
        ),
        benefit = "Prerequisite: Cha 13, Small size or smaller. You can demoralize opponents using Bluff rather than Intimidate (see the Intimidate skill description for details) and take no skill check penalty for being smaller than your target.",
    )
    val technologist = FeatDef(
        id = "general_technologist",
        name = "Technologist",
        types = setOf(FeatType.GENERAL),
        benefit = "You are considered to be trained in any skill used against a technology-based subject. If the skill in question requires training to use even against non-technological subjects, you must still have ranks in that skill in order to gain the benefit of Technologist. You treat all skill checks made against technology as if they were untrained skill checks. This may mean that you cannot attempt certain skill checks, even if you possess ranks in the skill in question.",
    )
    val technophobe = FeatDef(
        id = "general_technophobe",
        name = "Technophobe",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("improved_sunder"),
        ),
        benefit = "Prerequisite: Improved Sunder When you reduce a robot to 0 hit points or destroy a technological item possessed by an enemy, you receive a +2 morale bonus on ability checks, attack rolls , saving throws, and skill checks for a number of rounds equal to your Wisdom bonus (minimum 1 round). You receive this bonus for destroying an unattended object so long as it was in the possession of an enemy within the last round.",
    )
    val telepathicLink = FeatDef(
        id = "general_telepathic_link",
        name = "Telepathic Link",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Must have a familiar with the speak with master ability. You and your familiar can communicate with each other telepathically at a range of up to 1 mile.",
    )
    val telepathyTap = FeatDef(
        id = "general_telepathy_tap",
        name = "Telepathy Tap",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("sense_motive", 10),
        ),
        benefit = "Prerequisite: Sense Motive 10 ranks, ability to cast detect thoughts or telepathy as a spell or spell-like ability or telepathy supernatural ability. When a creature within range of your telepathy (or within 60 feet if you are using detect thoughts ) uses telepathy to communicate, including when that creature sends or receives a magical message such as dream or sending , you can notice the attempt with a successful DC 30 Sense Motive check. At this point, you can either use your telepathy ability or spend a use or casting of detect thoughts as an immediate action . If you do so, for every 5 points by which your check exceeds the DC, you glean one fragment of information about the communication, such as the identity of its source; its general nature; the emotional state of the sender or the recipient; or a specific person, place, or thing mentioned in the message. In addition, the creature must attempt a saving throw (with a DC equal to that of the spell if you spent a use of detect thoughts or are using telepathy , or 10 + 1/2 your racial HD + your Charisma modifier if you are using a racial telepathy ability). If the target fails its save, you can listen to both sides of the telepathic or magical communication as long as you continue to concentrate each round as a standard action .",
    )
    val temptingBargain = FeatDef(
        id = "general_tempting_bargain",
        name = "Tempting Bargain",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_eidolon"),
        ),
        benefit = "Prerequisite: Unchained summoner level 1st, eidolon class feature. You can select an eidolon of any alignment , even if its alignment is more than one step away from your own. Your eidolon never refuses your call as a result of the differences between your respective alignments, though it still can refuse to follow commands that are against its ethos or alignment . If your alignment becomes the same as that of your eidolon , you can immediately replace this feat with any other feat you would have qualified for at 1st level. The feat you choose for this must be one approved by the GM, depending on the nature of your eidolon and its influence over you.",
    )
    val tenaciousTransmutation = FeatDef(
        id = "general_tenacious_transmutation",
        name = "Tenacious Transmutation",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell Focus ( transmutation ). The DC of caster level checks to dispel or remove your transmutations increases by 2; even if the spell is negated, its effects persist for 1 additional round before dissipating.",
    )
    val terrifyingMask = FeatDef(
        id = "general_terrifying_mask",
        name = "Terrifying Mask",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasFeat("general_monstrous_mask"),
        ),
        benefit = "Prerequisite: Cha 13, Monstrous Mask , tiefling . Anytime you can make a Sense Motive check to get a hunch or detect whether someone is trustworthy or not, you can choose to instead make an Intimidate check at a –2 penalty. This ability only works on creatures of the humanoid type.",
    )
    val terrifyingStrike = FeatDef(
        id = "general_terrifying_strike",
        name = "Terrifying Strike",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Despair special ability, mummy . Any creature struck by your slam attack must succeed at a Will save at the same DC as your despair ability or be shaken for 1d4 rounds. If the creature is already shaken , frightened , or panicked , it is paralyzed for 1 round instead. This is a mind-affecting fear effect.",
    )
    val theurgy = FeatDef(
        id = "general_theurgy",
        name = "Theurgy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
        ),
        benefit = "Prerequisite: Wis 13, Int or Cha 13, able to cast 1st-level arcane spells, able to cast 1st-level divine spells. You can augment the power of your divine spells with arcane energy and augment your arcane spells with divine energy.",
    )
    val thirdEye = FeatDef(
        id = "general_third_eye",
        name = "Third Eye",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Psychic Sensitivity or ability to cast psychic spells. Once per day as a standard action , you can open a spiritual third eye positioned on your forehead between and above your normal eyes. You can keep this eye open for up to 1 minute per character level you possess. This duration doesn’t have to be consecutive, but it must be used in 1-minute increments. Once per day while your third eye is open, you can use the read aura occult skill unlock after 1 minute of intense concentration . This is in addition to the normal daily use of read aura (which still takes 10 minutes). While your third eye is open, you gain a +4 bonus on Perception checks to read auras, as well as a +8 bonus on Perception checks to detect invisible creatures or objects or see through magical disguises (both illusory ones and those provided by the change shape ability or polymorph magic). Without this feat, you must spend 10 minutes in intense concentration to read one of a creature or item’s four auras, and you can do so only once per day. You can take this feat multiple times. Its effects don’t stack. Each time you take the feat, you increase the number of times per day you can open your third eye (and read an aura) by one.",
    )
    val thoughtfulDiscernment = FeatDef(
        id = "general_thoughtful_discernment",
        name = "Thoughtful Discernment",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("inquisitor_discern_lies"),
        ),
        benefit = "Prerequisite: Discern lies class feature. Once per day as a free action , you can think back about a single statement you heard in the last day and determine if it was a lie. This acts like the discern lies spell, but instead of affecting a creature, it affects a single statement a creature has made. For example, if the king told you, “My daughter is in the monster’s dungeon” before you left to find her, as long as the king said that to you within the past day, you can use this feat to determine whether or not the king deliberately and knowingly lied to you when he made that statement.",
    )
    val threateningNegotiator = FeatDef(
        id = "general_threatening_negotiator",
        name = "Threatening Negotiator",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("general_nerve_racking_negotiator"),
            Prerequisite.HasFeat("persuasive"),
        ),
        benefit = "Prerequisite: Nerve-Racking Negotiator , Persuasive , Skill Focus ( Intimidate ). When you successfully use the Intimidate skill to force an opponent to act friendly toward you, the duration of the attitude change lasts 2d6 hours. Changing an opponent’s attitude with Intimidate normally changes the foe’s attitude to friendly for 1d6×10 minutes.",
    )
    val timelyCoordinationTeamwork = FeatDef(
        id = "general_timely_coordination_teamwork",
        name = "Timely Coordination",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "You gain a +1 bonus on attack rolls and skill checks made as part of readied actions triggered by one of your allies who also has this feat. When you and an ally who also has this feat are attempting to overcome separate simultaneous obstacles as part of a heist or infiltration, you also gain this +1 bonus on attack rolls and skill checks.",
    )
    val torchbearer = FeatDef(
        id = "general_torchbearer",
        name = "Torchbearer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(5),
        ),
        benefit = "Prerequisite: Character level 5th This feat is similar to the Leadership feat, with several exceptions. You can attract only a 1st-level cohort (referred to hereafter as a torchbearer) with this feat, and can’t recruit followers. You determine your Leadership score according to the rules presented in the Leadership feat, but your torchbearer is always at least 3 levels lower than your level. Graduation : When you reach 8th level, this feat automatically upgrades to the Leadership feat (meaning that you effectively lose this feat and replace it with Leadership ). You gain all the normal benefits of the Leadership feat but lose the benefits of this feat, and your torchbearer acts as a normal cohort ; she may begin taking levels in other classes if she so chooses, and may increase in level to up to 2 levels lower than your level.",
    )
    val torridTolerance = FeatDef(
        id = "general_torrid_tolerance",
        name = "Torrid Tolerance",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.AnyOf(listOf(Prerequisite.HasFeat("general_desert_dweller"), Prerequisite.HasFeat("general_jungle_survivalist"))),
        ),
        benefit = "Prerequisite: Desert Dweller or Jungle Survivalist . You treat hot environments as though they were one step less severe; if you have a similar ability from another feat (like Desert Dweller ), the benefits stack and you treat hot conditions as if they were two steps less severe. You do not take a penalty on Constitution checks for wearing armor in hot climates.",
    )
    val totemSpirit = FeatDef(
        id = "general_totem_spirit",
        name = "Totem Spirit",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Member of a primitive tribe. The benefit granted by this feat depends on which tribe you belong to:",
    )
    val totemicDisciple = FeatDef(
        id = "general_totemic_disciple",
        name = "Totemic Disciple",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 15),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("athletic"),
            Prerequisite.HasFeat("general_totemic_initiate"),
            Prerequisite.MinBaseAttackBonus(9),
        ),
        benefit = "Prerequisite: Str 15; Dex 13; Athletic , Totemic Initiate ; base attack bonus +9; no barbarian totem rage powers except those chosen with this feat or Totemic Initiate ; nonlawful alignment . Choose one barbarian totem rage power that requires that you have the totem rage power you selected with Totemic Initiate . While gaining the benefits of Totemic Initiate , you also gain the benefits of this new rage power .",
    )
    val totemicInitiate = FeatDef(
        id = "general_totemic_initiate",
        name = "Totemic Initiate",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 13),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("athletic"),
            Prerequisite.MinBaseAttackBonus(5),
        ),
        benefit = "Prerequisite: Str 13; Dex 13; Athletic ; base attack bonus +5; no barbarian totem rage powers except the one you choose with this feat; non-lawful alignment . Choose one barbarian lesser totem rage power (such as lesser beast totem ). As a swift action , you can gain the benefits of that rage power as though you were raging. For the purpose of determining that rage power’s effects, your barbarian level is equal to your base attack bonus . You do not gain any other benefits or penalties of rage. You can gain these benefits for a number of rounds per day equal to your base attack bonus plus your Constitution modifier; these rounds do not need to be consecutive.",
    )
    val totemicMaster = FeatDef(
        id = "general_totemic_master",
        name = "Totemic Master",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.STR, 17),
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("athletic"),
            Prerequisite.HasFeat("general_totemic_disciple"),
            Prerequisite.HasFeat("general_totemic_initiate"),
            Prerequisite.MinBaseAttackBonus(13),
            Prerequisite.HasFeat("general_totemic_disciple"),
            Prerequisite.HasFeat("general_totemic_initiate"),
        ),
        benefit = "Prerequisite: Str 17; Dex 13; Wis 13; Athletic ; Totemic Disciple ; Totemic Initiate ; base attack bonus +13; no barbarian totem rage powers except those chosen with this feat, Totemic Disciple , or Totemic Initiate ; non-lawful alignment . Choose one greater totem rage power that requires the totem rage power you chose with Totemic Disciple . While gaining the benefits of Totemic Initiate , you also gain the benefits of this new rage power as well as the one you chose with Totemic Disciple . If you gain the pounce ability this way, you can make only natural attacks using your pounce ability.",
    )
    val touchOfEvil = FeatDef(
        id = "general_touch_of_evil",
        name = "Touch of Evil",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Channel negative energy 6d6, evil alignment . As a standard action , you can expend three uses of your channel negative energy and make a melee touch attack against a target. You can attempt an opposed Sleight of Hand check against the target’s Perception to make this attack without the target noticing. If the attack hits, the target gets a Will save (DC=10 + 1/2 your character level + your Charisma modifier). On a failed save, you implant a suggestion into the creature’s mind. This works similar to the suggestion spell, however, you can suggest to the creature to commit a harmful or destructive act against another creature or object. If you choose the latter, the creature attempts to carry out the suggestion in 1d6+1 days as it thinks over the suggestion and plans it out. The creature can attempt another Will save at the original DC to resist the suggestion right before it carries it out. If it fails the save, it gains a +4 circumstance bonus on one die roll used in carrying out the suggestion. This relentless planning causes the creature 1 point of Wisdom damage (or 1d6 sanity damage, if you are using that system), until the suggestion is carried out.",
    )
    val trainPlants = FeatDef(
        id = "general_train_plants",
        name = "Train Plants",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("handle_animal", 5),
            Prerequisite.HasSkillRanks("knowledge_nature", 5),
        ),
        benefit = "Prerequisite: Handle Animal 5 ranks, Knowledge (nature) 5 ranks. A character with this feat treats creatures of the plant type with Intelligence scores of 3 or lower as animals for the purposes of the Handle Animal skill. Plant creatures without an Intelligence score are treated as animals with an Intelligence of 1 for these purposes. Ordinary plants lack Wisdom and Charisma scores—they aren’t creatures and can’t be trained.",
    )
    val trapperSSetup = FeatDef(
        id = "general_trapper_s_setup",
        name = "Trapper’s Setup",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 5),
        ),
        benefit = "Prerequisite: Craft (traps) 5 ranks. When you manually trigger a trap against opponents, that trap receives either a +2 circumstance bonus on melee attack rolls or a +2 circumstance bonus to its saving throw DC.",
    )
    val treeLeaper = FeatDef(
        id = "general_tree_leaper",
        name = "Tree Leaper",
        types = setOf(FeatType.GENERAL),
        benefit = "When you are in a tree, you count as having a running start when you jump. You must have at least 10 feet of space for a running start.",
    )
    val trepanation = FeatDef(
        id = "general_trepanation",
        name = "Trepanation",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("heal", 5),
            Prerequisite.HasSkillRanks("knowledge_arcana", 2),
        ),
        benefit = "Prerequisite: Heal 5 ranks, Knowledge (arcana) 2 ranks. You can perform the faith healing occult skill unlock even if you can’t use psychic magic. If you can cast psychic spells or have the Psychic Sensitivity feat, you can use faith healing one additional time per day.",
    )
    val triangulateTeamwork = FeatDef(
        id = "general_triangulate_teamwork",
        name = "Triangulate",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        prerequisites = listOf(
            Prerequisite.HasFeat("blind_fight"),
            Prerequisite.HasFeat("combat_greater_blind_fight_combat"),
            Prerequisite.HasFeat("combat_improved_blind_fight_combat"),
            Prerequisite.HasSkillRanks("perception", 15),
        ),
        benefit = "Prerequisite: Blind-Fight , Greater Blind-Fight , Improved Blind-Fight , Perception 15 ranks, human . Whenever both you and an ally who also has this feat are within 30 feet of an invisible foe of whose presence you’re aware, you automatically pinpoint the foe’s location. Whenever both you and an ally who has this feat are within 30 feet of a creature and you miss that creature because of its concealment , you can reroll your miss chance percentile roll.",
    )
    val trothOfTheForgottenPharaoh = FeatDef(
        id = "general_troth_of_the_forgotten_pharaoh",
        name = "Troth of the Forgotten Pharaoh",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Must be a member of a cult of a forgotten pharaoh. Upon taking this feat, you undergo a ritual wherein the cartouche of a pharaoh is carved into your flesh (typically on the chest or back), and then embellished with painful crimson and ocher tattoos. The ritual takes 1 hour to complete, and you take 3 points of damage from the wound (see Special , below). Upon completion of the ritual, you gain the feat’s benefits. You permanently lose 3 hit points when you take this feat. This damage can be healed only with a miracle or wish spell, but doing so causes you to lose all benefits of this feat.",
    )
    val trueBreed = FeatDef(
        id = "general_true_breed",
        name = "True Breed",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Two subtypes, elf blood or orc blood racial trait. For the purposes of any effect related to subtype (such as a ranger’s favored enemy and bane weapons), you count as neither of your subtypes, and you no longer count as either of your parent races for the purposes of effects related to race.",
    )
    val trueDeception = FeatDef(
        id = "general_true_deception",
        name = "True Deception",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 17),
            Prerequisite.HasSkillRanks("disguise", 17),
        ),
        benefit = "Prerequisite: Cha 17, Disguise 17 ranks, master disguise master ninja trick or master of disguise advanced rogue talent , ninja level 10th or rogue level 10th. When using the master disguise master ninja trick or master of disguise advanced rogue talent to take on the appearance of a specific individual, you can fool divination magic and effects designed to locate the subject of your disguise as per the vigilante’s any guise social talent. In addition, you gain a +10 bonus on Bluff checks to act like that individual.",
    )
    val truthInWine = FeatDef(
        id = "general_truth_in_wine",
        name = "Truth in Wine",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("appraise", 3),
        ),
        benefit = "Prerequisite: Appraise 3 ranks. You can perform the psychometry occult skill unlock even if you can’t use psychic magic, though you must consume a drink of high-quality alcohol (costing at least 10 gp per drink) to do so. If you can cast psychic spells or have the Psychic Sensitivity feat, you can use psychometry one additional time per day. If you consume a drink of high-quality alcohol, you gain a +2 circumstance bonus on Appraise and Sense Motive checks for 1 minute and can increase the caster level of the next divination spell you cast within 1 minute by 1. If you are addicted to alcohol, these bonuses increase by 1, but so too does the save DC for your addiction.",
    )
    val twistAway = FeatDef(
        id = "general_twist_away",
        name = "Twist Away",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Evasion. While you are wearing light armor or no armor , if you are forced to attempt a Fortitude saving throw, you can use an immediate action to instead attempt a Reflex saving throw (at the same DC). If you succeed at this saving throw and the attack has a reduced effect on a successful save, you avoid the effect entirely. Whether the saving throw is successful or not, you are staggered until the end of your next turn. If you are prevented from becoming staggered , you can’t use Twist Away, nor can you ignore the staggered condition from Twist Away or remove it early",
    )
    val ultimateMercy = FeatDef(
        id = "general_ultimate_mercy",
        name = "Ultimate Mercy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 19),
            Prerequisite.HasFeat("general_greater_mercy"),
            Prerequisite.HasClassFeature("paladin_mercy"),
        ),
        benefit = "Prerequisite: Cha 19, Greater Mercy , lay on hands , mercy class feature. You can expend 10 uses of lay on hands to bring a single dead creature you touch back to life as a raise dead spell with a caster level equal to your paladin level. You must provide the material component for raise dead or choose to accept 1 temporary negative level ; this level automatically goes away after 24 hours, never becomes a permanent negative level , and cannot be overcome in any way except by waiting for the duration to expire.",
    )
    val ultimateResolve = FeatDef(
        id = "general_ultimate_resolve",
        name = "Ultimate Resolve",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_aura_of_resolve"),
        ),
        benefit = "Prerequisite: Aura of resolve class feature. Your aura of resolve is a 20-foot emanation, and does not end if you fall unconscious . The aura of resolve affects each ally within 10 feet, and ends when you fall unconscious .",
    )
    val umbralShiftTeamwork = FeatDef(
        id = "general_umbral_shift_teamwork",
        name = "Umbral Shift",
        types = setOf(FeatType.GENERAL, FeatType.TEAMWORK),
        benefit = "Prerequisite: Darkness racial spell-like ability . Whenever you and an ally with the darkness racial spell-like ability who also has this feat are each in an area of darkness within 20 feet of an object radiating darkness from a darkness spell, you can swap places with that ally as a swift action . Your ally must be willing and must spend an immediate action to complete the swap.",
    )
    val unboundBravery = FeatDef(
        id = "general_unbound_bravery",
        name = "Unbound Bravery",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bravery class feature, worshiper of a god of luck or drink. You can add the bonus from bravery to Escape Artist checks and combat maneuver checks to escape a grapple . If your bonus from bravery is +2 or higher, then once per day, you can grant that bonus to an ally within 30 feet on a Will save against a fear effect, an Escape Artist check, or a combat maneuver check to escape a grapple .",
    )
    val uncannyAlertness = FeatDef(
        id = "general_uncanny_alertness",
        name = "Uncanny Alertness",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("alertness"),
        ),
        benefit = "Prerequisite: Alertness This feat gives you an additional +1 bonus on Perception and Sense Motive checks, and you gain a +2 bonus on saving throws against sleep and charm effects.",
    )
    val uncannyConcentration = FeatDef(
        id = "general_uncanny_concentration",
        name = "Uncanny Concentration",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("combat_casting"),
        ),
        benefit = "Prerequisite: Combat Casting . You do not need to make concentration checks when affected by vigorous or violent motion or by violent weather. You gain a +2 bonus on all other concentration checks.",
    )
    val undauntedBravery = FeatDef(
        id = "general_undaunted_bravery",
        name = "Undaunted Bravery",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Bravery class feature, worshiper of a god of luck or drink. You can add your bonus from bravery to Intimidate checks and to the DC to intimidate you.",
    )
    val undeadMaster = FeatDef(
        id = "general_undead_master",
        name = "Undead Master",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Spell focus ( necromancy ), the ability to cast animate dead or command undead . When you cast animate dead or use the Command Undead feat, you are considered to be four levels higher when determining the number of Hit Dice you animate. When you cast command undead , your duration is doubled.",
    )
    val underminingExploit = FeatDef(
        id = "general_undermining_exploit",
        name = "Undermining Exploit",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_dungeoneering", 4),
        ),
        benefit = "Prerequisite: Knowledge (dungeoneering) 4 ranks You gain a +4 insight bonus on combat maneuver checks against opponents occupying a square of rocky difficult terrain such as rubble, broken ground, or steep stairs.",
    )
    val unfetteredFamiliar = FeatDef(
        id = "general_unfettered_familiar",
        name = "Unfettered Familiar",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCasterLevel(5),
        ),
        benefit = "Prerequisite: Caster level 5th, familiar class feature. Once per day, you can cast a touch spell without being in contact with your familiar and designate your familiar as the “toucher.” You do not require line of sight to your familiar to use this ability, but you must be within 30 feet of your familiar when you cast the spell, and if you can’t see or hear your familiar , you must at least be able to speak with it. You can take this feat multiple times. Each time you do, you gain another use of this feat, and the distance you can be from your familiar increases by 10 feet. Your familiar must be in contact with you when a spell is cast in order for it to deliver the spell.",
    )
    val unimpeachableHonor = FeatDef(
        id = "general_unimpeachable_honor",
        name = "Unimpeachable Honor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will . Whenever you are under the effects of a charm or compulsion effect and would be compelled to take an action that violates your fundamental nature, explicitly violates the strictures of your religion, or would be an act of an alignment that directly opposes your own (for instance, a chaotic or evil act if you are lawful good), you gain a +4 bonus on any saving throw or opposed Charisma check to resist that command or break free from the effect.",
    )
    val unsanctionedDetection = FeatDef(
        id = "general_unsanctioned_detection",
        name = "Unsanctioned Detection",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_detect_evil"),
        ),
        benefit = "Prerequisite: Detect evil class feature. As a swift action , you can focus the clarity granted by your detect evil ability to heighten your awareness of other things. This gives you a +10 sacred bonus on Perception and Sense Motive checks for one round. This expends your use of the detect evil class ability for the next 24 hours.",
    )
    val unsanctionedKnowledge = FeatDef(
        id = "general_unsanctioned_knowledge",
        name = "Unsanctioned Knowledge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
        ),
        benefit = "Prerequisite: Int 13, ability to cast 1st-level paladin spells. Pick one 1st-level spell, one 2nd-level spell, one 3rd-level spell, and one 4th-level spell from the bard , cleric , inquisitor , or oracle spell lists. Add these spells to your paladin spell list as paladin spells of the appropriate level. Once chosen, these spells cannot be changed.",
    )
    val urbanForager = FeatDef(
        id = "general_urban_forager",
        name = "Urban Forager",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_local", 4),
            Prerequisite.HasSkillRanks("survival", 4),
        ),
        benefit = "Prerequisite: Knowledge (Local) 4 ranks, Survival 4 ranks You may use the Survival skill to forage and track in urban locations using the following table:",
    )
    val vampiricCompanion = FeatDef(
        id = "general_vampiric_companion",
        name = "Vampiric Companion",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Dhampir or vampire , nongood alignment , 10th level in a class that grants a familiar or animal companion . Your animal companion or familiar’s type changes to “ undead .” The creature gains fast healing 5 as well as your vampire or dhampir weaknesses. If you are a vampire , the creature also gains the following abilities, depending on what type of vampire you are. If your animal companion or familiar is destroyed, dismissed, or lost, you can apply the effects of this feat to the replacement creature. If you are destroyed, the creature retains its undead type but loses all other special abilities from this feat. If you have more than one animal companion or familiar , choose one of them when you select this feat and apply its effects to that creature.",
    )
    val vandalGoblin = FeatDef(
        id = "general_vandal_goblin",
        name = "Vandal",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("rogue_sneak_attack"),
        ),
        benefit = "Prerequisite: Goblin , sneak attack class feature. You treat unattended objects as if they were vulnerable to your sneak attack , but you only deal half as much damage as you would against an actual creature.",
    )
    val variantPrayerScroll = FeatDef(
        id = "general_variant_prayer_scroll",
        name = "Variant Prayer-Scroll",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Jiang-shi You gain the ability to create a different type of prayer scroll. You may create a prayer scroll with this ability by using any strip of parchment and a writing instrument, but doing so requires 10 minutes of uninterrupted work. Swapping your current prayer scroll for a different prepared one is a standard action . When wearing a different prayer scroll, you gain its special abilities, but lose your normal prayer scroll’s immunity to spell completion and spell trigger magic items. Your prayer scrolls can be used only by you, and have no effect when used by other jiang-shis. When you choose this feat, select one of the following prayer scroll types. You may select this feat multiple times. Each time you do so, choose another ability granted by the feat.",
    )
    val verminHeart = FeatDef(
        id = "general_vermin_heart",
        name = "Vermin Heart",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("ranger_wild_empathy"),
        ),
        benefit = "Prerequisite: Wild empathy class feature. You may target vermin with spells and special abilities that only affect animals (although they are still affected by spells targeting vermin as well). You may use wild empathy to influence vermin as easily as you influence animals .",
    )
    val versatileChanneler = FeatDef(
        id = "general_versatile_channeler",
        name = "Versatile Channeler",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("cleric_channel_energy"),
        ),
        benefit = "Prerequisite: Channel energy class feature, necromancer or neutrally aligned cleric (see below). You may make a choice whenever you use your channel energy class feature. This feat only applies to necromancers, neutral clerics who worship neutral deities, or neutral clerics who do not worship a deity — characters who have the channel energy class ability and have to make a choice to channel positive or negative energy at 1st level. Clerics whose alignment or deity makes this choice for them cannot select this feat.",
    )
    val versatileJinxer = FeatDef(
        id = "general_versatile_jinxer",
        name = "Versatile Jinxer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will , Halfling Jinx alternate racial trait . Choose either Intelligence or Wisdom . The DC of your jinx is based on this ability score instead of on Charisma .",
    )
    val vigilantEidolon = FeatDef(
        id = "general_vigilant_eidolon",
        name = "Vigilant Eidolon",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("summoner_eidolon"),
        ),
        benefit = "Prerequisite: Eidolon class feature. While your eidolon is within your reach, you gain a +4 bonus on Perception checks. If you have 10 or more ranks in Perception , this bonus increases to +8. This does not apply if your eidolon is helpless or unconscious .",
    )
    val vigilantPhantom = FeatDef(
        id = "general_vigilant_phantom",
        name = "Vigilant Phantom",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("spiritualist_phantom"),
        ),
        benefit = "Prerequisite: Phantom class feature. While your phantom is within your reach, you gain a +4 bonus on Perception checks. If you have 10 or more ranks in Perception , this bonus increases to +8. This doesn’t apply if your phantom is helpless or unconscious .",
    )
    val vileLeadership = FeatDef(
        id = "general_vile_leadership",
        name = "Vile Leadership",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinCharacterLevel(7),
        ),
        benefit = "Prerequisite: Character level 7th, good standing with an evil organization. You can attract a loyal cohort and a number of cowed followers to assist you in your journeys. This feat is similar to Leadership , except Vile Leadership rewards— rather than hinders—leaders who have cruel reputations or who cause the deaths of their followers. Once you take this feat, you cannot take the Leadership feat without retraining your feat selection).",
    )
    val voiceOfBeasts = FeatDef(
        id = "general_voice_of_beasts",
        name = "Voice of Beasts",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Wild shape class feature. While you are using wild shape , you gain the ability to communicate with all animals . This acts as speak with animals , though the effect is supernatural in nature and can’t be dispelled.",
    )
    val voiceOfTheSibyl = FeatDef(
        id = "general_voice_of_the_sibyl",
        name = "Voice of the Sibyl",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 15),
        ),
        benefit = "Prerequisite: Cha 15. You get a +1 bonus on all Bluff , Diplomacy , and Perform (oratory) skill checks. If you have 10 or more ranks in one of these skills, the bonus increases to +3 for that skill. You do not get these bonuses if you do not use your voice when using the skill (such as using Bluff to feint in combat).",
    )
    val walkingSleight = FeatDef(
        id = "general_walking_sleight",
        name = "Walking Sleight",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("deft_hands"),
            Prerequisite.HasSkillRanks("sleight_of_hand", 5),
        ),
        benefit = "Prerequisite: Deft Hands , Sleight of Hand 5 ranks. You no longer take the –20 penalty for attempting a Sleight of Hand check as a move action . You can attempt a Sleight of Hand check as a standard action in the middle of your move action . You can attempt a Sleight of Hand check as a move action only by taking a –20 penalty on the check.",
    )
    val wandDancer = FeatDef(
        id = "general_wand_dancer",
        name = "Wand Dancer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.DEX, 13),
            Prerequisite.HasFeat("dodge"),
            Prerequisite.HasFeat("mobility"),
            Prerequisite.HasSkillRanks("perform", 5),
        ),
        benefit = "Prerequisite: Dex 13, Dodge , Mobility , Perform (dance) 5 ranks. When using a spell trigger item, you can move both before and after triggering the item, as long as the total distance moved is not greater than your speed. Choose one creature potentially affected by your spell trigger item. Your movement does not provoke attacks of opportunity from that creature only. You must move at least 5 feet before and after using your spell trigger item to utilize this feat.",
    )
    val warBlessing = FeatDef(
        id = "general_war_blessing",
        name = "War Blessing",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Mystery or domain class feature. Choose two warpriest blessings when you take this feat. Each of these blessings must be tied to a domain granted by your deity or to one of the two domains that represent your spiritual inclination and abilities. Twice per day, you can call upon the minor blessing from one or the other of your chosen blessings . This ability otherwise acts like the warpriest blessings class feature. Your effective warpriest level is the highest level that you have in the class that has the mystery or domain class feature.",
    )
    val warSinger = FeatDef(
        id = "general_war_singer",
        name = "War Singer",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasClassFeature("bard_bardic_performance"),
        ),
        benefit = "Prerequisite: Cha 13, bardic performance class feature, half-orc or orc . When you use bardic performance with audible components on a battlefield (any area where a combat involving a dozen or more combatants is taking place), the range or area of your chosen performance is doubled. In addition, the DC for saving throws against your bardic performance is increased by +2 for creatures of the orc subtype, regardless of where the performance occurs.",
    )
    val warriorPriest = FeatDef(
        id = "general_warrior_priest",
        name = "Warrior Priest",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Ability to cast divine spells, domain or mystery class feature. You gain a +1 bonus on initiative checks and a +2 bonus on concentration checks made to cast a spell or use a spell-like ability when casting defensively or while grappled .",
    )
    val waterwayCaster = FeatDef(
        id = "general_waterway_caster",
        name = "Waterway Caster",
        types = setOf(FeatType.GENERAL),
        benefit = "You automatically succeed at concentration checks required to cast a spell while being subjected to vigorous or violent motion while either swimming or on a ship. You gain a +4 bonus on concentration checks to cast spells underwater.",
    )
    val welcomePain = FeatDef(
        id = "general_welcome_pain",
        name = "Welcome Pain",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
        ),
        benefit = "Prerequisite: Iron Will , worshiper of an evil god. Whenever you would be reduced to 0 or fewer hit points because of an ongoing or repeating damage effect (such as bleed ), you may make a last-ditch effort to shed the condition. If you succeed at a DC 25 Will save, you ignore the damage that would reduce you to 0 or fewer hit points that turn. The DC of each subsequent save made in this manner increases by 1. In addition, spells or abilities that have the pain descriptor deal only half damage to you (if any).",
    )
    val wellPrepared = FeatDef(
        id = "general_well_prepared",
        name = "Well-Prepared",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Halfling . Once per day, when confronted with a situation that calls for a particular mundane item of equipment, you may make a Sleight of Hand check with a DC of 10 plus the item’s cost in gold pieces to “happen” to have such an item on your person. For example, having a crowbar would be DC 12, whereas a flask of acid would be DC 20. The item must be something you can easily carry—if you are on foot and have only a backpack, for example, you could not have a large iron cauldron. You cannot have magical items using this feat, nor can you have specific items, such as the key to a particular door. If you are stripped of your equipment or possessions, you lose the benefits of this feat until you have at least a day to resupply and “acquire” new items. You must pay for these items normally.",
    )
    val wickedValor = FeatDef(
        id = "general_wicked_valor",
        name = "Wicked Valor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 15),
            Prerequisite.HasFeat("diehard"),
            Prerequisite.HasFeat("endurance"),
        ),
        benefit = "Prerequisite: Con 15, Diehard , Endurance , tiefling . When you regain hit points by resting, you heal double the normal amount of damage. This feat does not stack with items or effects that also affect the amount of damage you recover from while resting. This feat only functions with a full night’s rest; complete bed rest is not affected by this feat.",
    )
    val wildGrowthChannel = FeatDef(
        id = "general_wild_growth_channel",
        name = "Wild Growth Channel",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_channel_positive_energy"),
        ),
        benefit = "Prerequisite: Channel positive energy class feature, Plant domain . By expending two additional uses when you channel energy , you cause the ground in the area of effect to erupt in a growth of vines. You create a number of vine growths (AC 10, 5 hp) equal to your Charisma modifier (minimum 1). Each growth of vines occupies 1 5-foot square of your choosing. As an immediate action when you use this ability, and again as a free action at the start of your turn, you can command the vines to wrap around the legs of a creature occupying the square. The creature must succeed at a Reflex save (DC = 10 + half your class level + your Charisma modifier) or become rooted to the spot. The vines last a number of rounds equal to your Charisma modifier (minimum 1). The ground must be composed of a material able to support plant life (such as soil).",
    )
    val wildGrowthHex = FeatDef(
        id = "general_wild_growth_hex",
        name = "Wild Growth Hex",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("witch_hex"),
        ),
        benefit = "Prerequisite: Hex class feature; summer, thorns, or woodlands patron. When you gain this feat, choose one hex that you can use to affect no more than one opponent. If the target of your hex fails its saving throw to resist your hex, the square it occupies becomes overgrown with thorny plants that count as difficult terrain. A creature moving in or out of the square must succeed at a Reflex save or Acrobatics check (DC = 10 + half your level + your Charisma modifier) or take 1d6 points of piercing damage and immediately end its movement. For every 5 by which the target fails its save against your hex, you can create 1 additional square of difficult terrain adjacent to any square the target occupies. The difficult terrain lasts a number of rounds equal to your Charisma modifier (minimum 1). The ground must be composed of a material able to support plant life (such as soil).",
    )
    val wildSpeech = FeatDef(
        id = "general_wild_speech",
        name = "Wild Speech",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassLevel("druid", 6),
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Druid level 6th, wild shape class feature. When using wild shape to take the form in which you cannot speak (such as an animal ), you are able to speak normally in any language you know. This allows you to cast spells with verbal components , speak command words, and activate spell completion and spell trigger items. However, it does not give you the ability to cast spells requiring somatic components unless you also have the Natural Spell feat, or cast spells with material components merged into your form.",
    )
    val wildVigor = FeatDef(
        id = "general_wild_vigor",
        name = "Wild Vigor",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("druid_wild_shape"),
        ),
        benefit = "Prerequisite: Wild shape class feature. A number of times per day equal to your Wisdom bonus (minimum 1), when you use wild shape , you can gain a number of temporary hit points equal to your base attack bonus . These temporary hit points last for the duration of the wild shape or until they are lost.",
    )
    val wilding = FeatDef(
        id = "general_wilding",
        name = "Wilding",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Any neutral alignment , must be taken at 1st level. You gain the druid’s wild empathy ability, using your character level as your druid level. If you have one or more levels in a class that grants wild empathy , you gain an additional +3 bonus on wild empathy checks. You are treated as an animal for the purpose of harmful mind-affecting effects that target animals (such as charm animal ). A character who has this feat can select the Animal Soul or Aspect of the Beast feats without meeting the prerequisites.",
    )
    val wildingMind = FeatDef(
        id = "general_wilding_mind",
        name = "Wilding Mind",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("general_wilding"),
        ),
        benefit = "Prerequisite: Wis 13, Wilding . Whenever you fail a saving throw against a fear or mind-affecting effect, you can take 1d3 points of Intelligence damage as an immediate action and reroll the saving throw. This damage cannot be reduced or avoided in any way. You must take the new result, even if it is worse.",
    )
    val wildingSenses = FeatDef(
        id = "general_wilding_senses",
        name = "Wilding Senses",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.WIS, 13),
            Prerequisite.HasFeat("general_wilding"),
        ),
        benefit = "Prerequisite: Wis 13, Wilding. You gain a +2 bonus on Perception checks; this bonus increases to +4 when determining if you can act during a surprise round. If you have 10 or more ranks in Perception , this bonus increases to +4 (or +8 when determining whether you can act during a surprise round). This bonus does not stack with that granted by the Alertness feat, though Wilding Senses counts as the Alertness feat for the purpose of fulfilling feat prerequisites and prestige class requirements.",
    )
    val wildingStride = FeatDef(
        id = "general_wilding_stride",
        name = "Wilding Stride",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CON, 13),
            Prerequisite.HasFeat("general_wilding"),
        ),
        benefit = "Prerequisite: Con 13, Wilding . Your base speed increases by 10 feet. This does not stack with the fast movement class feature or similar effects, unless that class feature or effect provides an enhancement bonus .",
    )
    val willingAccomplice = FeatDef(
        id = "general_willing_accomplice",
        name = "Willing Accomplice",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.CHA, 13),
            Prerequisite.HasSkillRanks("bluff", 3),
            Prerequisite.HasSkillRanks("sense_motive", 1),
        ),
        benefit = "Prerequisite: Cha 13, Bluff 3 ranks, Sense Motive 1 rank. As a standard action , you can attempt a Bluff check to aid another’s Disguise check. In addition, when attempting such a check to aid a vigilante ally in maintaining that ally’s social identity, a successful check grants that ally a +5 bonus instead of the normal +2.",
    )
    val witchKnife = FeatDef(
        id = "general_witch_knife",
        name = "Witch Knife",
        types = setOf(FeatType.GENERAL),
        benefit = "Prerequisite: Witch class. Each day, when you prepare your spells, you can select a masterwork or magical dagger, transforming it into a witch knife, which serves as an additional focus component for witch patron spells. Add +1 to the DC of all your patron spells.",
    )
    val wolfRider = FeatDef(
        id = "general_wolf_rider",
        name = "Wolf Rider",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_nature", 1),
        ),
        benefit = "Prerequisite: Undersized Mount or effective level 7th in the class that grants the mount or divine bond ( mount ) class feature; Knowledge (nature) 1 rank; mount or divine bond ( mount ) class feature. You can select a wolf in place of the normal mount available via your mount or divine bond ( mount ) class feature. In addition, Knowledge (nature) is always a class skill for you.",
    )
    val woodCrafter = FeatDef(
        id = "general_wood_crafter",
        name = "Wood Crafter",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("craft", 3),
            Prerequisite.HasSkillRanks("knowledge_nature", 3),
        ),
        benefit = "Prerequisite: Craft (armor) 3 ranks, Knowledge (nature) 3 ranks. You gain a +4 bonus on Craft (armor) checks to create armor and shields from wood or special materials containing wood (such as darkwood ). If you succeed at the check by 5 or more, you decrease the cost to make the item by 10%.",
    )
    val wordOfHealing = FeatDef(
        id = "general_word_of_healing",
        name = "Word of Healing",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasClassFeature("paladin_lay_on_hands"),
        ),
        benefit = "Prerequisite: Lay on hands class feature. You may use your lay on hands to heal another creature at a range of 30 feet as a standard action that does not provoke an attack of opportunity . You must be able to speak and have a free hand to use this ability. The target heals half the amount they would have healed if you had touched them, but gains the benefits of your mercies as normal.",
    )
    val worstCaseJinx = FeatDef(
        id = "general_worst_case_jinx",
        name = "Worst Case Jinx",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("knowledge_arcana", 5),
        ),
        benefit = "Prerequisite: Knowledge (arcana) 5 ranks, Halfling Jinx alternate racial trait . Beneficial variable effects on a jinxed target (such as aid , cure spells, false life , the variable ability damage cured by lesser restoration , and so on) always result in the minimum possible amount for the effect. For example, a 5th-level cleric casting cure serious wounds on the target only heals 8 hit points (the minimum for 3d8+5).",
    )
    val wrestCharge = FeatDef(
        id = "general_wrest_charge",
        name = "Wrest Charge",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasSkillRanks("disable_device", 5),
            Prerequisite.HasSkillRanks("knowledge_engineering", 5),
        ),
        benefit = "Prerequisite: Disable Device 5 ranks, Knowledge (engineering) 5 ranks With a successful DC 20 Disable Device check, you can jury-rig a depleted (but not destroyed) battery so it provides 1 more charge. Using this charge or failing your check by 5 or more permanently depletes the battery. You can attempt the same check to add 1 last charge to a discharged piece of timeworn technology. Regardless of the outcome, no other attempts can be made, even by another person. Using this feat takes 1 minute. You can attempt to wrest a charge as a move action by taking a –10 penalty on your check. This feat does not stack with the charge cycling deed.",
    )
    val xenoglossy = FeatDef(
        id = "general_xenoglossy",
        name = "Xenoglossy",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.MinAbilityScore(Ability.INT, 13),
            Prerequisite.HasSkillRanks("linguistics", 3),
        ),
        benefit = "Prerequisite: Int 13, Linguistics 3 ranks. With a successful DC 25 Linguistics check, you can speak with a single individual with whom you share no common languages. You cannot take 10 on this check, nor can anyone aid you. You believe you are speaking your native language, and the listener believes you are speaking its native language; however, to everyone else able to hear you, you sound like you are speaking gibberish. Creatures that have truespeech or that are under the effects of tongues can understand Xenoglossy, and other creatures who succeed at a DC 25 Linguistics check can pick up the gist of what you are saying.",
    )
    val zealousMind = FeatDef(
        id = "general_zealous_mind",
        name = "Zealous Mind",
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(
            Prerequisite.HasFeat("iron_will"),
            Prerequisite.HasFeat("general_unimpeachable_honor"),
        ),
        benefit = "Prerequisite: Iron Will , Unimpeachable Honor, lawful alignment . Whenever you are under the effect of a charm or compulsion effect cast by or coming from a source with a chaotic alignment or an alignment on the good and evil axis opposite of your alignment (evil if you are good, and good if you are evil) you gain a +2 on any saving throw or opposed Charisma check to break free from the effect. This bonus stacks with itself and with the bonus granted by Unimpeachable Honor.",
    )

    val all: List<FeatDef> = listOf(
        aberrantTumor, absorbSpirit, abundantRevelations, accomplishedSneakAttacker, accursedHex, acrobaticSteps,
        acuteShot, additionalTraits, adeptChampion, adeptChannel, advancedRangerTrap, agentOfFear,
        agonizingObedience, alienMindpathsTeamwork, alignEquipment, alignedCrafting, alignmentChannel, alterBinaryMindscape,
        altitudeAffinity, amateurInvestigator, amplifiedRadianceTeamwork, ancestralScorn, animalAlly, animalCall,
        animalDisguise, animalSoul, antagonize, arcaneBlast, arcaneInsight, arcaneJinxer,
        arcaneSchoolSpiritGeneral, arcaneShield, arcaneTalent, arcaneVendettaLocal, arcticAdaptation, areaJinx,
        arithmancy, aspectOfTheBeast, associate, auraFlare, aversionTolerance, babblePeddlerGeneral,
        banishPossessor, basicHarmonyTeamwork, battleSingerGoblin, believerSBoon, believerSHands, bestowHope,
        betrayer, bewilderingKoanGeneral, blackMarketeer, blastingCharge, blazingChannel, blessEquipment,
        blessedStriker, blightGuide, blightSurvivalist, blindingLight, bloatmageInitiate, bloodDisciple,
        bloodTiesGeneral, bloodOfHeroes, bloodletting, blusteringBluff, bolsterJinx, bolsteredResilience,
        bondedMindTeamwork, bookishRogue, boonCompanion, brandedForRetribution, braveryInAction, breadthOfExperience,
        brilliantPlanner, brilliantSpellPreparation, bullyBreed, burnBurnBurnGoblin, burningAmplification, butterflySStingCritical,
        calculatingMind, callTruce, camouflagedTrap, carefulFlyer, carefulReader, carefulSneak,
        carefulSpeakerLocal, cartogramancer, cartwheelDodge, catSFall, causticSlurGeneral, cecaeliaFocusTattoo,
        celestialObedience, chakraAdept, chakraInitiate, chakraMandala, chakraMaster, channelDeificEssence,
        channelRay, channelSpirit, channeledBlessing, channeledRevival, channeledShieldWall, channelingScourge,
        channelingVariance, charmingPerformance, charnelSoldiers, childOfTwoFates, childlike, chillingAmplification,
        citySprinter, clarityOfPain, cleansingBurst, cloudStep, combatAdvice, combatDistractionGoblin,
        commandAnimals, commandPlants, companionFigurine, compellingHarmoniesTeamwork, concealScent, concealSpell,
        confabulist, contingentChanneling, conviction, cooperativeCounterspellingTeamwork, cooperativeCrafting, coordinatedBlastTeamwork,
        cosmopolitan, counterpointToInspirationTeamwork, covenCaster, coverTracks, craftCybernetics, craftPharmaceutical,
        craftTechnologicalArmsAndArmor, craftTechnologicalItem, cranialAdjustment, cranialImplantation, createEnhancedFirearm, createReliquaryArmsAndShields,
        createSanguineElixir, criminalReputation, crusaderSFlurry, cuttingHumiliation, cypherMagic, cypherScript,
        darkAdept, darknessTrick, deadlyDealer, deadlyTrap, deadlyTroupeTeamwork, deathSHost,
        deceptiveExchange, deepDiver, deepDrinker, deepsight, defendingEidolon, deftCatcher,
        deificObedience, delayBlast, demonicObedience, denyDeath, desertDweller, destroyIdentity,
        destructiveDispel, detectExpertise, dieForYourMaster, dilettante, dimensionalAgility, dimensionalAssault,
        dimensionalDervish, dimensionalManeuvers, dimensionalSavant, diplomaticRuseTeamwork, disableDweomer, disciplinaryDevotee,
        disconcertingKnowledge, discordantVoice, dislocate, disorientingManeuver, dispelSynergy, dispellingFist,
        disposableWeapon, disruptiveRecall, distantDelivery, distantJinx, distantSpellLink, diverseObedience,
        divinationGuide, divineCommunion, divineDeception, divineDefiance, divineInterference, divineProtection,
        divinersDelving, dogKillerHorseHunterGoblin, doubleBane, draconicDefender, draconicDiscipline, dragonbaneAura,
        drunkardSRecovery, dualEnhancement, duckAndCoverTeamwork, eagleEyes, eagleEyed, earthMagic,
        echoesOfTheFirstWorldTeamwork, eclipseStrikeTeamwork, efficientFocusShift, effortlessTrickery, eldritchAssault, eldritchEye,
        eldritchHeritage, elementalConversion, elementalFocus, elongatedCranium, emotionalConduit, empath,
        energizedWildShape, energyChannel, enhancedGnomeMagic, eternalEnmity, evolvedCompanion, evolvedFamiliar,
        evolvedSummonedMonster, exorcisingMutilation, exorcist, exoticHeritage, expandedArcana, expandedMetakinesis,
        expandedPhrenicPool, expandedPreparation, expandedSummonMonster, expansiveTrapAbility, expeditiousSleuth, experiencedVagabond,
        expertCartographer, expertDriver, expertExplorer, expertSalvager, exploitLore, exquisiteSneak,
        extendResonantPower, extendedAnimalFocus, extendedAspects, extendedBane, extendedScrying, extendedStare,
        extraAmplification, extraArcana, extraArcanePool, extraArcanistExploit, extraBane, extraBombs,
        extraCantripsOrOrisons, extraContingency, extraDiscovery, extraEvolution, extraFocusPower, extraGnomeMagic,
        extraHex, extraInspiration, extraInvestigatorTalent, extraMartialFlexibility, extraMentalFocus, extraMesmeristTricks,
        extraRagePower, extraRangerTrap, extraReservoir, extraRevelation1, extraRogueTalent, extraSlayerTalent,
        extraSummons, extraTouchTreatment, extraVariance, extraWildTalent, extraplanarConjunctionTeamwork, eyeForIngredients,
        eyesOfJudgment, eyesOfTheTwilight, falseTrail, familiarBond, famineTolerance, farRoamingFamiliar,
        fascinationJinx, fastCrawl, fastDrinker, fastEmpathy, fastHealer, favoredDefense,
        favoredEnemySpellcasting, favoredJudgment, fearEater, fearlessAura, feignCurse, ferociousHordeTeamwork,
        feyFoundling, feyInsight, feyPerformance, feySpellLore, feySpellVersatility, feyGuarded,
        fieldRepair, fiendishDarkness, fiendishFacade, fiendishHeritage, fiendishResilience, fightOn,
        fireGodSBlessing, fireMusic, flexibleHex, flexibleShadowJump, flexibleWizardry, flowOfElementsTeamwork,
        focusedDisbelief, focusedEidolon, focusedInspiration, focusedPhantom, foebaneMagic, foolMagic,
        forceDash, formulaRecollection, fortuneTeller, foxShape, freeSpirit, friendlySwitch,
        frightfulShape, furiousFinish, galleySlave, gazeReflection, generalFeatsFilter, glidingSteps,
        gloriousHeat, gnomeTrickster, goUnnoticed, godlessHealing, grantInitiative, grappledCaster,
        graspingTail, greaterBlessEquipment, greaterChannelSmite, greaterDirgeOfDoom, greaterEldritchHeritage, greaterElementalFocus,
        greaterMercy, greaterSkaldSVigor, greaterSpellSpecialization, greaterWildEmpathy, greenFaithAcolyte, groundling,
        groupDeliverTouchSpellsTeamwork, groupSharedSpellsTeamwork, guidedHand, guildPartner, gunslinger, gunsmithing,
        handSAutonomy, handSDetachment, handSKnowledge, handSSight, harmonicSage, harmonicSpell,
        harrowed, harrowedSummoning, haruspicy, hellknightAegis, hellknightObedience, hellknightObsession,
        hellcatStealth, helplessPrisonerGeneral, heroicDefiance, heroicRecovery, heroSFortune, hiddenPresence,
        hideWorker, hideOut, highMagicFocusTeamwork, hindranceDismissal, hymnSinger, iceClimber,
        imperialConscript, imperialKnight, imperialSquire, implantBomb, implementFocus, improvedBlessEquipment,
        improvedConcealSpell, improvedDirgeOfDoom, improvedDuckAndCoverTeamwork, improvedEldritchHeritage, improvedFamiliarBond, improvedFiendishDarkness,
        improvedFiendishSorcery, improvedFlexibleWizardry, improvedLegendaryInfluence, improvedMonsterLore, improvedNaturalPoisonHarvester, improvedPlaneShift,
        improvedShareSpells, improvedSpellSharingTeamwork, improvedStalwart, improvedStonecunning, improvedStudiedCombatant, improvisationalHealer,
        incorporealIntuition, infectiousWeapons, innerLight, insightfulAdvice, insightfulDelivery, insightfulGaze,
        inspiredAlchemy, inspiredStrike, inspiredByFear, inspiringMentor, inspiringTalentTeamwork, instantJudgment,
        intimidatingBane, intimidatingGaze, intimidatingPerformance, intoxicatingFlattery, intrusivePresence, invokePrimalInstinctGeneral,
        ironcladLogic, ironguts, ironhide, hermeanBlood, jinxAlchemy, judgmentSurge,
        jujuWayTeamwork, jungleSurvivalist, keenScent, keifEuphoria, keifHealing, keifMagic,
        keifRejuvenation, kiStand, kineticCounter, kineticLeap, kinslayer, knockoutArtist,
        layOfTheLand, leafSinger, learnRangerTrap, legendaryInfluence, letterFuryGoblin, lieLow,
        lifeLure, lifeDominantSoul, lifelessGaze, lightStep, lingeringPerformance, liveOffTheLand,
        livingFortressTeamwork, loyalToTheDeathTeamwork, lucidDreamer, luckOfHeroes, luckyHalfling, lungingSpellTouch,
        magesTattoo, majorSpellExpertise, maliciousEye, manifestedBlood, manipulativeAgility, manipulativePresence,
        masterAlchemist, masterOfFalconryLocal, masterOfWonders, masterOfTheLedger, maximizedSpellstrike, menacingBane,
        mercenaryCompanyTattoos, mercifulBane, minorSpellExpertise, minotaurSCharge, mirrorKinTeamwork, mischievousTail,
        monstrousCompanion, monstrousMask, moonlightSummons, moontouched, mountaineer, mutatedShape,
        mutilatingRitualist, mysticStride, naturalPoisonAntitoxin, naturalPoisonHarvester, natureMagic, natureSoul,
        naturesFreedom, necromanticAffinity, nerveRackingNegotiator, nightSkyHex, nimbleNaturalSummons, nobleScion,
        omnipresentMentor, oneEyeOpen, oneMindTeamwork, oneWithTheLand, openConduit, oracularIntuition,
        orator, orderedMind, overwhelmingPhantom, painfulAnchor, parrySpell, partingBlast,
        passForHuman, persuasiveBribery, pestilent, phantomAlly, phantomFighter, phantomFortification,
        plainsNomad, planarHeritage, planarHunter, planarPreservationist, planarSurvivor, planarWanderer,
        planarWildShape, playToTheCrowd, possessedHand, potentHolySymbol, powerfulShape, practicedLeadership,
        practicedRitualist, practicedTactician, preferredSpell, primalKineticist, prodigy, profaneStudies,
        propheticVisionary, protectorSStrike, proxySummoning, psychicAdept, psychicDefender, psychicDisciple,
        psychicHealing, psychicMaestro, psychicSensitivity, psychicVirtuoso, pureFaith, purgingEmesis,
        putridSummons, quahBondTeamwork, quickChannel, quickFavor, quickWildShape, quickenBlessing,
        radiantCharge, rageCasting, ragingAbsorption, ragingBlood, ragingBrutality, ragingConcentration,
        ragingDeathblow, ragingHurler, ragingThrow, ragingVitality, rallyingBlow, rangedDisable,
        rangedStudy, rapidFocusShift, razortusk, reactiveArcaneShield, reactiveHealing, readSpellTraces,
        readyForBattle, readyForPain, recklessRage, recoveredRage, recruits, reinforceCrafting,
        rejectPoison, relentlessCheerTeamwork, remoteBomb, researcher, resilientArmor, resilientEidolon,
        respectfulPrey, reveredGuidance, rewardOfGrace, rewardOfLife, rewardOfTheFaithful, rhabdomancy,
        rhetoricalFlourish, ricochetSplashWeapon, righteousHealing, ritualHex, robotSBane, rouseEmotions,
        ruggedNortherner, sabotageMagicItem, sabotageSpecialist, sacredGeometry, sacredSummons, sacrificialAdept,
        sacrificialRitualist, scaleAndSkin, scavengerSLuck, scholar, schooledReserve, scrutinizeSpell,
        seaLegs, secretLanguageTeamwork, secretSignsLocal, senseAssumptions, senseLink, senseLoyalties,
        senseRelationships, shadeOfTheUskwood, shadowDodge, shadowGambit, shakeItOffTeamwork, shapeshifterFoil,
        shapeshiftingHunter, shapingFocus, shareHealingTeamwork, sharedInsight, sharedJudgment, sharedSoul,
        sharpSenses, shatterResolve, shockingAmplification, shroudedInMystery, signiferArmorTraining, sinSeer,
        skaldSVigor, skeletonSummoner, skilledDriver, skilledRager, slayerSKnack, slowFaller,
        sluggishJinx, slyDraw, smallButDeadly, smellFear, sneakingPrecision, sneakyVagabond,
        sociable, sorcerousBloodstrike, spearDancer, spectrumSight, spellBane, spellBluff,
        spellHex, spellPerfection, spellSpecialization, spellDrinker, spellsong, spiderStep,
        spiritAlly, spiritFocus, spiritOniMaster, spiritRidden, spiritSense, spiritSpeaker,
        spiritSymbiosis, spiritTalker, spiritualBalance, spiritualGuardian, spiritualTraining, spiritualistSCall,
        spiritSGift, splashWeaponMastery, splinteringWeapon, splitHex, splitMajorHex, spontaneousMetafocus,
        spontaneousNatureSAlly, squashFlat, squire, stalkerSFocus, stalwart, starInitiate,
        starScholar, starlightSummons, steadfastPersonality, steelSoul, stoic, stoneRead,
        stoneSense, stoneSinger, stoneFaced, stormSurvivor, stormLashed, stouthearted,
        streetSmarts, strongComeback, strongImplementLink, stubbornCurse, studiedCombatant, studiedExpertise,
        subconsciousUsurpation, subjectiveMobility, subtleEnchantments, summonEvilMonster, summonGoodMonster, summonNeutralMonster,
        summonerSCall, sunlightSummons, sunlitStrike, superiorScryer, superiorSummoning, supernalFeast,
        suppressBlight, sureGrasp, surpriseManeuver, survivor, swamper, swiftKitsuneShapechanger,
        swordOath, sycophant, talentedMagician, taunt, technologist, technophobe,
        telepathicLink, telepathyTap, temptingBargain, tenaciousTransmutation, terrifyingMask, terrifyingStrike,
        theurgy, thirdEye, thoughtfulDiscernment, threateningNegotiator, timelyCoordinationTeamwork, torchbearer,
        torridTolerance, totemSpirit, totemicDisciple, totemicInitiate, totemicMaster, touchOfEvil,
        trainPlants, trapperSSetup, treeLeaper, trepanation, triangulateTeamwork, trothOfTheForgottenPharaoh,
        trueBreed, trueDeception, truthInWine, twistAway, ultimateMercy, ultimateResolve,
        umbralShiftTeamwork, unboundBravery, uncannyAlertness, uncannyConcentration, undauntedBravery, undeadMaster,
        underminingExploit, unfetteredFamiliar, unimpeachableHonor, unsanctionedDetection, unsanctionedKnowledge, urbanForager,
        vampiricCompanion, vandalGoblin, variantPrayerScroll, verminHeart, versatileChanneler, versatileJinxer,
        vigilantEidolon, vigilantPhantom, vileLeadership, voiceOfBeasts, voiceOfTheSibyl, walkingSleight,
        wandDancer, warBlessing, warSinger, warriorPriest, waterwayCaster, welcomePain,
        wellPrepared, wickedValor, wildGrowthChannel, wildGrowthHex, wildSpeech, wildVigor,
        wilding, wildingMind, wildingSenses, wildingStride, willingAccomplice, witchKnife,
        wolfRider, woodCrafter, wordOfHealing, worstCaseJinx, wrestCharge, xenoglossy,
        zealousMind,
    )
}

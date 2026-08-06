package com.grimlore.app.engine

import com.grimlore.app.content.ELEPHANT_IN_THE_ROOM_RULESET_ID
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.content.ElephantInTheRoomErrata
import com.grimlore.app.content.ELEPHANT_WEAPON_GROUP_POOL
import com.grimlore.app.content.withElephantInTheRoomRules
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.HandSlot
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.MythicTierChoice
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ElephantInTheRoomRulesTest {
    private val removedNames = setOf(
        "Combat Expertise", "Deadly Aim", "Exotic Weapon Proficiency", "Improved Bull Rush",
        "Improved Disarm", "Improved Feint", "Improved Grapple", "Improved Overrun",
        "Improved Sunder", "Improved Trip", "Improved Two-Weapon Fighting",
        "Improved Unarmed Strike", "Martial Weapon Proficiency", "Mobility", "Power Attack",
        "Scorpion Style", "Stand Still", "Throw Anything", "Weapon Finesse",
    )

    @Test
    fun `overlay removes every retired feat and leaves no dangling feat prerequisite`() {
        val baseRules = defaultRulesDatabase()
        val rules = withElephantInTheRoomRules(baseRules)
        assertTrue(ELEPHANT_IN_THE_ROOM_RULESET_ID in rules.ruleSetIds)
        val stillPresent = rules.feats.values.filter { it.name in removedNames }.map { it.id to it.name }
        assertTrue("Retired feats still present: $stillPresent", stillPresent.isEmpty())

        fun featPrerequisites(prerequisite: Prerequisite): List<String> = when (prerequisite) {
            is Prerequisite.HasFeat -> listOf(prerequisite.featId)
            is Prerequisite.AnyOf -> prerequisite.options.flatMap(::featPrerequisites)
            else -> emptyList()
        }
        fun danglingIn(database: com.grimlore.app.model.RulesDatabase) = database.feats.values.flatMap { feat ->
            feat.prerequisites.flatMap(::featPrerequisites).filterNot(database.feats::containsKey).map { feat.name to it }
        }.toSet()
        assertEquals(emptySet<Pair<String, String>>(), danglingIn(rules) - danglingIn(baseRules))
    }

    @Test
    fun `hidden archery and mobility tree changes are authoritative`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val byName = rules.feats.values.associateBy { it.name }
        assertEquals(emptyList<Prerequisite>(), byName.getValue("Precise Shot").prerequisites)
        assertEquals(
            listOf(Prerequisite.HasFeat("precise_shot")),
            byName.getValue("Point-Blank Shot").prerequisites,
        )
        assertTrue(byName.getValue("Spring Attack").prerequisites.contains(Prerequisite.HasFeat("dodge")))
        assertFalse(byName.getValue("Spring Attack").prerequisites.any {
            it is Prerequisite.HasFeat && it.featId == "mobility"
        })
        assertEquals(0, byName.getValue("Elemental Spell").metamagicLevelAdjustment)
        assertEquals(
            listOf(
                Prerequisite.MinAbilityScore(Ability.STR, 13),
                Prerequisite.HasFeat("cleave"),
                Prerequisite.HasFeat("great_cleave"),
                Prerequisite.MinBaseAttackBonus(6),
            ),
            byName.getValue("Whirling Cleave").prerequisites,
        )
        assertTrue(byName.getValue("Iron Guard").prerequisites.contains(Prerequisite.HasFeat("shield_proficiency")))
        assertTrue(byName.getValue("Improvised Weapon Mastery").prerequisites.contains(Prerequisite.HasFeat("unarmed_combatant")))
        assertTrue(byName.getValue("Parting Shot").prerequisites.contains(Prerequisite.HasFeat("dodge")))
        assertTrue(byName.getValue("Greater Weapon Focus").prerequisites.contains(Prerequisite.MinBaseAttackBonus(1)))
        assertTrue(byName.getValue("Greater Penetrating Strike").prerequisites.contains(Prerequisite.HasFeat("weapon_focus")))
        assertTrue(byName.getValue("Greater Weapon Specialization").prerequisites.contains(Prerequisite.HasFeat("greater_weapon_focus")))
        assertEquals(
            listOf(
                Prerequisite.MinAbilityScore(Ability.STR, 25),
                Prerequisite.HasFeat("powerful_maneuvers"),
            ),
            byName.getValue("Awesome Blow").prerequisites,
        )
    }

    @Test
    fun `free combat options scale at every four BAB and preserve grip multipliers`() {
        assertEquals(1, elephantCombatOptionStep(1))
        assertEquals(2, elephantCombatOptionStep(4))
        assertEquals(3, elephantCombatOptionStep(8))
        assertEquals(8, elephantCombatOptionStep(30))
        assertEquals(9, elephantRiskyStrikeWeaponDamageBonus(3, true, HandSlot.BOTH))
        assertEquals(9, elephantRiskyStrikeWeaponDamageBonus(3, false, HandSlot.BOTH))
        assertEquals(6, elephantRiskyStrikeWeaponDamageBonus(3, true, HandSlot.MAIN))
        assertEquals(3, elephantRiskyStrikeWeaponDamageBonus(3, true, HandSlot.OFF))
        assertEquals(listOf(11, 6, 1), elephantGreaterTwoWeaponOffHandBonuses(11))
        assertEquals(-2, elephantTwoWeaponPenalty(true, true, HandSlot.MAIN))
        assertEquals(-8, elephantTwoWeaponPenalty(false, true, HandSlot.OFF))
    }

    @Test
    fun `finesse agile and weapon group feats have executable attack mechanics`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val rapier = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Rapier" }
        assertTrue(rapier.agile)
        assertEquals(Ability.DEX, elephantWeaponAttackAbility(rapier, 2, 5, true))

        val longsword = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Longsword" }
        val group = longsword.weaponGroups.first()
        val character = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "weapon_focus", group),
                FeatChoice(FeatSlotType.BONUS, "greater_weapon_focus", group),
                FeatChoice(FeatSlotType.CLASS_GRANTED, "weapon_specialization", group),
                FeatChoice(FeatSlotType.BONUS, "greater_weapon_specialization", group),
            ),
        )
        assertEquals(ElephantWeaponGroupBonuses(attack = 2, damage = 4), elephantWeaponGroupBonuses(character, longsword, rules))
        assertTrue(rules.feats.getValue("weapon_focus").stacks)
        assertTrue(rules.feats.getValue("weapon_specialization").stacks)

        val wizard = testCharacter(
            listOf(FeatChoice(FeatSlotType.REGULAR, "weapon_proficiency", group)),
            classId = "wizard",
        )
        val wizardSheet = computeCharacterSheet(wizard, rules)
        assertTrue(elephantIsProficientWithWeapon(wizard, wizardSheet, longsword, rules))
    }

    @Test
    fun `mythic weapon feats preserve Elephant groups and scale matching attacks`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val longsword = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Longsword" }
        val group = longsword.weaponGroups.first()
        val base = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "weapon_focus", group),
                FeatChoice(FeatSlotType.BONUS, "greater_weapon_focus", group),
                FeatChoice(FeatSlotType.CLASS_GRANTED, "weapon_specialization", group),
            ),
            fighterLevels = 12,
        )
        val character = base.copy(
            mythicTiers = (1..6).map { tier ->
                MythicTierChoice(
                    tier = tier,
                    pathId = "champion",
                    mythicFeatChoice = when (tier) {
                        1 -> "mythic_weapon_focus"
                        3 -> "mythic_weapon_specialization"
                        else -> null
                    },
                    mythicFeatOptionId = if (tier == 1 || tier == 3) group else null,
                )
            },
        )
        val bonuses = elephantWeaponGroupBonuses(character, longsword, rules)

        assertEquals(ELEPHANT_WEAPON_GROUP_POOL, rules.feats.getValue("mythic_weapon_focus").selectionPoolId)
        assertEquals(4, bonuses.attack)
        assertEquals(5, bonuses.damage)
        assertTrue(computeMythicFeatPrerequisiteViolations(character, rules).isEmpty())
    }

    @Test
    fun `weapon group prerequisites and effects must use the same group`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val longsword = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Longsword" }
        val group = longsword.weaponGroups.first()
        val otherGroup = rules.selectableOptions.values.first {
            it.poolId == "fighter_weapon_training_group" && it.id != group
        }.id
        val mismatched = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "weapon_focus", group),
                FeatChoice(FeatSlotType.BONUS, "greater_weapon_focus", otherGroup),
                FeatChoice(FeatSlotType.CLASS_GRANTED, "weapon_specialization", group),
                FeatChoice(FeatSlotType.BONUS, "greater_weapon_specialization", group),
            ),
            fighterLevels = 12,
        )
        assertEquals(ElephantWeaponGroupBonuses(attack = 1, damage = 2), elephantWeaponGroupBonuses(mismatched, longsword, rules))
        val violation = computeFeatPrerequisiteViolations(mismatched, rules)
            .first { it.featId == "greater_weapon_specialization" }
        assertTrue(violation.detail.orEmpty().contains("same-group"))
    }

    @Test
    fun `weapon focus and rapid reload choices are limited by actual group proficiency`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val wizard = testCharacter(emptyList(), classId = "wizard")
        val sheet = computeCharacterSheet(wizard, rules)
        val legalFocusGroups = elephantLegalWeaponGroupOptions("weapon_focus", wizard, sheet, rules).orEmpty()
        val quarterstaff = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Quarterstaff" }
        val longsword = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Longsword" }
        assertTrue(quarterstaff.weaponGroups.any { it in legalFocusGroups })
        assertFalse(longsword.weaponGroups.any { it in legalFocusGroups })

        val grantedGroup = longsword.weaponGroups.first()
        val trainedWizard = testCharacter(
            listOf(FeatChoice(FeatSlotType.REGULAR, "weapon_proficiency", grantedGroup)),
            classId = "wizard",
        )
        val trainedSheet = computeCharacterSheet(trainedWizard, rules)
        assertTrue(grantedGroup in elephantLegalWeaponGroupOptions("weapon_focus", trainedWizard, trainedSheet, rules).orEmpty())
    }

    @Test
    fun `later weapon group feats cannot satisfy an earlier group prerequisite`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val group = rules.selectableOptions.values.first {
            it.poolId == "fighter_weapon_training_group"
        }.id
        val character = testCharacter(emptyList(), fighterLevels = 12).let { base ->
            base.copy(levels = base.levels.map { level ->
                when (level.level) {
                    1 -> level.copy(featChoices = listOf(
                        FeatChoice(FeatSlotType.REGULAR, "greater_weapon_focus", group),
                    ))
                    8 -> level.copy(featChoices = listOf(
                        FeatChoice(FeatSlotType.BONUS, "weapon_focus", group),
                    ))
                    else -> level
                }
            })
        }
        val violation = computeFeatPrerequisiteViolations(character, rules)
            .first { it.level == 1 && it.featId == "greater_weapon_focus" }
        assertTrue(violation.detail.orEmpty().contains("same-group"))
    }

    @Test
    fun `elemental focus applies only to damaging spells of the chosen energy`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val feats = listOf(
            FeatChoice(FeatSlotType.REGULAR, "elemental_focus", "elephant_energy_fire"),
            FeatChoice(FeatSlotType.BONUS, "greater_elemental_focus", "elephant_energy_fire"),
        )
        val wizard = testCharacter(feats, fighterLevels = 5, classId = "wizard").copy(
            spellcasting = mapOf("wizard" to SpellcastingState(knownSpells = setOf("fireball", "lightning_bolt"))),
        )
        val resolutions = computeCharacterSheet(wizard, rules).spellResolutions.associateBy { it.spellId }
        assertEquals(2, resolutions.getValue("fireball").saveDc - resolutions.getValue("lightning_bolt").saveDc)
    }

    @Test
    fun `appendix errata tables are complete and conditional swaps are deterministic`() {
        assertEquals(23, ElephantInTheRoomErrata.animalCompanionFeatNames.size)
        assertEquals("Whirlwind Attack", ElephantInTheRoomErrata.bestiaryReplacement("Mobility", setOf("Dodge", "Spring Attack")))
        assertEquals("Spring Attack", ElephantInTheRoomErrata.bestiaryReplacement("Mobility", setOf("Dodge")))
        assertEquals("Improvised Weapon Mastery", ElephantInTheRoomErrata.bestiaryReplacement("Throw Anything", setOf("Catch Off-Guard")))
        assertEquals(12, ElephantInTheRoomErrata.sorcererBloodlineFeatReplacementByOldName.size)
    }

    @Test
    fun `low intelligence animal companions are validated against the appendix feat list`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val companion = testCharacter(
            listOf(FeatChoice(FeatSlotType.REGULAR, "alertness")),
        ).copy(
            actorRole = ActorRole.ANIMAL_COMPANION,
            baseAbilityScores = AbilityScores(Ability.entries.associateWith {
                if (it == Ability.INT) 2 else 14
            }),
        )
        assertTrue(computeFeatPrerequisiteViolations(companion, rules).any {
            it.featId == "alertness" && it.detail.orEmpty().contains("animal-companion feat list")
        })
        val legal = companion.copy(levels = companion.levels.map { level ->
            if (level.level == 1) level.copy(
                featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "toughness")),
            ) else level
        })
        assertTrue(computeFeatPrerequisiteViolations(legal, rules).none { it.featId == "toughness" })
    }

    @Test
    fun `limited use elephant feats create operational resource trackers`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val character = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "powerful_stride"),
                FeatChoice(FeatSlotType.BONUS, "parting_shot"),
            ),
            fighterLevels = 8,
        )
        val sheet = computeCharacterSheet(character, rules)
        val resources = computeTrackedResourceDefinitions(character, sheet, rules).associateBy { it.id }
        assertEquals(1, resources.getValue("elephant_powerful_stride").maximum)
        assertEquals("Restores with daily preparation after rest.", resources.getValue("elephant_powerful_stride").recoveryText)
        assertEquals(1, resources.getValue("elephant_parting_shot").maximum)
        assertTrue(resources.getValue("elephant_parting_shot").recoveryText.contains("encounter"))
    }

    @Test
    fun `class appendix applies unchained monk rogue and ranger rules`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val monk = rules.classes.getValue("monk")
        assertEquals("Monk (Unchained)", monk.name)
        assertEquals(10, monk.hitDie)
        assertEquals(BabProgression.FULL, monk.babProgression)
        assertEquals(SaveQuality.POOR, monk.saveProgression.getValue(SavingThrow.WILL))

        val monkCharacter = testCharacter(emptyList(), fighterLevels = 3, classId = "monk")
        val monkSheet = computeCharacterSheet(monkCharacter, rules)
        assertEquals(3, monkSheet.baseAttackBonus)
        assertTrue("unarmed_combatant" in monkSheet.feats)
        assertTrue(monkSheet.monkKiPool > 0)

        val rogue = rules.classes.getValue("rogue")
        assertEquals("Rogue (Unchained)", rogue.name)
        assertTrue(rogue.selectionGrantsByLevel.keys.containsAll(setOf(3, 11, 19)))
        val rogueSheet = computeCharacterSheet(testCharacter(emptyList(), classId = "rogue"), rules)
        assertTrue("deft_maneuvers" in rogueSheet.feats)
        val rapier = rules.items.values.filterIsInstance<ItemDef.Weapon>().first { it.name == "Rapier" }
        val rapierGroup = rapier.weaponGroups.first()
        val trainedRogue = testCharacter(emptyList(), fighterLevels = 3, classId = "rogue").let { rogueCharacter ->
            rogueCharacter.copy(levels = rogueCharacter.levels.map { level ->
                if (level.level == 3) level.copy(
                    selections = mapOf("elephant_rogue_finesse_training_group" to mapOf(rapierGroup to 1)),
                ) else level
            })
        }
        assertEquals(5, elephantRogueFinesseDamageBonus(trainedRogue, rapier, 5))

        val ranger = rules.classes.getValue("ranger")
        assertTrue(ranger.selectionGrantsByLevel.keys.containsAll(setOf(2, 6, 10, 14, 18)))
    }

    @Test
    fun `active risky strike and defensive stance affect the computed sheet`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val base = testCharacter(emptyList(), fighterLevels = 8)
        val normal = computeCharacterSheet(base, rules)
        val active = computeCharacterSheet(
            base.copy(elephantRiskyStrikeActive = true, elephantDefensiveStanceActive = true),
            rules,
        )
        assertEquals(3, active.elephantRiskyStrikePenalty)
        assertEquals(3, active.elephantDefensiveStancePenalty)
        assertEquals(normal.combatManeuverBonus - 6, active.combatManeuverBonus)
        assertEquals(normal.armorClass.normal + 3, active.armorClass.normal)
    }

    @Test
    fun `hamstring and shield contexts expose the exact conditional bonuses`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val hamstringer = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "powerful_maneuvers"),
                FeatChoice(FeatSlotType.BONUS, "greater_hamstring"),
            ),
            fighterLevels = 8,
        )
        val off = computeCharacterSheet(hamstringer, rules)
        assertEquals(4, off.conditionalCmbBonusByContext[ModifierCondition.AGAINST_HAMSTRING])
        assertEquals(4, off.conditionalCmdBonusByContext[ModifierCondition.AGAINST_HAMSTRING])
        val on = computeCharacterSheet(
            hamstringer.copy(enabledModifierContexts = setOf(ModifierCondition.AGAINST_HAMSTRING)),
            rules,
        )
        assertEquals(off.combatManeuverBonus + 4, on.combatManeuverBonus)
        assertEquals(off.combatManeuverDefense + 4, on.combatManeuverDefense)

        val shieldUser = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "shield_focus"),
                FeatChoice(FeatSlotType.BONUS, "greater_shield_focus"),
            ),
            fighterLevels = 8,
        ).copy(equipment = listOf(EquipmentEntry("heavy_steel_shield", equipped = true)))
        val ordinary = computeCharacterSheet(shieldUser, rules)
        val versusRay = computeCharacterSheet(
            shieldUser.copy(enabledModifierContexts = setOf(ModifierCondition.AGAINST_RANGED_TOUCH)),
            rules,
        )
        assertEquals(ordinary.armorClass.touch + 5, versusRay.armorClass.touch)
    }

    @Test
    fun `two weapon defense applies its shield bonus only while actually dual wielding`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val character = testCharacter(
            listOf(
                FeatChoice(FeatSlotType.REGULAR, "two_weapon_fighting"),
                FeatChoice(FeatSlotType.BONUS, "two_weapon_defense"),
            ),
        )
        val oneWeapon = character.copy(
            equipment = listOf(EquipmentEntry("longsword", equipped = true, handSlot = HandSlot.MAIN)),
        )
        val twoWeapons = character.copy(
            equipment = listOf(
                EquipmentEntry("longsword", equipped = true, handSlot = HandSlot.MAIN),
                EquipmentEntry("dagger", equipped = true, handSlot = HandSlot.OFF),
            ),
        )

        assertEquals(
            computeCharacterSheet(oneWeapon, rules).armorClass.normal + 1,
            computeCharacterSheet(twoWeapons, rules).armorClass.normal,
        )
        assertEquals(
            computeCharacterSheet(oneWeapon, rules).armorClass.flatFooted + 1,
            computeCharacterSheet(twoWeapons, rules).armorClass.flatFooted,
        )
        assertEquals(
            computeCharacterSheet(oneWeapon, rules).armorClass.touch,
            computeCharacterSheet(twoWeapons, rules).armorClass.touch,
        )
    }

    @Test
    fun `monk bonus feats bypass normal prerequisites and ranger style shuts off in heavy armor`() {
        val rules = withElephantInTheRoomRules(defaultRulesDatabase())
        val monk = testCharacter(emptyList(), fighterLevels = 10, classId = "monk").let { base ->
            base.copy(levels = base.levels.map { level ->
                if (level.level == 10) level.copy(
                    featChoices = listOf(FeatChoice(FeatSlotType.BONUS, "spring_attack")),
                ) else level
            })
        }
        assertTrue(computeFeatPrerequisiteViolations(monk, rules).none { it.featId == "spring_attack" })

        val ranger = testCharacter(emptyList(), fighterLevels = 2, classId = "ranger").let { base ->
            base.copy(levels = base.levels.map { level ->
                if (level.level == 2) level.copy(
                    selections = mapOf(
                        "elephant_ranger_style" to mapOf("elephant_ranger_archery_style" to 1),
                        "elephant_ranger_style_feat_2" to mapOf(
                            "elephant_ranger_archery_precise_shot_elephant_ranger_style_feat_2" to 1,
                        ),
                    ),
                ) else level
            })
        }
        assertTrue("precise_shot" in computeCharacterSheet(ranger, rules).feats)
        val armored = ranger.copy(equipment = listOf(EquipmentEntry("full_plate", equipped = true)))
        assertFalse("precise_shot" in computeCharacterSheet(armored, rules).feats)
    }

    private fun testCharacter(
        feats: List<FeatChoice>,
        fighterLevels: Int = 1,
        classId: String = "fighter",
    ): Character = Character(
        id = "elephant-test",
        name = "Elephant Test",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
        levels = (1..fighterLevels).map { level ->
            CharacterLevel(level = level, classId = classId, featChoices = if (level == 1) feats else emptyList())
        },
    )
}

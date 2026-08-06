package com.grimlore.app.engine

import com.grimlore.app.content.CoreClasses
import com.grimlore.app.content.CoreConditions
import com.grimlore.app.content.CoreFeats
import com.grimlore.app.content.CoreItems
import com.grimlore.app.content.CoreRaces
import com.grimlore.app.content.CoreSkills
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CurrencyPouch
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ConditionFlag
import com.grimlore.app.model.EncumbranceLevel
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.FavoredClassBonus
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.LegendaryItemBond
import com.grimlore.app.model.MythicTierChoice
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SurgeDie
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CharacterSheetEngineTest {
    @Test
    fun `carried currency contributes one pound per fifty coins`() {
        val character = Character(
            id = "coin-weight",
            name = "Coin Bearer",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            currency = CurrencyPouch(copper = 25, silver = 25, gold = 50, platinum = 50),
            storedCurrency = mapOf("bank" to CurrencyPouch(gold = 100_000)),
        )

        val sheet = computeCharacterSheet(character, coreRules())

        assertEquals(3.0, sheet.encumbrance.carriedWeight, 0.001)
    }


    private fun coreRules(archetypes: Map<String, ArchetypeDef> = emptyMap()) = RulesDatabase(
        classes = CoreClasses.all.associateBy { it.id },
        archetypes = archetypes,
        classFeatures = emptyMap(),
        feats = CoreFeats.all.associateBy { it.id },
        spells = emptyMap(),
        races = CoreRaces.all.associateBy { it.id },
        skills = CoreSkills.all.associateBy { it.id },
        items = CoreItems.all.associateBy { it.id },
        mythicPaths = emptyMap(),
        mythicPowers = emptyMap(),
    )

    @Test
    fun `archetype class-skill replacement and grants affect the resolved sheet`() {
        val archetype = ArchetypeDef(
            id = "fighter_skill_test",
            classId = "fighter",
            name = "Skill Test",
            replacesClassSkillIds = setOf("appraise"),
            grantedClassSkillIds = setOf("stealth"),
        )
        val character = Character(
            id = "archetype-skills",
            name = "Archetype Skills",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", archetypeIds = setOf(archetype.id)),
            ),
        )

        val sheet = computeCharacterSheet(character, coreRules(mapOf(archetype.id to archetype)))

        assertEquals(true, sheet.skills.getValue("appraise").isClassSkill)
        assertEquals(true, sheet.skills.getValue("stealth").isClassSkill)
        assertEquals(false, sheet.skills.getValue("climb").isClassSkill)
    }

    @Test
    fun `single-class fighter scales correctly past level 20`() {
        val rules = coreRules()

        val abilityIncreaseLevels = setOf(4, 8, 12, 16, 20, 24)
        val levels = (1..25).map { level ->
            CharacterLevel(
                level = level,
                classId = "fighter",
                abilityIncrease = if (level in abilityIncreaseLevels) Ability.STR else null,
                featChoices = when (level) {
                    1 -> listOf(
                        FeatChoice(FeatSlotType.BONUS, "power_attack"),
                        FeatChoice(FeatSlotType.CLASS_GRANTED, "weapon_focus"),
                        FeatChoice(FeatSlotType.BONUS, "toughness"),
                    )
                    5 -> listOf(FeatChoice(FeatSlotType.REGULAR, "cleave"))
                    else -> emptyList()
                },
                skillRanks = mapOf("climb" to 2),
            )
        }

        val character = Character(
            id = "test-fighter",
            name = "Test Fighter",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.STR),
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 16, Ability.DEX to 14, Ability.CON to 14,
                    Ability.INT to 10, Ability.WIS to 10, Ability.CHA to 8,
                ),
            ),
            levels = levels,
            equipment = listOf(
                EquipmentEntry("breastplate", equipped = true),
                EquipmentEntry("heavy_steel_shield", equipped = true),
                EquipmentEntry("longsword", equipped = true),
            ),
        )

        val sheet = computeCharacterSheet(character, coreRules())

        assertEquals(25, sheet.characterLevel)
        assertEquals(24, sheet.abilityScores[Ability.STR])
        assertEquals(7, sheet.abilityScores.modifier(Ability.STR))
        assertEquals(25, sheet.baseAttackBonus)
        assertEquals(16, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(10, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(8, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(225, sheet.hitPoints) // 200 class/Con HP + Toughness at 25 Hit Dice
        assertEquals(32, sheet.combatManeuverBonus)
        assertEquals(44, sheet.combatManeuverDefense)
        assertEquals(20, sheet.armorClass.normal)
        assertEquals(12, sheet.armorClass.touch)
        assertEquals(18, sheet.armorClass.flatFooted)
        assertEquals(58, sheet.skills.getValue("climb").total) // Armor Training removes breastplate's -4 ACP.
        assertEquals(EncumbranceLevel.LIGHT, sheet.encumbrance.level)
        assertEquals(true, sheet.skills.getValue("climb").isClassSkill)
        assertEquals(0, sheet.skills.getValue("appraise").total)
        assertEquals(false, sheet.skills.getValue("appraise").isClassSkill)
        assertEquals(
            setOf("power_attack", "weapon_focus", "toughness", "cleave"),
            sheet.feats.toSet(),
        )
        assertEquals(26, sheet.classFeatures.size)
    }

    @Test
    fun `iterative attack bonuses follow the standard breakpoints`() {
        assertEquals(listOf(1), iterativeAttackBonuses(1))
        assertEquals(listOf(5), iterativeAttackBonuses(5))
        assertEquals(listOf(6, 1), iterativeAttackBonuses(6))
        assertEquals(listOf(9, 4), iterativeAttackBonuses(9))
        assertEquals(listOf(11, 6, 1), iterativeAttackBonuses(11))
        assertEquals(listOf(15, 10, 5), iterativeAttackBonuses(15))
        assertEquals(listOf(16, 11, 6, 1), iterativeAttackBonuses(16))
        assertEquals(listOf(20, 15, 10, 5), iterativeAttackBonuses(20))
        assertEquals(listOf(30, 25, 20, 15, 10, 5), iterativeAttackBonuses(30))
        assertEquals(listOf(0), iterativeAttackBonuses(0))
        assertEquals(listOf(-2), iterativeAttackBonuses(-2))
    }

    @Test
    fun `multiclass BAB and saves sum per-class progression, archetype swaps class feature`() {
        val wizard = ClassDef(
            id = "wizard",
            name = "Wizard",
            hitDie = 6,
            babProgression = BabProgression.HALF,
            saveProgression = mapOf(
                SavingThrow.FORTITUDE to SaveQuality.POOR,
                SavingThrow.REFLEX to SaveQuality.POOR,
                SavingThrow.WILL to SaveQuality.GOOD,
            ),
            skillPointsPerLevel = 2,
            classSkills = setOf("knowledge_arcana", "spellcraft"),
            casterType = CasterType.PREPARED,
            spellcastingAbility = Ability.INT,
        )

        val testArchetype = ArchetypeDef(
            id = "test_archetype",
            classId = "fighter",
            name = "Test Archetype",
            removesFeaturesAtLevel = mapOf(2 to setOf("fighter_bonus_feat")),
            addsFeaturesByLevel = mapOf(2 to listOf("archetype_test_feature")),
        )

        val rules = coreRules(archetypes = mapOf("test_archetype" to testArchetype)).let {
            it.copy(classes = it.classes + (wizard.id to wizard))
        }

        val character = Character(
            id = "test-multiclass",
            name = "Test Multiclass",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 12, Ability.DEX to 12, Ability.CON to 12,
                    Ability.INT to 16, Ability.WIS to 10, Ability.CHA to 10,
                ),
            ),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", archetypeIds = setOf("test_archetype")),
                CharacterLevel(level = 2, classId = "fighter", archetypeIds = setOf("test_archetype")),
                CharacterLevel(level = 3, classId = "fighter", archetypeIds = setOf("test_archetype")),
                CharacterLevel(level = 4, classId = "fighter", archetypeIds = setOf("test_archetype")),
                CharacterLevel(level = 5, classId = "wizard"),
            ),
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(5, sheet.characterLevel)
        assertEquals(4, sheet.baseAttackBonus)
        assertEquals(5, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(2, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(3, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(33, sheet.hitPoints)
        assertEquals(5, sheet.combatManeuverBonus)
        assertEquals(16, sheet.combatManeuverDefense)
        assertEquals(
            listOf(
                "fighter_bonus_feat",
                "fighter_bravery_1",
                "fighter_armor_training_1",
                "fighter_bonus_feat",
                "archetype_test_feature",
            ),
            sheet.classFeatures,
        )
    }

    @Test
    fun `archetype chosen only at a class's first level still applies to every level of that class`() {
        val testArchetype = ArchetypeDef(
            id = "test_archetype",
            classId = "fighter",
            name = "Test Archetype",
            removesFeaturesAtLevel = mapOf(2 to setOf("fighter_bonus_feat")),
            addsFeaturesByLevel = mapOf(2 to listOf("archetype_test_feature")),
        )
        val rules = coreRules(archetypes = mapOf("test_archetype" to testArchetype))

        val character = Character(
            id = "test-archetype-lockin",
            name = "Test Archetype Lock-in",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", archetypeIds = setOf("test_archetype")),
                CharacterLevel(level = 2, classId = "fighter"),
                CharacterLevel(level = 3, classId = "fighter"),
                CharacterLevel(level = 4, classId = "fighter"),
            ),
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(
            listOf("fighter_bonus_feat", "fighter_bravery_1", "fighter_armor_training_1", "fighter_bonus_feat", "archetype_test_feature"),
            sheet.classFeatures,
        )
    }

    @Test
    fun `archetype set on a later level, not the class's first, is ignored`() {
        val testArchetype = ArchetypeDef(
            id = "test_archetype",
            classId = "fighter",
            name = "Test Archetype",
            removesFeaturesAtLevel = mapOf(2 to setOf("fighter_bonus_feat")),
            addsFeaturesByLevel = mapOf(2 to listOf("archetype_test_feature")),
        )
        val rules = coreRules(archetypes = mapOf("test_archetype" to testArchetype))

        val character = Character(
            id = "test-archetype-late-pick",
            name = "Test Archetype Late Pick",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter"),
                CharacterLevel(level = 2, classId = "fighter"),
                CharacterLevel(level = 3, classId = "fighter", archetypeIds = setOf("test_archetype")),
            ),
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(
            listOf("fighter_bonus_feat", "fighter_bonus_feat", "fighter_bravery_1", "fighter_armor_training_1"),
            sheet.classFeatures,
        )
    }

    @Test
    fun `archetypesConflict detects overlapping feature removals and additions, but not disjoint archetypes`() {
        val replacesBravery = ArchetypeDef(
            id = "a", classId = "fighter", name = "A",
            removesFeaturesAtLevel = mapOf(2 to setOf("fighter_bravery_1")),
        )
        val alsoReplacesBravery = ArchetypeDef(
            id = "b", classId = "fighter", name = "B",
            removesFeaturesEverywhere = setOf("fighter_bravery_1"),
        )
        val replacesWeaponTraining = ArchetypeDef(
            id = "c", classId = "fighter", name = "C",
            removesFeaturesAtLevel = mapOf(5 to setOf("fighter_weapon_training_1")),
        )
        val addsSameFeature = ArchetypeDef(
            id = "d", classId = "fighter", name = "D",
            addsFeaturesByLevel = mapOf(3 to listOf("shared_feature")),
        )
        val alsoAddsSameFeature = ArchetypeDef(
            id = "e", classId = "fighter", name = "E",
            addsFeaturesByLevel = mapOf(4 to listOf("shared_feature")),
        )

        assertEquals(true, archetypesConflict(replacesBravery, alsoReplacesBravery))
        assertEquals(false, archetypesConflict(replacesBravery, replacesWeaponTraining))
        assertEquals(true, archetypesConflict(addsSameFeature, alsoAddsSameFeature))
        assertEquals(false, archetypesConflict(replacesWeaponTraining, addsSameFeature))
    }

    @Test
    fun `shaken condition applies flat attack and save penalties`() {
        val rules = coreRules().copy(conditions = CoreConditions.all.associateBy { it.id })
        val character = Character(
            id = "shaken-test",
            name = "Shaken Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
            activeConditions = setOf("shaken"),
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(-1, sheet.combatManeuverBonus) // BAB 1 - 2 shaken = -1
        assertEquals(-2 + 2, sheet.savingThrows.getValue(SavingThrow.FORTITUDE)) // fighter good Fort +2, shaken -2
        assertEquals(-2 + 0, sheet.savingThrows.getValue(SavingThrow.REFLEX)) // fighter poor Ref +0, shaken -2
    }

    @Test
    fun `flat-footed drops a positive Dex bonus to AC but not a Dex penalty`() {
        val rules = coreRules().copy(conditions = CoreConditions.all.associateBy { it.id })
        val positiveDexCharacter = Character(
            id = "flat-footed-positive-dex",
            name = "Flat-Footed Positive Dex",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 } + mapOf(Ability.DEX to 16)),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        )
        val normalSheet = computeCharacterSheet(positiveDexCharacter, rules)
        val flatFootedSheet = computeCharacterSheet(
            positiveDexCharacter.copy(activeConditions = setOf("flat_footed")),
            rules,
        )
        // +3 Dex bonus is lost while flat-footed, so AC drops by exactly that amount.
        assertEquals(normalSheet.armorClass.normal - 3, flatFootedSheet.armorClass.normal)

        val negativeDexCharacter = positiveDexCharacter.copy(
            id = "flat-footed-negative-dex",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 } + mapOf(Ability.DEX to 6)),
        )
        val normalNegSheet = computeCharacterSheet(negativeDexCharacter, rules)
        val flatFootedNegSheet = computeCharacterSheet(
            negativeDexCharacter.copy(activeConditions = setOf("flat_footed")),
            rules,
        )
        // A Dex PENALTY still applies even while flat-footed.
        assertEquals(normalNegSheet.armorClass.normal, flatFootedNegSheet.armorClass.normal)
    }

    @Test
    fun `blinded halves speed and applies its flat AC penalty`() {
        val rules = coreRules().copy(conditions = CoreConditions.all.associateBy { it.id })
        val character = Character(
            id = "blinded-test",
            name = "Blinded Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        )
        val normalSheet = computeCharacterSheet(character, rules)
        val blindedSheet = computeCharacterSheet(character.copy(activeConditions = setOf("blinded")), rules)

        assertEquals(normalSheet.speed / 2, blindedSheet.speed)
        assertEquals(normalSheet.armorClass.normal - 2, blindedSheet.armorClass.normal)
    }

    @Test
    fun `multiple active conditions stack their numeric penalties`() {
        val rules = coreRules().copy(conditions = CoreConditions.all.associateBy { it.id })
        val character = Character(
            id = "stacked-conditions-test",
            name = "Stacked Conditions Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
            activeConditions = setOf("shaken", "sickened"),
        )

        val sheet = computeCharacterSheet(character, rules)

        // Both conditions give -2 attack; BAB 1 - 2 - 2 = -3 on CMB (which folds in attack bonus).
        assertEquals(-3, sheet.combatManeuverBonus)
        assertEquals(-4, sheet.skills.getValue("acrobatics").total)
        assertEquals(
            setOf<ConditionFlag>(),
            sheet.activeConditionFlags,
        )
    }

    @Test
    fun `condition restrictions are machine readable on the sheet`() {
        val rules = coreRules().copy(conditions = CoreConditions.all.associateBy { it.id })
        val character = Character(
            id = "condition-flags-test",
            name = "Condition Flags Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
            activeConditions = setOf("blinded", "staggered"),
        )

        val flags = computeCharacterSheet(character, rules).activeConditionFlags
        assertEquals(true, ConditionFlag.LOSES_DEX_TO_AC in flags)
        assertEquals(true, ConditionFlag.HALVES_SPEED in flags)
        assertEquals(true, ConditionFlag.MISS_CHANCE_50 in flags)
        assertEquals(true, ConditionFlag.SINGLE_ACTION_ONLY in flags)
    }

    @Test
    fun `weapon training automatically advances earlier groups at each milestone`() {
        val rules = coreRules()
        val character = Character(
            id = "weapon-training-test",
            name = "Weapon Training Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = (1..17).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "fighter",
                    selections = when (level) {
                        5 -> mapOf("fighter_weapon_training_group" to mapOf("axes" to 1))
                        9 -> mapOf("fighter_weapon_training_group" to mapOf("bows" to 1))
                        13 -> mapOf("fighter_weapon_training_group" to mapOf("blades_light" to 1))
                        17 -> mapOf("fighter_weapon_training_group" to mapOf("hammers" to 1))
                        else -> emptyMap()
                    },
                )
            },
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(4, sheet.weaponTrainingBonusByGroup.getValue("axes"))
        assertEquals(3, sheet.weaponTrainingBonusByGroup.getValue("bows"))
        assertEquals(2, sheet.weaponTrainingBonusByGroup.getValue("blades_light"))
        assertEquals(1, sheet.weaponTrainingBonusByGroup.getValue("hammers"))
    }

    @Test
    fun `favored enemy separates new enemies from allocated bonus increases`() {
        val rules = coreRules()
        val character = Character(
            id = "favored-enemy-test",
            name = "Favored Enemy Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = (1..10).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "ranger",
                    selections = when (level) {
                        1 -> mapOf("ranger_favored_enemy" to mapOf("undead" to 1))
                        5 -> mapOf(
                            "ranger_favored_enemy" to mapOf("humanoid_orc" to 1),
                            "ranger_favored_enemy_increase" to mapOf("undead" to 1),
                        )
                        10 -> mapOf(
                            "ranger_favored_enemy" to mapOf("dragon" to 1),
                            "ranger_favored_enemy_increase" to mapOf("humanoid_orc" to 1),
                        )
                        else -> emptyMap()
                    },
                )
            },
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(4, sheet.favoredEnemyBonusByType.getValue("undead"))
        assertEquals(4, sheet.favoredEnemyBonusByType.getValue("humanoid_orc"))
        assertEquals(2, sheet.favoredEnemyBonusByType.getValue("dragon"))
    }

    @Test
    fun `cleric domain selection adds only domain spells the cleric can cast`() {
        val rules = defaultRulesDatabase()
        val character = Character(
            id = "domain-spells-test",
            name = "Domain Spells Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
            levels = (1..3).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "cleric",
                    selections = if (level == 1) mapOf("cleric_domain" to mapOf("domain_air" to 1)) else emptyMap(),
                )
            },
        )

        val spells = computeCharacterSheet(character, rules).spellsKnownOrPrepared

        assertEquals(true, "obscuring_mist" in spells)
        assertEquals(true, "wind_wall" in spells)
        assertEquals(false, "gaseous_form" in spells)
    }

    @Test
    fun `inquisitor domain grants powers but not cleric domain spells`() {
        val rules = defaultRulesDatabase()
        val character = Character(
            id = "inquisitor-domain-test",
            name = "Inquisitor Domain Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "inquisitor",
                    selections = mapOf("cleric_domain" to mapOf("domain_air" to 1)),
                ),
            ),
        )

        assertEquals(emptyList<String>(), computeCharacterSheet(character, rules).spellsKnownOrPrepared)
    }

    @Test
    fun `inquisitor L3 wires judgment catalog stern gaze cunning initiative and pools`() {
        val rules = defaultRulesDatabase()
        assertTrue("judgment options registered", rules.selectableOptions.containsKey("inquisitor_judgment_justice"))
        assertTrue("resistance energy registered", rules.selectableOptions.containsKey("inquisitor_judgment_resistance_fire"))
        val grants = rules.classes.getValue("inquisitor").selectionGrantsByLevel[1].orEmpty()
        assertTrue(
            "preferred judgment grant",
            grants.any { it.selectionKey == "inquisitor_judgment_choice" },
        )

        val character = Character(
            id = "inquisitor-l3-wire",
            name = "Inquisitor L3 Wire",
            alignment = Alignment.LAWFUL_GOOD,
            raceId = "human",
            // Wis 16 → +3 for cunning initiative
            baseAbilityScores = AbilityScores(
                Ability.entries.associateWith { if (it == Ability.WIS) 16 else 14 },
            ),
            levels = (1..5).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "inquisitor",
                    selections = if (level == 1) {
                        mapOf(
                            "cleric_domain" to mapOf("domain_air" to 1),
                            "inquisitor_judgment_choice" to mapOf("inquisitor_judgment_justice" to 1),
                        )
                    } else {
                        emptyMap()
                    },
                )
            },
        )

        val sheet = computeCharacterSheet(character, rules)
        assertEquals(2, sheet.inquisitorJudgmentUsesPerDay)
        assertEquals(1, sheet.inquisitorJudgmentSlotCount)
        assertEquals("justice", sheet.inquisitorPreferredJudgment)
        assertEquals(5, sheet.inquisitorBaneRoundsPerDay)
        assertEquals("2d6", sheet.inquisitorBaneDamageDie)
        assertEquals(5, sheet.inquisitorDiscernLiesRoundsPerDay)

        // Stern Gaze at 5th: +2 morale on Intimidate / Sense Motive
        val intimidate = sheet.skills["intimidate"]
        assertTrue("stern gaze on intimidate", (intimidate?.total ?: 0) >= 2)

        // Cunning Initiative: +Wis (+3) on initiative beyond Dex
        assertTrue("cunning initiative adds Wis", sheet.initiative >= 3)

        val actionIds = sheet.classOptionActions.map { it.id }.toSet()
        assertTrue(actionIds.contains("inquisitor_judgment"))
        assertTrue(actionIds.contains("inquisitor_bane"))
        assertTrue(actionIds.contains("inquisitor_discern_lies"))
        assertTrue(actionIds.contains("inquisitor_stern_gaze"))
    }

    @Test
    fun `oracle mystery grants one bonus spell at every even oracle level`() {
        val rules = defaultRulesDatabase()
        val character = Character(
            id = "oracle-mystery-spells-test",
            name = "Oracle Mystery Spells Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 14 }),
            levels = (1..6).map { level ->
                CharacterLevel(
                    level = level,
                    classId = "oracle",
                    selections = if (level == 1) {
                        mapOf("oracle_mystery_pick" to mapOf("oracle_mystery_battle" to 1))
                    } else {
                        emptyMap()
                    },
                )
            },
        )

        val spells = computeCharacterSheet(character, rules).spellsKnownOrPrepared

        assertEquals(listOf("enlarge_person", "fog_cloud", "magic_vestment"), spells)
    }

    @Test
    fun `favored class hit point bonus only applies on a level of the race's actual favored class`() {
        val rules = coreRules()
        // Dwarf's favored class is Cleric - the HIT_POINT bonus on the Fighter level should be
        // ignored, while the same bonus on the Cleric level should count.
        val character = Character(
            id = "favored-hp-wrong-class",
            name = "Favored HP Wrong Class",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "dwarf",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(
                CharacterLevel(level = 1, classId = "fighter", hitPointsRolled = 5, favoredClassBonus = FavoredClassBonus.HIT_POINT),
                CharacterLevel(level = 2, classId = "cleric", hitPointsRolled = 5, favoredClassBonus = FavoredClassBonus.HIT_POINT),
            ),
        )

        val sheet = computeCharacterSheet(character, rules)

        // 5 + 5 rolled, +1 CON mod each (dwarf's +2 CON makes a base-10 score 12), +1 favored
        // bonus only from the Cleric level = 5+1 + 5+1 + 1 = 13.
        assertEquals(13, sheet.hitPoints)
    }

    @Test
    fun `mythic tier progression computes power points, surge die, bonus HP, and base abilities`() {
        val rules = defaultRulesDatabase()
        val character = Character(
            id = "test-archmage",
            name = "Test Archmage",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.INT),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "wizard", hitPointsRolled = 6)),
            mythicTiers = listOf(
                MythicTierChoice(tier = 1, pathId = "archmage", pathArcanaChoice = "archmage_arcana_wild_arcana"),
                MythicTierChoice(tier = 2, pathId = "archmage", abilityIncrease = Ability.INT),
                MythicTierChoice(tier = 3, pathId = "archmage"),
                MythicTierChoice(tier = 4, pathId = "archmage"),
            ),
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(4, sheet.mythicTier)
        assertEquals("archmage", sheet.mythicPathId)
        assertEquals(11, sheet.mythicPowerPointsMax) // 3 + 2*4
        assertEquals(SurgeDie.D8, sheet.mythicSurgeDie) // steps up to d8 at 4th tier
        assertEquals(14, sheet.abilityScores[Ability.INT]) // base 10 + human floating (+2) + mythic tier-2 bump (+2)
        // Base Mythic Abilities unlocked through tier 4: hard to kill/power/surge (1st),
        // amazing initiative (2nd), recuperation (3rd) - but not tier-5+ ones yet.
        assertEquals(
            true,
            listOf(
                "mythic_hard_to_kill", "mythic_power", "mythic_surge",
                "mythic_amazing_initiative", "mythic_recuperation", "archmage_arcana_wild_arcana",
            ).all { it in sheet.classFeatures },
        )
        assertEquals(false, "mythic_saving_throws" in sheet.classFeatures)
        // Amazing Initiative ("you gain a bonus on initiative checks equal to your mythic
        // tier") is picked up by compilePassiveMechanics' tier-aware patterns from plain
        // class-feature description text - no hand-authored StatModifier needed. Base
        // initiative here is DEX 10 (mod 0), so the only contribution is the tier bonus.
        assertEquals(4, sheet.initiative)
    }

    @Test
    fun `archmage enduring armor applies to normal and flat footed ac but not touch`() {
        val rules = defaultRulesDatabase()
        val baselineCharacter = Character(
            id = "test-enduring-armor",
            name = "Test Enduring Armor",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "wizard", hitPointsRolled = 6)),
        )
        val baseline = computeCharacterSheet(baselineCharacter, rules)
        val sheet = computeCharacterSheet(
            baselineCharacter.copy(
                mythicTiers = listOf(
                    MythicTierChoice(
                        tier = 1,
                        pathId = "archmage",
                        pathAbilityChoice = "mythic_archmage_enduring_armor",
                    ),
                ),
            ),
            rules,
        )

        assertEquals(baseline.armorClass.normal + 4, sheet.armorClass.normal)
        assertEquals(baseline.armorClass.flatFooted + 4, sheet.armorClass.flatFooted)
        assertEquals(baseline.armorClass.touch, sheet.armorClass.touch)
    }

    @Test
    fun `tier-scaled mythic feat text compiles into a real CMD modifier`() {
        val rules = defaultRulesDatabase()
        val character = Character(
            id = "test-defensive",
            name = "Test Defender",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.STR),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter", hitPointsRolled = 10)),
            mythicTiers = listOf(
                MythicTierChoice(tier = 1, pathId = "guardian"),
                MythicTierChoice(tier = 2, pathId = "guardian"),
                MythicTierChoice(tier = 3, pathId = "guardian"),
                MythicTierChoice(tier = 4, pathId = "guardian", mythicFeatChoice = "mythic_defensive_combat_training"),
            ),
        )

        val baseline = computeCharacterSheet(character.copy(mythicTiers = emptyList()), rules)
        val sheet = computeCharacterSheet(character, rules)

        // "Add half your tier to your CMD" at 4th tier = +2, on top of whatever mythic tier
        // itself already contributes (nothing here, since CMD has no base mythic component).
        assertEquals(baseline.combatManeuverDefense + 2, sheet.combatManeuverDefense)
    }

    @Test
    fun pathAbilityPickerFiltersByPathTierAndPriorPicks() {
        val rules = defaultRulesDatabase()
        val t1 = availableMythicPathAbilities("archmage", 1, rules)
        org.junit.Assert.assertTrue(t1.isNotEmpty())
        org.junit.Assert.assertTrue(t1.all { it.restrictedToPaths.isEmpty() || "archmage" in it.restrictedToPaths })
        val highOnly = t1.none { power ->
            power.prerequisites.filterIsInstance<com.grimlore.app.model.Prerequisite.HasMythicTier>()
                .any { it.tier >= 6 }
        }
        org.junit.Assert.assertTrue(highOnly)
        val t6 = availableMythicPathAbilities("archmage", 6, rules)
        org.junit.Assert.assertTrue(t6.size >= t1.size)
        val first = t1.first().id
        val filtered = availableMythicPathAbilities(
            "archmage", 2, rules,
            alreadyChosen = setOf(first),
            currentChoice = null,
        )
        org.junit.Assert.assertTrue(first !in filtered.map { it.id })
    }

    @Test
    fun signatureChoicesExistForCoreAndHandbookPaths() {
        val rules = defaultRulesDatabase()
        assertEquals(3, signatureChoicesForPath("archmage", rules).size)
        assertEquals(3, signatureChoicesForPath("champion", rules).size)
        org.junit.Assert.assertTrue(signatureChoicesForPath("bound", rules).isNotEmpty())
        org.junit.Assert.assertTrue(signatureChoicesForPath("genius", rules).isNotEmpty())
        org.junit.Assert.assertTrue(mythicTierGrantsFeat(1))
        org.junit.Assert.assertTrue(mythicTierGrantsAbilityIncrease(2))
        org.junit.Assert.assertTrue(!mythicTierGrantsFeat(2))
    }

    @Test
    fun chosenPathAbilityIdAppearsOnSheetClassFeatures() {
        val rules = defaultRulesDatabase()
        val powerId = availableMythicPathAbilities("archmage", 1, rules).first().id
        val character = Character(
            id = "test-path-pick",
            name = "Path Pick",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.INT),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "wizard", hitPointsRolled = 6)),
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "archmage",
                    pathAbilityChoice = powerId,
                    pathArcanaChoice = "archmage_arcana_wild_arcana",
                ),
            ),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertEquals(1, sheet.mythicTier)
        org.junit.Assert.assertTrue(powerId in sheet.classFeatures)
        org.junit.Assert.assertTrue("archmage_arcana_wild_arcana" in sheet.classFeatures)
        assertEquals(5, sheet.mythicPowerPointsMax)
    }

    @Test
    fun canCastMythicSpellsRequiresSpellcastingPowerOrLore() {
        val rules = defaultRulesDatabase()
        val baseline = Character(
            id = "mythic-cast-base",
            name = "Baseline",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.INT),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "wizard", hitPointsRolled = 6)),
            mythicTiers = listOf(
                MythicTierChoice(tier = 1, pathId = "archmage", pathArcanaChoice = "archmage_arcana_wild_arcana"),
            ),
        )
        org.junit.Assert.assertFalse(canCastMythicSpells(baseline, rules))
        org.junit.Assert.assertFalse(
            canCastSpellAsMythic(baseline, rules, "cure_light_wounds", mythicPowerRemaining = 5),
        )

        val withSpellcasting = baseline.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "archmage",
                    pathAbilityChoice = MYTHIC_SPELLCASTING_POWER_ID,
                    pathArcanaChoice = "archmage_arcana_wild_arcana",
                ),
            ),
            knownMythicSpellIds = setOf("cure_light_wounds"),
        )
        org.junit.Assert.assertTrue(canCastMythicSpells(withSpellcasting, rules))
        assertEquals(1, maxKnownMythicSpells(withSpellcasting, rules)) // tier 1 × 1 batch
        org.junit.Assert.assertFalse(
            canCastSpellAsMythic(
                withSpellcasting.copy(knownMythicSpellIds = emptySet()),
                rules,
                "cure_light_wounds",
                mythicPowerRemaining = 1,
            ),
        )
        org.junit.Assert.assertTrue(
            canCastSpellAsMythic(withSpellcasting, rules, "cure_light_wounds", mythicPowerRemaining = 1),
        )
        org.junit.Assert.assertFalse(
            canCastSpellAsMythic(withSpellcasting, rules, "cure_light_wounds", mythicPowerRemaining = 0),
        )
        org.junit.Assert.assertFalse(
            canCastSpellAsMythic(
                withSpellcasting,
                rules,
                "cure_light_wounds",
                mythicPowerRemaining = 1,
                powerCost = mythicCastPowerCost(augmented = true),
            ),
        )
        org.junit.Assert.assertFalse(
            canCastSpellAsMythic(withSpellcasting, rules, "definitely_not_a_spell", mythicPowerRemaining = 5),
        )
        org.junit.Assert.assertFalse(
            canToggleMythicSpellKnown(withSpellcasting, rules, "fireball"),
        ) // at capacity (1/1)
        org.junit.Assert.assertTrue(
            canToggleMythicSpellKnown(withSpellcasting, rules, "cure_light_wounds"),
        ) // can forget

        val withLore = baseline.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "archmage",
                    mythicFeatChoice = "mythic_mythic_spell_lore",
                    pathArcanaChoice = "archmage_arcana_wild_arcana",
                ),
            ),
            knownMythicSpellIds = setOf("fireball"),
        )
        org.junit.Assert.assertTrue(canCastMythicSpells(withLore, rules))
        org.junit.Assert.assertTrue(
            canCastSpellAsMythic(withLore, rules, "fireball", mythicPowerRemaining = 2, powerCost = 2),
        )
        org.junit.Assert.assertTrue(canUseLegendarySurge(
            baseline.copy(
                mythicTiers = listOf(
                    MythicTierChoice(
                        tier = 1,
                        pathId = "champion",
                        pathAbilityChoice = "mythic_universal_legendary_item",
                    ),
                ),
                legendaryItems = listOf(LegendaryItemBond(id = "b1", name = "Blade")),
            ),
            rules,
            legendaryPowerRemaining = 2,
        ))
        org.junit.Assert.assertTrue(
            formatAmazingInitiativeActionNotice(2).contains("Extra Standard Action"),
        )
    }

    @Test
    fun formatMythicCastNoticeIncludesUpgradeAndAugmentedHint() {
        val rules = defaultRulesDatabase()
        val upgrade = mythicSpellUpgrade("cure_light_wounds", rules)
            ?: error("expected mythic upgrade for cure_light_wounds")
        val basic = formatMythicCastNotice("Cure Light Wounds", upgrade, characterTier = 1, augmented = false)
        org.junit.Assert.assertTrue(basic.startsWith("Mythic Cure Light Wounds"))
        org.junit.Assert.assertTrue(basic.contains(upgrade.mythicEffect.take(20)))
        if (upgrade.augmentedEffect != null) {
            org.junit.Assert.assertTrue(basic.contains("Augmented version available"))
            val minTier = upgrade.augmentedMinTier ?: 1
            val highTier = (minTier + 1).coerceAtLeast(1)
            val aug = formatMythicCastNotice(
                "Cure Light Wounds",
                upgrade,
                characterTier = highTier,
                augmented = true,
            )
            org.junit.Assert.assertTrue(aug.contains("(Augmented)"))
            org.junit.Assert.assertTrue(aug.contains(upgrade.augmentedEffect!!))
        }
        assertEquals(1, mythicCastPowerCost(augmented = false))
        assertEquals(2, mythicCastPowerCost(augmented = true))
        org.junit.Assert.assertTrue(mythicSpellUpgrade("wish", rules) != null)
    }

    @Test
    fun hardToKillDoublesDeathThresholdAndRecuperationClearsDamage() {
        val rules = defaultRulesDatabase()
        val baseline = Character(
            id = "phase-c-htk",
            name = "Hard to Kill Test",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.CON),
            baseAbilityScores = AbilityScores(
                Ability.entries.associateWith { if (it == Ability.CON) 14 else 10 },
            ),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter", hitPointsRolled = 10)),
        )
        val baseSheet = computeCharacterSheet(baseline, rules)
        // Human floating +2 CON → 16; death at −16 without mythic.
        assertEquals(16, baseSheet.abilityScores[Ability.CON])
        assertEquals(16, baseSheet.deathThreshold)
        org.junit.Assert.assertFalse(hasHardToKill(baseSheet.classFeatures))

        val mythic = baseline.copy(
            mythicTiers = listOf(
                MythicTierChoice(tier = 1, pathId = "champion"),
                MythicTierChoice(tier = 2, pathId = "champion"),
                MythicTierChoice(tier = 3, pathId = "champion"),
            ),
        )
        val sheet = computeCharacterSheet(mythic, rules)
        org.junit.Assert.assertTrue(hasHardToKill(sheet.classFeatures))
        org.junit.Assert.assertTrue(hasRecuperation(sheet.classFeatures))
        assertEquals(32, sheet.deathThreshold) // 2× Con 16
        assertEquals(0, nightRestDamageTaken(damageTaken = 40, characterLevel = 5, recuperation = true))
        assertEquals(35, nightRestDamageTaken(damageTaken = 40, characterLevel = 5, recuperation = false))
    }

    @Test
    fun legendaryItemBondGrantsPowerPoolAndSlots() {
        val rules = defaultRulesDatabase()
        val base = Character(
            id = "legendary-item-test",
            name = "Bonded",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.STR),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter", hitPointsRolled = 10)),
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    pathAbilityChoice = "mythic_universal_legendary_item",
                ),
                MythicTierChoice(tier = 2, pathId = "champion"),
                MythicTierChoice(tier = 3, pathId = "champion"),
            ),
            legendaryItems = listOf(
                LegendaryItemBond(
                    id = "bond-1",
                    name = "Ancestral Blade",
                    abilityIds = listOf("legendary_eternal_bond", "legendary_mythic_bond"),
                ),
            ),
        )
        val sheet = computeCharacterSheet(base, rules)
        assertEquals(1, countLegendaryItemPathPicks(base))
        assertEquals(3, sheet.legendaryAbilitySlots) // min(tier 3, cap 3) per item
        // P3: per-bond pool — one bond → base 2+tier/2
        assertEquals(2 + 3 / 2, sheet.legendaryPowerPointsMax)
        val pools = legendaryPowerPoolDefinitions(base)
        assertEquals(1, pools.size)
        org.junit.Assert.assertTrue(pools.first().first.startsWith("legendary_power:"))
        org.junit.Assert.assertTrue(hasLegendaryItemAccess(base))

        // Second take at tier 3 raises cap to 6; slots = min(3, 6) = 3 until higher tier.
        val twoTakes = base.copy(
            mythicTiers = base.mythicTiers.map {
                if (it.tier == 3) it.copy(pathAbilityChoice = "mythic_universal_legendary_item") else it
            },
        )
        assertEquals(2, countLegendaryItemPathPicks(twoTakes))
        assertEquals(3, maxLegendaryAbilitySlots(twoTakes))
        val highTier = twoTakes.copy(
            mythicTiers = twoTakes.mythicTiers + listOf(
                MythicTierChoice(tier = 4, pathId = "champion"),
                MythicTierChoice(tier = 5, pathId = "champion"),
            ),
        )
        assertEquals(5, maxLegendaryAbilitySlots(highTier)) // min(5, 6)

        // P1: Mythic Bond + spendable legendary abilities.
        org.junit.Assert.assertTrue(hasMythicBond(base))
        val unstoppable = rules.legendaryItemAbilities.getValue("legendary_unstoppable")
        org.junit.Assert.assertTrue(isLegendaryAbilityPowerSpend(unstoppable))
        assertEquals(1, legendaryAbilitySpendCost(unstoppable))
        val withUnstoppable = base.copy(
            legendaryItems = listOf(
                LegendaryItemBond(
                    id = "bond-1",
                    name = "Ancestral Blade",
                    abilityIds = listOf(
                        "legendary_eternal_bond",
                        "legendary_mythic_bond",
                        "legendary_unstoppable",
                        "legendary_relentless",
                    ),
                ),
            ),
        )
        val spendables = spendableLegendaryAbilityEntries(withUnstoppable, rules)
        org.junit.Assert.assertTrue(spendables.any { it.third.id == "legendary_unstoppable" })
        org.junit.Assert.assertTrue(spendables.any { it.third.id == "legendary_relentless" })
        // Eternal Bond / Mythic Bond are not "expend legendary power" actives.
        org.junit.Assert.assertFalse(
            isLegendaryAbilityPowerSpend(rules.legendaryItemAbilities.getValue("legendary_eternal_bond")),
        )
        org.junit.Assert.assertFalse(
            isLegendaryAbilityPowerSpend(rules.legendaryItemAbilities.getValue("legendary_mythic_bond")),
        )
        val notice = formatLegendaryPowerSpendNotice(
            "Ancestral Blade",
            unstoppable.name,
            unstoppable.description,
            1,
        )
        org.junit.Assert.assertTrue(notice.contains("Ancestral Blade"))
        org.junit.Assert.assertTrue(notice.contains("legendary power"))

        // P2: equipment link, Powerful stacks, surge context.
        val longsword = rules.items.values.filterIsInstance<com.grimlore.app.model.ItemDef.Weapon>().first()
        val withGear = withUnstoppable.copy(
            equipment = listOf(
                EquipmentEntry(
                    itemId = longsword.id,
                    equipped = true,
                    enhancementBonus = 1,
                ),
            ),
            legendaryItems = listOf(
                LegendaryItemBond(
                    id = "bond-1",
                    name = "Ancestral Blade",
                    equipmentIndex = 0,
                    abilityIds = listOf(
                        "legendary_mythic_bond",
                        "legendary_powerful",
                        "legendary_powerful",
                        "legendary_returning",
                        "legendary_unstoppable",
                    ),
                ),
            ),
        )
        org.junit.Assert.assertTrue(isLegendaryBondUsable(withGear, withGear.legendaryItems.first()))
        assertEquals(2, legendaryPowerfulBonus(withGear, 0))
        assertEquals(3, effectiveEquipmentEnhancement(withGear, 0, 1)) // 1 base + 2 Powerful
        org.junit.Assert.assertTrue(legendaryHasReturning(withGear, 0))
        val attackRoll = rollDice(
            com.grimlore.app.model.RollRequest(
                "${longsword.name} attack",
                com.grimlore.app.model.RollSource.ATTACK,
                d20Expression(5),
            ),
            nextDie = { 11 },
        )
        org.junit.Assert.assertTrue(
            canUseLegendarySurgeOnRoll(withGear, rules, legendaryPowerRemaining = 2, result = attackRoll),
        )
        val skillRoll = rollDice(
            com.grimlore.app.model.RollRequest(
                "Perception",
                com.grimlore.app.model.RollSource.SKILL,
                d20Expression(5),
            ),
            nextDie = { 11 },
        )
        org.junit.Assert.assertFalse(
            canUseLegendarySurgeOnRoll(withGear, rules, legendaryPowerRemaining = 2, result = skillRoll),
        )
        val stackable = availableLegendaryItemAbilities(
            rules,
            tier = 3,
            alreadyPicked = setOf("legendary_powerful"),
            alreadyPickedCounts = mapOf("legendary_powerful" to 2),
        )
        org.junit.Assert.assertTrue(stackable.any { it.id == "legendary_powerful" })

        // Multi-take still listed at tier 3 after one prior pick.
        val available = availableMythicPathAbilities(
            "champion",
            3,
            rules,
            alreadyChosenCounts = mapOf("mythic_universal_legendary_item" to 1),
        )
        org.junit.Assert.assertTrue(available.any { it.id == "mythic_universal_legendary_item" })
        // Third take not available before tier 6.
        val atTier3ForThird = availableMythicPathAbilities(
            "champion",
            3,
            rules,
            alreadyChosenCounts = mapOf("mythic_universal_legendary_item" to 2),
        )
        org.junit.Assert.assertTrue(atTier3ForThird.none { it.id == "mythic_universal_legendary_item" })
        val atTier6 = availableMythicPathAbilities(
            "champion",
            6,
            rules,
            alreadyChosenCounts = mapOf("mythic_universal_legendary_item" to 2),
        )
        org.junit.Assert.assertTrue(atTier6.any { it.id == "mythic_universal_legendary_item" })
    }

    @Test
    fun recuperationHourAndLegendaryHeroHelpers() {
        assertEquals(20, recuperationHourRestDamageTaken(damageTaken = 40, maxHitPoints = 40)) // heal 20
        assertEquals(0, recuperationHourRestDamageTaken(damageTaken = 10, maxHitPoints = 40))
        org.junit.Assert.assertTrue(
            canUseRecuperationHourRest(listOf(RECUPERATION_FEATURE_ID), mythicPowerRemaining = 1),
        )
        org.junit.Assert.assertFalse(
            canUseRecuperationHourRest(listOf(RECUPERATION_FEATURE_ID), mythicPowerRemaining = 0),
        )
        assertEquals(1, legendaryHeroHourlyPowerGain(listOf(LEGENDARY_HERO_FEATURE_ID)))
        assertEquals(0, legendaryHeroHourlyPowerGain(emptyList()))
    }

    @Test
    fun scopedCombatContextGatesCmdBonus() {
        val rules = defaultRulesDatabase()
        // Improved Trip (Mythic) grants half tier on trip checks / CMD against trip.
        val featId = "mythic_improved_trip"
        org.junit.Assert.assertTrue(featId in rules.feats)
        val character = Character(
            id = "phase-d-scoped",
            name = "Tripper",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.STR),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter", hitPointsRolled = 10)),
            mythicTiers = listOf(
                MythicTierChoice(tier = 1, pathId = "champion"),
                MythicTierChoice(tier = 2, pathId = "champion"),
                MythicTierChoice(tier = 3, pathId = "champion"),
                MythicTierChoice(tier = 4, pathId = "champion", mythicFeatChoice = featId),
            ),
        )
        val off = computeCharacterSheet(character, rules)
        org.junit.Assert.assertTrue(
            com.grimlore.app.model.ModifierCondition.AGAINST_TRIP in off.availableModifierContexts,
        )
        val baselineCmd = off.combatManeuverDefense
        val on = computeCharacterSheet(
            character.copy(
                enabledModifierContexts = setOf(com.grimlore.app.model.ModifierCondition.AGAINST_TRIP),
            ),
            rules,
        )
        // Half of tier 4 = +2 CMD when the trip context is enabled.
        assertEquals(baselineCmd + 2, on.combatManeuverDefense)
        assertEquals(baselineCmd, off.combatManeuverDefense)
    }

    @Test
    fun extraMythicPowerIncreasesDailyPool() {
        val rules = defaultRulesDatabase()
        val base = Character(
            id = "phase-c-extra-power",
            name = "Extra Power",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            raceAbilityChoices = listOf(Ability.STR),
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter", hitPointsRolled = 10)),
            mythicTiers = listOf(
                MythicTierChoice(tier = 1, pathId = "champion"),
            ),
        )
        val baseSheet = computeCharacterSheet(base, rules)
        assertEquals(5, baseSheet.mythicPowerPointsMax) // 3 + 2*1

        val withAbility = base.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    pathAbilityChoice = EXTRA_MYTHIC_POWER_ABILITY_ID,
                ),
            ),
        )
        val abilitySheet = computeCharacterSheet(withAbility, rules)
        assertEquals(7, abilitySheet.mythicPowerPointsMax) // +2

        val withFeatToo = withAbility.copy(
            mythicTiers = listOf(
                MythicTierChoice(
                    tier = 1,
                    pathId = "champion",
                    pathAbilityChoice = EXTRA_MYTHIC_POWER_ABILITY_ID,
                    mythicFeatChoice = EXTRA_MYTHIC_POWER_FEAT_ID,
                ),
            ),
        )
        val featSheet = computeCharacterSheet(withFeatToo, rules)
        assertEquals(9, featSheet.mythicPowerPointsMax) // +2 ability +2 feat
        assertEquals(2, countExtraMythicPowerPicks(withFeatToo))
    }
}

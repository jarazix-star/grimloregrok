package com.grimlore.app.engine

import com.grimlore.app.content.CORE_WEAPON_SELECTION_PREFIX
import com.grimlore.app.content.CorePrestigeClasses
import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.FeatChoice
import com.grimlore.app.model.FeatSlotType
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SpellSchool
import com.grimlore.app.model.SpellcastingState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CorePrestigeEntryAndCastingTest {
    private val rules = defaultRulesDatabase()
    private val scores = AbilityScores(Ability.entries.associateWith { 18 })

    private fun character(
        levels: List<CharacterLevel>,
        alignment: Alignment = Alignment.TRUE_NEUTRAL,
        spellcasting: Map<String, SpellcastingState> = emptyMap(),
    ) = Character(
        id = "core-prestige-test",
        name = "Core Prestige Test",
        alignment = alignment,
        raceId = "human",
        baseAbilityScores = scores,
        levels = levels,
        spellcasting = spellcasting,
    )

    private fun levels(classId: String, count: Int, start: Int = 1) =
        (start until start + count).map { CharacterLevel(it, classId) }

    @Test
    fun `arcane archer and dragon disciple advance casting at seven exact levels`() {
        val advancingLevels = setOf(2, 3, 4, 6, 7, 8, 10)
        assertEquals(
            advancingLevels,
            CorePrestigeClasses.arcaneArcher.casterLevelStackingByLevel.keys,
        )
        assertEquals(
            advancingLevels,
            CorePrestigeClasses.dragonDisciple.casterLevelStackingByLevel.keys,
        )

        val wizardAndArcher = character(levels("wizard", 6) + levels("arcane_archer", 10, 7))
        val sorcererAndDisciple = character(levels("sorcerer", 5) + levels("dragon_disciple", 10, 6))
        assertEquals(13, computeCharacterSheet(wizardAndArcher, rules).spellcastingByClass.getValue("wizard").casterLevel)
        assertEquals(12, computeCharacterSheet(sorcererAndDisciple, rules).spellcastingByClass.getValue("sorcerer").casterLevel)

        val archerOne = character(levels("wizard", 6) + levels("arcane_archer", 1, 7))
        val archerTwo = character(levels("wizard", 6) + levels("arcane_archer", 2, 7))
        assertEquals(6, computeCharacterSheet(archerOne, rules).spellcastingByClass.getValue("wizard").casterLevel)
        assertEquals(7, computeCharacterSheet(archerTwo, rules).spellcastingByClass.getValue("wizard").casterLevel)
    }

    @Test
    fun `arcane archer requires a bow-scoped focus and arcane spellcasting before entry`() {
        fun candidate(focusOption: String, fighterLevels: Int = 6): Character {
            val martial = levels("fighter", fighterLevels).mapIndexed { index, level ->
                level.copy(
                    featChoices = when (index + 1) {
                        1 -> listOf(FeatChoice(FeatSlotType.BONUS, "point_blank_shot"))
                        2 -> listOf(FeatChoice(FeatSlotType.BONUS, "precise_shot"))
                        4 -> listOf(FeatChoice(FeatSlotType.BONUS, "weapon_focus", focusOption))
                        else -> emptyList()
                    },
                )
            }
            val wizardLevel = CharacterLevel(fighterLevels + 1, "wizard")
            val entry = CharacterLevel(fighterLevels + 2, "arcane_archer")
            return character(martial + wizardLevel + entry)
        }

        val longbow = "${CORE_WEAPON_SELECTION_PREFIX}longbow"
        val longsword = "${CORE_WEAPON_SELECTION_PREFIX}longsword"
        assertTrue(computeClassPrerequisiteViolations(candidate(longbow), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(candidate(longsword), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.HasFeatOption })

        // The first prestige level cannot supply the missing +1 BAB needed to qualify.
        val early = candidate(longbow, fighterLevels = 5)
        assertTrue(computeClassPrerequisiteViolations(early, rules).single()
            .unmetPrerequisites.any { it is Prerequisite.MinBaseAttackBonus })
    }

    @Test
    fun `arcane trickster enforces nonlawful mage hand second level arcane and sneak attack`() {
        fun candidate(alignment: Alignment, rogueLevels: Int = 3, hasMageHand: Boolean = true): Character {
            val skillRanks = mapOf("disable_device" to 4, "escape_artist" to 4, "knowledge_arcana" to 4)
            val rogue = levels("rogue", rogueLevels).mapIndexed { index, level ->
                if (index == 0) level.copy(skillRanks = skillRanks) else level
            }
            val wizard = levels("wizard", 3, rogueLevels + 1)
            return character(
                rogue + wizard + CharacterLevel(rogueLevels + 4, "arcane_trickster"),
                alignment,
                mapOf("wizard" to SpellcastingState(spellbook = if (hasMageHand) setOf("mage_hand") else emptySet())),
            )
        }

        assertTrue(computeClassPrerequisiteViolations(candidate(Alignment.CHAOTIC_GOOD), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(candidate(Alignment.LAWFUL_GOOD), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.HasAlignment })
        assertTrue(computeClassPrerequisiteViolations(candidate(Alignment.CHAOTIC_GOOD, rogueLevels = 1), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.HasSneakAttackDice })
        assertTrue(computeClassPrerequisiteViolations(candidate(Alignment.CHAOTIC_GOOD, hasMageHand = false), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.CanCastSpell })
    }

    @Test
    fun `assassin dragon disciple and duelist enforce defining entry gates`() {
        val assassinSkills = mapOf("disguise" to 2, "stealth" to 5)
        val assassinBase = levels("rogue", 5).mapIndexed { index, level ->
            if (index == 0) level.copy(skillRanks = assassinSkills) else level
        }
        val assassinEntry = CharacterLevel(6, "assassin")
        assertTrue(computeClassPrerequisiteViolations(character(assassinBase + assassinEntry, Alignment.NEUTRAL_EVIL), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(character(assassinBase + assassinEntry, Alignment.NEUTRAL_GOOD), rules).isNotEmpty())

        fun disciple(casterClass: String, draconic: Boolean): Character {
            val caster = levels(casterClass, 5).mapIndexed { index, level ->
                if (index == 0) {
                    level.copy(
                        skillRanks = mapOf("knowledge_arcana" to 5),
                        selections = if (casterClass == "sorcerer" && draconic) {
                            mapOf(SorcererBloodlines.BLOODLINE_SELECTION to mapOf("sorcerer_bloodline_draconic" to 1))
                        } else emptyMap(),
                    )
                } else level
            }
            return character(caster + CharacterLevel(6, "dragon_disciple"))
        }
        assertTrue(computeClassPrerequisiteViolations(disciple("sorcerer", draconic = true), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(disciple("sorcerer", draconic = false), rules).isNotEmpty())
        assertTrue(computeClassPrerequisiteViolations(disciple("wizard", draconic = false), rules).single()
            .unmetPrerequisites.any {
                it == Prerequisite.CanCastSpellLevel(1, CasterTradition.ARCANE, CasterType.SPONTANEOUS)
            })

        val duelistFeats = listOf("dodge", "mobility", "weapon_finesse")
            .map { FeatChoice(FeatSlotType.BONUS, it) }
        val duelistBase = levels("fighter", 6).mapIndexed { index, level ->
            if (index == 0) level.copy(
                skillRanks = mapOf("acrobatics" to 2, "perform" to 2),
                featChoices = duelistFeats,
            ) else level
        }
        assertTrue(computeClassPrerequisiteViolations(character(duelistBase + CharacterLevel(7, "duelist")), rules).isEmpty())
        val missingAcrobatics = duelistBase.mapIndexed { index, level ->
            if (index == 0) level.copy(skillRanks = mapOf("perform" to 2)) else level
        }
        assertFalse(computeClassPrerequisiteViolations(character(missingAcrobatics + CharacterLevel(7, "duelist")), rules).isEmpty())
    }

    @Test
    fun `loremaster enforces knowledge feat categories and seven divinations`() {
        val qualifyingFeats = rules.feats.values
            .filter { feat -> feat.types.any { it == FeatType.METAMAGIC || it == FeatType.ITEM_CREATION } }
            .take(3)
            .map { FeatChoice(FeatSlotType.REGULAR, it.id) }
        assertEquals(3, qualifyingFeats.size)
        val divinations = rules.spells.values
            .filter { it.school == SpellSchool.DIVINATION }
            .mapNotNull { spell -> spell.levelsByClass["wizard"]?.let { level -> spell.id to level } }
            .filter { (_, level) -> level <= 4 }
            .sortedByDescending { it.second }
            .take(7)
        assertEquals(7, divinations.size)
        assertTrue(divinations.any { it.second >= 3 })

        fun candidate(
            skillOption: String = "feat_skill_knowledge_arcana",
            categoryFeatCount: Int = 3,
            divinationCount: Int = 7,
        ): Character {
            val wizard = levels("wizard", 7).mapIndexed { index, level ->
                if (index == 0) level.copy(
                    skillRanks = mapOf("knowledge_arcana" to 7, "knowledge_religion" to 7),
                    featChoices = listOf(FeatChoice(FeatSlotType.REGULAR, "skill_focus", skillOption)) +
                        qualifyingFeats.take(categoryFeatCount),
                ) else level
            }
            return character(
                wizard + CharacterLevel(8, "loremaster"),
                spellcasting = mapOf(
                    "wizard" to SpellcastingState(spellbook = divinations.take(divinationCount).mapTo(linkedSetOf()) { it.first }),
                ),
            )
        }

        assertTrue(computeClassPrerequisiteViolations(candidate(), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(candidate(skillOption = "feat_skill_perception"), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.HasFeatOption })
        assertTrue(computeClassPrerequisiteViolations(candidate(categoryFeatCount = 2), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.HasFeatTypes })
        assertTrue(computeClassPrerequisiteViolations(candidate(divinationCount = 6), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.CanCastSchoolSpells })
    }

    @Test
    fun `eldritch knight and mystic theurge enforce tradition and proficiency`() {
        fun eldritch(includeFighter: Boolean, casterClass: String): Character {
            val first = if (includeFighter) listOf(CharacterLevel(1, "fighter")) else emptyList()
            val casterStart = first.size + 1
            val caster = levels(casterClass, 5, casterStart)
            return character(first + caster + CharacterLevel(casterStart + 5, "eldritch_knight"))
        }
        assertTrue(computeClassPrerequisiteViolations(eldritch(includeFighter = true, casterClass = "wizard"), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(eldritch(includeFighter = false, casterClass = "wizard"), rules).single()
            .unmetPrerequisites.any { it is Prerequisite.HasWeaponProficiency })
        assertTrue(computeClassPrerequisiteViolations(eldritch(includeFighter = true, casterClass = "cleric"), rules).single()
            .unmetPrerequisites.any { it == Prerequisite.CanCastSpellLevel(3, CasterTradition.ARCANE) })

        fun theurge(includeDivine: Boolean): Character {
            val arcane = levels("wizard", 3).mapIndexed { index, level ->
                if (index == 0) level.copy(
                    skillRanks = mapOf("knowledge_arcana" to 3, "knowledge_religion" to 3),
                ) else level
            }
            val divine = if (includeDivine) levels("cleric", 3, 4) else emptyList()
            return character(arcane + divine + CharacterLevel(arcane.size + divine.size + 1, "mystic_theurge"))
        }
        assertTrue(computeClassPrerequisiteViolations(theurge(includeDivine = true), rules).isEmpty())
        assertTrue(computeClassPrerequisiteViolations(theurge(includeDivine = false), rules).single()
            .unmetPrerequisites.any { it == Prerequisite.CanCastSpellLevel(2, CasterTradition.DIVINE) })
    }
}

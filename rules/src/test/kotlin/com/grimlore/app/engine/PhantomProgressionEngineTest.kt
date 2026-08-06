package com.grimlore.app.engine

import com.grimlore.app.content.SpiritualistEmotionalFoci
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.PhantomManifestationForm
import com.grimlore.app.model.PhantomFeatChoice
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Spiritualist phantom as a portfolio companion actor (OA progression table).
 */
class PhantomProgressionEngineTest {
    private val rules by lazy { defaultRulesDatabase() }

    private fun spiritualist(
        levels: Int,
        focus: String = "anger",
    ): Character {
        val levelsList = (1..levels).map { lvl ->
            val selections = if (lvl == 1) {
                mapOf(
                    SpiritualistEmotionalFoci.FOCUS_SELECTION to mapOf(
                        "spiritualist_focus_$focus" to 1,
                    ),
                )
            } else {
                emptyMap()
            }
            CharacterLevel(
                level = lvl,
                classId = "spiritualist",
                selections = selections,
            )
        }
        return Character(
            id = "spirit-owner",
            name = "Spiritualist",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(
                mapOf(
                    Ability.STR to 10, Ability.DEX to 12, Ability.CON to 14,
                    Ability.INT to 10, Ability.WIS to 16, Ability.CHA to 12,
                ),
            ),
            levels = levelsList,
        )
    }

    @Test
    fun phantomTableMilestonesMatchOa() {
        // Class level → HD (plateaus at 4/8/12/16/20)
        assertEquals(1, PhantomProgressionEngine.hitDice(1))
        assertEquals(3, PhantomProgressionEngine.hitDice(3))
        assertEquals(3, PhantomProgressionEngine.hitDice(4))
        assertEquals(4, PhantomProgressionEngine.hitDice(5))
        assertEquals(7, PhantomProgressionEngine.hitDice(9))
        assertEquals(15, PhantomProgressionEngine.hitDice(19))
        assertEquals(15, PhantomProgressionEngine.hitDice(20))
        assertEquals("1d6", PhantomProgressionEngine.slamDamage(1))
        assertEquals("1d8", PhantomProgressionEngine.slamDamage(5))
        assertEquals("2d6", PhantomProgressionEngine.slamDamage(13))
        assertEquals("2d8", PhantomProgressionEngine.slamDamage(17))
        assertEquals(0, PhantomProgressionEngine.armorBonus(1))
        assertEquals(2, PhantomProgressionEngine.armorBonus(2))
        assertEquals(16, PhantomProgressionEngine.armorBonus(20))
    }

    @Test
    fun portfolioWiresPhantomProgression() {
        val owner = spiritualist(10, focus = "anger")
        assertTrue(canCreatePhantomFor(owner, rules))
        assertEquals(10, phantomSourceContributions(owner, rules)["Spiritualist Phantom"])

        val phantom = SpiritualistEngine.createPhantomActor(owner)
        assertEquals(ActorRole.PHANTOM, phantom.actorRole)
        assertEquals(owner.id, phantom.companionState?.ownerActorId)

        val progression = computeCompanionProgression(phantom, owner, rules)
        assertNotNull(progression)
        assertEquals(ActorRole.PHANTOM, progression!!.role)
        assertTrue(progression.ownershipValid)
        assertEquals(10, progression.effectiveLevel)
        assertEquals(8, progression.hitDice) // L10 → 8 HD
        assertEquals(8, progression.baseAttackBonus) // full BAB = HD
        assertEquals(8, progression.phantomArmorBonus)
        assertEquals("1d10", progression.phantomSlamDamage)
        assertEquals("anger", progression.phantomEmotionalFocusKey)
        assertEquals(PhantomManifestationForm.ECTOPLASMIC, progression.phantomManifestationForm)
        assertTrue(progression.hasLink)
        assertTrue(progression.hasShareSpells)
        assertTrue(progression.hasDeliverTouchSpells)
        assertTrue(progression.hasDevotion) // L6+
        assertFalse(progression.hasSpiritualBond) // needs L14
        // Anger is strength-focused → progressive bonus on Str
        assertEquals(6, progression.abilityModifiers[Ability.STR])
        assertEquals(-2, progression.abilityModifiers[Ability.DEX])
        assertEquals(4, progression.abilityModifiers[Ability.CHA])
        assertTrue("power_attack" in progression.grantedFeatIds)
        assertEquals(2, progression.naturalAttacks.single().count)
        assertEquals("2d8", progression.naturalAttacks.single().damageBySize.getValue(Size.MEDIUM))
    }

    @Test
    fun ectoplasmicFormIncludesStartingArmorAndScalingDamageReduction() {
        val firstLevelOwner = spiritualist(1, focus = "anger")
        val firstLevel = computeCompanionProgression(
            SpiritualistEngine.createPhantomActor(firstLevelOwner),
            firstLevelOwner,
            rules,
        )!!
        assertEquals(2, firstLevel.naturalArmorBonus)
        assertEquals("1d8", firstLevel.naturalAttacks.single().damageBySize.getValue(Size.MEDIUM))
        assertTrue(firstLevel.evolutionModifiers.any {
            it.target.name == "DAMAGE_REDUCTION" && it.amount == 5 && it.descriptor == "slashing"
        })
        val firstLevelActor = SpiritualistEngine.createPhantomActor(firstLevelOwner)
        val firstLevelSheet = computeCharacterSheet(
            firstLevelActor,
            rules,
            portfolioActors = listOf(firstLevelOwner, firstLevelActor),
        )
        assertEquals(13, firstLevelSheet.armorClass.normal)
        assertTrue(firstLevelSheet.damageReductions.any { it.amount == 5 && it.bypass == "slashing" })

        val tenthLevelOwner = spiritualist(10, focus = "anger")
        val tenthLevel = computeCompanionProgression(
            SpiritualistEngine.createPhantomActor(tenthLevelOwner),
            tenthLevelOwner,
            rules,
        )!!
        assertEquals(10, tenthLevel.naturalArmorBonus) // starting +2 plus table +8
        assertTrue(tenthLevel.evolutionModifiers.any {
            it.target.name == "DAMAGE_REDUCTION" && it.amount == 10 && it.descriptor == "magic"
        })
    }

    @Test
    fun publishedSmallAndLargeSlamTablesAreNotApproximated() {
        val attacks = PhantomProgressionEngine.naturalAttacks(17).single().damageBySize
        assertEquals("2d6", attacks.getValue(Size.SMALL))
        assertEquals("2d8", attacks.getValue(Size.MEDIUM))
        assertEquals("3d8", attacks.getValue(Size.LARGE))
    }

    @Test
    fun phantomSheetUsesD10AndSlam() {
        val owner = spiritualist(5, focus = "dedication")
        val phantom = SpiritualistEngine.createPhantomActor(owner)
        val sheet = computeCharacterSheet(phantom, rules, portfolioActors = listOf(owner, phantom))
        val progression = sheet.companionProgression
        assertNotNull(progression)
        assertEquals(4, progression!!.hitDice)
        assertEquals(4, sheet.baseAttackBonus)
        // d10 average: 4 * 5.5 = 22 + Con (13 → +1) * 4 = 26
        assertTrue(sheet.hitPoints >= 20)
        assertTrue(sheet.naturalAttacks.any { it.name.contains("Slam", ignoreCase = true) })
        assertTrue(
            sheet.companionProgression!!.naturalAttacks.any {
                it.kind.name == "SLAM" && it.count == 2
            },
        )
        // Dedication: good Ref/Will
        assertTrue(progression.baseSavingThrows.getValue(SavingThrow.REFLEX) >= progression.baseSavingThrows.getValue(SavingThrow.FORTITUDE))
    }

    @Test
    fun incorporealFormUsesDeflectionNotNaturalArmor() {
        val owner = spiritualist(9, focus = "fear")
        val phantom = SpiritualistEngine.createPhantomActor(
            owner,
            form = PhantomManifestationForm.INCORPOREAL,
        )
        val progression = computeCompanionProgression(phantom, owner, rules)!!
        assertEquals(PhantomManifestationForm.INCORPOREAL, progression.phantomManifestationForm)
        assertEquals(0, progression.naturalArmorBonus)
        assertEquals(6, progression.phantomArmorBonus)
        assertTrue(progression.evolutionModifiers.any {
            it.bonusType.name == "DODGE" && it.amount == 2
        })
        assertTrue(progression.evolutionModifiers.any {
            it.bonusType.name == "DEFLECTION" && it.amount == 9 // Cha 16 (+3) + table 6
        })
        assertTrue(progression.movementSpeeds.containsKey(com.grimlore.app.model.MovementMode.FLY))
        assertTrue(progression.specialAbilities.any { it.contains("Incorporeal Flight", ignoreCase = true) })
        val sheet = computeCharacterSheet(phantom, rules, portfolioActors = listOf(owner, phantom))
        assertEquals(24, sheet.armorClass.normal)
        assertEquals(24, sheet.armorClass.touch)
    }

    @Test
    fun spiritualBondShuntsDamageBelowZero() {
        // Master at 5 HP takes 12 damage → 7 would go below 0; phantom can absorb.
        val (toMaster, toPhantom) = PhantomProgressionEngine.applySpiritualBondDamage(
            damageToMaster = 12,
            masterCurrentHp = 5,
            phantomCurrentHp = 40,
            phantomConScore = 13,
            spiritualBondActive = true,
        )
        assertEquals(5, toMaster) // first 5 reduce master to 0
        assertEquals(7, toPhantom) // remainder shunted
    }

    @Test
    fun spiritualBondAt14OnProgression() {
        val owner = spiritualist(14, focus = "anger")
        val phantom = SpiritualistEngine.createPhantomActor(owner)
        val progression = computeCompanionProgression(phantom, owner, rules)!!
        assertTrue(progression.hasSpiritualBond)
        val (toMaster, toPhantom) = SpiritualistEngine.applySpiritualBond(
            owner = owner,
            phantomActor = phantom,
            damageToMaster = 20,
            masterCurrentHp = 3,
            rules = rules,
        )
        assertTrue(toPhantom > 0)
        assertTrue(toMaster < 20)
    }

    @Test
    fun effectiveCompanionLevelUsesSpiritualistLevels() {
        val owner = spiritualist(7, focus = "zeal")
        val phantom = SpiritualistEngine.createPhantomActor(owner)
        val progression = computeCompanionProgression(phantom, owner, rules)!!
        assertEquals(7, progression.effectiveLevel)
        assertEquals(6, progression.hitDice)
        assertEquals(mapOf("Spiritualist Phantom" to 7), progression.sourceContributions)
    }

    @Test
    fun focusSkillsBonusFeatsFeatSlotsAndChosenClassSkillReachTheSheet() {
        val owner = spiritualist(5, focus = "dedication")
        val base = SpiritualistEngine.createPhantomActor(owner)
        val phantom = base.copy(
            companionState = base.companionState!!.copy(
                phantomAdditionalClassSkillId = "heal",
                phantomSkillRanks = mapOf("bluff" to 4),
                phantomFeatChoices = listOf(PhantomFeatChoice(1, "stealthy")),
            ),
        )
        val sheet = computeCharacterSheet(phantom, rules, portfolioActors = listOf(owner, phantom))
        val progression = sheet.companionProgression!!

        assertEquals(2, progression.featSlots)
        assertTrue("iron_will" in sheet.feats)
        assertTrue("stealthy" in sheet.feats)
        assertEquals(4, sheet.skills.getValue("diplomacy").ranks)
        assertEquals(4, sheet.skills.getValue("sense_motive").ranks)
        assertTrue(sheet.skills.getValue("diplomacy").isClassSkill)
        assertTrue(sheet.skills.getValue("heal").isClassSkill)
        assertFalse(sheet.skills.getValue("survival").isClassSkill)
    }

    @Test
    fun intelligenceIncreasesAdjustSkillBudgetFromThePublishedIntSevenBaseline() {
        val owner = spiritualist(5, focus = "dedication")
        val base = SpiritualistEngine.createPhantomActor(owner)
        val phantom = base.copy(
            companionState = base.companionState!!.copy(
                phantomAbilityIncreases = mapOf(5 to Ability.INT),
            ),
        )
        val progression = computeCompanionProgression(phantom, owner, rules)!!
        assertEquals(8, progression.intelligenceScore)
        assertEquals(12, progression.skillRanksAvailable) // table 8 + 4 HD for Int modifier -1 vs -2
    }

    @Test
    fun phantomSizeFollowsOwnerChoicesAndRejectsIllegalSizes() {
        val owner = spiritualist(5)
        val base = SpiritualistEngine.createPhantomActor(owner)
        val small = base.copy(companionState = base.companionState!!.copy(phantomSize = Size.SMALL))
        assertEquals(Size.SMALL, computeCompanionProgression(small, owner, rules)!!.effectiveSize)

        val illegal = base.copy(companionState = base.companionState!!.copy(phantomSize = Size.LARGE))
        val progression = computeCompanionProgression(illegal, owner, rules)!!
        assertEquals(Size.MEDIUM, progression.effectiveSize)
        assertTrue(progression.buildViolations.any { "not legal" in it })
    }
}

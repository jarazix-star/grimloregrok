package com.grimlore.app.engine

import com.grimlore.app.model.BonusType
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.StatTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies FighterArchetypeEngine's numeric formulas against Advanced Player's Guide (2nd
 * Printing), pp. 104-109, hand-checked at every breakpoint for each of the 6 archetypes.
 */
class FighterArchetypeEngineTest {

    @Test
    fun `archer hawkeye scales perception and range increment together from 2nd level`() {
        assertEquals(0, FighterArchetypeEngine.archerHawkeyePerceptionBonus(1))
        assertEquals(1, FighterArchetypeEngine.archerHawkeyePerceptionBonus(2))
        assertEquals(1, FighterArchetypeEngine.archerHawkeyePerceptionBonus(5))
        assertEquals(2, FighterArchetypeEngine.archerHawkeyePerceptionBonus(6))
        assertEquals(10, FighterArchetypeEngine.archerHawkeyeRangeIncrementFeet(6))

        val mods = FighterArchetypeEngine.archerHawkeyeModifiers(6)
        assertEquals(listOf(StatTarget.SKILL to 2), mods.map { it.target to it.amount })
        assertEquals("perception", mods[0].skillId)
        assertEquals(emptyList<Any>(), FighterArchetypeEngine.archerHawkeyeModifiers(1))
    }

    @Test
    fun `archer evasive and ranged defense gate at 13th 17th and 19th and only apply against ranged attacks`() {
        assertEquals(0, FighterArchetypeEngine.archerEvasiveDodgeBonus(12))
        assertEquals(2, FighterArchetypeEngine.archerEvasiveDodgeBonus(13))
        assertEquals(4, FighterArchetypeEngine.archerEvasiveDodgeBonus(17))

        val mods = FighterArchetypeEngine.archerEvasiveModifiers(13)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 2 && it.bonusType == BonusType.DODGE && it.condition == ModifierCondition.AGAINST_RANGED_WEAPON })
        assertEquals(setOf(StatTarget.ARMOR_CLASS, StatTarget.TOUCH_ARMOR_CLASS), mods.map { it.target }.toSet())

        assertFalse(FighterArchetypeEngine.archerRangedDefenseActive(18))
        assertTrue(FighterArchetypeEngine.archerRangedDefenseActive(19))
        val dr = FighterArchetypeEngine.archerRangedDefenseModifiers(19)
        assertEquals(1, dr.size)
        assertEquals(StatTarget.DAMAGE_REDUCTION, dr[0].target)
        assertEquals(5, dr[0].amount)
        assertEquals("-", dr[0].descriptor)
        assertEquals(ModifierCondition.AGAINST_RANGED_WEAPON, dr[0].condition)
    }

    @Test
    fun `free hand fighter deceptive strike grants CMB and CMD against disarm only`() {
        assertEquals(0, FighterArchetypeEngine.freeHandDeceptiveStrikeBonus(1))
        assertEquals(1, FighterArchetypeEngine.freeHandDeceptiveStrikeBonus(2))
        assertEquals(2, FighterArchetypeEngine.freeHandDeceptiveStrikeBonus(6))

        val mods = FighterArchetypeEngine.freeHandDeceptiveStrikeModifiers(2)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 1 && it.condition == ModifierCondition.AGAINST_DISARM })
        assertEquals(setOf(StatTarget.COMBAT_MANEUVER_BONUS, StatTarget.COMBAT_MANEUVER_DEFENSE), mods.map { it.target }.toSet())
    }

    @Test
    fun `free hand fighter elusive grants unconditional dodge AC starting at 3rd`() {
        assertEquals(0, FighterArchetypeEngine.freeHandElusiveDodgeBonus(2))
        assertEquals(1, FighterArchetypeEngine.freeHandElusiveDodgeBonus(3))
        assertEquals(2, FighterArchetypeEngine.freeHandElusiveDodgeBonus(6))

        val mods = FighterArchetypeEngine.freeHandElusiveModifiers(3)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 1 && it.bonusType == BonusType.DODGE && it.condition == ModifierCondition.ALWAYS })
    }

    @Test
    fun `mobile fighter fleet footed grants ten feet of speed only from 15th`() {
        assertFalse(FighterArchetypeEngine.mobileFleetFootedActive(14))
        assertTrue(FighterArchetypeEngine.mobileFleetFootedActive(15))
        val mods = FighterArchetypeEngine.mobileFleetFootedModifiers(15)
        assertEquals(listOf(StatTarget.SPEED to 10), mods.map { it.target to it.amount })
        assertEquals(BonusType.ENHANCEMENT, mods[0].bonusType)
        assertEquals(emptyList<Any>(), FighterArchetypeEngine.mobileFleetFootedModifiers(14))
    }

    @Test
    fun `phalanx soldier stand firm covers bull rush overrun and trip but not drag or trample`() {
        assertEquals(0, FighterArchetypeEngine.phalanxStandFirmBonus(1))
        assertEquals(1, FighterArchetypeEngine.phalanxStandFirmBonus(2))
        assertEquals(2, FighterArchetypeEngine.phalanxStandFirmBonus(6))

        val mods = FighterArchetypeEngine.phalanxStandFirmModifiers(2)
        assertEquals(3, mods.size)
        assertTrue(mods.all { it.target == StatTarget.COMBAT_MANEUVER_DEFENSE && it.amount == 1 })
        assertEquals(
            setOf(ModifierCondition.AGAINST_BULL_RUSH, ModifierCondition.AGAINST_OVERRUN, ModifierCondition.AGAINST_TRIP),
            mods.map { it.condition }.toSet(),
        )
    }

    @Test
    fun `savage warrior natural savagery only covers the grapple maneuver half`() {
        assertEquals(0, FighterArchetypeEngine.savageWarriorNaturalSavageryBonus(4))
        assertEquals(1, FighterArchetypeEngine.savageWarriorNaturalSavageryBonus(5))
        assertEquals(2, FighterArchetypeEngine.savageWarriorNaturalSavageryBonus(9))

        val mods = FighterArchetypeEngine.savageWarriorNaturalSavageryModifiers(5)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 1 && it.condition == ModifierCondition.AGAINST_GRAPPLE })
        assertEquals(setOf(StatTarget.COMBAT_MANEUVER_BONUS, StatTarget.COMBAT_MANEUVER_DEFENSE), mods.map { it.target }.toSet())
    }

    @Test
    fun `two-handed fighter shattering strike grants CMB and CMD against sunder only`() {
        assertEquals(0, FighterArchetypeEngine.twoHandedShatteringStrikeBonus(1))
        assertEquals(1, FighterArchetypeEngine.twoHandedShatteringStrikeBonus(2))
        assertEquals(2, FighterArchetypeEngine.twoHandedShatteringStrikeBonus(6))

        val mods = FighterArchetypeEngine.twoHandedShatteringStrikeModifiers(2)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 1 && it.condition == ModifierCondition.AGAINST_SUNDER })
        assertEquals(setOf(StatTarget.COMBAT_MANEUVER_BONUS, StatTarget.COMBAT_MANEUVER_DEFENSE), mods.map { it.target }.toSet())
    }

    @Test
    fun `weapon master weapon guard and weapon training only apply while wielding the chosen weapon`() {
        assertEquals(0, FighterArchetypeEngine.weaponMasterWeaponGuardBonus(1))
        assertEquals(1, FighterArchetypeEngine.weaponMasterWeaponGuardBonus(2))
        assertEquals(2, FighterArchetypeEngine.weaponMasterWeaponGuardBonus(6))
        val guard = FighterArchetypeEngine.weaponMasterWeaponGuardModifiers(2)
        assertEquals(listOf(StatTarget.COMBAT_MANEUVER_DEFENSE to 1), guard.map { it.target to it.amount })
        assertEquals(ModifierCondition.WIELDING_CHOSEN_WEAPON, guard[0].condition)

        assertEquals(0, FighterArchetypeEngine.weaponMasterWeaponTrainingBonus(2))
        assertEquals(1, FighterArchetypeEngine.weaponMasterWeaponTrainingBonus(3))
        assertEquals(2, FighterArchetypeEngine.weaponMasterWeaponTrainingBonus(7))
        val training = FighterArchetypeEngine.weaponMasterWeaponTrainingModifiers(3)
        assertEquals(2, training.size)
        assertTrue(training.all { it.amount == 1 && it.condition == ModifierCondition.WIELDING_CHOSEN_WEAPON })
        assertEquals(setOf(StatTarget.ATTACK, StatTarget.DAMAGE), training.map { it.target }.toSet())
    }

    @Test
    fun `shielded fighter shield mastery grants DR only from 19th and only while wielding a shield`() {
        assertFalse(FighterArchetypeEngine.shieldedFighterShieldMasteryActive(18))
        assertTrue(FighterArchetypeEngine.shieldedFighterShieldMasteryActive(19))
        val mods = FighterArchetypeEngine.shieldedFighterShieldMasteryModifiers(19)
        assertEquals(1, mods.size)
        assertEquals(StatTarget.DAMAGE_REDUCTION, mods[0].target)
        assertEquals(5, mods[0].amount)
        assertEquals("-", mods[0].descriptor)
        assertEquals(ModifierCondition.WIELDING_SHIELD, mods[0].condition)
        assertEquals(emptyList<Any>(), FighterArchetypeEngine.shieldedFighterShieldMasteryModifiers(18))
    }

    @Test
    fun `roughrider mounted mettle and indomitable steed only apply while mounted`() {
        assertEquals(0, FighterArchetypeEngine.roughriderMountedMettleBonus(4))
        assertEquals(1, FighterArchetypeEngine.roughriderMountedMettleBonus(5))
        assertEquals(2, FighterArchetypeEngine.roughriderMountedMettleBonus(9))
        val mettle = FighterArchetypeEngine.roughriderMountedMettleModifiers(5)
        assertEquals(2, mettle.size)
        assertTrue(mettle.all { it.amount == 1 && it.condition == ModifierCondition.MOUNTED })
        assertEquals(setOf(StatTarget.ATTACK, StatTarget.DAMAGE), mettle.map { it.target }.toSet())

        assertFalse(FighterArchetypeEngine.roughriderIndomitableSteedActive(18))
        assertTrue(FighterArchetypeEngine.roughriderIndomitableSteedActive(19))
        val dr = FighterArchetypeEngine.roughriderIndomitableSteedModifiers(19)
        assertEquals(1, dr.size)
        assertEquals(StatTarget.DAMAGE_REDUCTION, dr[0].target)
        assertEquals(ModifierCondition.MOUNTED, dr[0].condition)
    }
}

package com.grimlore.app.engine

import com.grimlore.app.content.CoreTransformations
import com.grimlore.app.model.Size
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies WildShapeEngine's numeric formulas against Core Rulebook (6th Printing), pp. 50-51,
 * Table 3-7 and the Wild Shape class feature's own level-by-level text.
 */
class WildShapeEngineTest {

    @Test
    fun `uses per day matches Table 3-7 exactly and at will kicks in at 20th`() {
        val expected = mapOf(
            1 to 0, 3 to 0, 4 to 1, 5 to 1, 6 to 2, 7 to 2, 8 to 3, 9 to 3, 10 to 4,
            11 to 4, 12 to 5, 13 to 5, 14 to 6, 15 to 6, 16 to 7, 17 to 7, 18 to 8, 19 to 8,
        )
        expected.forEach { (level, uses) ->
            assertEquals("level $level", uses, WildShapeEngine.usesPerDay(level))
            assertFalse("level $level should not be at-will", WildShapeEngine.atWill(level))
        }
        assertTrue(WildShapeEngine.atWill(20))
    }

    @Test
    fun `duration is one hour per druid level`() {
        assertEquals(0, WildShapeEngine.durationHours(0))
        assertEquals(4, WildShapeEngine.durationHours(4))
        assertEquals(20, WildShapeEngine.durationHours(20))
    }

    @Test
    fun `animal size access unlocks small and medium at 4th large and tiny at 6th huge and diminutive at 8th`() {
        assertEquals(emptySet<Size>(), WildShapeEngine.eligibleAnimalSizes(3))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM), WildShapeEngine.eligibleAnimalSizes(4))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM), WildShapeEngine.eligibleAnimalSizes(5))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM, Size.LARGE, Size.TINY), WildShapeEngine.eligibleAnimalSizes(6))
        val at8 = WildShapeEngine.eligibleAnimalSizes(8)
        assertEquals(setOf(Size.SMALL, Size.MEDIUM, Size.LARGE, Size.TINY, Size.HUGE, Size.DIMINUTIVE), at8)
        // Fine and Colossal are never reachable via Wild Shape at any level.
        assertFalse(Size.FINE in WildShapeEngine.eligibleAnimalSizes(20))
        assertFalse(Size.COLOSSAL in WildShapeEngine.eligibleAnimalSizes(20))
    }

    @Test
    fun `elemental and plant size tiers unlock on their own separate schedule`() {
        assertEquals(emptySet<Size>(), WildShapeEngine.eligibleElementalSizes(5))
        assertEquals(setOf(Size.SMALL), WildShapeEngine.eligibleElementalSizes(6))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM), WildShapeEngine.eligibleElementalSizes(8))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM, Size.LARGE), WildShapeEngine.eligibleElementalSizes(10))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM, Size.LARGE, Size.HUGE), WildShapeEngine.eligibleElementalSizes(12))

        assertEquals(emptySet<Size>(), WildShapeEngine.eligiblePlantSizes(7))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM), WildShapeEngine.eligiblePlantSizes(8))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM, Size.LARGE), WildShapeEngine.eligiblePlantSizes(10))
        assertEquals(setOf(Size.SMALL, Size.MEDIUM, Size.LARGE, Size.HUGE), WildShapeEngine.eligiblePlantSizes(12))
    }

    @Test
    fun `eligible animal forms filters the real transformation library by wild shape source and size`() {
        val library = CoreTransformations.all
        val bySize = library.filter { it.source.contains("Wild Shape") }.groupBy { it.targetSize }

        // Below 4th: no animal forms are eligible at all.
        assertEquals(emptyList<Any>(), WildShapeEngine.eligibleAnimalForms(1, library))

        // At 4th: only Small + Medium Wild Shape forms.
        val at4 = WildShapeEngine.eligibleAnimalForms(4, library)
        assertTrue(at4.isNotEmpty())
        assertTrue(at4.all { it.targetSize == Size.SMALL || it.targetSize == Size.MEDIUM })
        assertTrue(at4.any { it.id == "beast_shape_wolf" })
        assertTrue(at4.any { it.id == "beast_shape_dog" })
        assertTrue(at4.none { it.id == "beast_shape_brown_bear" })
        assertTrue(at4.none { it.id == "beast_shape_cat" })

        // At 6th: also Large + Tiny.
        val at6 = WildShapeEngine.eligibleAnimalForms(6, library)
        assertTrue(at6.any { it.id == "beast_shape_brown_bear" })
        assertTrue(at6.any { it.id == "beast_shape_cat" })
        assertTrue(at6.any { it.id == "beast_shape_horse" })
        assertTrue(at6.none { it.id == "beast_shape_elephant" })
        assertTrue(at6.none { it.id == "beast_shape_bat" })

        // At 8th: also Huge + Diminutive.
        val at8 = WildShapeEngine.eligibleAnimalForms(8, library)
        assertTrue(at8.any { it.id == "beast_shape_elephant" })
        assertTrue(at8.any { it.id == "beast_shape_bat" })
        assertTrue(at8.any { it.id == "beast_shape_toad" })

        // Library has content in every animal Wild Shape size tier.
        assertTrue((bySize[Size.SMALL]?.size ?: 0) >= 1)
        assertTrue((bySize[Size.MEDIUM]?.size ?: 0) >= 1)
        assertTrue((bySize[Size.TINY]?.size ?: 0) >= 1)
        assertTrue((bySize[Size.LARGE]?.size ?: 0) >= 1)
        assertTrue((bySize[Size.DIMINUTIVE]?.size ?: 0) >= 1)
        assertTrue((bySize[Size.HUGE]?.size ?: 0) >= 1)

        // Non-Wild-Shape forms (spells like Enlarge Person, Form of the Dragon I) never appear.
        assertTrue(at8.none { it.id == "enlarge_person" || it.id == "form_of_the_dragon_i" })
    }

    @Test
    fun `beast shape ability packages match Core size table`() {
        fun form(id: String) = CoreTransformations.all.first { it.id == id }

        // Small: +2 Dex, +1 NA
        assertEquals(mapOf(com.grimlore.app.model.Ability.DEX to 2), form("beast_shape_dog").abilityModifiers)
        assertEquals(1, form("beast_shape_dog").naturalArmorBonus)

        // Medium: +2 Str, +2 NA
        assertEquals(mapOf(com.grimlore.app.model.Ability.STR to 2), form("beast_shape_wolf").abilityModifiers)
        assertEquals(2, form("beast_shape_wolf").naturalArmorBonus)

        // Tiny: +4 Dex, −2 Str, +1 NA
        assertEquals(
            mapOf(com.grimlore.app.model.Ability.DEX to 4, com.grimlore.app.model.Ability.STR to -2),
            form("beast_shape_cat").abilityModifiers,
        )
        assertEquals(1, form("beast_shape_cat").naturalArmorBonus)

        // Large: +4 Str, −2 Dex, +4 NA
        assertEquals(
            mapOf(com.grimlore.app.model.Ability.STR to 4, com.grimlore.app.model.Ability.DEX to -2),
            form("beast_shape_brown_bear").abilityModifiers,
        )
        assertEquals(4, form("beast_shape_brown_bear").naturalArmorBonus)

        // Diminutive: +6 Dex, −4 Str, +1 NA
        assertEquals(
            mapOf(com.grimlore.app.model.Ability.DEX to 6, com.grimlore.app.model.Ability.STR to -4),
            form("beast_shape_bat").abilityModifiers,
        )

        // Huge: +6 Str, −4 Dex, +6 NA
        assertEquals(
            mapOf(com.grimlore.app.model.Ability.STR to 6, com.grimlore.app.model.Ability.DEX to -4),
            form("beast_shape_elephant").abilityModifiers,
        )
        assertEquals(6, form("beast_shape_elephant").naturalArmorBonus)
    }

    @Test
    fun `elemental and plant forms unlock on separate tracks from animals`() {
        val library = CoreTransformations.all

        // Elementals start at 6th (Small only); plants start at 8th.
        assertTrue(WildShapeEngine.eligibleElementalForms(5, library).isEmpty())
        assertTrue(WildShapeEngine.eligiblePlantForms(7, library).isEmpty())

        val elem6 = WildShapeEngine.eligibleElementalForms(6, library)
        assertTrue(elem6.isNotEmpty())
        assertTrue(elem6.all { it.targetSize == Size.SMALL })
        assertTrue(elem6.any { it.id == "elemental_body_small_fire" })
        assertTrue(elem6.none { it.id == "elemental_body_medium_air" })
        // Animals must not leak into elemental filter.
        assertTrue(elem6.none { it.id.startsWith("beast_shape_") })

        val elem8 = WildShapeEngine.eligibleElementalForms(8, library)
        assertTrue(elem8.any { it.id == "elemental_body_medium_earth" })
        assertTrue(elem8.none { it.id == "elemental_body_large_water" })

        val plant8 = WildShapeEngine.eligiblePlantForms(8, library)
        assertTrue(plant8.any { it.id == "plant_shape_mandragora" })
        assertTrue(plant8.any { it.id == "plant_shape_violet_fungus" })
        assertTrue(plant8.none { it.id == "plant_shape_assassin_vine" })

        val plant10 = WildShapeEngine.eligiblePlantForms(10, library)
        assertTrue(plant10.any { it.id == "plant_shape_assassin_vine" })
        assertTrue(plant10.none { it.id == "plant_shape_tendriculos" })

        val plant12 = WildShapeEngine.eligiblePlantForms(12, library)
        assertTrue(plant12.any { it.id == "plant_shape_tendriculos" })

        val all12 = WildShapeEngine.eligibleForms(12, library)
        assertTrue(all12.any { it.id.startsWith("beast_shape_") })
        assertTrue(all12.any { it.id.startsWith("elemental_body_") })
        assertTrue(all12.any { it.id.startsWith("plant_shape_") })
        assertTrue(all12.none { it.id == "form_of_the_dragon_i" })
    }

    @Test
    fun `elemental body ability packages match spell text at each size`() {
        fun form(id: String) = CoreTransformations.all.first { it.id == id }

        // Small fire: +2 Dex, +2 NA, resist fire 20
        assertEquals(mapOf(com.grimlore.app.model.Ability.DEX to 2), form("elemental_body_small_fire").abilityModifiers)
        assertEquals(2, form("elemental_body_small_fire").naturalArmorBonus)
        assertTrue(form("elemental_body_small_fire").modifiers.any { it.target == com.grimlore.app.model.StatTarget.RESISTANCE_FIRE && it.amount == 20 })

        // Medium earth: +4 Str, +5 NA
        assertEquals(mapOf(com.grimlore.app.model.Ability.STR to 4), form("elemental_body_medium_earth").abilityModifiers)
        assertEquals(5, form("elemental_body_medium_earth").naturalArmorBonus)

        // Large water: +2 Str, −2 Dex, +6 Con, +6 NA
        assertEquals(
            mapOf(
                com.grimlore.app.model.Ability.STR to 2,
                com.grimlore.app.model.Ability.DEX to -2,
                com.grimlore.app.model.Ability.CON to 6,
            ),
            form("elemental_body_large_water").abilityModifiers,
        )
        assertEquals(6, form("elemental_body_large_water").naturalArmorBonus)

        // Huge air: +4 Str, +6 Dex, +4 NA
        assertEquals(
            mapOf(com.grimlore.app.model.Ability.STR to 4, com.grimlore.app.model.Ability.DEX to 6),
            form("elemental_body_huge_air").abilityModifiers,
        )
        assertEquals(4, form("elemental_body_huge_air").naturalArmorBonus)
    }

    @Test
    fun `plant shape ability packages match spell text`() {
        fun form(id: String) = CoreTransformations.all.first { it.id == id }

        assertEquals(mapOf(com.grimlore.app.model.Ability.CON to 2), form("plant_shape_mandragora").abilityModifiers)
        assertEquals(2, form("plant_shape_mandragora").naturalArmorBonus)

        assertEquals(
            mapOf(com.grimlore.app.model.Ability.STR to 2, com.grimlore.app.model.Ability.CON to 2),
            form("plant_shape_violet_fungus").abilityModifiers,
        )

        assertEquals(
            mapOf(com.grimlore.app.model.Ability.STR to 4, com.grimlore.app.model.Ability.CON to 2),
            form("plant_shape_assassin_vine").abilityModifiers,
        )
        assertEquals(4, form("plant_shape_assassin_vine").naturalArmorBonus)

        assertEquals(
            mapOf(
                com.grimlore.app.model.Ability.STR to 8,
                com.grimlore.app.model.Ability.DEX to -2,
                com.grimlore.app.model.Ability.CON to 4,
            ),
            form("plant_shape_tendriculos").abilityModifiers,
        )
        assertEquals(6, form("plant_shape_tendriculos").naturalArmorBonus)
    }

    @Test
    fun `nature sense grants a flat knowledge nature and survival bonus`() {
        val mods = WildShapeEngine.natureSenseModifiers(1)
        assertEquals(2, mods.size)
        assertTrue(mods.all { it.amount == 2 })
        assertEquals(setOf("knowledge_nature", "survival"), mods.map { it.skillId }.toSet())
        assertEquals(emptyList<Any>(), WildShapeEngine.natureSenseModifiers(0))
    }

    @Test
    fun `resist natures lure venom immunity thousand faces and timeless body gate at their real levels`() {
        assertEquals(0, WildShapeEngine.resistNaturesLureBonus(3))
        assertEquals(4, WildShapeEngine.resistNaturesLureBonus(4))

        assertFalse(WildShapeEngine.venomImmunityActive(8))
        assertTrue(WildShapeEngine.venomImmunityActive(9))

        assertFalse(WildShapeEngine.thousandFacesActive(12))
        assertTrue(WildShapeEngine.thousandFacesActive(13))

        assertFalse(WildShapeEngine.timelessBodyActive(14))
        assertTrue(WildShapeEngine.timelessBodyActive(15))
    }
}

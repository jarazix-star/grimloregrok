package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CurrencyPouch
import com.grimlore.app.model.EquipmentEntry
import com.grimlore.app.model.LivePlayLayout
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LivePlayUiStateSerializationTest {
    private val json = Json { ignoreUnknownKeys = true }

    private fun character() = Character(
        id = "live-play-state",
        name = "Live Play",
        alignment = Alignment.TRUE_NEUTRAL,
        raceId = "human",
        baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        favoriteActionIds = setOf(
            "weapon:longsword::MAIN",
            "skill:perception",
            "save:WILL",
            "maneuver:cmb",
            "resource:ki_pool",
            "effect:haste",
        ),
        favoriteSpellIds = setOf("magic_missile"),
        livePlayBlockOrder = mapOf(
            LivePlayLayout.ACTIONS_PAGE to listOf(
                LivePlayLayout.ACTIONS,
                LivePlayLayout.COMBAT_RESOURCES,
                LivePlayLayout.COMBAT_STATISTICS,
            ),
        ),
        activeEffects = listOf(
            ActiveEffectEntry(
                id = "haste",
                effectId = "haste",
                active = true,
                source = "Potion",
                duration = "5 rounds",
            ),
        ),
        equipment = listOf(
            EquipmentEntry(
                itemId = "longsword",
                equipped = true,
                specialMaterialId = SpecialMaterialEngine.COLD_IRON,
                activation = "Attack action",
                chargesRemaining = 3,
                chargesMaximum = 5,
            ),
        ),
        currency = CurrencyPouch(copper = 8, silver = 7, gold = 42, platinum = 3),
        storedCurrency = mapOf(
            "bank" to CurrencyPouch(gold = 500),
            "container:bag_of_holding_i" to CurrencyPouch(platinum = 12),
        ),
    )

    @Test
    fun `favorites effect context and item tracking survive save round trip`() {
        val restored = json.decodeFromString(
            Character.serializer(),
            json.encodeToString(Character.serializer(), character()),
        )

        assertTrue("weapon:longsword::MAIN" in restored.favoriteActionIds)
        assertTrue("skill:perception" in restored.favoriteActionIds)
        assertTrue("save:WILL" in restored.favoriteActionIds)
        assertTrue("maneuver:cmb" in restored.favoriteActionIds)
        assertTrue("resource:ki_pool" in restored.favoriteActionIds)
        assertTrue("effect:haste" in restored.favoriteActionIds)
        assertTrue("magic_missile" in restored.favoriteSpellIds)
        assertEquals(LivePlayLayout.ACTIONS, LivePlayLayout.normalizedActionsOrder(restored).first())
        assertEquals("Potion", restored.activeEffects.single().source)
        assertEquals("5 rounds", restored.activeEffects.single().duration)
        assertEquals("Attack action", restored.equipment.single().activation)
        assertEquals(SpecialMaterialEngine.COLD_IRON, restored.equipment.single().specialMaterialId)
        assertEquals(3, restored.equipment.single().chargesRemaining)
        assertEquals(5, restored.equipment.single().chargesMaximum)
        assertEquals(CurrencyPouch(copper = 8, silver = 7, gold = 42, platinum = 3), restored.currency)
        assertEquals(CurrencyPouch(gold = 500), restored.storedCurrency["bank"])
        assertEquals(CurrencyPouch(platinum = 12), restored.storedCurrency["container:bag_of_holding_i"])
    }

    @Test
    fun `legacy save defaults new live play state safely`() {
        val restored = json.decodeFromString(
            Character.serializer(),
            """{"id":"legacy","name":"Legacy","alignment":"TRUE_NEUTRAL","raceId":"human","baseAbilityScores":{"values":{"STR":10,"DEX":10,"CON":10,"INT":10,"WIS":10,"CHA":10}}}""",
        )

        assertTrue(restored.favoriteActionIds.isEmpty())
        assertTrue(restored.favoriteSpellIds.isEmpty())
        assertEquals(CurrencyPouch(), restored.currency)
        assertTrue(restored.storedCurrency.isEmpty())
        assertEquals(LivePlayLayout.defaultActionsOrder, LivePlayLayout.normalizedActionsOrder(restored))
    }

    @Test
    fun `layout normalization retains known saved order and appends new blocks`() {
        val partial = character().copy(
            livePlayBlockOrder = mapOf(
                LivePlayLayout.ACTIONS_PAGE to listOf("future_unknown", LivePlayLayout.ACTIONS),
            ),
        )

        assertEquals(
            listOf(LivePlayLayout.ACTIONS, LivePlayLayout.COMBAT_STATISTICS, LivePlayLayout.COMBAT_RESOURCES),
            LivePlayLayout.normalizedActionsOrder(partial),
        )
    }
}

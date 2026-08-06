package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class PortraitTokenSerializationTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun `selected token survives save round trip`() {
        val character = Character(
            id = "portrait",
            name = "Portrait",
            portraitTokenId = "wizard",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        )
        val restored = json.decodeFromString(Character.serializer(), json.encodeToString(Character.serializer(), character))
        assertEquals("wizard", restored.portraitTokenId)
    }

    @Test
    fun `custom portrait document uri survives save round trip`() {
        val tokenId = "custom:content://com.android.providers.media.documents/document/image%3A42"
        val character = Character(
            id = "custom-portrait",
            name = "Custom Portrait",
            portraitTokenId = tokenId,
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 }),
        )
        val restored = json.decodeFromString(Character.serializer(), json.encodeToString(Character.serializer(), character))
        assertEquals(tokenId, restored.portraitTokenId)
    }

    @Test
    fun `legacy characters default to automatic token`() {
        val restored = json.decodeFromString(
            Character.serializer(),
            """{"id":"legacy","name":"Legacy","alignment":"TRUE_NEUTRAL","raceId":"human","baseAbilityScores":{"values":{"STR":10,"DEX":10,"CON":10,"INT":10,"WIS":10,"CHA":10}}}""",
        )
        assertEquals("", restored.portraitTokenId)
    }
}

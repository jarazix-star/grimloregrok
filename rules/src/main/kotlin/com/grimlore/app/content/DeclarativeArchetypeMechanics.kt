package com.grimlore.app.content

import com.grimlore.app.model.ArchetypeMechanicsDef
import kotlinx.serialization.json.Json

/** Reviewed declarations emitted from the archetype-mechanics candidate workflow. */
object DeclarativeArchetypeMechanics {
    private val json = Json { ignoreUnknownKeys = true }

    val all: List<ArchetypeMechanicsDef> by lazy {
        val stream = checkNotNull(javaClass.classLoader.getResourceAsStream("archetype_mechanics.json")) {
            "Missing archetype_mechanics.json resource"
        }
        stream.bufferedReader(Charsets.UTF_8).use { reader ->
            json.decodeFromString<List<ArchetypeMechanicsDef>>(reader.readText())
        }
    }
}

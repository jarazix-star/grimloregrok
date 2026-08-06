package com.grimlore.app.content

import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.Alignment
import java.util.zip.GZIPInputStream
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * Broad, provenance-preserving option catalog generated from PCGen's declared-OGL Pathfinder
 * datasets. These records make the complete option lists selectable; reviewed Kotlin definitions
 * are assembled after this list and therefore override matching ids with richer mechanics.
 */
object PcgenMajorOptionCatalog {
    @Serializable
    data class Catalog(
        val schemaVersion: Int,
        val source: String,
        val entries: List<Entry>,
    )

    @Serializable
    data class Entry(
        val id: String,
        val poolId: String,
        val family: String,
        val classId: String,
        val name: String,
        val description: String,
        val minimumClassLevel: Int = 1,
        val requiredOptionIds: List<String> = emptyList(),
        val requiredArchetypeIds: List<String> = emptyList(),
        val requiredRaceIds: List<String> = emptyList(),
        val allowedAlignments: List<String> = emptyList(),
        val parentOptionId: String? = null,
        val grantedClassSkillIds: List<String> = emptyList(),
        val grantedSpellsByLevel: Map<Int, String> = emptyMap(),
        val unresolvedGrantedSpellsByLevel: Map<Int, String> = emptyMap(),
        val sourceTitle: String = "",
        val sourceFile: String = "",
        val sourcePage: String = "",
        val sourceHash: String = "",
        val unresolvedPrerequisites: List<String> = emptyList(),
        val mechanicsTags: List<String> = emptyList(),
    )

    private val json = Json { ignoreUnknownKeys = true }

    val catalog: Catalog by lazy {
        val stream = checkNotNull(javaClass.classLoader.getResourceAsStream("pcgen_major_options.json.gz")) {
            "Missing generated pcgen_major_options.json.gz resource"
        }
        GZIPInputStream(stream).bufferedReader(Charsets.UTF_8).use { reader ->
            json.decodeFromString<Catalog>(reader.readText())
        }.also { require(it.schemaVersion == 1) { "Unsupported PCGen major-option schema ${it.schemaVersion}" } }
    }

    val all: List<SelectableOptionDef> by lazy { catalog.entries.map { it.toSelectableOption() } }

    val countsByFamily: Map<String, Int> by lazy { catalog.entries.groupingBy(Entry::family).eachCount() }

    private fun Entry.toSelectableOption(): SelectableOptionDef {
        val subdomainReview = ApgSubdomains.reviewed[id]
        return SelectableOptionDef(
        id = id,
        poolId = poolId,
        name = name,
        description = subdomainReview?.description ?: description,
        prerequisites = buildList {
            if (minimumClassLevel > 1) {
                add(
                    when (classId) {
                        "rogue" -> Prerequisite.AnyOf(
                            listOf(
                                Prerequisite.HasClassLevel("rogue", minimumClassLevel),
                                Prerequisite.HasClassLevel(UnchainedClasses.ROGUE_ID, minimumClassLevel),
                            ),
                        )
                        "barbarian" -> Prerequisite.AnyOf(
                            listOf(
                                Prerequisite.HasClassLevel("barbarian", minimumClassLevel),
                                Prerequisite.HasClassLevel(UnchainedClasses.BARBARIAN_ID, minimumClassLevel),
                                Prerequisite.HasClassLevel("bloodrager", minimumClassLevel),
                            ),
                        )
                        else -> Prerequisite.HasClassLevel(classId, minimumClassLevel)
                    },
                )
            }
            requiredOptionIds.forEach { add(Prerequisite.HasSelection(it)) }
            requiredArchetypeIds.forEach { add(Prerequisite.HasArchetype(it)) }
            requiredRaceIds.forEach { add(Prerequisite.HasRace(it)) }
            if (allowedAlignments.isNotEmpty()) {
                add(Prerequisite.HasAlignment(allowedAlignments.mapNotNull(::alignment).toSet()))
            }
        },
        parentOptionId = parentOptionId,
        replacesOptionId = subdomainReview?.associatedDomainId,
        grantedClassSkillIds = grantedClassSkillIds.toSet(),
        grantedSpellsByLevel = grantedSpellsByLevel + ApgSubdomains.resolvedSpellOverrides[id].orEmpty(),
    )
    }

    private fun alignment(code: String): Alignment? = when (code.uppercase()) {
        "LG" -> Alignment.LAWFUL_GOOD
        "NG" -> Alignment.NEUTRAL_GOOD
        "CG" -> Alignment.CHAOTIC_GOOD
        "LN" -> Alignment.LAWFUL_NEUTRAL
        "TN", "N" -> Alignment.TRUE_NEUTRAL
        "CN" -> Alignment.CHAOTIC_NEUTRAL
        "LE" -> Alignment.LAWFUL_EVIL
        "NE" -> Alignment.NEUTRAL_EVIL
        "CE" -> Alignment.CHAOTIC_EVIL
        else -> null
    }
}

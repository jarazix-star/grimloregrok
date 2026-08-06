package com.grimlore.app.tools

import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.MythicSpellDef
import com.grimlore.app.model.SkillDef
import com.grimlore.app.model.SpellDef
import java.nio.file.Files
import java.nio.file.Path
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/** Emits the resolved runtime spell maps used by Android for external parity auditing. */
object PcgenSpellCatalogExporter {
    @Serializable
    private data class ClassSkillSnapshot(
        val id: String,
        val name: String,
        val skillPointsPerLevel: Int,
        val classSkills: Set<String>,
    )

    @Serializable
    private data class ArchetypeSkillSnapshot(
        val id: String,
        val classId: String,
        val name: String,
        val replacesClassSkillIds: Set<String>?,
        val grantedClassSkillIds: Set<String>,
        val skillPointsPerLevelOverride: Int?,
    )

    @Serializable
    private data class Snapshot(
        val spells: List<SpellDef>,
        val mythicSpells: List<MythicSpellDef>,
        val skills: List<SkillDef>,
        val classSkills: List<ClassSkillSnapshot>,
        val archetypeSkills: List<ArchetypeSkillSnapshot>,
    )

    @JvmStatic
    fun main(args: Array<String>) {
        val output = args.firstOrNull()?.let(Path::of)
            ?: Path.of("build", "reports", "pcgen", "grimlore_spell_catalog.json")
        val rules = defaultRulesDatabase()
        require(rules.spells.isNotEmpty()) { "Resolved ordinary spell catalog is empty" }
        require(rules.mythicSpells.isNotEmpty()) { "Resolved mythic spell catalog is empty" }
        Files.createDirectories(output.toAbsolutePath().parent)
        Files.writeString(
            output,
            Json {
                prettyPrint = true
                encodeDefaults = true
            }.encodeToString(
                Snapshot(
                    spells = rules.spells.values.sortedBy { it.id },
                    mythicSpells = rules.mythicSpells.values.sortedBy { it.spellId },
                    skills = rules.skills.values.sortedBy { it.id },
                    classSkills = rules.classes.values.sortedBy { it.id }.map {
                        ClassSkillSnapshot(it.id, it.name, it.skillPointsPerLevel, it.classSkills)
                    },
                    archetypeSkills = rules.archetypes.values.sortedBy { it.id }.map {
                        ArchetypeSkillSnapshot(
                            it.id,
                            it.classId,
                            it.name,
                            it.replacesClassSkillIds,
                            it.grantedClassSkillIds,
                            it.skillPointsPerLevelOverride,
                        )
                    },
                ),
            ) + "\n",
        )
        println(
            "Exported ${rules.spells.size} ordinary spells, ${rules.mythicSpells.size} mythic spells, " +
                "${rules.skills.size} skills, ${rules.classes.size} class-skill records, and " +
                "${rules.archetypes.size} archetype-skill records to $output",
        )
    }
}

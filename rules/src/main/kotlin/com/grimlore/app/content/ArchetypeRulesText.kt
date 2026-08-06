package com.grimlore.app.content

import com.grimlore.app.model.ArchetypeRulesTextDef
import java.security.MessageDigest
import java.util.zip.GZIPInputStream
import kotlinx.serialization.json.Json

/** Loads the generated corpus once and shares it across every assembled rules database. */
object ArchetypeRulesText {
    private val json = Json { ignoreUnknownKeys = true }

    private fun sha256(text: String): String = MessageDigest.getInstance("SHA-256")
        .digest(text.toByteArray(Charsets.UTF_8))
        .joinToString("") { byte -> "%02x".format(byte) }

    private fun bloodragerRulesText(
        archetypeId: String,
        name: String,
        sourceUrl: String,
        headings: List<String>,
        rulesText: String,
    ) = ArchetypeRulesTextDef(
        archetypeId = archetypeId,
        classId = "bloodrager",
        name = name,
        sourceUrl = sourceUrl,
        headings = headings,
        rulesText = rulesText,
        authority = "Paizo",
        publisher = "Paizo Inc.",
        sourceTitle = "Pathfinder Roleplaying Game: Advanced Class Guide",
        contentHash = sha256(rulesText),
    )

    private fun spiritualistRulesText(
        archetypeId: String,
        name: String,
        sourceUrl: String,
        sourceTitle: String,
        headings: List<String>,
        rulesText: String,
    ) = ArchetypeRulesTextDef(
        archetypeId = archetypeId,
        classId = "spiritualist",
        name = name,
        sourceUrl = sourceUrl,
        headings = headings,
        rulesText = rulesText,
        authority = "Paizo",
        publisher = "Paizo Inc.",
        sourceTitle = sourceTitle,
        contentHash = sha256(rulesText),
    )

    /** Hand-authored archetypes added after the generated 1,810-record import. */
    private val supplemental = listOf(
        bloodragerRulesText(
            archetypeId = "bloodrager_primalist",
            name = "Primalist",
            sourceUrl = "https://www.d20pfsrd.com/classes/hybrid-classes/bloodrager/archetypes/paizo-bloodrager-archetypes/primalist/",
            headings = listOf("Primal Choices"),
            rulesText = "At 4th level and every 4 levels thereafter, a primalist may replace the bloodline power gained at that level with two barbarian rage powers for which the primalist qualifies. Bloodrager levels count as barbarian levels for prerequisites, and the chosen rage powers function only during bloodrage.",
        ),
        bloodragerRulesText(
            archetypeId = "bloodrager_crossblooded_rager",
            name = "Crossblooded Rager",
            sourceUrl = "https://www.d20pfsrd.com/classes/hybrid-classes/bloodrager/archetypes/paizo-bloodrager-archetypes/crossblooded-rager/",
            headings = listOf("Dual Bloodline", "Bloodline Powers", "Bloodline Feats", "Bloodline Spells"),
            rulesText = "A crossblooded rager selects two bloodlines and uses both for bloodline feat and spell choices. The archetype gains both 1st-level bloodline powers, then chooses between the two bloodlines at later power levels, with delayed access to those later powers. This replaces the ordinary single bloodline progression and imposes the archetype's reduced Will-save progression.",
        ),
        ArchetypeRulesTextDef(
            archetypeId = MindbladeSpellcasting.ARCHETYPE_ID,
            classId = "magus",
            name = "Mindblade",
            sourceUrl = "https://www.d20pfsrd.com/classes/base-classes/magus/archetypes/paizo-magus-archetypes/mindblade-magus-archetype/",
            headings = listOf("Spells", "Psychic Pool", "Psychic Access", "Dual Weapons", "Rapid Manifest", "Dual Manifest"),
            rulesText = "A mindblade replaces Magus spellcasting with Intelligence-based spontaneous psychic " +
                "casting from the Magus list, using the Bard slots and spells-known progressions. Psychic Pool " +
                "replaces arcane pool and manifests psychic weapons. Psychic Access replaces the recall, " +
                "knowledge-pool, greater-spell-combat, and greater-spell-access features. Dual Weapons, Rapid " +
                "Manifest, and Dual Manifest replace the Magus armor and improved-spell-combat features at " +
                "their published levels.",
            authority = "Paizo",
            publisher = "Paizo Inc.",
            sourceTitle = "Pathfinder Roleplaying Game: Occult Adventures",
            contentHash = sha256(
                "A mindblade replaces Magus spellcasting with Intelligence-based spontaneous psychic " +
                    "casting from the Magus list, using the Bard slots and spells-known progressions. Psychic Pool " +
                    "replaces arcane pool and manifests psychic weapons. Psychic Access replaces the recall, " +
                    "knowledge-pool, greater-spell-combat, and greater-spell-access features. Dual Weapons, Rapid " +
                    "Manifest, and Dual Manifest replace the Magus armor and improved-spell-combat features at " +
                    "their published levels.",
            ),
        ),
        spiritualistRulesText(
            archetypeId = "spiritualist_drowned_channeler",
            name = "Drowned Channeler",
            sourceUrl = "https://www.aonprd.com/ArchetypeDisplay.aspx?FixedName=Spiritualist+Drowned+Channeler",
            sourceTitle = "Aquatic Adventures",
            headings = listOf("Drowned Phantom", "Drowned Spells", "Drowned Powers"),
            rulesText = "A drowned channeler has Swim as a class skill instead of Fly. Drowned Phantom " +
                "replaces phantom, shared consciousness, etheric tether, and bonded manifestation: the " +
                "phantom gains a 30-foot swim speed in both forms and the water subtype, takes no " +
                "underwater penalty on slam attacks, and the etheric tether range is doubled underwater " +
                "and halved above water; the phantom grants no benefit while confined to the channeler's " +
                "consciousness unless she is within 25 feet of a large body of water. Drowned Spells " +
                "(2nd level, replaces bonded senses) adds control water, fluid form, hydraulic push, " +
                "hydraulic torrent, life current, pressure adaptation, ride the waves, slipstream, " +
                "stabilize pressure, unlife current, water breathing, and wave form to the spiritualist " +
                "spell list. Drowned Powers (replaces detect undead, calm spirit, see invisibility, and " +
                "call spirit) grants hydraulic push as a spell-like ability at 5th level (plus one use " +
                "at 9th, 13th, and 17th), slipstream at 7th (plus one use at 11th, 15th, and 19th), " +
                "ride the waves at 9th, and fluid form at 16th. Aquatic Adventures p.52.",
        ),
        spiritualistRulesText(
            archetypeId = "spiritualist_quintessentialist",
            name = "Quintessentialist",
            sourceUrl = "https://www.aonprd.com/ArchetypeDisplay.aspx?FixedName=Spiritualist+Quintessentialist",
            sourceTitle = "Pathfinder Campaign Setting: Distant Realms",
            headings = listOf("Unfocused Spellcasting", "Exemplar"),
            rulesText = "Unfocused Spellcasting (1st level) gives all of the quintessentialist's spells a " +
                "minimum casting time of 1 round, even if the spell would normally take less time. " +
                "Exemplar (1st level, replaces phantom) is a phantom-equivalent that uses the " +
                "quintessentialist's own ability scores when manifested, casts her spells without the " +
                "Unfocused Spellcasting penalty, manifests as a full-round action and dismisses as a " +
                "standard action, and can hold transferred equipment and feats. While the exemplar is " +
                "fully manifested, the quintessentialist takes a -2 penalty to all ability scores, " +
                "takes 1d6 points of damage each round that cannot be reduced or prevented in any way, " +
                "and cannot cast spells. Pathfinder Campaign Setting: Distant Realms p.53.",
        ),
    )

    val all: List<ArchetypeRulesTextDef> by lazy {
        val stream = checkNotNull(javaClass.classLoader.getResourceAsStream("archetype_rules.json.gz")) {
            "Missing generated archetype_rules.json.gz resource"
        }
        val imported = GZIPInputStream(stream).bufferedReader(Charsets.UTF_8).use { reader ->
            json.decodeFromString<List<ArchetypeRulesTextDef>>(reader.readText())
        }
        imported + supplemental
    }
}

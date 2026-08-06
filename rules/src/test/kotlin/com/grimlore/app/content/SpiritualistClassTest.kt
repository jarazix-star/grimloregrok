package com.grimlore.app.content

import com.grimlore.app.engine.SpiritualistArchetypeEngine
import com.grimlore.app.engine.SpiritualistEngine
import com.grimlore.app.engine.computeCharacterSheet
import com.grimlore.app.engine.computeTrackedResourceDefinitions
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ActiveEffectEntry
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CompanionState
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.PhantomManifestationForm
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SpiritualistClassTest {
    private val rules = defaultRulesDatabase()

    private fun scores(wis: Int = 16, cha: Int = 12) = AbilityScores(
        mapOf(
            Ability.STR to 10, Ability.DEX to 12, Ability.CON to 14,
            Ability.INT to 10, Ability.WIS to wis, Ability.CHA to cha,
        ),
    )

    private fun spiritualist(
        levels: Int,
        focus: String = "anger",
        abilities: AbilityScores = scores(),
        archetypeIds: Set<String> = emptySet(),
        phantomManifested: Boolean = false,
        bondedEcto: Boolean = false,
    ): Character {
        val levelsList = (1..levels).map { lvl ->
            val selections = mutableMapOf<String, Map<String, Int>>()
            if (lvl == 1 && focus.isNotEmpty() &&
                SpiritualistArchetypeEngine.PHANTOM_BLADE !in archetypeIds &&
                SpiritualistArchetypeEngine.EXCITER !in archetypeIds
            ) {
                selections[SpiritualistEmotionalFoci.FOCUS_SELECTION] = mapOf(
                    "spiritualist_focus_$focus" to 1,
                )
            }
            CharacterLevel(
                level = lvl,
                classId = "spiritualist",
                archetypeIds = if (lvl == 1) archetypeIds else emptySet(),
                selections = selections,
            )
        }
        val effects = buildList {
            if (phantomManifested) {
                add(ActiveEffectEntry(id = "pm", effectId = SpiritualistClass.PHANTOM_MANIFESTED_EFFECT, active = true))
            }
            if (bondedEcto) {
                add(ActiveEffectEntry(id = "be", effectId = SpiritualistClass.BONDED_MANIFESTATION_ECTO_EFFECT, active = true))
            }
        }
        return Character(
            id = "sp-test",
            name = "Medium",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = abilities,
            levels = levelsList,
            activeEffects = effects,
        )
    }

    @Test
    fun `spiritualist class is fully registered`() {
        val cls = rules.classes.getValue("spiritualist")
        assertEquals(8, cls.hitDie)
        assertEquals(Ability.WIS, cls.spellcastingAbility)
        assertTrue(cls.spellList.isNotEmpty())
        assertTrue(rules.classFeatures.containsKey("spiritualist_phantom"))
        assertTrue(rules.classFeatures.containsKey("spiritualist_shared_consciousness"))
        assertTrue(rules.classFeatures.containsKey("spiritualist_bonded_manifestation"))
        assertTrue(rules.effects.containsKey(SpiritualistClass.BONDED_MANIFESTATION_ECTO_EFFECT))
        assertTrue(rules.selectableOptions.values.any { it.poolId == SpiritualistEmotionalFoci.FOCUS_POOL })
        // Seven OA foci plus Remorse from Occult Origins. Four unsupported entries removed.
        assertEquals(8, SpiritualistEmotionalFoci.specs.size)
    }

    @Test
    fun `all spiritualist archetypes registered`() {
        // Includes Drowned Channeler and Quintessentialist plus sourced third-party material:
        // Envoy (Rogue Genius Games), Fiendblood/Holyblood Conjurer (Paizo Fans United), and
        // Winter-Bound (Wayfinder #17).
        assertEquals(29, SpiritualistArchetypeEngine.ALL_IDS.size)
        SpiritualistArchetypeEngine.ALL_IDS.forEach { id ->
            val arch = rules.archetypes[id]
            assertNotNull("missing archetype $id", arch)
            assertEquals("spiritualist", arch!!.classId)
        }
    }

    @Test
    fun `archetype formulas match verified source text`() {
        // Ectoplasmic Armor: +4 at 4th, +6 at 12th - no fabricated +5 step at 8th.
        val ecto4 = spiritualist(4, archetypeIds = setOf(SpiritualistArchetypeEngine.ECTOPLASMATIST))
        val mods4 = SpiritualistArchetypeEngine.resolveModifiers(ecto4, emptySet())
        assertEquals(4, mods4.first { it.target == com.grimlore.app.model.StatTarget.ARMOR_CLASS }.amount)
        val ecto12 = spiritualist(12, archetypeIds = setOf(SpiritualistArchetypeEngine.ECTOPLASMATIST))
        val mods12 = SpiritualistArchetypeEngine.resolveModifiers(ecto12, emptySet())
        assertEquals(6, mods12.first { it.target == com.grimlore.app.model.StatTarget.ARMOR_CLASS }.amount)

        // Onmyoji Spiritual Resistance starts at 1st level (not gated behind 6th) and scales.
        val onmyoji1 = spiritualist(1, archetypeIds = setOf(SpiritualistArchetypeEngine.ONMYOJI))
        assertEquals(
            2,
            SpiritualistArchetypeEngine.resolveModifiers(onmyoji1, emptySet())
                .first { it.target == com.grimlore.app.model.StatTarget.SAVE_WILL }.amount,
        )
        val onmyoji18 = spiritualist(18, archetypeIds = setOf(SpiritualistArchetypeEngine.ONMYOJI))
        assertEquals(
            5,
            SpiritualistArchetypeEngine.resolveModifiers(onmyoji18, emptySet())
                .first { it.target == com.grimlore.app.model.StatTarget.SAVE_WILL }.amount,
        )

        // Necrologist grants no skill bonus at all - the previous +2 Intimidate was fabricated.
        val necro = spiritualist(10, archetypeIds = setOf(SpiritualistArchetypeEngine.NECROLOGIST))
        assertTrue(SpiritualistArchetypeEngine.resolveModifiers(necro, emptySet()).none {
            it.target == com.grimlore.app.model.StatTarget.SKILL
        })

        // Phantom Blade's Alertness grants Perception/Sense Motive, not Initiative.
        val blade = spiritualist(1, archetypeIds = setOf(SpiritualistArchetypeEngine.PHANTOM_BLADE))
        val bladeMods = SpiritualistArchetypeEngine.resolveModifiers(blade, emptySet())
        assertTrue(bladeMods.none { it.target == com.grimlore.app.model.StatTarget.INITIATIVE })
        assertTrue(bladeMods.any { it.skillId == "perception" })
        assertTrue(bladeMods.any { it.skillId == "sense_motive" })

        // Winter-Bound: no cold resistance before 4th, +5 at 4th, +10 at 9th.
        val wb1 = spiritualist(1, archetypeIds = setOf(SpiritualistArchetypeEngine.WINTER_BOUND))
        assertTrue(SpiritualistArchetypeEngine.resolveModifiers(wb1, emptySet())
            .none { it.target == com.grimlore.app.model.StatTarget.RESISTANCE_COLD })
        val wb4 = spiritualist(4, archetypeIds = setOf(SpiritualistArchetypeEngine.WINTER_BOUND))
        assertEquals(5, SpiritualistArchetypeEngine.resolveModifiers(wb4, emptySet())
            .first { it.target == com.grimlore.app.model.StatTarget.RESISTANCE_COLD }.amount)
        val wb9 = spiritualist(9, archetypeIds = setOf(SpiritualistArchetypeEngine.WINTER_BOUND))
        assertEquals(10, SpiritualistArchetypeEngine.resolveModifiers(wb9, emptySet())
            .first { it.target == com.grimlore.app.model.StatTarget.RESISTANCE_COLD }.amount)

        val plague = spiritualist(4, archetypeIds = setOf(SpiritualistArchetypeEngine.PLAGUE_EATER))
        val inoculation = SpiritualistArchetypeEngine.resolveModifiers(plague, emptySet())
            .single { it.target == com.grimlore.app.model.StatTarget.SAVE_FORTITUDE }
        assertEquals(4, inoculation.amount)
        assertEquals(ModifierCondition.AGAINST_DISEASE, inoculation.condition)

        val envoy = spiritualist(1, archetypeIds = setOf(SpiritualistArchetypeEngine.ENVOY))
        val envoySkills = SpiritualistArchetypeEngine.resolveModifiers(envoy, emptySet())
            .filter { it.target == com.grimlore.app.model.StatTarget.SKILL }
        assertEquals(setOf("diplomacy", "intimidate"), envoySkills.mapNotNull { it.skillId }.toSet())
        assertTrue(envoySkills.all { it.amount == 3 })
    }

    @Test
    fun `archetype features unlock at their source levels`() {
        fun featureLevel(archetypeId: String, featureId: String): Int = rules.archetypes
            .getValue(archetypeId)
            .addsFeaturesByLevel
            .entries
            .single { featureId in it.value }
            .key

        val expected = mapOf(
            SpiritualistArchetypeEngine.FATED_GUIDE to mapOf(
                "spiritualist_fated_guide_thanatopic_bonded_manifestation" to 3,
                "spiritualist_fated_guide_iron_bond" to 9,
                "spiritualist_fated_guide_undeniable_bond" to 16,
            ),
            SpiritualistArchetypeEngine.GEIST_CHANNELER to mapOf(
                "spiritualist_geist_channeler_geistform_phantom" to 1,
                "spiritualist_geist_channeler_unnerving_touch" to 1,
            ),
            SpiritualistArchetypeEngine.GRIM_APOSTLE to mapOf(
                "spiritualist_grim_apostle_spiritualist_archetype_marked_for_death" to 1,
                "spiritualist_grim_apostle_spiritualist_archetype_ruthless_combatant" to 1,
            ),
            SpiritualistArchetypeEngine.SEEKER to mapOf(
                "spiritualist_seeker_of_enlightenment_echoes_of_expertise" to 1,
                "spiritualist_seeker_of_enlightenment_echoes_of_mastery" to 10,
            ),
            SpiritualistArchetypeEngine.SPIRIT_FUSE to mapOf(
                "spiritualist_spirit_fuse_spirit_burst" to 5,
                "spiritualist_spirit_fuse_spirit_ray" to 17,
            ),
            SpiritualistArchetypeEngine.TOTEM to mapOf(
                "spiritualist_totem_spiritualist_phantom_animal" to 1,
            ),
            SpiritualistArchetypeEngine.WARD to mapOf(
                "spiritualist_ward_spiritualist_ward_implement" to 1,
            ),
            SpiritualistArchetypeEngine.ZEITGEIST to mapOf(
                "spiritualist_zeitgeist_binder_settlement_avatar" to 2,
            ),
        )
        expected.forEach { (archetype, features) ->
            features.forEach { (feature, level) ->
                assertEquals("$archetype / $feature", level, featureLevel(archetype, feature))
            }
        }
    }

    @Test
    fun `newly added archetypes are fully wired`() {
        // Drowned Channeler (Aquatic Adventures p.52) and Quintessentialist (Distant Realms p.53)
        // were found missing entirely during the 2026-08-05 source-parity audit and added with
        // real feature levels/replacements. See CLAUDE_SPIRITUALIST_REMAINING_SOURCE_PACKET_2026-08-05.md.
        listOf(SpiritualistArchetypeEngine.DROWNED_CHANNELER, SpiritualistArchetypeEngine.QUINTESSENTIALIST)
            .forEach { id ->
                val arch = rules.archetypes[id]
                assertNotNull("missing archetype $id", arch)
                assertEquals("spiritualist", arch!!.classId)
                assertTrue("spiritualist_phantom" in arch.removesFeaturesEverywhere)
                assertTrue(rules.archetypeRulesText.containsKey(id))
                assertTrue(rules.archetypeRulesText.getValue(id).rulesText.isNotBlank())
            }

        val drowned = rules.archetypes.getValue(SpiritualistArchetypeEngine.DROWNED_CHANNELER)
        assertEquals(1, drowned.addsFeaturesByLevel.entries.single {
            "spiritualist_drowned_channeler_drowned_phantom" in it.value
        }.key)
        assertEquals(2, drowned.addsFeaturesByLevel.entries.single {
            "spiritualist_drowned_channeler_drowned_spells" in it.value
        }.key)
        assertEquals(5, drowned.addsFeaturesByLevel.entries.single {
            "spiritualist_drowned_channeler_drowned_powers" in it.value
        }.key)

        val quint = rules.archetypes.getValue(SpiritualistArchetypeEngine.QUINTESSENTIALIST)
        assertEquals(1, quint.addsFeaturesByLevel.entries.single {
            "spiritualist_quintessentialist_exemplar" in it.value
        }.key)

        assertTrue(SpiritualistArchetypeEngine.replacesPhantom(
            spiritualist(1, archetypeIds = setOf(SpiritualistArchetypeEngine.DROWNED_CHANNELER)),
        ))
        assertTrue(SpiritualistArchetypeEngine.replacesPhantom(
            spiritualist(1, archetypeIds = setOf(SpiritualistArchetypeEngine.QUINTESSENTIALIST)),
        ))
    }

    @Test
    fun `fractured mind uses Charisma for casting without a fabricated DC bonus`() {
        val character = spiritualist(
            levels = 10,
            abilities = scores(wis = 12, cha = 20),
            archetypeIds = setOf(SpiritualistArchetypeEngine.FRACTURED_MIND),
        )
        val sheet = computeCharacterSheet(character, rules)
        val casting = sheet.spellcastingByClass.getValue("spiritualist")
        assertEquals(Ability.CHA, casting.castingAbility)
        assertEquals(19, casting.saveDcBySpellLevel.getValue(4))
        assertTrue(SpiritualistArchetypeEngine.resolveModifiers(character, sheet.classFeatures.toSet())
            .none { it.target == com.grimlore.app.model.StatTarget.SPELL_DC })
    }

    @Test
    fun `archetype resource pools use source ability formulas and level gates`() {
        val priest = spiritualist(3, archetypeIds = setOf(SpiritualistArchetypeEngine.PRIEST_FALLEN))
        assertEquals(
            5,
            SpiritualistArchetypeEngine.resourcePools(priest, emptySet(), chaMod = 5)
                .single { it.id == "spiritualist_priest_channel" }.maximum,
        )

        val fuse4 = spiritualist(4, archetypeIds = setOf(SpiritualistArchetypeEngine.SPIRIT_FUSE))
        assertTrue(SpiritualistArchetypeEngine.resourcePools(fuse4, emptySet(), phantomChaMod = 4)
            .none { it.id.startsWith("spiritualist_spirit_") })
        val fuse17 = spiritualist(17, archetypeIds = setOf(SpiritualistArchetypeEngine.SPIRIT_FUSE))
        val pools = SpiritualistArchetypeEngine.resourcePools(fuse17, emptySet(), phantomChaMod = 4)
            .associateBy { it.id }
        assertEquals(4, pools.getValue("spiritualist_spirit_burst").maximum)
        assertEquals(7, pools.getValue("spiritualist_spirit_ray").maximum)
    }

    @Test
    fun `seeker expertise mastery actions and resources follow source progression`() {
        val confined = spiritualist(
            9,
            focus = "dedication",
            archetypeIds = setOf(SpiritualistArchetypeEngine.SEEKER),
        )
        val confinedMods = SpiritualistArchetypeEngine.resolveModifiers(confined, emptySet())
        val skillMods = confinedMods.filter { it.target == com.grimlore.app.model.StatTarget.SKILL }
        assertEquals(setOf("diplomacy", "sense_motive"), skillMods.mapNotNull { it.skillId }.toSet())
        assertTrue(skillMods.all { it.amount == 9 })
        assertEquals(
            3,
            confinedMods.count { it.condition == ModifierCondition.AGAINST_MIND_AFFECTING && it.amount == 2 },
        )

        val manifested9 = spiritualist(
            9,
            focus = "dedication",
            archetypeIds = setOf(SpiritualistArchetypeEngine.SEEKER),
            phantomManifested = true,
        )
        val manifested9Mods = SpiritualistArchetypeEngine.resolveModifiers(manifested9, emptySet())
        assertTrue(manifested9Mods.none { it.condition == ModifierCondition.AGAINST_MIND_AFFECTING })
        assertTrue(manifested9Mods.filter { it.target == com.grimlore.app.model.StatTarget.SKILL }
            .all { it.amount == 9 })

        val mastered12 = spiritualist(
            12,
            focus = "dedication",
            archetypeIds = setOf(SpiritualistArchetypeEngine.SEEKER),
            phantomManifested = true,
        )
        assertEquals(
            3,
            SpiritualistArchetypeEngine.resolveModifiers(mastered12, emptySet())
                .count { it.condition == ModifierCondition.AGAINST_MIND_AFFECTING && it.amount == 4 },
        )

        val seeker19 = spiritualist(
            19,
            focus = "dedication",
            archetypeIds = setOf(SpiritualistArchetypeEngine.SEEKER),
        )
        val sheet = computeCharacterSheet(seeker19, rules)
        val actions = sheet.classOptionActions.associateBy { it.id }
        listOf(
            "spiritualist_seeker_expertise_knowledge",
            "spiritualist_seeker_words_past",
            "spiritualist_seeker_karmic_insight",
            "spiritualist_seeker_pinpoint_influence",
            "spiritualist_seeker_echoes_mastery",
            "spiritualist_seeker_knowledge_ancestors",
        ).forEach { id -> assertTrue("missing Seeker action $id", id in actions) }
        assertEquals(null, actions.getValue("spiritualist_seeker_words_past").resourceId)
        val pools = computeTrackedResourceDefinitions(seeker19, sheet, rules).associateBy { it.id }
        assertEquals(4, pools.getValue("spiritualist_seeker_karmic_insight").maximum)
        assertEquals(1, pools.getValue("spiritualist_seeker_expertise_knowledge").maximum)
        assertEquals(1, pools.getValue("spiritualist_seeker_echoes_mastery").maximum)
        assertEquals(1, pools.getValue("spiritualist_seeker_knowledge_ancestors").maximum)
    }

    @Test
    fun `quintessentialist exemplar manifestation applies strain and correct actions`() {
        val confined = spiritualist(
            7,
            archetypeIds = setOf(SpiritualistArchetypeEngine.QUINTESSENTIALIST),
        )
        val confinedSheet = computeCharacterSheet(confined, rules)
        assertEquals(scores(), confinedSheet.abilityScores)
        assertEquals("1 round", confinedSheet.spellcastingByClass.getValue("spiritualist").minimumCastingTime)
        assertEquals(null, confinedSheet.spellcastingByClass.getValue("spiritualist").castingDisabledReason)
        val manifest = confinedSheet.classOptionActions.single {
            it.id == "spiritualist_quintessentialist_exemplar"
        }
        assertEquals("Manifest Exemplar", manifest.name)
        assertEquals("Full-round", manifest.action)
        assertTrue(confinedSheet.classOptionActions.any {
            it.id == "spiritualist_quintessentialist_unfocused_spellcasting" &&
                it.effect.contains("minimum casting time of 1 round")
        })

        val manifested = spiritualist(
            7,
            archetypeIds = setOf(SpiritualistArchetypeEngine.QUINTESSENTIALIST),
            phantomManifested = true,
        ).copy(
            spellcasting = mapOf(
                "spiritualist" to com.grimlore.app.model.SpellcastingState(
                    knownSpells = setOf("detect_magic"),
                    castsToday = listOf(
                        com.grimlore.app.model.SpellCastEntry(
                            id = "blocked-cast",
                            spellId = "detect_magic",
                        ),
                    ),
                ),
            ),
        )
        val mods = SpiritualistArchetypeEngine.resolveModifiers(manifested, emptySet())
        assertEquals(
            setOf(
                com.grimlore.app.model.StatTarget.ABILITY_STR,
                com.grimlore.app.model.StatTarget.ABILITY_DEX,
                com.grimlore.app.model.StatTarget.ABILITY_CON,
                com.grimlore.app.model.StatTarget.ABILITY_INT,
                com.grimlore.app.model.StatTarget.ABILITY_WIS,
                com.grimlore.app.model.StatTarget.ABILITY_CHA,
            ),
            mods.filter { it.amount == -2 }.map { it.target }.toSet(),
        )
        val manifestedSheet = computeCharacterSheet(manifested, rules)
        val casting = manifestedSheet.spellcastingByClass.getValue("spiritualist")
        assertEquals("1 round", casting.minimumCastingTime)
        assertTrue(casting.castingDisabledReason!!.contains("cannot cast"))
        assertFalse(casting.castsToday.single { it.entry.id == "blocked-cast" }.legal)
        Ability.entries.forEach { ability ->
            assertEquals(scores()[ability] - 2, manifestedSheet.abilityScores[ability])
        }
        val dismiss = manifestedSheet.classOptionActions.single {
            it.id == "spiritualist_quintessentialist_exemplar"
        }
        assertEquals("Dismiss Exemplar", dismiss.name)
        assertEquals("Standard", dismiss.action)
        assertEquals("1d6 to quintessentialist each round", dismiss.damage)
        assertTrue(dismiss.effect.contains("cannot cast spells"))
    }

    @Test
    fun `emotional focus powers inject`() {
        val character = spiritualist(12, focus = "anger")
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("spiritualist_focus_anger_powerful_strike"))
        assertTrue(sheet.classFeatures.contains("spiritualist_focus_anger_aura_of_fury"))
        assertTrue(sheet.classFeatures.contains("spiritualist_focus_anger_ferocious_mien"))
        assertFalse(sheet.classFeatures.contains("spiritualist_focus_anger_furious_wail"))
    }

    @Test
    fun `shared consciousness mind-affecting bonus`() {
        val confined = spiritualist(1, focus = "dedication")
        assertEquals(4, SpiritualistEngine.mindAffectingBonus(confined, setOf("spiritualist_shared_consciousness")))
        val high = spiritualist(12, focus = "dedication")
        val feats = setOf("spiritualist_shared_consciousness", "spiritualist_fused_consciousness")
        assertEquals(8, SpiritualistEngine.mindAffectingBonus(high, feats))
    }

    @Test
    fun `bonded manifestation and phantom recall pools`() {
        val character = spiritualist(10, focus = "fear")
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertEquals(13, pools.single { it.id == "spiritualist_bonded_manifestation" }.maximum)
        assertEquals(2, pools.single { it.id == "spiritualist_phantom_recall" }.maximum)
        assertEquals(1, pools.single { it.id == "spiritualist_calm_spirit" }.maximum)
        assertTrue(pools.any { it.id == "spiritualist_bonded_senses" })
    }

    @Test
    fun `dual bond doubles manifestation rounds`() {
        val character = spiritualist(17, focus = "zeal")
        val sheet = computeCharacterSheet(character, rules)
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertEquals(3 + 2 * 17, pools.single { it.id == "spiritualist_bonded_manifestation" }.maximum)
    }

    @Test
    fun `ecto bonded manifestation grants shield`() {
        val character = spiritualist(3, focus = "anger", bondedEcto = true)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue("AC was ${sheet.armorClass.normal}", sheet.armorClass.normal >= 15)
    }

    @Test
    fun `spiritual interference when phantom manifested`() {
        val character = spiritualist(4, focus = "anger", phantomManifested = true)
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.armorClass.normal >= 12)
    }

    @Test
    fun `spiritual interference gives ectoplasmic AC and all-save bonus but incorporeal only mind-affecting saves`() {
        // OA p. 76: ectoplasmic Spiritual Interference grants +2 shield AC + +2 circumstance on
        // all saves; incorporeal grants no AC bonus, only +2 circumstance vs. mind-affecting.
        // Fixed 2026-08-05 (Spiritualist/phantom audit) - the two forms were previously conflated
        // into one unconditional bonus package regardless of which form the phantom manifested in.
        val features = setOf("spiritualist_spiritual_interference")
        val character = spiritualist(4, focus = "anger", phantomManifested = true)

        val ecto = SpiritualistEngine.resolveModifiers(character, features, PhantomManifestationForm.ECTOPLASMIC)
        assertTrue(ecto.any { it.target == com.grimlore.app.model.StatTarget.ARMOR_CLASS && it.amount == 2 })
        assertTrue(ecto.none { it.target == com.grimlore.app.model.StatTarget.TOUCH_ARMOR_CLASS })
        assertTrue(ecto.any { it.target == com.grimlore.app.model.StatTarget.SAVE_FORTITUDE && it.amount == 2 })

        val incorp = SpiritualistEngine.resolveModifiers(character, features, PhantomManifestationForm.INCORPOREAL)
        assertTrue(incorp.none { it.target == com.grimlore.app.model.StatTarget.ARMOR_CLASS })
        listOf(
            com.grimlore.app.model.StatTarget.SAVE_FORTITUDE,
            com.grimlore.app.model.StatTarget.SAVE_REFLEX,
            com.grimlore.app.model.StatTarget.SAVE_WILL,
        ).forEach { save ->
            assertTrue(incorp.any {
                it.target == save && it.amount == 2 && it.condition == ModifierCondition.AGAINST_MIND_AFFECTING
            })
        }
    }

    @Test
    fun `owner sheet resolves Spiritual Interference from the linked phantom form`() {
        val owner = spiritualist(4, focus = "anger", phantomManifested = true)
        fun phantom(form: PhantomManifestationForm) = Character(
            id = "phantom-$form",
            name = "Audit Phantom",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = scores(),
            actorRole = ActorRole.PHANTOM,
            companionState = CompanionState(ownerActorId = owner.id, phantomManifestationForm = form),
        )

        val ectoplasmic = computeCharacterSheet(owner, rules, listOf(phantom(PhantomManifestationForm.ECTOPLASMIC)))
        val incorporeal = computeCharacterSheet(owner, rules, listOf(phantom(PhantomManifestationForm.INCORPOREAL)))

        assertEquals(2, ectoplasmic.armorClass.normal - incorporeal.armorClass.normal)
        assertEquals(ectoplasmic.armorClass.touch, incorporeal.armorClass.touch)
        assertTrue(ModifierCondition.AGAINST_MIND_AFFECTING in incorporeal.availableModifierContexts)
    }

    @Test
    fun `exciter archetype pools`() {
        val character = spiritualist(
            // "lust" had no Paizo/PCGen source and was removed; "jealousy" is real (OA p. 83)
            // and this test doesn't depend on focus-specific behavior.
            4, focus = "jealousy",
            archetypeIds = setOf(SpiritualistArchetypeEngine.EXCITER),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("spiritualist_exciter_rapture"))
        assertFalse(sheet.classFeatures.contains("spiritualist_phantom"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "spiritualist_exciter_rapture" })
    }

    @Test
    fun `phantom blade ectoplasmic pool`() {
        val character = spiritualist(
            5, focus = "",
            archetypeIds = setOf(SpiritualistArchetypeEngine.PHANTOM_BLADE),
        )
        val sheet = computeCharacterSheet(character, rules)
        assertTrue(sheet.classFeatures.contains("spiritualist_phantom_blade_phantom_weapon"))
        val pools = computeTrackedResourceDefinitions(character, sheet, rules)
        assertTrue(pools.any { it.id == "spiritualist_ectoplasmic_pool" })
    }

    @Test
    fun `spell list tags spiritualist`() {
        assertTrue(SpiritualistSpellList.levelsBySpellId.isNotEmpty())
        val tagged = rules.spells.values.count { "spiritualist" in it.levelsByClass }
        assertTrue("expected tagged spiritualist spells, got $tagged", tagged > 50)
    }

    @Test
    fun `table features present at key levels`() {
        val character = spiritualist(20, focus = "hatred")
        val sheet = computeCharacterSheet(character, rules)
        listOf(
            "spiritualist_etheric_tether", "spiritualist_phantom", "spiritualist_shared_consciousness",
            "spiritualist_bonded_senses", "spiritualist_bonded_manifestation",
            "spiritualist_spiritual_interference", "spiritualist_detect_undead",
            "spiritualist_phantom_recall", "spiritualist_calm_spirit",
            "spiritualist_see_invisibility", "spiritualist_fused_consciousness",
            "spiritualist_greater_spiritual_interference", "spiritualist_spiritual_bond",
            "spiritualist_call_spirit", "spiritualist_dual_bond", "spiritualist_empowered_consciousness",
        ).forEach { id ->
            assertTrue("missing $id", sheet.classFeatures.contains(id))
        }
    }

    @Test
    fun `emotional focus catalog retains OA and Occult Origins entries and removes unsupported ones`() {
        val keys = SpiritualistEmotionalFoci.specs.map { it.key }.toSet()
        assertEquals(setOf("anger", "dedication", "despair", "fear", "hatred", "jealousy", "remorse", "zeal"), keys)
        val unsupported = setOf(
            "spiritualist_focus_greed", "spiritualist_focus_lust",
            "spiritualist_focus_pride", "spiritualist_focus_whimsy",
        )
        val ids = SpiritualistEmotionalFoci.focusOptions.map { it.id }.toSet()
        assertTrue(unsupported.none { it in ids })
    }

    @Test
    fun `hatred emotional focus has the correct skills and good saves`() {
        // OA p. 82: "Acrobatics and Perception" / "Fortitude and Reflex" - previously wrong
        // (Intimidate/Survival, Fortitude/Will) until the 2026-08-05 audit follow-up.
        val hatred = SpiritualistEmotionalFoci.specs.single { it.key == "hatred" }
        assertEquals(listOf("acrobatics", "perception"), hatred.skillIds)
        assertEquals(setOf(SavingThrow.FORTITUDE, SavingThrow.REFLEX), hatred.goodSaves)
    }

    @Test
    fun `source corrected focus power identities remain stable`() {
        val expected = mapOf(
            "despair" to listOf("miserable_strike", "aura_of_despair", "despairing_shout", "inescapable_despair"),
            "fear" to listOf("horrifying_strike", "increase_fear", "frightful_attack", "shelter_allies"),
            "hatred" to listOf("hated_target", "hateful_aura", "sneak_attack", "shared_hatred"),
            "jealousy" to listOf("jealous_combatant", "resentful_aura", "retribution", "mine_to_take"),
            "remorse" to listOf("long_suffering_strike", "aura_of_regret", "keening", "utter_misery"),
            "zeal" to listOf("ruthless_combatant", "determination_aura", "steadfast_servant", "zeals_resolve"),
        )
        expected.forEach { (focusKey, powerKeys) ->
            assertEquals(powerKeys, SpiritualistEmotionalFoci.specs.single { it.key == focusKey }.powers.map { it.key })
        }
        assertEquals(3, SpiritualistEmotionalFoci.specs.single { it.key == "despair" }.powers.single { it.key == "despairing_shout" }.fixedDailyUses)
        assertEquals(3, SpiritualistEmotionalFoci.specs.single { it.key == "zeal" }.powers.single { it.key == "zeals_resolve" }.fixedDailyUses)
    }
}

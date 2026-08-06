package com.grimlore.app.engine

import com.grimlore.app.content.MythicHeroHandbookArchmagePowers
import com.grimlore.app.content.MythicSpellParityGaps
import com.grimlore.app.content.MythicSpellParityBaseSpells
import com.grimlore.app.content.UltimateEquipmentAdventuringGear
import com.grimlore.app.content.UltimateEquipmentAlchemicalItems
import com.grimlore.app.content.UltimateEquipmentAmmunition
import com.grimlore.app.content.UltimateEquipmentAnimals
import com.grimlore.app.content.UltimateEquipmentArmor
import com.grimlore.app.content.UltimateEquipmentArmorAbilities
import com.grimlore.app.content.UltimateEquipmentWeaponAbilities
import com.grimlore.app.content.UltimateEquipmentClothing
import com.grimlore.app.content.UltimateEquipmentExoticWeapons
import com.grimlore.app.content.UltimateEquipmentMartialWeapons
import com.grimlore.app.content.UltimateEquipmentSimpleWeapons
import com.grimlore.app.content.UltimateEquipmentSpecificArmorAndShields
import com.grimlore.app.content.UltimateEquipmentSpecificWeapons
import com.grimlore.app.content.UltimateEquipmentRings
import com.grimlore.app.content.UltimateEquipmentRods
import com.grimlore.app.content.UltimateEquipmentStaves
import com.grimlore.app.content.UltimateEquipmentBeltItems
import com.grimlore.app.content.UltimateEquipmentBodyItems
import com.grimlore.app.content.UltimateEquipmentChestItems
import com.grimlore.app.content.UltimateEquipmentEyesItems
import com.grimlore.app.content.UltimateEquipmentFeetItems
import com.grimlore.app.content.UltimateEquipmentHandsItems
import com.grimlore.app.content.UltimateEquipmentHeadItems
import com.grimlore.app.content.UltimateEquipmentHeadbandItems
import com.grimlore.app.content.UltimateEquipmentNeckItems
import com.grimlore.app.content.UltimateEquipmentShouldersItems
import com.grimlore.app.content.UltimateEquipmentWristsItems
import com.grimlore.app.content.UltimateEquipmentSlotlessItemsA
import com.grimlore.app.content.UltimateEquipmentSlotlessItemsB
import com.grimlore.app.content.UltimateEquipmentSlotlessItemsC
import com.grimlore.app.content.UltimateEquipmentSlotlessItemsD
import com.grimlore.app.content.UltimateEquipmentSlotlessItemsE
import com.grimlore.app.content.UltimateEquipmentArtifacts
import com.grimlore.app.content.UltimateEquipmentCursedItems
import com.grimlore.app.content.UltimateEquipmentIntelligentItems
import com.grimlore.app.content.UltimateEquipmentEntertainment
import com.grimlore.app.content.UltimateEquipmentFoodAndDrink
import com.grimlore.app.content.UltimateEquipmentToolsAndSkillKits
import com.grimlore.app.content.MythicHeroHandbookChampionPowers
import com.grimlore.app.content.MythicHeroHandbookClassFeatures
import com.grimlore.app.content.MythicHeroHandbookCurses
import com.grimlore.app.content.MythicHeroHandbookFeatsA
import com.grimlore.app.content.MythicHeroHandbookFeatsB
import com.grimlore.app.content.MythicHeroHandbookFeatsC
import com.grimlore.app.content.MythicHeroHandbookFeatsD
import com.grimlore.app.content.MythicHeroHandbookFeatsE
import com.grimlore.app.content.MythicHeroHandbookFeatsF
import com.grimlore.app.content.MythicHeroHandbookFeatsG
import com.grimlore.app.content.MythicHeroHandbookFeatsH
import com.grimlore.app.content.MythicHeroHandbookFeatsI
import com.grimlore.app.content.MythicHeroHandbookFeatsJ
import com.grimlore.app.content.MythicHeroHandbookFeatsK
import com.grimlore.app.content.MythicHeroHandbookFeatsL
import com.grimlore.app.content.MythicHeroHandbookFeatsM
import com.grimlore.app.content.MythicHeroHandbookFeatsN
import com.grimlore.app.content.MythicHeroHandbookFeatsO
import com.grimlore.app.content.MythicHeroHandbookFeatsP
import com.grimlore.app.content.MythicHeroHandbookGeniusPath
import com.grimlore.app.content.MythicHeroHandbookGuardianPowers
import com.grimlore.app.content.MythicHeroHandbookHierophantPowers
import com.grimlore.app.content.MythicHeroHandbookLivingSaintPath
import com.grimlore.app.content.MythicHeroHandbookMagicItems
import com.grimlore.app.content.MythicHeroHandbookMarshalPowers
import com.grimlore.app.content.MythicHeroHandbookStrangerPath
import com.grimlore.app.content.MythicHeroHandbookTricksterPowers
import com.grimlore.app.content.MythicHeroHandbookUniversalPowers
import com.grimlore.app.content.MythicMagicCoreSpellsApostrophe
import com.grimlore.app.content.MythicMinisCurses
import com.grimlore.app.content.MythicMinisFeatsA
import com.grimlore.app.content.MythicMinisInherentAdvancement
import com.grimlore.app.content.MythicMinisLycanthropy
import com.grimlore.app.content.MythicMinisMagicItems
import com.grimlore.app.content.MythicMinisPathPowers
import com.grimlore.app.content.MythicRggMissingCoreFeats
import com.grimlore.app.content.MythicSkills
import com.grimlore.app.content.MythicSpellCompendiumA
import com.grimlore.app.content.defaultRulesDatabase
import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.SavingThrow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DefaultRulesDatabaseTest {

    private val rules = defaultRulesDatabase()

    private fun flatScores(value: Int) = AbilityScores(Ability.entries.associateWith { value })

    @Test
    fun `default database wires in every Core Rulebook content collection`() {
        assertEquals(168, rules.classes.size) // resolved base, hybrid, occult, NPC, and prestige catalog
        assertEquals(64, rules.races.size) // 7 Core + 57 ARG (Featured/Uncommon/Standard/Advanced/Monstrous/Very Powerful)
        assertEquals(35, rules.skills.size)
        // 172 hand-authored Core + 1846 scraped (deduped by name) + 40 ARG racial + 162 Mythic
        // Adventures + 434 Mythic Character Codex (A-Z, Chapter 3 "Mythic Feats" catalog COMPLETE
        // as of 2026-08-03, later). A dozen entries authored earlier in this pull were caught and
        // removed on a later verification pass because their "Requires <Feat>" prerequisite doesn't
        // actually exist in rules.feats (e.g. "Chain Challenge", "Combat Stamina", "Draconic Magic",
        // "Tribal Scars") - always verify a batch's names against feat_names_dump.txt again right
        // before wiring it in, don't trust an earlier pass's work blindly.
        // + Mythic Hero's Handbook Ch.3 mythic feats (base-feat-gated).
        assertEquals(
            2220 + 434 + com.grimlore.app.content.WizardArcaneDiscoveries.feats.size +
                MythicHeroHandbookFeatsA.all.size + MythicHeroHandbookFeatsB.all.size +
                MythicHeroHandbookFeatsC.all.size + MythicHeroHandbookFeatsD.all.size +
                MythicHeroHandbookFeatsE.all.size + MythicHeroHandbookFeatsF.all.size +
                MythicHeroHandbookFeatsG.all.size + MythicHeroHandbookFeatsH.all.size +
                MythicHeroHandbookFeatsI.all.size + MythicHeroHandbookFeatsJ.all.size +
                MythicHeroHandbookFeatsK.all.size + MythicHeroHandbookFeatsL.all.size +
                MythicHeroHandbookFeatsM.all.size + MythicHeroHandbookFeatsN.all.size +
                MythicHeroHandbookFeatsO.all.size + MythicHeroHandbookFeatsP.all.size +
                MythicMinisFeatsA.all.size +
                MythicRggMissingCoreFeats.all.size,
            rules.feats.size,
        )
        assertTrue(rules.feats.getValue("mythic_power_attack").benefit.contains("+3 bonus on melee damage"))
        assertTrue(com.grimlore.app.model.FeatType.MYTHIC in rules.feats.getValue("mythic_power_attack").types)
        // 222 Core + Ultimate Equipment's ingestion so far (gap #5, in progress).
        assertEquals(
            222 + UltimateEquipmentAdventuringGear.all.size + UltimateEquipmentToolsAndSkillKits.all.size +
                UltimateEquipmentAnimals.all.size + UltimateEquipmentClothing.all.size +
                UltimateEquipmentEntertainment.all.size + UltimateEquipmentFoodAndDrink.all.size +
                UltimateEquipmentAlchemicalItems.all.size + UltimateEquipmentArmor.all.size +
                UltimateEquipmentSimpleWeapons.all.size + UltimateEquipmentMartialWeapons.all.size +
                UltimateEquipmentExoticWeapons.all.size + UltimateEquipmentAmmunition.all.size,
            rules.items.size,
        )
        assertEquals(2014, rules.spells.size) // includes completed Core, APG/ACG/OA, discipline, and alternate-class dependencies
        assertEquals(
            377 + MythicHeroHandbookMagicItems.all.size + MythicMinisMagicItems.all.size +
                UltimateEquipmentArmorAbilities.all.size + UltimateEquipmentWeaponAbilities.all.size +
                UltimateEquipmentSpecificArmorAndShields.all.size + UltimateEquipmentSpecificWeapons.all.size +
                UltimateEquipmentRings.all.size + UltimateEquipmentRods.all.size +
                UltimateEquipmentStaves.all.size + UltimateEquipmentBeltItems.all.size +
                UltimateEquipmentBodyItems.all.size + UltimateEquipmentChestItems.all.size +
                UltimateEquipmentEyesItems.all.size + UltimateEquipmentFeetItems.all.size +
                UltimateEquipmentHandsItems.all.size + UltimateEquipmentHeadItems.all.size +
                UltimateEquipmentHeadbandItems.all.size + UltimateEquipmentNeckItems.all.size +
                UltimateEquipmentShouldersItems.all.size + UltimateEquipmentWristsItems.all.size +
                UltimateEquipmentSlotlessItemsA.all.size + UltimateEquipmentSlotlessItemsB.all.size +
                UltimateEquipmentSlotlessItemsC.all.size + UltimateEquipmentSlotlessItemsD.all.size +
                UltimateEquipmentSlotlessItemsE.all.size + UltimateEquipmentArtifacts.all.size +
                UltimateEquipmentCursedItems.all.size + UltimateEquipmentIntelligentItems.all.size,
            rules.magicItems.size,
        )
        assertEquals(1426, rules.traits.size)
        // imported catalog plus Bloodrager supplements and Mindblade; was 1813, +2 for Drowned
        // Channeler and Quintessentialist added 2026-08-05 - see
        // CLAUDE_SPIRITUALIST_REMAINING_SOURCE_PACKET_2026-08-05.md.
        assertEquals(1815, rules.archetypes.size)
        assertEquals(17, rules.selectableOptions.values.count { it.poolId == "oracle_mystery" })
        assertEquals(173, rules.selectableOptions.values.count { it.poolId == "oracle_revelation" })
        assertEquals(6, rules.selectableOptions.values.count { it.poolId == "oracle_curse" })

        assertTrue("arcane_archer" in rules.classes)
        assertTrue(rules.classes.getValue("arcane_archer").isPrestigeClass)
        assertTrue("fireball" in rules.spells)
        assertTrue("ring_of_protection" in rules.magicItems)
        assertTrue("combat_reactionary" in rules.traits)
        assertTrue("power_attack" in rules.feats) // hand-authored Core version, not overwritten by the scrape
        assertTrue("general_aberrant_tumor" in rules.feats)
        assertEquals(
            "oracle_mystery_waves",
            rules.selectableOptions.getValue("oracle_revelation_waves_water_form").parentOptionId,
        )

        val alchemist = rules.classes.getValue("alchemist")
        assertEquals(15, alchemist.babByLevel.getValue(20)) // 3/4 BAB
        assertEquals(12, alchemist.savesByLevel.getValue(20).getValue(SavingThrow.FORTITUDE)) // good save
        assertEquals(6, alchemist.savesByLevel.getValue(20).getValue(SavingThrow.WILL)) // poor save
        assertTrue("horizon_walker" in rules.classes)
        assertTrue(rules.classes.getValue("horizon_walker").isPrestigeClass)

        val dwarf = rules.races.getValue("dwarf")
        assertEquals("cleric", dwarf.favoredClassId)
        assertTrue(dwarf.favoredClassOptions.any { it.id == "dwarf_cleric" && it.classId == "cleric" })
        val human = rules.races.getValue("human")
        assertEquals(null, human.favoredClassId) // any class counts as favored

        assertEquals(27, rules.conditions.size) // Core Rulebook Appendix 1 status conditions
        assertTrue("shaken" in rules.conditions)
        assertTrue(rules.conditions.getValue("flat_footed").flags.contains(com.grimlore.app.model.ConditionFlag.LOSES_DEX_TO_AC))

        // Real d20pfsrd class-feature/racial-trait rules text, scraped and matched against
        // the existing feature ids (see tools/class_feature_rules_sources.json), plus the
        // hand-authored Mythic Adventures base/path features added to the same lookup.
        // 1943 scraped + 10 base + 4 each of all 6 mythic paths + 5 each for the Mythic
        // Character Codex's Bound, Mystic, and Reluctant Hero paths (4 signature choices + 1
        // capstone each) + Mythic Hero's Handbook Genius (4), Living Saint (7), Stranger (4)
        // + HH Ch.6 mythic curses + the ARG Race Builder starter-set catalog (registered as
        // classFeatures purely so built custom races get real name/description display text).
        // 2026-08-05 audit follow-up: -16 (3594 -> 3578) from removing four unsupported
        // Spiritualist emotional foci x four powers. Despair (OA) and Remorse (Occult Origins)
        // were independently source-verified and retained.
        // 2026-08-05 archetype audit: +5 (3578 -> 3583) adding Drowned Channeler (3 features) and
        // Quintessentialist (2 features), real Spiritualist archetypes found missing entirely - see
        // CLAUDE_SPIRITUALIST_REMAINING_SOURCE_PACKET_2026-08-05.md.
        // 2026-08-05 Psychic reconciliation: +5 real discipline powers after replacing fabricated
        // Enlightenment, Sorrow, Ferocity, Rebirth, and Symbiosis power progressions.
        // Haunted/Faith/Rapport reconciliation adds one net feature by separating Faith's Deity
        // and Divine Energy powers (+1, 3588 -> 3589). Pageantry, Rivethun, Shadow, and Warp add
        // their 15 published discipline powers (3589 -> 3604).
        // Dragon Disciple promotion adds three previously unresolved feature ids; the other
        // promoted definitions replace imported placeholders under their stable ids (3604 -> 3607).
        assertEquals(3607, rules.classFeatures.size) // resolved imported and hand-authored feature catalog
        assertTrue(
            rules.classFeatures.getValue("fighter_bravery_1").description.contains("Will saves against fear"),
        )
        assertTrue(rules.classFeatures.getValue("aasimar_darkvision").description.contains("60"))

        // Mythic Adventures (reopened 2026-08-03): all 6 mythic paths fully authored, plus the
        // Mythic Character Codex's 3 new paths - Bound, Mystic, Reluctant Hero, plus Mythic Hero's
        // Handbook Genius, Living Saint, and Stranger (2026-08-03).
        assertEquals(12, rules.mythicPaths.size)
        // 307 from the official Mythic Adventures book + 36 from Mythic Realms' six founts
        // (2013) + 79/87/79 from the Mythic Character Codex's Bound/Mystic/Reluctant Hero paths
        // (2019) - Chapter 1 of that book is now fully authored.
        // ...+ 11 from the Codex's Chapter 6 "Mythic Marvel Path Abilities" (the only
        // player-facing content in that otherwise GM-only chapter).
        // ...+ Mythic Hero's Handbook Ch.1: expansions for 6 MA paths + universal, plus full
        // Genius / Living Saint / Stranger path ability catalogs.
        assertEquals(
            29 + 44 + 47 + 45 + 42 + 51 + 49 + 36 + 79 + 87 + 79 + 11 +
                MythicHeroHandbookArchmagePowers.all.size +
                MythicHeroHandbookChampionPowers.all.size +
                MythicHeroHandbookGuardianPowers.all.size +
                MythicHeroHandbookHierophantPowers.all.size +
                MythicHeroHandbookMarshalPowers.all.size +
                MythicHeroHandbookTricksterPowers.all.size +
                MythicHeroHandbookUniversalPowers.all.size +
                MythicHeroHandbookGeniusPath.powers.size +
                MythicHeroHandbookLivingSaintPath.powers.size +
                MythicHeroHandbookStrangerPath.powers.size +
                MythicHeroHandbookClassFeatures.all.size +
                MythicSkills.all.size +
                MythicMinisPathPowers.all.size,
            rules.mythicPowers.size,
        )
        assertTrue("genius" in rules.mythicPaths)
        assertTrue("living_saint" in rules.mythicPaths)
        assertTrue("stranger" in rules.mythicPaths)
        assertEquals(setOf("genius"), rules.mythicPowers.getValue("mythic_hh_genius_a_dizzying_intellect").restrictedToPaths)
        assertEquals(setOf("stranger"), rules.mythicPowers.getValue("mythic_hh_stranger_additional_maneuver").restrictedToPaths)
        assertTrue(rules.classFeatures.getValue("stranger_go_where_you_wish").description.contains("difficult terrain"))
        assertTrue(rules.mythicPowers.getValue("mythic_universal_mythic_spellcasting").restrictedToPaths.isEmpty())
        assertEquals(setOf("archmage"), rules.mythicPowers.getValue("mythic_archmage_channel_power").restrictedToPaths)
        assertEquals(setOf("champion"), rules.mythicPowers.getValue("mythic_champion_perfect_strike").restrictedToPaths)
        assertEquals(setOf("guardian"), rules.mythicPowers.getValue("mythic_guardian_invincible_stand").restrictedToPaths)
        assertEquals(setOf("hierophant"), rules.mythicPowers.getValue("mythic_hierophant_undying_healer").restrictedToPaths)
        assertEquals(setOf("marshal"), rules.mythicPowers.getValue("mythic_marshal_words_of_valor").restrictedToPaths)
        assertEquals(setOf("trickster"), rules.mythicPowers.getValue("mythic_trickster_steal_power").restrictedToPaths)
        // Mythic spells (Chapter 3, complete): real book text upgrading existing spells the
        // character already knows, plus 2 of the 9 "New Spells" that have their own embedded
        // "Mythic:" upgrade paragraph (Ascension, Deathless). Plus 420 Mythic Magic: Core Spells
        // (A-Z, complete): that 3rd-party book covers every Core Rulebook spell the official book
        // didn't, cross-referenced 444/444 against rules.spells. +16 apostrophe-header Core spells
        // (Owl's/Mage's/Summon Nature's Ally I-IX - already complete there). +9 on 2026-08-04:
        // summon_instrument in SZ.kt had swallowed the entire "Summon Monster (All)"/"Summon
        // Nature's Ally (All)" family-upgrade text; summon_monster_i-ix had no mythic upgrade at
        // all and were split out into their own entries (Summon Nature's Ally was already complete
        // via MythicMagicCoreSpellsApostrophe.kt, so only the Summon Monster family was missing).
        assertEquals(
            180 + 420 + MythicMagicCoreSpellsApostrophe.all.size + MythicSpellCompendiumA.all.size +
                MythicSpellParityGaps.all.size,
            rules.mythicSpells.size,
        )
        assertTrue(
            "Every mythic upgrade must have an ordinary spell definition",
            rules.mythicSpells.keys.all(rules.spells::containsKey),
        )
        assertEquals(41, MythicSpellParityBaseSpells.all.size)
        assertEquals(84, MythicSpellParityGaps.all.size)
        assertTrue(MythicSpellParityBaseSpells.all.all { it.id in rules.mythicSpells })
        assertTrue("form_of_the_dragon_iv" !in rules.spells)
        assertTrue("form_of_the_dragon_iv" !in rules.mythicSpells)
        assertTrue(rules.mythicSpells.getValue("owls_wisdom").mythicEffect.contains("Wisdom"))
        assertTrue(rules.mythicSpells.getValue("summon_natures_ally_i").mythicEffect.contains("mythic"))
        assertTrue("mythic_skill_acrobatics" in rules.mythicPowers)
        assertTrue(rules.mythicPowers.getValue("mythic_skill_acrobatics").description.contains("exploit"))
        assertTrue("permanency" in rules.mythicSpells)
        assertTrue(rules.magicItems.values.any { it.name == "Gauss Ring" })
        assertTrue("mythic_minis_legendary_inestimable_beauty" in rules.legendaryItemAbilities)
        assertTrue("legendary_power" in rules.legendaryItemAbilities)
        assertTrue("legendary_surge" in rules.legendaryItemAbilities)
        assertTrue(rules.legendaryItemAbilities.getValue("legendary_power").automatic)
        assertTrue(rules.mythicPowers.containsKey("mythic_universal_legendary_item"))
        assertTrue(rules.mythicSpells.getValue("cure_light_wounds").mythicEffect.contains("2d8"))
        assertEquals(9, rules.mythicSpells.getValue("breath_of_life").augmentedMinTier)
        assertTrue(rules.mythicSpells.getValue("wish").mythicEffect.contains("duplicate a mythic spell"))
        assertTrue(rules.mythicSpells.getValue("deathless").mythicEffect.contains("anchor"))
        assertEquals(8, rules.mythicSpells.getValue("deathless").augmentedMinTier)
        assertTrue("terraform" in rules.spells)
        assertTrue("ascension" in rules.spells)
    }

    @Test
    fun `fighter into arcane archer combines standard and overridden progressions`() {
        val character = Character(
            id = "fighter-archer",
            name = "Fighter Archer",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..5).map { CharacterLevel(level = it, classId = "fighter") } +
                (6..10).map { CharacterLevel(level = it, classId = "arcane_archer") },
        )
        val sheet = computeCharacterSheet(character, rules)

        // Fighter FULL BAB for 5 levels (5) + arcane archer FULL BAB for 5 levels (5).
        assertEquals(10, sheet.baseAttackBonus)

        // Fighter: Fort GOOD (2+5/2=4), Ref/Will POOR (5/3=1 each) at 5 levels in class.
        // Arcane Archer: exact book table at 5 levels in class is Fort 3, Ref 3, Will 2.
        assertEquals(7, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(4, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(3, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `mystic theurge stacks caster levels into both an arcane and a divine class`() {
        val character = Character(
            id = "sorc-cleric-theurge",
            name = "Sorc Cleric Theurge",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..5).map { CharacterLevel(level = it, classId = "sorcerer") } +
                (6..10).map { CharacterLevel(level = it, classId = "cleric") } +
                (11..13).map { CharacterLevel(level = it, classId = "mystic_theurge") },
        )
        val sheet = computeCharacterSheet(character, rules)

        // Sorcerer 5 + 3 stacked (arcane) = effective level 8: {0:6,1:6,2:6,3:5,4:3}.
        // Cleric 5 + 3 stacked (divine) = effective level 8: {0:4,1:4,2:3,3:3,4:2},
        // plus cleric's +1 domain slot per spell level (not cantrips): {0:4,1:5,2:4,3:4,4:3}.
        // Flat ability scores => no bonus spells from ability modifier.
        assertEquals(10, sheet.spellsPerDayByLevel.getValue(0)) // 6 + 4
        assertEquals(11, sheet.spellsPerDayByLevel.getValue(1)) // 6 + 5
        assertEquals(10, sheet.spellsPerDayByLevel.getValue(2)) // 6 + 4
        assertEquals(9, sheet.spellsPerDayByLevel.getValue(3)) // 5 + 4
        assertEquals(6, sheet.spellsPerDayByLevel.getValue(4)) // 3 + 3
        assertEquals(16, sheet.casterLevel) // (5+3) sorcerer + (5+3) cleric
    }

    @Test
    fun `loremaster stacks into whichever existing caster class the character has`() {
        val character = Character(
            id = "wizard-loremaster",
            name = "Wizard Loremaster",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..7).map { CharacterLevel(level = it, classId = "wizard") } +
                (8..10).map { CharacterLevel(level = it, classId = "loremaster") },
        )
        val sheet = computeCharacterSheet(character, rules)

        // Wizard 7 + 3 stacked (ANY -> the only caster class present) = effective level 10.
        assertEquals(10, sheet.casterLevel)
    }

    @Test
    fun `Hero Lab Testmage wizard 20 loremaster 10 retains level 20 slots at caster level 30`() {
        val startingScores = AbilityScores(
            Ability.entries.associateWith { ability ->
                when (ability) {
                    Ability.INT -> 18
                    Ability.DEX -> 14
                    else -> 10
                }
            },
        )
        fun level(level: Int, classId: String) = CharacterLevel(
            level = level,
            classId = classId,
            abilityIncrease = Ability.INT.takeIf { level % 4 == 0 },
        )
        val character = Character(
            id = "herolab-testmage",
            name = "Testmage",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = startingScores,
            fractionalBaseBonuses = true,
            levels = (1..20).map { level(it, "wizard") } +
                (21..30).map { level(it, "loremaster") },
        )

        val sheet = computeCharacterSheet(character, rules)
        val wizard = sheet.spellcastingByClass.getValue("wizard")

        assertEquals(30, sheet.characterLevel)
        assertEquals(25, sheet.abilityScores[Ability.INT])
        assertEquals(30, wizard.casterLevel)
        assertEquals(37, wizard.casterLevel + sheet.abilityScores.modifier(Ability.INT))
        assertEquals(
            mapOf(0 to 4, 1 to 6, 2 to 6, 3 to 6, 4 to 5, 5 to 5, 6 to 5, 7 to 5, 8 to 4, 9 to 4),
            wizard.slotsPerDay,
        )
        assertEquals((0..9).associateWith { 17 + it }, wizard.saveDcBySpellLevel)
        assertEquals(15, sheet.baseAttackBonus)
        assertEquals(10, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(12, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(17, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `every caster table retains its final published row beyond its maximum level`() {
        val casterClasses = rules.classes.values.filter {
            it.casterType != null && it.spellcastingAbility != null && it.spellsPerDayTable.isNotEmpty()
        }
        assertTrue(casterClasses.isNotEmpty())

        casterClasses.forEach { classDef ->
            val maximumPublishedLevel = classDef.spellsPerDayTable.keys.max()
            val overCapLevel = maximumPublishedLevel + 10
            val baseLevels = (1..overCapLevel).map {
                CharacterLevel(level = it, classId = classDef.id)
            }
            val character = Character(
                id = "over-cap-${classDef.id}",
                name = "Over-cap ${classDef.name}",
                alignment = Alignment.TRUE_NEUTRAL,
                raceId = "human",
                baseAbilityScores = flatScores(10),
                levels = baseLevels,
            )

            val casting = computeCharacterSheet(character, rules).spellcastingByClass.getValue(classDef.id)
            val expected = classDef.spellsPerDayTable.getValue(maximumPublishedLevel).mapValues { (spellLevel, slots) ->
                slots + if (classDef.id == "cleric" && spellLevel > 0) 1 else 0
            }

            assertEquals("${classDef.name} caster level", overCapLevel, casting.casterLevel)
            assertEquals("${classDef.name} slots", expected, casting.slotsPerDay)
            if (classDef.spellsPreparedTable.isNotEmpty()) {
                assertEquals(
                    "${classDef.name} preparation limits",
                    classDef.spellsPreparedTable.getValue(classDef.spellsPreparedTable.keys.max()),
                    casting.preparationLimitByLevel,
                )
            }
        }
    }

    @Test
    fun `loremaster advancement retains the final slot row for every arcane and divine caster`() {
        val eligibleCasters = rules.classes.values.filter {
            it.casterType != null &&
                it.spellsPerDayTable.isNotEmpty() &&
                it.casterTradition in setOf(CasterTradition.ARCANE, CasterTradition.DIVINE)
        }
        assertTrue(eligibleCasters.isNotEmpty())

        eligibleCasters.forEach { classDef ->
            val maximumPublishedLevel = classDef.spellsPerDayTable.keys.max()
            val character = Character(
                id = "loremaster-${classDef.id}",
                name = "${classDef.name} Loremaster",
                alignment = Alignment.TRUE_NEUTRAL,
                raceId = "human",
                baseAbilityScores = flatScores(10),
                levels = (1..maximumPublishedLevel).map {
                    CharacterLevel(level = it, classId = classDef.id)
                } + (1..10).map { offset ->
                    CharacterLevel(level = maximumPublishedLevel + offset, classId = "loremaster")
                },
            )

            val casting = computeCharacterSheet(character, rules).spellcastingByClass.getValue(classDef.id)
            val expected = classDef.spellsPerDayTable.getValue(maximumPublishedLevel).mapValues { (spellLevel, slots) ->
                slots + if (classDef.id == "cleric" && spellLevel > 0) 1 else 0
            }

            assertEquals("${classDef.name} Loremaster caster level", maximumPublishedLevel + 10, casting.casterLevel)
            assertEquals("${classDef.name} Loremaster slots", expected, casting.slotsPerDay)
        }
    }

    @Test
    fun `fighter 20 barbarian 10 preserves full BAB and multiclass saves at level 30`() {
        val character = Character(
            id = "fighter-barbarian-level-30",
            name = "Level 30 Martial",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..20).map { CharacterLevel(level = it, classId = "fighter") } +
                (21..30).map { CharacterLevel(level = it, classId = "barbarian") },
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(30, sheet.characterLevel)
        assertEquals(30, sheet.baseAttackBonus)
        assertEquals(19, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(9, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(9, sheet.savingThrows.getValue(SavingThrow.WILL))
    }

    @Test
    fun `Testwarrior fighter 20 barbarian 10 supports fractional level 30 live statistics`() {
        val startingScores = AbilityScores(
            mapOf(
                Ability.STR to 18,
                Ability.DEX to 14,
                Ability.CON to 16,
                Ability.INT to 10,
                Ability.WIS to 12,
                Ability.CHA to 10,
            ),
        )
        fun level(level: Int, classId: String) = CharacterLevel(
            level = level,
            classId = classId,
            abilityIncrease = Ability.STR.takeIf { level % 4 == 0 },
        )
        val character = Character(
            id = "fractional-fighter-barbarian-level-30",
            name = "Testwarrior",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = startingScores,
            fractionalBaseBonuses = true,
            levels = (1..20).map { level(it, "fighter") } +
                (21..30).map { level(it, "barbarian") },
        )

        val sheet = computeCharacterSheet(character, rules)

        assertEquals(25, sheet.abilityScores[Ability.STR])
        assertEquals(30, sheet.baseAttackBonus)
        assertEquals(37, sheet.combatManeuverBonus)
        assertEquals(49, sheet.combatManeuverDefense)
        assertEquals(20, sheet.savingThrows.getValue(SavingThrow.FORTITUDE))
        assertEquals(12, sheet.savingThrows.getValue(SavingThrow.REFLEX))
        assertEquals(11, sheet.savingThrows.getValue(SavingThrow.WILL))
        assertEquals(280, sheet.hitPoints)
        assertEquals(
            25,
            computeTrackedResourceDefinitions(character, sheet, rules)
                .first { it.id == "barbarian_rage" }
                .maximum,
        )
    }

    @Test
    fun `archer archetype replaces bravery and armor and weapon training with its own features`() {
        val character = Character(
            id = "archer-fighter",
            name = "Archer Fighter",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..5).map {
                CharacterLevel(level = it, classId = "fighter", archetypeIds = setOf("fighter_archer"))
            },
        )
        val sheet = computeCharacterSheet(character, rules)

        // Archer replaces bravery entirely (all tiers), so no bravery feature appears,
        // even though a plain fighter would have gained bravery 1 at 2nd level.
        assertTrue("fighter_bravery_1" !in sheet.classFeatures)
        // The class's own bonus feat (untouched by this archetype) still appears.
        assertTrue("fighter_bonus_feat" in sheet.classFeatures)
        // The archetype's own replacement features show up instead.
        assertTrue("fighter_archer_hawkeye" in sheet.classFeatures)
    }

    @Test
    fun `class prerequisite checking flags an unqualified prestige class entry`() {
        val character = Character(
            id = "unqualified-archer",
            name = "Unqualified Archer",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..2).map { CharacterLevel(level = it, classId = "arcane_archer") },
        )
        val violations = computeClassPrerequisiteViolations(character, rules)
        assertTrue(violations.any { it.classId == "arcane_archer" })
    }

    @Test
    fun `class prerequisite checking passes a qualified prestige class entry`() {
        // Arcane Archer needs BAB +6, Point-Blank Shot, Precise Shot, Weapon Focus, and
        // caster level 1 (per the book, an arcane-spell dip) - a pure fighter can't
        // qualify (no spellcasting), so this build adds a single Wizard level too.
        val character = Character(
            id = "qualified-archer",
            name = "Qualified Archer",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..6).map {
                CharacterLevel(
                    level = it,
                    classId = "fighter",
                    featChoices = when (it) {
                        1 -> listOf(com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.BONUS, "point_blank_shot"))
                        2 -> listOf(com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.BONUS, "precise_shot"))
                        4 -> listOf(
                            com.grimlore.app.model.FeatChoice(
                                com.grimlore.app.model.FeatSlotType.BONUS,
                                "weapon_focus",
                                "${com.grimlore.app.content.CORE_WEAPON_SELECTION_PREFIX}longbow",
                            ),
                        )
                        else -> emptyList()
                    },
                )
            } + CharacterLevel(level = 7, classId = "wizard") + CharacterLevel(level = 8, classId = "arcane_archer"),
        )
        val violations = computeClassPrerequisiteViolations(character, rules)
        assertTrue(violations.none { it.classId == "arcane_archer" })
    }

    @Test
    fun `numeric progressions replace the previous feature-label-only fields`() {
        val character = Character(
            id = "numeric-progressions",
            name = "Numeric Progressions",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..17).map { CharacterLevel(level = it, classId = "monk") },
        )
        // Monk 17, WIS 10 (mod 0): ki pool = 17/2 + 0 = 8.
        val monkSheet = computeCharacterSheet(character, rules)
        assertEquals(8, monkSheet.monkKiPool)

        val fighter17 = character.copy(
            id = "fighter-17",
            levels = (1..17).map { CharacterLevel(level = it, classId = "fighter") },
        )
        // Fighter 17: weapon training tiers at 5/9/13/17 -> capped at +4.
        assertEquals(4, computeCharacterSheet(fighter17, rules).fighterWeaponTrainingBonus)

        val paladin10 = character.copy(
            id = "paladin-10",
            levels = (1..10).map { CharacterLevel(level = it, classId = "paladin") },
        )
        // Paladin 10: 1 use at 1st, +1 at 4th, +1 at 7th, +1 at 10th = 4.
        assertEquals(4, computeCharacterSheet(paladin10, rules).paladinSmiteEvilUsesPerDay)

        val ranger15 = character.copy(
            id = "ranger-15",
            levels = (1..15).map { CharacterLevel(level = it, classId = "ranger") },
        )
        // Ranger 15: picks at 1st/5th/10th/15th = 4.
        assertEquals(4, computeCharacterSheet(ranger15, rules).rangerFavoredEnemyPicks)

        val rogue7 = character.copy(
            id = "rogue-7",
            levels = (1..7).map { CharacterLevel(level = it, classId = "rogue") },
        )
        // Rogue 7: sneak attack +1d6 at 1st/3rd/5th/7th = 4d6.
        assertEquals(4, computeCharacterSheet(rogue7, rules).rogueSneakAttackDice)
    }

    @Test
    fun `weapon and armor proficiency are tracked per class`() {
        val longsword = rules.items.getValue("longsword") as com.grimlore.app.model.ItemDef.Weapon
        val quarterstaff = rules.items.getValue("quarterstaff") as com.grimlore.app.model.ItemDef.Weapon
        val towerShield = rules.items.getValue("tower_shield") as com.grimlore.app.model.ItemDef.Armor
        val lightWoodenShield = rules.items.getValue("light_wooden_shield") as com.grimlore.app.model.ItemDef.Armor
        val fullPlate = rules.items.getValue("full_plate") as com.grimlore.app.model.ItemDef.Armor

        val fighter1 = Character(
            id = "fighter-proficiency",
            name = "Fighter Proficiency",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = listOf(CharacterLevel(level = 1, classId = "fighter")),
        )
        val fighterSheet = computeCharacterSheet(fighter1, rules)
        // Fighter: proficient with all martial weapons and all armor, including tower shields.
        assertTrue(isProficientWithWeapon(fighterSheet, longsword))
        assertTrue(isProficientWithArmor(fighterSheet, fullPlate))
        assertTrue(isProficientWithArmor(fighterSheet, towerShield))

        val wizard1 = fighter1.copy(
            id = "wizard-proficiency",
            levels = listOf(CharacterLevel(level = 1, classId = "wizard")),
        )
        val wizardSheet = computeCharacterSheet(wizard1, rules)
        // Wizard: proficient with a short hand-picked list (quarterstaff), not longsword or any armor.
        assertTrue(isProficientWithWeapon(wizardSheet, quarterstaff))
        assertFalse(isProficientWithWeapon(wizardSheet, longsword))
        assertFalse(isProficientWithArmor(wizardSheet, lightWoodenShield))

        val multiclass = fighter1.copy(
            id = "fighter-wizard-proficiency",
            levels = listOf(CharacterLevel(level = 1, classId = "fighter"), CharacterLevel(level = 2, classId = "wizard")),
        )
        val multiclassSheet = computeCharacterSheet(multiclass, rules)
        // Multiclass proficiency is the union of every class taken - the fighter level keeps
        // its tower shield proficiency even though wizard alone wouldn't grant it.
        assertTrue(isProficientWithWeapon(multiclassSheet, longsword))
        assertTrue(isProficientWithWeapon(multiclassSheet, quarterstaff))
        assertTrue(isProficientWithArmor(multiclassSheet, fullPlate))
        assertTrue(isProficientWithArmor(multiclassSheet, towerShield))

        val wizardOnlyTowerShield = wizard1
        assertFalse(isProficientWithArmor(computeCharacterSheet(wizardOnlyTowerShield, rules), towerShield))
    }

    @Test
    fun `cleric domain bonus adds one extra spell slot per spell level`() {
        val character = Character(
            id = "cleric-domain",
            name = "Cleric Domain",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..1).map { CharacterLevel(level = it, classId = "cleric") },
        )
        val sheet = computeCharacterSheet(character, rules)
        // Cleric 1, WIS 10 (mod 0): base {0:3,1:1} + domain (+1 at 1st, none at 0) = {0:3,1:2}.
        assertEquals(3, sheet.spellsPerDayByLevel.getValue(0))
        assertEquals(2, sheet.spellsPerDayByLevel.getValue(1))
    }

    @Test
    fun `scraped feat prerequisites are structured, not just text - unqualified case`() {
        // Acrobatic Steps (scraped General feat) needs Dex 15 and Nimble Moves.
        val character = Character(
            id = "unqualified-acrobatic-steps",
            name = "Unqualified Acrobatic Steps",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(
                        com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.BONUS, "general_acrobatic_steps"),
                    ),
                ),
            ),
        )
        val violations = computeFeatPrerequisiteViolations(character, rules)
        val violation = violations.single { it.featId == "general_acrobatic_steps" }
        assertEquals(2, violation.unmetPrerequisites.size) // missing both Dex 15 and Nimble Moves
    }

    @Test
    fun `scraped feat prerequisites are structured, not just text - qualified case`() {
        val character = Character(
            id = "qualified-acrobatic-steps",
            name = "Qualified Acrobatic Steps",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = AbilityScores(Ability.entries.associateWith { 10 } + mapOf(Ability.DEX to 16)),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(
                        com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.BONUS, "nimble_moves"),
                        com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.REGULAR, "general_acrobatic_steps"),
                    ),
                ),
            ),
        )
        val violations = computeFeatPrerequisiteViolations(character, rules)
        assertTrue(violations.none { it.featId == "general_acrobatic_steps" })
    }

    @Test
    fun `scraped prestige class prerequisites are structured from Requirements text`() {
        // Horizon Walker (scraped APG prestige class) needs Knowledge (geography) 6 ranks + Endurance.
        val unqualified = Character(
            id = "unqualified-horizon-walker",
            name = "Unqualified Horizon Walker",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = (1..2).map { CharacterLevel(level = it, classId = "horizon_walker") },
        )
        assertTrue(computeClassPrerequisiteViolations(unqualified, rules).any { it.classId == "horizon_walker" })

        val qualified = Character(
            id = "qualified-horizon-walker",
            name = "Qualified Horizon Walker",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "ranger",
                    skillRanks = mapOf("knowledge_geography" to 1),
                    featChoices = listOf(com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.REGULAR, "endurance")),
                ),
            ) + (2..6).map { CharacterLevel(level = it, classId = "ranger", skillRanks = mapOf("knowledge_geography" to 1)) } +
                CharacterLevel(level = 7, classId = "horizon_walker"),
        )
        assertTrue(computeClassPrerequisiteViolations(qualified, rules).none { it.classId == "horizon_walker" })
    }

    @Test
    fun `feat prerequisite checking works against the fully assembled database`() {
        val character = Character(
            id = "archer-feats",
            name = "Archer Feats",
            alignment = Alignment.TRUE_NEUTRAL,
            raceId = "human",
            baseAbilityScores = flatScores(10),
            levels = listOf(
                CharacterLevel(
                    level = 1,
                    classId = "fighter",
                    featChoices = listOf(
                        com.grimlore.app.model.FeatChoice(com.grimlore.app.model.FeatSlotType.BONUS, "point_blank_shot"),
                    ),
                ),
            ),
        )
        val violations = computeFeatPrerequisiteViolations(character, rules)
        assertTrue(violations.isEmpty())
    }
}

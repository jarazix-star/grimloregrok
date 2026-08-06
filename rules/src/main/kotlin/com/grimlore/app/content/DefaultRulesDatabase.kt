package com.grimlore.app.content

import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.Ability
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CasterType
import com.grimlore.app.model.ClassDef
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.WeaponProficiency

/**
 * The full Core Rulebook content set: classes, prestige classes, races, skills,
 * equipment, spells, and magic items. Also includes the full trait/drawback and
 * feat libraries pulled from d20pfsrd (traits: Combat/Faith/Magic/Social/Race/
 * Regional/Religion/Equipment/Family/Mount/Drawbacks/Campaign/3rd-party; feats:
 * General/Combat/Item Creation/Metamagic/Racial/Story/Achievement/Monster/Item
 * Mastery, deduplicated against the hand-authored Core feats by name), plus every
 * base/hybrid/occult class (APG/ACG/Occult Adventures) and every prestige class
 * beyond the Core Rulebook's 10, also scraped from d20pfsrd with per-level BAB/save
 * numbers taken directly from each class's table (never inferred from a formula),
 * plus 1,810 archetypes (Paizo + 3rd party) across all 33 base/hybrid/occult
 * classes, with feature replacements resolved against each class's own
 * classFeaturesByLevel ids where the source text allowed — this goes well beyond
 * the Core Rulebook itself, per the user's explicit direction to pull in
 * everything d20pfsrd has indexed rather than just each book's own list. Mythic
 * feats are excluded (project-wide deferred scope). No mythic content yet.
 */
private val archetypeRulesTextById = ArchetypeRulesText.all.associateBy { it.archetypeId }
private val allRaces = CoreRaces.all + ARGRaces.all

fun defaultRulesDatabase(): RulesDatabase = RulesDatabase(
    animalCompanionSpecies = AnimalCompanionSpeciesCatalog.byId,
    familiarSpecies = CoreFamiliarSpecies.byId + ImprovedFamiliarCatalog.byId,
    classes = (
        CoreClasses.all + CorePrestigeClasses.all + APGBaseClasses.all + ACGHybridClasses.all +
            OccultAdventuresClasses.all + OtherPrestigeClasses1.all + OtherPrestigeClasses2.all +
            OtherPrestigeClasses3.all + OtherPrestigeClasses4.all + OtherPrestigeClasses5.all +
            OtherPrestigeClasses6.all + listOf(GunslingerClass.classDef, MagusClass.classDef) +
            NpcClasses.all + listOf(NinjaClass.classDef) + SamuraiAntipaladinClasses.allClasses +
            UnchainedClasses.allClasses
        )
            // Full mechanical packages replace thin scraped entries (same ids).
            // Psychic/Spiritualist packages preserved; OA remaining classes added without
            // altering other clients' equipment/PCGen wiring.
            .map {
                when (it.id) {
                    "bloodrager" -> BloodragerClass.classDef
                    // ACG hybrid deep packages (selection grants + option catalogs).
                    "arcanist" -> ArcanistClass.classDef
                    "brawler" -> BrawlerClass.classDef
                    "hunter" -> HunterClass.classDef
                    "investigator" -> InvestigatorClass.classDef
                    "shaman" -> ShamanClass.classDef
                    "skald" -> SkaldClass.classDef
                    "slayer" -> SlayerClass.classDef
                    "swashbuckler" -> SwashbucklerClass.classDef
                    "warpriest" -> WarpriestClass.classDef
                    "psychic" -> PsychicClass.classDef
                    "spiritualist" -> SpiritualistClass.classDef
                    "kineticist" -> KineticistClass.classDef
                    "medium" -> MediumClass.classDef
                    "mesmerist" -> MesmeristClass.classDef
                    "occultist" -> OccultistClass.classDef
                    else -> it
                }
            }
            .map(::withVerifiedSpellcasting)
            .map(::withVerifiedProficiencies)
            .associateBy { it.id },
    archetypes = (
        CoreArchetypes1.all + CoreArchetypes2.all + CoreArchetypes3.all + CoreArchetypes4.all +
            CoreArchetypes5.all + CoreArchetypes6.all + CoreArchetypes7.all + CoreArchetypes8.all +
            CoreArchetypes9.all + CoreArchetypes10.all +
            ApgArchetypes1.all + ApgArchetypes2.all + ApgArchetypes3.all + ApgArchetypes4.all +
            AcgArchetypes1.all + AcgArchetypes2.all + AcgArchetypes3.all + AcgArchetypes4.all +
            OccultArchetypes1.all + OccultArchetypes2.all + BloodragerArchetypes.additionalArchetypes +
            MindbladeSpellcasting.archetype
        ).map(PsychicDetectiveSpellcasting::applyTo).map { archetype ->
            // Class-skill grants were never parsed out of the original scrape (see
            // ArchetypeSkillDerivation.kt); recover them from the retained rules text instead of
            // leaving every archetype's grantedClassSkillIds empty.
            if (archetype.grantedClassSkillIds.isNotEmpty()) return@map archetype
            val rulesText = archetypeRulesTextById[archetype.id]?.rulesText ?: return@map archetype
            val derived = deriveArchetypeClassSkills(rulesText, CoreSkills.all)
            if (derived.isEmpty()) archetype else archetype.copy(grantedClassSkillIds = derived)
        }.map(PcgenArchetypeSkillParity::apply).associateBy { it.id },
    classFeatures = (
        ClassFeatureRules.all + MythicBaseFeatures.all + MythicPathFeatures.all +
            MythicCodexBoundPath.features + MythicCodexMysticPath.features +
            MythicCodexReluctantHeroPath.features +
            MythicHeroHandbookGeniusPath.features + MythicHeroHandbookLivingSaintPath.features +
            MythicHeroHandbookStrangerPath.features + MythicHeroHandbookCurses.all + MythicMinisCurses.all +
            MythicMinisInherentAdvancement.all + MythicMinisLycanthropy.all + ARGRaceBuilder.classFeatures +
            CoreWizardChoices.features + SorcererBloodlines.features + CoreLoremasterSecrets.features + CorePrestigeFeatures.all + ArcanistExploits.features + GunslingerClass.features +
            MagusClass.features + AlchemistDiscoveries.features + NpcClasses.features + NinjaClass.features +
            SamuraiAntipaladinClasses.features + UnchainedClasses.features +
            MindbladeSpellcasting.features +
            // Occult archetype L1 texts first; hand deep packages (Psychic/Spiritualist archetypes
            // inside *Class.features) override on id collision because associateBy keeps last.
            OccultArchetypeFeatures.features +
            // Hybrid L1 table-feature gaps (brawler TWF ranks, skald songs, investigator poison immunity).
            HybridClassFeatures.features +
            BloodragerClass.features + PsychicClass.features + SpiritualistClass.features +
            KineticistClass.features + MediumClass.features + MesmeristClass.features + OccultistClass.features
        ).associateBy { it.id },
    feats = (
        CoreFeats.all + WizardArcaneDiscoveries.feats + GeneralFeats.all + CombatFeats.all + ItemCreationFeats.all +
            MetamagicFeats.all + RacialFeats.all + StoryFeats.all + AchievementFeats.all +
            MonsterFeats.all + ItemMasteryFeats.all + ARGRacialFeats.all + MythicFeats.all +
            MythicCodexFeatsAB.all + MythicCodexFeatsAB2.all + MythicCodexFeatsC.all +
            MythicCodexFeatsD.all + MythicCodexFeatsE.all + MythicCodexFeatsF.all +
            MythicCodexFeatsGL.all + MythicCodexFeatsMP.all + MythicCodexFeatsPR.all +
            MythicCodexFeatsS.all + MythicCodexFeatsTZ.all +
            MythicHeroHandbookFeatsA.all + MythicHeroHandbookFeatsB.all +
            MythicHeroHandbookFeatsC.all + MythicHeroHandbookFeatsD.all +
            MythicHeroHandbookFeatsE.all + MythicHeroHandbookFeatsF.all +
            MythicHeroHandbookFeatsG.all + MythicHeroHandbookFeatsH.all +
            MythicHeroHandbookFeatsI.all + MythicHeroHandbookFeatsJ.all +
            MythicHeroHandbookFeatsK.all + MythicHeroHandbookFeatsL.all +
            MythicHeroHandbookFeatsM.all + MythicHeroHandbookFeatsN.all +
            MythicHeroHandbookFeatsO.all + MythicHeroHandbookFeatsP.all +
            MythicMinisFeatsA.all + MythicRggMissingCoreFeats.all
        ).map(::withMetamagicMechanics).map(::withCombatFeatClassification).map { feat ->
            // The one-time scraper left ~427 feats' "Prerequisite: ..." text unparsed (see
            // FeatPrerequisiteDerivation.kt); recover the race/alignment checks it can safely
            // read out of that text rather than leaving those feats with zero structured checks.
            if (feat.prerequisites.isNotEmpty()) return@map feat
            val derived = deriveAdditionalFeatPrerequisites(feat.benefit, allRaces)
            if (derived.isEmpty()) feat else feat.copy(prerequisites = derived)
        }.associateBy { it.id },
    spells = AdeptSpellList.applyTo(
        WitchSpellList.applyTo(
            ApgSpontaneousSpellLists.applyTo(
            OccultBaseSpellLists.applyTo(
                OccultSpellLists.applyTo(
                    HybridSpellLists.applyTo(
                    AntipaladinSpellList.applyTo(
                        ShamanSpellList.applyTo(
                            MagusSpellList.applyTo(
                                BardPaladinSpellLists.applyTo(
                                    NatureSpellLists.applyTo(
                                        ClericSpellList.applyTo(
                                            ArcaneSpellLists.applyTo(
                                                SpiritualistSpellList.applyTo(
                                                    PsychicSpellList.applyTo(
                                                        BloodragerSpellList.applyTo(
                                                            // Parent lists first so HybridSpellLists can inherit them.
                                                            AlchemistSpellList.applyTo(
                                                                (CoreSpells.all + APGMysterySpells.all + MythicNewSpells.spells +
                                                                    MythicSpellParityBaseSpells.all +
                                                                    ApgSpontaneousMissingSpells.all +
                                                                    WitchMissingSpells.all +
                                                                    ArcaneMissingSpells.all +
                                                                    ClericMissingSpells.all +
                                                                    NatureMissingSpells.all +
                                                                    BardPaladinMissingSpells.all +
                                                                    MagusMissingSpells.all +
                                                                    AlchemistMissingSpells.all +
                                                                    BloodragerMissingSpells.all +
                                                                    ShamanMissingSpells.all +
                                                                    AntipaladinMissingSpells.all +
                                                                    OccultBaseMissingSpells.all).associateBy { it.id },
                                                            ),
                                                        ),
                                                    ),
                                                ),
                                            ),
                                        ),
                                    ),
                                ),
                            ),
                        ),
                    ),
                    ),
                ),
            ),
            ),
        ),
    ),
    races = allRaces.map { race ->
        race.copy(favoredClassOptions = FavoredClassOptions.byRace[race.id].orEmpty())
    }.associateBy { it.id },
    skills = CoreSkills.all.associateBy { it.id },
    items = (
        CoreItems.all + UltimateEquipmentAdventuringGear.all + UltimateEquipmentToolsAndSkillKits.all +
            UltimateEquipmentAnimals.all + UltimateEquipmentClothing.all + UltimateEquipmentEntertainment.all +
            UltimateEquipmentFoodAndDrink.all + UltimateEquipmentAlchemicalItems.all + UltimateEquipmentArmor.all +
            UltimateEquipmentSimpleWeapons.all + UltimateEquipmentMartialWeapons.all + UltimateEquipmentExoticWeapons.all +
            UltimateEquipmentAmmunition.all
        ).associateBy { it.id },
    mythicPaths = (
        MythicPaths.all + listOf(
            MythicCodexBoundPath.pathDef, MythicCodexMysticPath.pathDef, MythicCodexReluctantHeroPath.pathDef,
            MythicHeroHandbookGeniusPath.pathDef, MythicHeroHandbookLivingSaintPath.pathDef,
            MythicHeroHandbookStrangerPath.pathDef,
        )
        ).associateBy { it.id },
    mythicPowers = (
        MythicUniversalPowers.all + MythicArchmagePowers.all +
            MythicChampionPowers.all + MythicGuardianPowers.all +
            MythicHierophantPowers.all + MythicMarshalPowers.all +
            MythicTricksterPowers.all + MythicRealmsFountPowers.all +
            MythicCodexBoundPath.powers + MythicCodexMysticPath.powers + MythicCodexReluctantHeroPath.powers +
            MythicCodexMarvelPowers.all +
            MythicHeroHandbookArchmagePowers.all + MythicHeroHandbookChampionPowers.all +
            MythicHeroHandbookGuardianPowers.all + MythicHeroHandbookHierophantPowers.all +
            MythicHeroHandbookMarshalPowers.all + MythicHeroHandbookTricksterPowers.all +
            MythicHeroHandbookUniversalPowers.all +
            MythicHeroHandbookGeniusPath.powers + MythicHeroHandbookLivingSaintPath.powers +
            MythicHeroHandbookStrangerPath.powers + MythicHeroHandbookClassFeatures.all + MythicSkills.all + MythicMinisPathPowers.all
        ).associateBy { it.id },
    // Legendary item abilities are a separate pick pool (not path abilities). Minis extras live here.
    legendaryItemAbilities = MythicLegendaryItemAbilities.all.associateBy { it.id },
    magicItems = (
        CoreMagicItems.all + MythicHeroHandbookMagicItems.all + MythicMinisMagicItems.all +
            UltimateEquipmentArmorAbilities.all + UltimateEquipmentWeaponAbilities.all +
            UltimateEquipmentSpecificArmorAndShields.all + UltimateEquipmentSpecificWeapons.all +
            UltimateEquipmentRings.all + UltimateEquipmentRods.all + UltimateEquipmentStaves.all +
            UltimateEquipmentBeltItems.all + UltimateEquipmentBodyItems.all +
            UltimateEquipmentChestItems.all + UltimateEquipmentEyesItems.all +
            UltimateEquipmentFeetItems.all + UltimateEquipmentHandsItems.all +
            UltimateEquipmentHeadItems.all + UltimateEquipmentHeadbandItems.all +
            UltimateEquipmentNeckItems.all + UltimateEquipmentShouldersItems.all +
            UltimateEquipmentWristsItems.all + UltimateEquipmentSlotlessItemsA.all +
            UltimateEquipmentSlotlessItemsB.all + UltimateEquipmentSlotlessItemsC.all +
            UltimateEquipmentSlotlessItemsD.all + UltimateEquipmentSlotlessItemsE.all +
            UltimateEquipmentArtifacts.all + UltimateEquipmentCursedItems.all +
            UltimateEquipmentIntelligentItems.all
        ).associateBy { it.id },
    traits = (
        CombatTraits.all + FaithTraits.all + MagicTraits.all + SocialTraits.all +
            RaceTraits.all + RegionalTraits.all + ReligionTraits.all + EquipmentTraits.all +
            FamilyTraits.all + MountTraits.all + Drawbacks.all + CampaignTraits.all +
            ThirdPartyTraits.all
        ).associateBy { it.id },
    effects = (CoreEffects.all + GunslingerClass.effects + MagusClass.effects + AlchemistDiscoveries.effects + NinjaClass.effects +
        SamuraiAntipaladinClasses.effects + UnchainedClasses.effects + BloodragerClass.effects + PsychicClass.effects +
        SpiritualistClass.effects + WizardArcaneSchools.effects)
        .associateBy { it.id },
    conditions = CoreConditions.all.associateBy { it.id },
    selectableOptions = (
        PcgenMajorOptionCatalog.all +
            WeaponTrainingGroups.all + RangerFavoredEnemies.all + RangerFavoredTerrains.all +
            RangerCombatStyles.all + CoreRagePowers.all + ArcanistExploits.all +
            WizardArcaneDiscoveries.arcaneBuilderCategories + CoreDomains.all + WitchHexes.all +
            RogueTalents.all + AlchemistDiscoveries.all + OracleOptions.all + FighterAdvancedTraining.all
            + CoreFeatSelections.spellSchools + CoreFeatSelections.skills + CoreWizardChoices.all + CoreLoremasterSecrets.all
            + GunslingerClass.gunTrainingOptions + MagusClass.arcanaOptions +
            NinjaClass.trickOptions + NinjaClass.masterTrickOptions +
            SamuraiAntipaladinClasses.orderOptions + SamuraiAntipaladinClasses.weaponExpertiseOptions +
            SamuraiAntipaladinClasses.crueltyOptions + UnchainedClasses.allSelectableOptions +
            BloodragerBloodlines.allSelectableOptions + BloodragerClass.selectableOptions +
            PsychicClass.selectableOptions + SpiritualistClass.selectableOptions +
            KineticistClass.selectableOptions + MediumClass.selectableOptions +
            MesmeristClass.selectableOptions + OccultistClass.selectableOptions +
            MindbladeSpellcasting.psychicAccessOptions +
            HybridOptionCatalogs.all +
            InquisitorOptions.all +
            WitchPatrons.all +
            CavalierOrders.all +
            SorcererBloodlines.all +
            BardPerformances.all +
            WizardArcaneSchools.all +
            PaladinMercies.mercies +
            CoreCompanionChoices.all
        ).associateBy { it.id },
    archetypeRulesText = archetypeRulesTextById,
    archetypeMechanics = DeclarativeArchetypeMechanics.all.associateBy { it.archetypeId },
    raceBuilderTraits = ARGRaceBuilder.all.associateBy { it.id },
    creatureTemplates = CoreCreatureTemplates.all.associateBy { it.id },
    transformations = CoreTransformations.all.associateBy { it.id },
    mythicSpells = (
        MythicSpells.all + MythicSpells2.all + MythicNewSpells.mythic +
            MythicMagicCoreSpellsAB.all + MythicMagicCoreSpellsCD.all +
                MythicMagicCoreSpellsEH.all + MythicMagicCoreSpellsIL.all +
                MythicMagicCoreSpellsMN.all + MythicMagicCoreSpellsOR.all +
                MythicMagicCoreSpellsSZ.all + MythicMagicCoreSpellsApostrophe.all + MythicSpellCompendiumA.all
                + MythicSpellParityGaps.all
        ).associateBy { it.spellId },
).let(::withParameterizedCoreAndMythicFeats)

/**
 * Imported mythic feat records retained their "Requires X" text but historically discarded the
 * executable prerequisite link. Resolve the exact non-mythic names after the complete feat map
 * exists, and attach the school chooser needed by the Spell Focus family.
 */
private fun withParameterizedCoreAndMythicFeats(rules: RulesDatabase): RulesDatabase {
    val nonMythicByName = rules.feats.values
        .filterNot { FeatType.MYTHIC in it.types }
        .groupBy { it.name.trim().lowercase() }
    val mythicByBaseName = rules.feats.values
        .filter { FeatType.MYTHIC in it.types }
        .groupBy { it.name.trim().lowercase().removeSuffix(" (mythic)") }
    val feats = rules.feats.mapValues { (_, feat) ->
        var updated = when (feat.id) {
            "spell_focus", "greater_spell_focus", "mythic_spell_focus" ->
                feat.copy(selectionPoolId = SPELL_SCHOOL_SELECTION_POOL, stacks = true)
            "skill_focus", "mythic_skill_focus" ->
                feat.copy(selectionPoolId = SKILL_FOCUS_SELECTION_POOL, stacks = true)
            "weapon_focus", "greater_weapon_focus", "weapon_specialization",
            "greater_weapon_specialization", "improved_critical",
            "martial_weapon_proficiency", "exotic_weapon_proficiency",
            "mythic_weapon_focus", "mythic_weapon_specialization" ->
                feat.copy(selectionPoolId = CORE_WEAPON_SELECTION_POOL, stacks = true)
            "general_extra_rage_power" ->
                feat.copy(selectionPoolId = CORE_RAGE_POWER_POOL, stacks = true)
            "general_extra_arcanist_exploit" ->
                feat.copy(selectionPoolId = ARCANIST_EXPLOIT_POOL, stacks = true)
            else -> feat
        }
        if (updated.benefit.startsWith("Requires ", ignoreCase = true)) {
            val rawRequirementText = updated.benefit
                .substringAfter("Requires ")
                .substringBefore('.')
                .trim()
                .lowercase()
            val requirementText = rawRequirementText
                .replace(PARENTHETICAL_REQUIREMENT, "")
                .trim()
            val matches = nonMythicByName.entries
                .asSequence()
                .filter { (name, feats) ->
                    feats.size == 1 && requirementText.containsWholeRequirementName(name)
                }
                .map { it.value.single() }
                .distinctBy { it.id }
                .toList()
            val recovered = buildList<Prerequisite> {
                if (matches.isNotEmpty()) addAll(if (" or " in requirementText) {
                    listOf(Prerequisite.AnyOf(matches.map { Prerequisite.HasFeat(it.id) }))
                } else {
                    matches.map { Prerequisite.HasFeat(it.id) }
                })
                mythicByBaseName.forEach { (baseName, feats) ->
                    if (feats.size == 1 && rawRequirementText.containsWholeRequirementName("$baseName (mythic)")) {
                        add(Prerequisite.HasFeat(feats.single().id))
                    }
                }
                MYTHIC_TIER_REQUIREMENT.find(rawRequirementText)
                    ?.groupValues?.get(1)?.toIntOrNull()
                    ?.let { add(Prerequisite.HasMythicTier(it)) }
                val abilityByAbbreviation = mapOf(
                    "str" to Ability.STR, "dex" to Ability.DEX, "con" to Ability.CON,
                    "int" to Ability.INT, "wis" to Ability.WIS, "cha" to Ability.CHA,
                )
                ABILITY_SCORE_REQUIREMENT.findAll(rawRequirementText)
                    .forEach { match ->
                        add(Prerequisite.MinAbilityScore(
                            abilityByAbbreviation.getValue(match.groupValues[1].lowercase()),
                            match.groupValues[2].toInt(),
                        ))
                    }
            }.distinct()
            val missing = recovered.filterNot { prerequisite -> prerequisite in updated.prerequisites }
            if (missing.isNotEmpty()) {
                updated = updated.copy(prerequisites = missing + updated.prerequisites)
            }
        }
        updated
    }
    return rules.copy(
        feats = feats,
        selectableOptions = rules.selectableOptions + CoreFeatSelections.weapons.associateBy { it.id },
    )
}

private val PARENTHETICAL_REQUIREMENT = Regex("\\([^)]*\\)")
private val MYTHIC_TIER_REQUIREMENT = Regex("(\\d+)(?:st|nd|rd|th) mythic tier")
private val ABILITY_SCORE_REQUIREMENT = Regex("(?i)\\b(str|dex|con|int|wis|cha) (\\d+)\\b")

/**
 * Matches the same ASCII word boundaries previously expressed by a freshly compiled Regex for
 * every feat pair. The direct scan avoids millions of Pattern/Matcher allocations while the
 * complete rules database is initialized on Android's main thread.
 */
private fun String.containsWholeRequirementName(name: String): Boolean {
    var start = indexOf(name)
    while (start >= 0) {
        val end = start + name.length
        val hasLeftBoundary = start == 0 || !this[start - 1].isAsciiLetterOrDigit()
        val hasRightBoundary = end == length || !this[end].isAsciiLetterOrDigit()
        if (hasLeftBoundary && hasRightBoundary) return true
        start = indexOf(name, startIndex = start + 1)
    }
    return false
}

private fun Char.isAsciiLetterOrDigit(): Boolean = this in 'a'..'z' || this in '0'..'9'

/**
 * The d20pfsrd scraper rotated spell-level headers and mis-tagged some ACG hybrid caster
 * types. Normalize at database assembly from PCGen/ACG published progressions.
 *
 * Skill lists are left as scraped when they already match d20pfsrd (verified 2026-08 audit).
 */
private fun withVerifiedSpellcasting(classDef: ClassDef): ClassDef = when (classDef.id.toString()) {
    "adept" -> classDef.copy(spellList = AdeptSpellList.levels.keys)
    "antipaladin" -> classDef.copy(spellList = AntipaladinSpellList.levels.keys)
    "bard" -> classDef.copy(spellList = BardPaladinSpellLists.bardLevels.keys)
    "cleric" -> classDef.copy(spellList = ClericSpellList.levels.keys)
    "druid" -> classDef.copy(spellList = NatureSpellLists.druidLevels.keys)
    "ranger" -> classDef.copy(spellList = NatureSpellLists.rangerLevels.keys)
    "paladin" -> classDef.copy(spellList = BardPaladinSpellLists.paladinLevels.keys)
    "magus" -> classDef.copy(spellList = MagusSpellList.levels.keys)
    "sorcerer" -> classDef.copy(spellList = ArcaneSpellLists.sorcererLevels.keys)
    "wizard" -> classDef.copy(spellList = ArcaneSpellLists.wizardLevels.keys)
    "inquisitor" -> classDef.copy(
        spellList = ApgSpontaneousSpellLists.inquisitorLevels.keys,
        spellsKnownTable = SpellcastingProgressions.sixLevelSpellsKnown,
    )
    "oracle" -> classDef.copy(
        spellsPerDayTable = SpellcastingProgressions.oraclePsychicNineLevel,
        spellsKnownTable = SpellcastingProgressions.oracleSpellsKnown,
        spellList = ClericSpellList.levels.keys,
    )
    "summoner" -> classDef.copy(
        spellList = ApgSpontaneousSpellLists.summonerLevels.keys,
        spellsKnownTable = SpellcastingProgressions.sixLevelSpellsKnown,
    )
    "summoner_unchained" -> classDef.copy(
        spellList = ApgSpontaneousSpellLists.unchainedSummonerLevels.keys,
        spellsKnownTable = SpellcastingProgressions.sixLevelSpellsKnown,
    )
    "witch" -> classDef.copy(
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.INT,
        spellsPerDayTable = SpellcastingProgressions.preparedNineLevel,
        spellList = WitchSpellList.levels.keys,
    )
    // --- Occult Adventures ---
    "psychic" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.psychicNineLevel,
        spellList = OccultBaseSpellLists.psychicLevels.keys + PsychicSpellList.spellIds +
            OccultSpellLists.psychicSpellIds,
    )
    "medium" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.bloodragerFourLevel,
        spellsKnownTable = SpellcastingProgressions.mediumSpellsKnown,
        spellList = OccultBaseSpellLists.mediumLevels.keys + OccultSpellLists.mediumSpellIds,
    )
    "mesmerist" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellsKnownTable = SpellcastingProgressions.sixLevelSpellsKnown,
        spellList = OccultBaseSpellLists.mesmeristLevels.keys + OccultSpellLists.mesmeristSpellIds,
    )
    "occultist" -> classDef.copy(
        // d20pfsrd: spontaneous psychic casting (knows spells; no preparation)
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellList = OccultBaseSpellLists.occultistLevels.keys + OccultSpellLists.occultistSpellIds,
    )
    "spiritualist" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellList = OccultBaseSpellLists.spiritualistLevels.keys + SpiritualistSpellList.spellIds +
            OccultSpellLists.spiritualistSpellIds,
    )
    // --- ACG hybrids ---
    "arcanist" -> classDef.copy(
        casterType = CasterType.HYBRID,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = SpellcastingProgressions.arcanistSlots,
        spellsPreparedTable = SpellcastingProgressions.arcanistPrepared,
    )
    "bloodrager" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = SpellcastingProgressions.bloodragerFourLevel,
        spellList = BloodragerSpellList.spellIds,
    )
    "hunter" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellList = NatureSpellLists.druidLevels.keys + NatureSpellLists.rangerLevels.keys,
    )
    "investigator" -> classDef.copy(
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        spellsPerDayTable = SpellcastingProgressions.investigatorExtracts,
        spellList = AlchemistSpellList.spellIds,
    )
    "alchemist" -> classDef.copy(
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.INT,
        casterTradition = CasterTradition.OTHER,
        // Same extract progression shape as investigator (APG table).
        spellsPerDayTable = SpellcastingProgressions.investigatorExtracts,
        spellList = AlchemistSpellList.spellIds,
    )
    "shaman" -> classDef.copy(
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = SpellcastingProgressions.preparedNineLevel,
        spellList = ShamanSpellList.levels.keys,
    )
    "skald" -> classDef.copy(
        casterType = CasterType.SPONTANEOUS,
        spellcastingAbility = Ability.CHA,
        casterTradition = CasterTradition.ARCANE,
        spellsPerDayTable = SpellcastingProgressions.sixLevelSpontaneous,
        spellList = BardPaladinSpellLists.bardLevels.keys,
    )
    "warpriest" -> classDef.copy(
        casterType = CasterType.PREPARED,
        spellcastingAbility = Ability.WIS,
        casterTradition = CasterTradition.DIVINE,
        spellsPerDayTable = SpellcastingProgressions.warpriestSixLevel,
        spellList = ClericSpellList.levels.keys,
    )
    else -> classDef
}

/**
 * Weapon / armor / shield proficiencies for ACG hybrids + OA classes (d20pfsrd + PCGen DESC).
 * Scraped [ACGHybridClasses] entries historically omitted these fields entirely.
 *
 * Notes:
 * - [ArmorProficiency.SHIELD] means all non-tower shields; tower requires [ClassDef.towerShieldProficient].
 * - Swashbuckler is buckler-only in the book; the model only has SHIELD, so we grant SHIELD
 *   (tower still excluded). Exact buckler-only filtering is not modeled.
 * - Brawler close-weapon group is approximated with common close weapons in catalog + handaxe/shortsword.
 */
private fun withVerifiedProficiencies(classDef: ClassDef): ClassDef = when (classDef.id.toString()) {
    // --- ACG hybrids ---
    "arcanist" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = emptySet(),
        towerShieldProficient = false,
    )
    "bloodrager" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    "brawler" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        // Handaxe + short sword + close fighter group (representative catalog ids)
        specificWeaponProficiencyIds = setOf(
            "handaxe", "shortsword", "gauntlet", "dagger_punching", "sap",
            "ue_weapon_simple_cestus",
        ),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.SHIELD),
        towerShieldProficient = false,
    )
    "hunter" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    "investigator" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf(
            "crossbow_hand", "rapier", "sap", "shortbow", "shortsword",
            "ue_weapon_martial_sword_cane",
        ),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        towerShieldProficient = false,
    )
    "shaman" -> classDef.copy(
        // Simple weapons; light and medium armor; no shields (d20pfsrd/PCGen)
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM),
        towerShieldProficient = false,
    )
    "skald" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    "slayer" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    "swashbuckler" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        // Book: light armor and bucklers only. SHIELD is the closest model token.
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.SHIELD),
        towerShieldProficient = false,
    )
    "warpriest" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY,
            ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    // --- Occult Adventures ---
    "kineticist" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        towerShieldProficient = false,
    )
    "medium" -> classDef.copy(
        // Simple weapons; light and medium armor; no shields
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM),
        towerShieldProficient = false,
    )
    "mesmerist" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf(
            "crossbow_hand", "sap", "ue_weapon_martial_sword_cane", "whip",
        ),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        towerShieldProficient = false,
    )
    "occultist" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    "psychic" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = emptySet(),
        towerShieldProficient = false,
    )
    "spiritualist" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = setOf("kukri", "sap", "scythe"),
        armorProficiencyCategories = setOf(ArmorProficiency.LIGHT),
        towerShieldProficient = false,
    )
    // --- Core CRB (safety net for known scrape/authoring mistakes) ---
    "cleric" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE),
        specificWeaponProficiencyIds = emptySet(),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    "fighter" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY,
            ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = true,
    )
    // APG cavalier: simple + martial; all armor; shields except tower.
    "cavalier" -> classDef.copy(
        weaponProficiencyCategories = setOf(WeaponProficiency.SIMPLE, WeaponProficiency.MARTIAL),
        armorProficiencyCategories = setOf(
            ArmorProficiency.LIGHT, ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY,
            ArmorProficiency.SHIELD,
        ),
        towerShieldProficient = false,
    )
    else -> classDef
}

private val METAMAGIC_ADJUSTMENT = Regex(
    """(?i)(?:Level Increase|Metamagic Adjustment)\s*:\s*\+(\d+)""",
)

/** Core adjustments are explicit; imported metamagic is accepted only when its retained rules
 * text supplies an unambiguous numeric Level Increase/Metamagic Adjustment field. Variable feats
 * such as Reach Spell remain unset and therefore cannot be applied as a misleading fixed cost. */
private fun withMetamagicMechanics(feat: FeatDef): FeatDef {
    if (FeatType.METAMAGIC !in feat.types) return feat
    return when (feat.id) {
        "empower_spell" -> feat.copy(metamagicLevelAdjustment = 2)
        "enlarge_spell", "extend_spell", "silent_spell", "still_spell" -> feat.copy(metamagicLevelAdjustment = 1)
        "maximize_spell", "widen_spell" -> feat.copy(metamagicLevelAdjustment = 3)
        "quicken_spell" -> feat.copy(metamagicLevelAdjustment = 4)
        "heighten_spell" -> feat.copy(metamagicLevelAdjustment = 0, heightensSpellLevel = true)
        else -> METAMAGIC_ADJUSTMENT.find(feat.benefit)?.groupValues?.get(1)?.toIntOrNull()
            ?.let { feat.copy(metamagicLevelAdjustment = it) }
            ?: feat
    }
}

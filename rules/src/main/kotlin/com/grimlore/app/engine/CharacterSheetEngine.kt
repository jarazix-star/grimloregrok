package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.AbilityScores
import com.grimlore.app.model.ArchetypeDef
import com.grimlore.app.model.ArmorClassBreakdown
import com.grimlore.app.model.ArmorProficiency
import com.grimlore.app.model.BabProgression
import com.grimlore.app.model.CasterTradition
import com.grimlore.app.model.CharacterSheet
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterLevel
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.ClassId
import com.grimlore.app.model.ConditionFlag
import com.grimlore.app.model.CompanionProgressionSummary
import com.grimlore.app.model.EncumbranceResult
import com.grimlore.app.model.EncumbranceLevel
import com.grimlore.app.model.EnergyType
import com.grimlore.app.model.FavoredClassBonus
import com.grimlore.app.model.FeatureId
import com.grimlore.app.model.HandSlot
import com.grimlore.app.model.DamageReduction
import com.grimlore.app.model.ItemDef
import com.grimlore.app.model.ItemId
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.SaveQuality
import com.grimlore.app.model.SavingThrow
import com.grimlore.app.model.Size
import com.grimlore.app.model.SkillId
import com.grimlore.app.model.SkillResult
import com.grimlore.app.model.SpellId
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget
import com.grimlore.app.model.WeaponProficiency
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.MetamagicApplication
import com.grimlore.app.model.ModifierCondition
import com.grimlore.app.model.NaturalAttackDef
import com.grimlore.app.model.NaturalAttackKind
import com.grimlore.app.model.NaturalAttackRole
import com.grimlore.app.model.PreparedSpellSummary
import com.grimlore.app.model.ArcanistExploitActionSummary
import com.grimlore.app.model.ArcanistReservoirBoost
import com.grimlore.app.model.SpellCastSummary
import com.grimlore.app.model.SpellPreparationSource
import com.grimlore.app.model.SpellcastingSummary
import com.grimlore.app.model.levelForCastingClass
import com.grimlore.app.content.usesElephantInTheRoomRules
import com.grimlore.app.content.CORE_WEAPON_SELECTION_PREFIX
import com.grimlore.app.content.LOREMASTER_MORE_NEWFOUND_ARCANA_ID
import com.grimlore.app.content.LOREMASTER_NEWFOUND_ARCANA_ID
import com.grimlore.app.content.FIGHTER_WEAPON_TRAINING_SELECTION_KEY
import com.grimlore.app.content.RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY
import com.grimlore.app.content.RANGER_FAVORED_ENEMY_SELECTION_KEY
import com.grimlore.app.content.BardPerformances
import com.grimlore.app.content.BloodragerBloodlines
import com.grimlore.app.content.BloodragerClass
import com.grimlore.app.content.CoreRagePowers
import com.grimlore.app.content.CoreCompanionChoices
import com.grimlore.app.content.SorcererBloodlines
import com.grimlore.app.content.ShamanSpiritMagic
import com.grimlore.app.content.MindbladeSpellcasting
import com.grimlore.app.content.MediumSpiritCasting
import com.grimlore.app.content.SpellcastingProgressions
import com.grimlore.app.content.UnchainedClasses
import com.grimlore.app.content.WizardArcaneSchools
import com.grimlore.app.content.selectedCoreRagePowerCounts
// BloodragerBloodlineEngine / SorcererBloodlineEngine / BardPerformanceEngine / WizardArcaneSchoolEngine are same package
import com.grimlore.app.content.ArcanistExploits
import com.grimlore.app.content.selectedArcanistExploitIds
import com.grimlore.app.content.WizardArcaneDiscoveries
import com.grimlore.app.content.EidolonBaseForms
import com.grimlore.app.content.asRaceDef
import com.grimlore.app.model.SpellSchool

fun computeCharacterSheet(
    character: Character,
    rules: RulesDatabase,
    portfolioActors: Collection<Character> = emptyList(),
): CharacterSheet {
    val owner = character.companionState?.ownerActorId
        ?.let { ownerId -> portfolioActors.firstOrNull { it.id == ownerId } }
    val companionProgression = owner?.let { computeCompanionProgression(character, it, rules) }
    val ownedPhantomForm = portfolioActors.firstOrNull { actor ->
        actor.actorRole == com.grimlore.app.model.ActorRole.PHANTOM &&
            actor.companionState?.ownerActorId == character.id
    }?.companionState?.phantomManifestationForm
    // Linked actors intentionally have no fabricated CharacterLevel rows. For creatures whose
    // progression grants racial Hit Dice, those HD are their sheet level and must drive generic
    // level consumers/display instead of the empty class-level list.
    val actorSheetLevel = when (character.actorRole) {
        com.grimlore.app.model.ActorRole.ANIMAL_COMPANION,
        com.grimlore.app.model.ActorRole.EIDOLON,
        com.grimlore.app.model.ActorRole.PHANTOM -> companionProgression?.hitDice ?: 0
        else -> character.levels.size
    }
    val animalCompanionSpecies = companionProgression?.effectiveLevel?.let { level ->
        resolveAnimalCompanionSpecies(character, level, rules)
    }
    val familiarSpecies = resolveFamiliarSpecies(character, rules)
    val eidolonBaseForm = character.takeIf { it.actorRole == com.grimlore.app.model.ActorRole.EIDOLON }
        ?.let { EidolonBaseForms.definition(it.companionState?.eidolonBaseForm) }
    val race = animalCompanionSpecies?.asRaceDef() ?: familiarSpecies?.asRaceDef()
        ?: eidolonBaseForm?.asRaceDef()?.let { baseRace ->
            baseRace.copy(
                size = companionProgression?.effectiveSize ?: baseRace.size,
                baseSpeed = companionProgression?.movementSpeeds?.get(com.grimlore.app.model.MovementMode.LAND)
                    ?: baseRace.baseSpeed,
                naturalAttacks = emptyList(),
            )
        }
        ?: if (character.actorRole == com.grimlore.app.model.ActorRole.PHANTOM) {
            val form = companionProgression?.phantomManifestationForm
                ?: character.companionState?.phantomManifestationForm
                ?: com.grimlore.app.model.PhantomManifestationForm.ECTOPLASMIC
            val level = companionProgression?.effectiveLevel ?: 1
            PhantomProgressionEngine.asRaceDef(form, level).copy(
                naturalAttacks = companionProgression?.naturalAttacks.orEmpty(),
                baseSpeed = companionProgression?.movementSpeeds
                    ?.get(com.grimlore.app.model.MovementMode.LAND) ?: 30,
            )
        } else {
            null
        }
        ?: rules.races.getValue(character.raceId)
    val transformation = resolveTransformationState(character, rules, race)
    val selectedOptionIds = character.levels
        .flatMap { it.selections.values }
        .flatMap { it.keys }
        .toSet() + effectiveFeatChoices(character).mapNotNull { it.optionId }
    val rangerStyleDisabled = character.equipment.any { entry ->
        val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor
        entry.equipped && armor != null &&
            SpecialMaterialEngine.effectiveMovementCategory(entry, armor) == ArmorProficiency.HEAVY
    }
    val optionGrantedFeatIds = selectedOptionIds.flatMap { optionId ->
        val option = rules.selectableOptions[optionId]
        val isElephantRangerStyleFeat =
            rules.usesElephantInTheRoomRules() && option?.parentOptionId?.startsWith("elephant_ranger_") == true
        val isStandardRangerStyleFeat = option?.poolId == com.grimlore.app.content.RangerCombatStyles.FEAT_POOL
        if (rangerStyleDisabled && (isElephantRangerStyleFeat || isStandardRangerStyleFeat)) {
            emptySet()
        } else {
            option?.grantedFeatIds.orEmpty()
        }
    }
    val selectedFeatIds = (
        effectiveFeatChoices(character).mapNotNull { it.featId } +
            optionGrantedFeatIds +
            character.equipment.filter { it.equipped }.flatMap { entry ->
                entry.magicItemId?.let { rules.magicItems[it]?.grantedFeatIds }.orEmpty()
            } +
            character.mythicTiers.mapNotNull { it.mythicFeatChoice } +
            (if (rules.usesElephantInTheRoomRules() && character.levels.any { it.classId == "monk" }) listOf("unarmed_combatant") else emptyList()) +
            (if (rules.usesElephantInTheRoomRules() && character.levels.any { it.classId == "rogue" }) listOf("deft_maneuvers") else emptyList()) +
            // Unchained classes are separate class ids (not the Elephant rules toggle).
            (if (character.levels.any { it.classId == UnchainedClasses.ROGUE_ID }) listOf("weapon_finesse") else emptyList()) +
            (if (character.levels.any { it.classId == UnchainedClasses.MONK_ID }) {
                listOf("improved_unarmed_strike", "stunning_fist")
            } else emptyList()) +
            (if (
                character.levels.count { it.classId == "bloodrager" } >= 4 &&
                "bloodrager_eschew_materials" in computeClassFeatures(character, rules)
            ) listOf("eschew_materials") else emptyList()) +
            (if ("sorcerer_eschew_materials" in computeClassFeatures(character, rules)) listOf("eschew_materials") else emptyList()) +
            (if ("wizard_scribe_scroll" in computeClassFeatures(character, rules)) listOf("scribe_scroll") else emptyList()) +
            BloodragerArchetypeEngine.grantedFeatIds(character) +
            CavalierEngine.grantedFeatIds(character) +
            PsychicEngine.grantedFeatIds(character) +
            DeclarativeArchetypeEngine.grantedFeatIds(character, rules) +
            CoreDomainEngine.grantedFeatIds(
                selectedOptionIds,
                maxOf(
                    character.levels.count { it.classId == "cleric" },
                    character.levels.count { it.classId == "inquisitor" },
                ),
            ) +
            activeAnimalCompanionFeatChoices(character, companionProgression, rules)
                .mapNotNull { it.featId } +
            activeEidolonFeatChoices(character, companionProgression, rules)
                .mapNotNull { it.featId } +
            activePhantomFeatChoices(character, companionProgression, rules)
                .mapNotNull { it.featId } +
            companionProgression?.grantedFeatIds.orEmpty() +
            familiarSpecies?.retainedFeatIds.orEmpty() +
            (if (masterHasFamiliarAlertness(character, portfolioActors, rules)) listOf("alertness") else emptyList())
        ).distinct()
    val selectedArcanistExploits = selectedArcanistExploitIds(character)
    val arcanistReservoirBoostBonus = if (selectedArcanistExploits.isEmpty()) 0
    else if (ArcanistExploits.POTENT_MAGIC in selectedArcanistExploits) 2 else 1
    // Active effects are toggle-gated (only while switched on); traits, equipped magic items, and
    // equipped custom-enchanted gear are permanent once selected/worn. All four feed the same
    // StatTarget cascade below, so they're combined into one list. A weapon/armor entry's own
    // enhancementBonus is deliberately NOT included here - it only applies to that specific item's
    // own attack/damage/AC, not every weapon at once, so it's handled separately in
    // computeArmorClass (for armor) and the sheet UI's per-weapon display (for weapons).
    val ragePowerCounts = selectedCoreRagePowerCounts(character)
    val selectedRagePowerIds = ragePowerCounts.keys
    val coreRageEffectActive = character.activeEffects.any { it.active && it.effectId == "rage" }
    val unchainedRageEffectActive = character.activeEffects.any {
        it.active && it.effectId == UnchainedClasses.RAGE_EFFECT_ID
    }
    val bloodrageEffectActive = character.activeEffects.any {
        it.active && it.effectId == BloodragerClass.BLOODRAGE_EFFECT_ID
    }
    val rageEffectActive = coreRageEffectActive || unchainedRageEffectActive || bloodrageEffectActive
    val rageBenefitsActive = rageEffectActive && CoreRagePowers.MOMENT_OF_CLARITY !in character.activeRagePowerIds
    val rageImmuneConditions = buildSet {
        if (rageBenefitsActive && CoreRagePowers.FEARLESS_RAGE in selectedRagePowerIds) addAll(setOf("shaken", "frightened"))
        if (rageBenefitsActive && CoreRagePowers.INTERNAL_FORTITUDE in selectedRagePowerIds) addAll(setOf("sickened", "nauseated"))
    }
    val activeConditionDefs = character.activeConditions.filterNot { it in rageImmuneConditions }.mapNotNull { rules.conditions[it] }
    val mythicTierForModifiers = computeMythicTier(character).takeIf { it > 0 }
    val enabledContexts = character.enabledModifierContexts
    val featModifiersAll = resolveFeatModifiers(selectedFeatIds, rules, mythicTierForModifiers)
    val classFeatureModifiersAll = resolveClassFeatureModifiers(character, rules, mythicTierForModifiers)
    val rageModifiersAll = resolveCoreRageModifiers(character, rules, ragePowerCounts, rageBenefitsActive) +
        resolveBloodragerModifiers(character, rules, bloodrageEffectActive) +
        resolvePsychicModifiers(character, rules) +
        resolveSpiritualistModifiers(character, rules, ownedPhantomForm) +
        resolveOccultClassModifiers(character, rules) +
        resolveInvestigatorModifiers(character, rules) +
        resolveInquisitorModifiers(character, rules) +
        resolveCavalierModifiers(character, rules) +
        resolveSorcererModifiers(character, rules) +
        DragonDiscipleEngine.modifiers(character) +
        resolveBardModifiers(character, rules) +
        resolveWizardSchoolModifiers(character, rules) +
        resolveDruidModifiers(character, rules) +
        resolveMonkModifiers(character) +
        resolvePaladinModifiers(character) +
        resolveFighterAdvancedTrainingModifiers(character, rules, selectedOptionIds) +
        resolveRogueModifiers(character, rules) +
        resolveRangerModifiers(character, rules) +
        ApgSubdomainEngine.passiveModifiers(
            selectedOptionIds,
            maxOf(
                character.levels.count { it.classId == "cleric" },
                character.levels.count { it.classId == "inquisitor" },
            ),
        ) +
        resolveHybridL3Modifiers(character, rules)
    val companionModifiersAll = resolveCompanionModifiers(character, race, companionProgression, rules)
    val archetypeModifiersAll = resolveArchetypeModifiers(character, rules)
    // Constant bloodline/discipline/focus bonuses apply even outside toggled effects.
    val availableModifierContexts = (
        featModifiersAll.asSequence() + classFeatureModifiersAll.asSequence() + rageModifiersAll.asSequence() +
            companionModifiersAll.asSequence() + archetypeModifiersAll.asSequence()
        )
        .map { it.condition }
        .filter { it != ModifierCondition.ALWAYS }
        .toSet()
    val contextualModifiers = (featModifiersAll + classFeatureModifiersAll + rageModifiersAll + archetypeModifiersAll)
        .filter { it.condition != ModifierCondition.ALWAYS }
        .groupBy { it.condition }
    val conditionalCmbBonusByContext = contextualModifiers.mapValues { (_, modifiers) ->
        sumModifiers(modifiers, StatTarget.COMBAT_MANEUVER_BONUS)
    }.filterValues { it != 0 }
    val conditionalCmdBonusByContext = contextualModifiers.mapValues { (_, modifiers) ->
        sumModifiers(modifiers, StatTarget.COMBAT_MANEUVER_DEFENSE)
    }.filterValues { it != 0 }
    val activeModifiers = resolveActiveModifiers(character, rules) +
        resolveTraitModifiers(character, rules) +
        filterByEnabledContexts(featModifiersAll, enabledContexts) +
        filterByEnabledContexts(classFeatureModifiersAll, enabledContexts) +
        filterByEnabledContexts(rageModifiersAll, enabledContexts) +
        filterByEnabledContexts(companionModifiersAll, enabledContexts) +
        filterByEnabledContexts(archetypeModifiersAll, enabledContexts) +
        resolveMagicItemModifiers(character, rules, transformation.equipmentMelded) +
        resolveMundaneGearModifiers(character, rules, transformation.equipmentMelded) +
        resolveCustomEquipmentModifiers(character, transformation.equipmentMelded) +
        resolveSpecialAbilityModifiers(character, rules, transformation.equipmentMelded) +
        specialMaterialModifiers(character.equipment, rules.items, transformation.equipmentMelded) +
        resolveRacialTraitModifiers(character, race) +
        resolveBuiltInDefenceModifiers(character, rules, transformation.equipmentMelded) +
        activeConditionDefs.flatMap { it.modifiers } +
        resolveSelectionModifiers(character, rules) +
        resolveParameterizedFeatModifiers(character, selectedFeatIds) +
        resolveDynamicSelectionModifiers(character, selectedOptionIds, rules) +
        familiarNativeModifiers(familiarSpecies) +
        familiarMasterModifiers(character, portfolioActors, rules) +
        GodlingRules.modifiers(character) +
        transformation.modifiers
    // Non-numeric condition effects (Pathfinder's "loses Dex bonus to AC"/"moves at half speed")
    // can't be flat StatModifiers - they override how an already-computed value is used, so
    // they're resolved directly here rather than through the modifier cascade above.
    val losesDexToAc = activeConditionDefs.any { ConditionFlag.LOSES_DEX_TO_AC in it.flags }
    val halvesSpeed = activeConditionDefs.any { ConditionFlag.HALVES_SPEED in it.flags }
    val abilityScores = applyAbilityModifiers(computeAbilityScores(character, race), activeModifiers)
    val levelsByClass = character.levels.groupBy { it.classId }
    // Proficiency changes take effect immediately once an archetype is taken (matching the
    // book's own "this ability alters the class's weapon and armor proficiency" framing), so
    // every selected archetype's deltas apply regardless of class-relative level.
    val archetypeProficiencyDeltas = selectedArchetypes(character, rules).map { it.second }
    val spellcastingByClass = computeSpellcastingSummaries(
        character,
        rules,
        abilityScores,
        levelsByClass,
        globalSpellDcBonus = sumModifiers(activeModifiers, StatTarget.SPELL_DC),
        arcanistCasterLevelBonus = if (character.arcanistReservoirBoost == ArcanistReservoirBoost.CASTER_LEVEL) arcanistReservoirBoostBonus else 0,
        arcanistSpellDcBonus = if (character.arcanistReservoirBoost == ArcanistReservoirBoost.SAVE_DC) arcanistReservoirBoostBonus else 0,
    )
    val grantedSpellLevelsByClass = spellcastingByClass.keys.associateWith { classId ->
        computeGrantedSpellLevels(character, classId, rules)
    }
    val spellResolutions = computeSpellResolutions(spellcastingByClass, rules, grantedSpellLevelsByClass, character)
    val bab = companionProgression?.baseAttackBonus ?:
        computeBaseAttackBonus(levelsByClass, rules, character.fractionalBaseBonuses)
    val charismaDefense = selectedOptionIds.any {
        it == "oracle_revelation_lore_sidestep_secret" || it == "oracle_revelation_nature_natures_whispers"
    }
    val charismaCmd = "oracle_revelation_nature_natures_whispers" in selectedOptionIds
    val elephantRules = rules.usesElephantInTheRoomRules()
    val agileCombatant = (elephantRules && "agile_combatant" in selectedFeatIds) ||
        "combat_agile_maneuvers_combat" in selectedFeatIds
    val mythicAgileManeuvers = selectedFeatIds.any {
        it == "mythic_hh_feat_agile_maneuvers" || it == "mythic_rgg_feat_agile_maneuvers"
    }
    val powerAttackStep = if (!elephantRules && character.powerAttackActive && "power_attack" in selectedFeatIds) {
        coreCombatOptionStep(bab)
    } else 0
    val deadlyAimStep = if (!elephantRules && character.deadlyAimActive && "deadly_aim" in selectedFeatIds) {
        coreCombatOptionStep(bab)
    } else 0
    val combatExpertiseStep = if (!elephantRules && character.combatExpertiseActive && "combat_expertise" in selectedFeatIds) {
        coreCombatOptionStep(bab)
    } else 0
    val riskyStrikeStep = if (elephantRules && character.elephantRiskyStrikeActive) {
        elephantCombatOptionStep(bab)
    } else {
        0
    }
    val defensiveStanceStep = if (elephantRules && character.elephantDefensiveStanceActive) {
        elephantCombatOptionStep(bab)
    } else {
        0
    }
    val defensiveAbilityMod = if (charismaDefense) abilityScores.modifier(Ability.CHA) else abilityScores.modifier(Ability.DEX)
    val cmdAbilityMod = if (charismaCmd) abilityScores.modifier(Ability.CHA) else abilityScores.modifier(Ability.DEX)
    val cmbAbilityMod = if (agileCombatant) abilityScores.modifier(Ability.DEX) else abilityScores.modifier(Ability.STR)
    val (baseCmb, baseCmd) = computeCombatManeuvers(
        bab, abilityScores, transformation.size, cmdAbilityMod, cmbAbilityMod,
    )
    // Risky Strike penalizes all attacks; Defensive Stance only penalizes melee attacks and CMB.
    val effectAttackBonus = sumModifiers(activeModifiers, StatTarget.ATTACK) - riskyStrikeStep
    val effectDamageBonus = sumModifiers(activeModifiers, StatTarget.DAMAGE)
    val cmb = baseCmb + (if (mythicAgileManeuvers && agileCombatant) abilityScores.modifier(Ability.STR) else 0) +
        effectAttackBonus - defensiveStanceStep - powerAttackStep - combatExpertiseStep +
        sumModifiers(activeModifiers, StatTarget.COMBAT_MANEUVER_BONUS)
    val defensiveCombatTrainingBonus = if ("defensive_combat_training" in selectedFeatIds) {
        (actorSheetLevel - bab).coerceAtLeast(0)
    } else {
        0
    }
    val mythicArmorCmdBonus = if (transformation.equipmentMelded) 0 else character.equipment
        .filter { it.equipped }
        .mapNotNull { entry -> entry.itemId?.let { rules.items[it] } as? ItemDef.Armor }
        .filter { armor ->
            val mythicFeatId = when (armor.proficiency) {
                ArmorProficiency.LIGHT -> "mythic_rgg_feat_armor_proficiency_light"
                ArmorProficiency.MEDIUM -> "mythic_rgg_feat_armor_proficiency_medium"
                ArmorProficiency.HEAVY -> "mythic_rgg_feat_armor_proficiency_heavy"
                else -> null
            }
            mythicFeatId != null && mythicFeatId in selectedFeatIds
        }
        .maxOfOrNull { it.armorBonus / 2 } ?: 0
    val cmdBeforeMonk = baseCmd + defensiveCombatTrainingBonus + mythicArmorCmdBonus +
        sumModifiers(activeModifiers, StatTarget.COMBAT_MANEUVER_DEFENSE)

    val equipmentWeight = character.equipment.sumOf { entry ->
        val item = entry.itemId?.let { rules.items[it] }
        if (item != null) SpecialMaterialEngine.effectiveWeight(entry, item) else 0.0
    }
    // Pathfinder coins weigh one pound per 50 coins, regardless of denomination.
    val coinWeight = with(character.currency) { copper + silver + gold + platinum } / 50.0
    val carriedWeight = equipmentWeight + coinWeight
    val encumbrance = computeEncumbrance(carriedWeight, abilityScores[Ability.STR])
    val coreMonkLevel = levelsByClass["monk"]?.size ?: 0
    val monkArmorOrShieldEquipped = !transformation.equipmentMelded && character.equipment.any { entry ->
        entry.equipped && entry.itemId?.let { rules.items[it] } is ItemDef.Armor
    }
    val monkBonusesApply = coreMonkLevel > 0 && !monkArmorOrShieldEquipped &&
        encumbrance.level == EncumbranceLevel.LIGHT
    val monkAcBonus = if (monkBonusesApply) {
        abilityScores.modifier(Ability.WIS).coerceAtLeast(0) + MonkEngine.acBonusAmount(coreMonkLevel)
    } else 0
    val monkFastMovementBonus = if (monkBonusesApply) MonkEngine.fastMovementBonus(coreMonkLevel) else 0
    val classFeatureIds = computeClassFeatures(character, rules)
    val brawlerLevel = levelsByClass["brawler"]?.size ?: 0
    val brawlerProhibitedGearEquipped = !transformation.equipmentMelded && character.equipment.any { entry ->
        if (!entry.equipped) return@any false
        val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor ?: return@any false
        SpecialMaterialEngine.effectiveMovementCategory(entry, armor) in
            setOf(ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY, ArmorProficiency.SHIELD)
    }
    val brawlerIncapacitated = character.activeConditions.any {
        it in setOf("helpless", "paralyzed", "unconscious")
    }
    val brawlerAcBonus = if (
        brawlerLevel > 0 && BrawlerEngine.FEATURE_AC in classFeatureIds &&
        !brawlerProhibitedGearEquipped && encumbrance.level == EncumbranceLevel.LIGHT &&
        !brawlerIncapacitated
    ) {
        BrawlerEngine.acBonus(brawlerLevel)
    } else 0
    val brawlerDodgeBonus = if (losesDexToAc) 0 else brawlerAcBonus
    val cmd = cmdBeforeMonk + monkAcBonus + brawlerDodgeBonus
    val fighterArmorTrainingBonus = FighterEngine.armorTrainingBonus(classFeatureIds)
    val hasClassImprovedEvasion = classFeatureIds.any { it.endsWith("_improved_evasion") } ||
        RogueEngine.hasImprovedEvasion(selectedOptionIds)
    val hasClassEvasion = hasClassImprovedEvasion || classFeatureIds.any {
        it.endsWith("_evasion") && !it.endsWith("_improved_evasion")
    }
    val hasImprovedUncannyDodge = classFeatureIds.any { it.endsWith("_improved_uncanny_dodge") }
    val hasUncannyDodge = hasImprovedUncannyDodge || classFeatureIds.any {
        it.endsWith("_uncanny_dodge") && !it.endsWith("_improved_uncanny_dodge")
    }

    val baseArmorClass = computeArmorClass(
        character,
        rules,
        abilityScores,
        transformation.size,
        encumbrance,
        losesDexToAc,
        defensiveAbilityMod,
        transformation.equipmentMelded,
        selectedFeatIds,
        fighterArmorTrainingBonus,
    )
    val armorClassModifiers = if (losesDexToAc) {
        activeModifiers.filterNot { it.bonusType == BonusType.DODGE }
    } else activeModifiers
    val armorClass = ArmorClassBreakdown(
        normal = baseArmorClass.normal + sumModifiers(armorClassModifiers, StatTarget.ARMOR_CLASS) +
            monkAcBonus + brawlerDodgeBonus +
            if (losesDexToAc) 0 else defensiveStanceStep + combatExpertiseStep,
        touch = baseArmorClass.touch + sumModifiers(armorClassModifiers, StatTarget.TOUCH_ARMOR_CLASS) +
            monkAcBonus + brawlerDodgeBonus +
            if (losesDexToAc) 0 else defensiveStanceStep + combatExpertiseStep,
        flatFooted = baseArmorClass.flatFooted + sumModifiers(armorClassModifiers, StatTarget.FLAT_FOOTED_ARMOR_CLASS) +
            monkAcBonus,
    )

    val paladinLevel = levelsByClass["paladin"]?.size ?: 0
    val smiteEvilActive = character.smiteEvilActive && paladinLevel > 0
    val chaMod = abilityScores.modifier(Ability.CHA)
    // Divine Grace (paladin_divine_grace, granted at paladin level 2) adds the Charisma
    // modifier to all saves. Unlike Smite Evil this is always-on, not a toggle - so it's
    // added here directly rather than exposed as a character-controlled flag.
    val divineGraceBonus = if (paladinLevel >= 2) chaMod.coerceAtLeast(0) else 0

    val baseSavingThrows = companionProgression?.baseSavingThrows
        ?.takeIf { it.isNotEmpty() }
        ?.mapValues { (save, base) -> base + abilityScores.modifier(SAVE_KEY_ABILITY.getValue(save)) }
        ?.toMutableMap()
        ?: computeSavingThrows(levelsByClass, rules, abilityScores, character.fractionalBaseBonuses).toMutableMap()
    if ("oracle_revelation_lore_sidestep_secret" in selectedOptionIds) {
        baseSavingThrows[SavingThrow.REFLEX] = baseSavingThrows.getValue(SavingThrow.REFLEX) -
            abilityScores.modifier(Ability.DEX) + abilityScores.modifier(Ability.CHA)
    }
    val savingThrows = mapOf(
        SavingThrow.FORTITUDE to baseSavingThrows.getValue(SavingThrow.FORTITUDE) +
            sumModifiers(activeModifiers, StatTarget.SAVE_FORTITUDE) + divineGraceBonus,
        SavingThrow.REFLEX to baseSavingThrows.getValue(SavingThrow.REFLEX) +
            sumModifiers(activeModifiers, StatTarget.SAVE_REFLEX) + divineGraceBonus,
        SavingThrow.WILL to baseSavingThrows.getValue(SavingThrow.WILL) +
            sumModifiers(activeModifiers, StatTarget.SAVE_WILL) + divineGraceBonus,
    )
    val finalSpeed = run {
        val nativeLandSpeed = companionProgression?.movementSpeeds
            ?.get(com.grimlore.app.model.MovementMode.LAND) ?: transformation.baseSpeed
        val armorSlowsMovement = race.id != "dwarf" && !transformation.equipmentMelded &&
            character.equipment.any { entry ->
                val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor
                entry.equipped && armor != null && armor.proficiency != ArmorProficiency.SHIELD &&
                    SpecialMaterialEngine.effectiveMovementCategory(entry, armor) in
                    setOf(ArmorProficiency.MEDIUM, ArmorProficiency.HEAVY)
            }
        val movementLoad = if (armorSlowsMovement && encumbrance.level == EncumbranceLevel.LIGHT) {
            EncumbranceLevel.MEDIUM
        } else {
            encumbrance.level
        }
        val baseSpeed = speedForEncumbrance(nativeLandSpeed, movementLoad)
        val monkSpeedModifiers = if (monkFastMovementBonus > 0) {
            listOf(StatModifier(StatTarget.SPEED, monkFastMovementBonus, bonusType = BonusType.ENHANCEMENT))
        } else emptyList()
        val adjusted = (if (halvesSpeed) baseSpeed / 2 else baseSpeed) +
            sumModifiers(activeModifiers + monkSpeedModifiers, StatTarget.SPEED)
        if (animalCompanionSpecies != null && com.grimlore.app.model.MovementMode.LAND !in animalCompanionSpecies.movementSpeeds) {
            0
        } else {
            maxOf(5, adjusted)
        }
    }

    val arcaneSpellFailureChance = if (transformation.equipmentMelded) 0 else character.equipment
        .filter { it.equipped }
        .sumOf { entry ->
            val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor
            if (armor == null) 0 else SpecialMaterialEngine.effectiveArcaneSpellFailure(entry, armor)
        }

    return CharacterSheet(
        characterLevel = actorSheetLevel,
        abilityScores = abilityScores,
        baseAttackBonus = bab,
        combatManeuverBonus = cmb,
        combatManeuverDefense = cmd,
        savingThrows = savingThrows,
        armorClass = armorClass,
        arcaneSpellFailureChance = arcaneSpellFailureChance,
        encumbrance = encumbrance,
        hitPoints = (
            computeActorHitPoints(character, rules, race, abilityScores, companionProgression) +
                computeMythicBonusHitPoints(character, rules) +
                computeFeatBonusHitPoints(
                    selectedFeatIds,
                    companionProgression?.hitDice ?: character.levels.size,
                ) +
                character.hitPointAdjustment +
                familiarMasterHitPointBonus(character, portfolioActors, rules)
            ).coerceAtLeast(1),
        energyResistances = resolveEnergyResistances(activeModifiers),
        damageReductions = resolveDamageReductions(activeModifiers),
        spellResistance = listOfNotNull(
            companionProgression?.spellResistance,
            SorcererBloodlineEngine.spellResistance(character).takeIf { "sorcerer_bloodline_power" in classFeatureIds },
            MonkEngine.diamondSoulSpellResistance(coreMonkLevel),
        ).maxOrNull(),
        deathThreshold = run {
            val mythicFeatures = computeMythicFeatureIds(character, rules)
            computeDeathThreshold(
                constitutionScore = abilityScores[Ability.CON],
                hardToKill = hasHardToKill(mythicFeatures),
            ) + PsychicEngine.survivalInstinctDeathBonus(character, abilityScores.modifier(Ability.WIS))
        },
        initiative = abilityScores.modifier(Ability.DEX) + sumModifiers(activeModifiers, StatTarget.INITIATIVE),
        speed = finalSpeed,
        movementSpeeds = run {
            val companionSpeeds = companionProgression?.movementSpeeds.orEmpty()
            val prestigeSpeeds = DragonDiscipleEngine.movementSpeeds(character)
            (companionSpeeds.keys + prestigeSpeeds.keys).associateWith { mode ->
                maxOf(companionSpeeds[mode] ?: 0, prestigeSpeeds[mode] ?: 0)
            }.let { speeds ->
                if (com.grimlore.app.model.MovementMode.LAND in speeds) {
                    speeds + (com.grimlore.app.model.MovementMode.LAND to finalSpeed)
                } else speeds
            }
        },
        specialSenses = DragonDiscipleEngine.specialSenses(character),
        evasion = hasClassEvasion || companionProgression?.hasEvasion == true || companionProgression?.hasImprovedEvasion == true,
        improvedEvasion = hasClassImprovedEvasion || companionProgression?.hasImprovedEvasion == true,
        uncannyDodge = hasUncannyDodge,
        improvedUncannyDodge = hasImprovedUncannyDodge,
        devotionSaveBonus = if (companionProgression?.hasDevotion == true) 4 else 0,
        skills = computeSkills(
            character,
            rules,
            abilityScores,
            encumbrance,
            activeModifiers,
            selectedFeatIds,
            transformation.size,
            companionProgression,
            fighterArmorTrainingBonus,
        ),
        feats = selectedFeatIds,
        classFeatures = classFeatureIds + computeMythicFeatureIds(character, rules) +
            character.equipment.filter { it.equipped }.flatMap { entry ->
                entry.magicItemId?.let { rules.magicItems[it]?.grantedFeatureIds }.orEmpty()
            },
        mythicTier = computeMythicTier(character),
        mythicPathId = character.mythicTiers.firstOrNull()?.pathId
            ?.takeUnless { character.godlingProfile != null },
        mythicPowerPointsMax = computeMythicPowerPointsMax(character),
        mythicSurgeDie = mythicSurgeDieForTier(computeMythicTier(character)),
        legendaryPowerPointsMax = computeLegendaryPowerPointsMax(character),
        legendaryAbilitySlots = maxLegendaryAbilitySlots(character),
        casterLevel = spellcastingByClass.values.sumOf { it.casterLevel },
        arcaneCasterLevel = spellcastingByClass.entries
            .filter { (classId, _) -> rules.classes[classId]?.casterTradition == CasterTradition.ARCANE }
            .maxOfOrNull { (_, summary) -> summary.casterLevel } ?: 0,
        spellsPerDayByLevel = spellcastingByClass.values
            .flatMap { it.slotsPerDay.entries }
            .groupingBy { it.key }
            .fold(0) { total, entry -> total + entry.value },
        spellsKnownOrPrepared = spellResolutions.map { it.spellId }.distinct(),
        monkKiPool = computeMonkKiPool(levelsByClass, abilityScores, rules.usesElephantInTheRoomRules()),
        monkUnarmedDamageDie = MonkEngine.unarmedDamageDie(coreMonkLevel, transformation.size)
            .takeIf { coreMonkLevel > 0 }.orEmpty(),
        monkAcBonus = monkAcBonus,
        monkFastMovementBonus = monkFastMovementBonus,
        monkStunningFistDc = MonkEngine.stunningFistDC(actorSheetLevel, abilityScores.modifier(Ability.WIS))
            .takeIf { coreMonkLevel > 0 } ?: 0,
        monkStunningFistUsesPerDay = MonkEngine.stunningFistUsesPerDay(
            coreMonkLevel,
            (actorSheetLevel - coreMonkLevel).coerceAtLeast(0),
        ),
        monkWholenessOfBodyHealing = MonkEngine.wholenessOfBodyHealAmount(coreMonkLevel),
        monkQuiveringPalmDc = MonkEngine.quiveringPalmDC(coreMonkLevel, abilityScores.modifier(Ability.WIS)),
        monkSlowFallDistanceFeet = MonkEngine.slowFallDistanceFeet(coreMonkLevel),
        monkSlowFallUnlimited = coreMonkLevel >= 20,
        fighterBraveryBonus = FighterEngine.braveryBonus(classFeatureIds),
        fighterArmorTrainingBonus = fighterArmorTrainingBonus,
        fighterWeaponTrainingBonus = weaponTrainingBonusForLevel(levelsByClass["fighter"]?.size ?: 0),
        weaponTrainingBonusByGroup = computeFighterWeaponTrainingBonuses(character, rules),
        fighterWeaponMasteryWeaponId = fighterWeaponMasteryWeaponId(character, rules),
        fighterArmorMasteryActive = "fighter_armor_mastery" in computeClassFeatures(character, rules) &&
            !transformation.equipmentMelded && character.equipment.any { entry ->
                entry.equipped && entry.itemId?.let { rules.items[it] } is ItemDef.Armor
            },
        paladinSmiteEvilUsesPerDay = PaladinEngine.smiteEvilUsesPerDay(paladinLevel),
        paladinLayOnHandsUsesPerDay = PaladinEngine.layOnHandsUsesPerDay(paladinLevel, chaMod),
        paladinLayOnHandsHealDice = PaladinEngine.layOnHandsHealDiceCount(paladinLevel),
        paladinChannelEnergyDice = PaladinEngine.channelPositiveEnergyDiceCount(paladinLevel),
        paladinChannelEnergyDc = PaladinEngine.channelPositiveEnergyDC(paladinLevel, chaMod),
        paladinDivineBondEnhancementBonus = PaladinEngine.divineBondWeaponEnhancementBonus(paladinLevel),
        paladinDivineBondUsesPerDay = PaladinEngine.divineBondUsesPerDay(paladinLevel),
        paladinWeaponsCountAsGoodAligned = PaladinEngine.auraOfFaithWeaponsCountAsGoodAligned(paladinLevel),
        clericChannelEnergyUsesPerDay = ClericEngine.channelUsesPerDay(
            levelsByClass["cleric"]?.size ?: 0,
            chaMod,
            "cleric_channel_energy" in classFeatureIds,
        ),
        clericChannelEnergyDice = ClericEngine.channelDiceCount(
            levelsByClass["cleric"]?.size ?: 0,
            "cleric_channel_energy" in classFeatureIds,
        ),
        clericChannelEnergyDc = ClericEngine.channelSaveDc(
            levelsByClass["cleric"]?.size ?: 0,
            chaMod,
            "cleric_channel_energy" in classFeatureIds,
        ),
        rangerFavoredEnemyPicks = favoredEnemyPicksForLevel(levelsByClass["ranger"]?.size ?: 0),
        favoredEnemyBonusByType = computeRangerFavoredEnemyBonuses(character, rules),
        favoredTerrainBonusByType = RangerEngine.favoredTerrainBonuses(character),
        rangerCombatStyleId = RangerEngine.selectedCombatStyleId(character),
        rangerTrackBonus = RangerEngine.trackBonus(levelsByClass["ranger"]?.size ?: 0, classFeatureIds),
        rangerWildEmpathyBonus = RangerEngine.wildEmpathyBonus(
            levelsByClass["ranger"]?.size ?: 0,
            abilityScores,
            classFeatureIds,
        ),
        rangerQuarryAttackBonus = RangerEngine.quarryAttackBonus(classFeatureIds),
        rangerMasterHunterDc = RangerEngine.masterHunterDc(
            levelsByClass["ranger"]?.size ?: 0,
            abilityScores,
            classFeatureIds,
        ),
        rogueSneakAttackDice = sneakAttackDiceForLevel(
            (levelsByClass["rogue"]?.size ?: 0) + (levelsByClass[UnchainedClasses.ROGUE_ID]?.size ?: 0),
        ) +
            character.equipment.filter { it.equipped }.sumOf { entry ->
                entry.magicItemId?.let { rules.magicItems[it]?.bonusSneakAttackDice } ?: 0
            },
        rogueTrapfindingBonus = RogueEngine.trapfindingBonus(
            classFeatureIds,
            levelsByClass["rogue"]?.size ?: 0,
            levelsByClass[UnchainedClasses.ROGUE_ID]?.size ?: 0,
        ),
        rogueTrapSenseBonus = RogueEngine.trapSenseBonus(classFeatureIds),
        investigatorInspirationPool = run {
            val inv = levelsByClass["investigator"]?.size ?: 0
            if (inv <= 0) 0
            else InvestigatorEngine.inspirationPoolMaximum(inv, abilityScores.modifier(Ability.INT))
        },
        investigatorStudiedCombatBonus = run {
            val inv = levelsByClass["investigator"]?.size ?: 0
            InvestigatorEngine.studiedCombatAttackBonus(inv, character.investigatorStudiedCombatActive)
        },
        investigatorStudiedStrikeDice = run {
            val inv = levelsByClass["investigator"]?.size ?: 0
            InvestigatorEngine.studiedStrikeDice(inv)
        },
        alchemistBombsPerDay = run {
            val alch = levelsByClass["alchemist"]?.size ?: 0
            if (alch <= 0) 0
            else {
                val feats = computeClassFeatures(character, rules).toSet()
                if (AlchemistEngine.FEATURE_BOMB !in feats) 0
                else AlchemistEngine.bombsPerDay(alch, abilityScores.modifier(Ability.INT))
            }
        },
        alchemistBombDamageDice = run {
            val alch = levelsByClass["alchemist"]?.size ?: 0
            if (alch <= 0) 0 else AlchemistEngine.bombDamageDice(alch)
        },
        inquisitorJudgmentUsesPerDay = run {
            val inq = levelsByClass["inquisitor"]?.size ?: 0
            if (inq <= 0) 0 else InquisitorEngine.judgmentUsesPerDay(inq)
        },
        inquisitorJudgmentSlotCount = run {
            val inq = levelsByClass["inquisitor"]?.size ?: 0
            if (inq <= 0) 0 else InquisitorEngine.judgmentSlotCount(inq)
        },
        inquisitorPreferredJudgment = run {
            val inq = levelsByClass["inquisitor"]?.size ?: 0
            if (inq <= 0) null else InquisitorEngine.selectedJudgmentType(character)
        },
        inquisitorJudgmentActive = character.inquisitorJudgmentActive &&
            (levelsByClass["inquisitor"]?.size ?: 0) > 0,
        inquisitorBaneRoundsPerDay = run {
            val inq = levelsByClass["inquisitor"]?.size ?: 0
            if (inq <= 0) 0 else InquisitorEngine.baneRoundsPerDay(inq)
        },
        inquisitorBaneDamageDie = run {
            val inq = levelsByClass["inquisitor"]?.size ?: 0
            if (inq <= 0) "" else InquisitorEngine.baneDamageDie(inq)
        },
        inquisitorDiscernLiesRoundsPerDay = run {
            val inq = levelsByClass["inquisitor"]?.size ?: 0
            if (inq <= 0) 0 else InquisitorEngine.discernLiesRoundsPerDay(inq)
        },
        oracleMysteryId = run {
            if ((levelsByClass["oracle"]?.size ?: 0) <= 0) null
            else OracleEngine.selectedMysteryId(character)
        },
        oracleCurseId = run {
            if ((levelsByClass["oracle"]?.size ?: 0) <= 0) null
            else OracleEngine.selectedCurseId(character)
        },
        oracleCurseLevel = run {
            if ((levelsByClass["oracle"]?.size ?: 0) <= 0) 0
            else OracleEngine.curseLevel(character)
        },
        oracleRevelationSaveDc = run {
            val ora = levelsByClass["oracle"]?.size ?: 0
            if (ora <= 0) 0
            else OracleEngine.revelationSaveDc(ora, abilityScores.modifier(Ability.CHA))
        },
        witchPatronId = run {
            if ((levelsByClass["witch"]?.size ?: 0) <= 0) null
            else WitchEngine.selectedPatronId(character)
        },
        witchHexSaveDc = run {
            val w = levelsByClass["witch"]?.size ?: 0
            if (w <= 0) 0
            else WitchEngine.hexSaveDc(w, abilityScores.modifier(Ability.INT))
        },
        summonerSummonMonsterUsesPerDay = run {
            val master = SummonerEngine.classicLevel(character).takeIf {
                SummonerEngine.FEATURE_MASTER_SUMMONING in classFeatureIds
            } ?: 0
            val s = maxOf(
                SummonerEngine.classicLevel(character).takeIf { SummonerEngine.FEATURE_SUMMON_MONSTER in classFeatureIds } ?: 0,
                SummonerEngine.unchainedLevel(character).takeIf { SummonerEngine.U_FEATURE_SUMMON in classFeatureIds } ?: 0,
            )
            if (master > 0) SummonerEngine.summoningMasteryUsesPerDay(abilityScores.modifier(Ability.CHA))
            else if (s <= 0) 0
            else SummonerEngine.summonMonsterUsesPerDay(abilityScores.modifier(Ability.CHA))
        },
        summonerSummonMonsterPower = run {
            val s = maxOf(
                SummonerEngine.classicLevel(character).takeIf {
                    SummonerEngine.FEATURE_SUMMON_MONSTER in classFeatureIds ||
                        SummonerEngine.FEATURE_MASTER_SUMMONING in classFeatureIds
                } ?: 0,
                SummonerEngine.unchainedLevel(character).takeIf { SummonerEngine.U_FEATURE_SUMMON in classFeatureIds } ?: 0,
            )
            if (s <= 0) "" else SummonerEngine.summonMonsterRoman(s)
        },
        summonerBondSensesRoundsPerDay = run {
            val s = maxOf(
                SummonerEngine.classicLevel(character).takeIf { SummonerEngine.FEATURE_BOND_SENSES in classFeatureIds } ?: 0,
                SummonerEngine.unchainedLevel(character).takeIf { SummonerEngine.U_FEATURE_BOND in classFeatureIds } ?: 0,
            )
            if (s <= 0) 0 else SummonerEngine.bondSensesRoundsPerDay(s)
        },
        summonerMakersCallUsesPerDay = run {
            val s = maxOf(
                SummonerEngine.classicLevel(character).takeIf { SummonerEngine.FEATURE_MAKERS_CALL in classFeatureIds } ?: 0,
                SummonerEngine.unchainedLevel(character).takeIf { SummonerEngine.U_FEATURE_MAKERS in classFeatureIds } ?: 0,
            )
            if (s <= 0) 0 else SummonerEngine.makersCallUsesPerDay(s)
        },
        summonerEvolutionPool = run {
            val s = SummonerEngine.evolutionPoolLevel(character, classFeatureIds.toSet())
            if (s <= 0) 0 else SummonerEngine.evolutionPool(s)
        },
        cavalierOrderId = run {
            if ((levelsByClass["cavalier"]?.size ?: 0) <= 0) null
            else CavalierEngine.selectedOrderId(character)
        },
        cavalierChallengeUsesPerDay = run {
            val c = levelsByClass["cavalier"]?.size ?: 0
            if (c <= 0) 0 else CavalierEngine.challengeUsesPerDay(c)
        },
        bardActivePerformance = run {
            if ((levelsByClass["bard"]?.size ?: 0) <= 0 || "bard_bardic_performance" !in classFeatureIds) null
            else selectedBardActivePerformance(character)
        },
        bardLoreMasterUsesPerDay = run {
            val b = levelsByClass["bard"]?.size ?: 0
            if (b <= 0 || "bard_lore_master" !in classFeatureIds) 0 else BardPerformanceEngine.loreMasterUsesPerDay(b)
        },
        bardJackOfAllTradesUntrained = run {
            val b = levelsByClass["bard"]?.size ?: 0
            "bard_jack_of_all_trades" in classFeatureIds && BardPerformanceEngine.jackOfAllTradesUntrainedSkills(b)
        },
        bardJackOfAllTradesAllClassSkills = run {
            val b = levelsByClass["bard"]?.size ?: 0
            "bard_jack_of_all_trades" in classFeatureIds && BardPerformanceEngine.jackOfAllTradesAllSkillsAreClassSkills(b)
        },
        bardJackOfAllTradesTakeTenAnywhere = run {
            val b = levelsByClass["bard"]?.size ?: 0
            "bard_jack_of_all_trades" in classFeatureIds && BardPerformanceEngine.jackOfAllTradesTakeTenAnywhere(b)
        },
        bardPerformanceStartAction = run {
            val b = levelsByClass["bard"]?.size ?: 0
            if (b <= 0 || "bard_bardic_performance" !in classFeatureIds) "" else BardPerformanceEngine.performanceStartAction(b)
        },
        wizardEnergyAbsorptionPerDay = run {
            val w = levelsByClass["wizard"]?.size ?: 0
            if (w <= 0 || "wizard_arcane_school" !in classFeatureIds || character.wizardSpecialistSchool() != SpellSchool.ABJURATION) 0
            else WizardArcaneSchoolEngine.energyAbsorptionPerDay(w)
        },
        wizardResistanceEnergy = run {
            if ((levelsByClass["wizard"]?.size ?: 0) <= 0 || "wizard_arcane_school" !in classFeatureIds) null
            else selectedWizardResistanceEnergy(character)
        },
        wildShapeUsesPerDay = run {
            val d = levelsByClass["druid"]?.size ?: 0
            if (d <= 0 || "druid_wild_shape" !in classFeatureIds) 0 else WildShapeEngine.usesPerDay(d)
        },
        wildShapeAtWill = run {
            val d = levelsByClass["druid"]?.size ?: 0
            d > 0 && "druid_wild_shape" in classFeatureIds && WildShapeEngine.atWill(d)
        },
        wildShapeDurationHours = run {
            val d = levelsByClass["druid"]?.size ?: 0
            if (d <= 0 || "druid_wild_shape" !in classFeatureIds) 0 else WildShapeEngine.durationHours(d)
        },
        wildShapeEligibleFormIds = run {
            val d = levelsByClass["druid"]?.size ?: 0
            if (d <= 0 || "druid_wild_shape" !in classFeatureIds) emptySet()
            else WildShapeEngine.eligibleForms(d, rules.transformations.values.toList())
                .map { it.id }
                .toSet()
        },
        druidWildEmpathyBonus = run {
            val d = levelsByClass["druid"]?.size ?: 0
            if ("druid_wild_empathy" !in classFeatureIds) 0
            else WildShapeEngine.wildEmpathyBonus(d, abilityScores.modifier(Ability.CHA))
        },
        druidWoodlandStrideActive = "druid_woodland_stride" in classFeatureIds,
        druidTracklessStepActive = "druid_trackless_step" in classFeatureIds,
        resistNaturesLureBonus = run {
            val d = levelsByClass["druid"]?.size ?: 0
            if (d <= 0 || "druid_resist_natures_lure" !in classFeatureIds) 0
            else WildShapeEngine.resistNaturesLureBonus(d)
        },
        druidVenomImmunityActive = "druid_venom_immunity" in classFeatureIds,
        druidThousandFacesActive = "druid_a_thousand_faces" in classFeatureIds,
        druidTimelessBodyActive = "druid_timeless_body" in classFeatureIds,
        cavalierChallengeDamageBonus = run {
            val c = levelsByClass["cavalier"]?.size ?: 0
            if (c <= 0 || !character.cavalierChallengeActive) 0
            else CavalierEngine.challengeDamageBonus(c)
        },
        cavalierBannerFearBonus = run {
            val c = levelsByClass["cavalier"]?.size ?: 0
            if (c <= 0) 0 else CavalierEngine.bannerFearBonus(c)
        },
        cavalierTacticianUsesPerDay = run {
            val c = levelsByClass["cavalier"]?.size ?: 0
            if (c <= 0) 0 else CavalierEngine.tacticianUsesPerDay(c)
        },
        rageActive = rageEffectActive,
        selectedRagePowerIds = selectedRagePowerIds,
        renewedVigorDice = if (CoreRagePowers.RENEWED_VIGOR in selectedRagePowerIds) {
            val barbLevels = (levelsByClass["barbarian"]?.size ?: 0) +
                (levelsByClass[UnchainedClasses.BARBARIAN_ID]?.size ?: 0)
            "${1 + (barbLevels - 4).coerceAtLeast(0) / 4}d8"
        } else null,
        terrifyingHowlDc = if (CoreRagePowers.TERRIFYING_HOWL in selectedRagePowerIds) {
            val barbLevels = (levelsByClass["barbarian"]?.size ?: 0) +
                (levelsByClass[UnchainedClasses.BARBARIAN_ID]?.size ?: 0)
            10 + barbLevels / 2 + abilityScores.modifier(Ability.STR)
        } else null,
        selectedArcanistExploitIds = selectedArcanistExploits,
        arcanistExploitSaveDc = (10 + (levelsByClass["arcanist"]?.size ?: 0) / 2 + abilityScores.modifier(Ability.CHA))
            .takeIf { selectedArcanistExploits.isNotEmpty() },
        arcanistReservoirSpellBoostBonus = arcanistReservoirBoostBonus,
        arcanistExploitActions = computeArcanistExploitActions(
            selectedArcanistExploits,
            levelsByClass["arcanist"]?.size ?: 0,
            abilityScores.modifier(Ability.CHA),
            bab + abilityScores.modifier(Ability.DEX) + sizeAttackModifier(transformation.size) + effectAttackBonus,
            rules,
        ),
        classOptionActions = computeClassOptionActions(
            character = character,
            selectedOptionIds = selectedOptionIds,
            baseAttackBonus = bab,
            meleeTouchAttackBonus = bab + abilityScores.modifier(Ability.STR) +
                sizeAttackModifier(transformation.size) + effectAttackBonus,
            rangedTouchAttackBonus = bab + abilityScores.modifier(Ability.DEX) +
                sizeAttackModifier(transformation.size) + effectAttackBonus,
            dexterityModifier = abilityScores.modifier(Ability.DEX),
            intelligenceModifier = abilityScores.modifier(Ability.INT),
            wisdomModifier = abilityScores.modifier(Ability.WIS),
            charismaModifier = abilityScores.modifier(Ability.CHA),
            rules = rules,
        ),
        sorcererBloodlineEffectiveLevelBonus = DragonDiscipleEngine.level(character) +
            character.equipment.filter { it.equipped }.sumOf { entry ->
                entry.magicItemId?.let { rules.magicItems[it]?.sorcererBloodlineEffectiveLevelBonus } ?: 0
            },
        smiteEvilAttackBonus = if (smiteEvilActive) chaMod.coerceAtLeast(0) else 0,
        smiteEvilDamageBonus = if (smiteEvilActive) paladinLevel else 0,
        smiteEvilAcBonus = if (smiteEvilActive) chaMod.coerceAtLeast(0) else 0,
        powerAttackPenalty = powerAttackStep,
        deadlyAimPenalty = deadlyAimStep,
        deadlyAimDamageBonus = deadlyAimWeaponDamageBonus(deadlyAimStep, ranged = true),
        combatExpertisePenalty = combatExpertiseStep,
        combatExpertiseAcBonus = if (losesDexToAc) 0 else combatExpertiseStep,
        elephantRiskyStrikePenalty = riskyStrikeStep,
        elephantDefensiveStancePenalty = defensiveStanceStep,
        elephantDefensiveStanceAcBonus = if (losesDexToAc) 0 else defensiveStanceStep,
        activeEffectAttackBonus = effectAttackBonus,
        activeEffectDamageBonus = effectDamageBonus,
        availableEffectIds = computeAvailableEffectIds(character, selectedFeatIds, rules),
        spellcastingByClass = spellcastingByClass,
        spellResolutions = spellResolutions,
        activeConditionFlags = activeConditionDefs.flatMap { it.flags }.toSet(),
        availableModifierContexts = availableModifierContexts,
        conditionalCmbBonusByContext = conditionalCmbBonusByContext,
        conditionalCmdBonusByContext = conditionalCmdBonusByContext,
        effectiveSize = transformation.size,
        activeTransformationName = transformation.name,
        appliedTemplateNames = transformation.templateNames,
        naturalAttacks = computeNaturalAttacks(
            transformation.naturalAttacks + companionProgression?.naturalAttacks.orEmpty() + (if (rageBenefitsActive && CoreRagePowers.ANIMAL_FURY in selectedRagePowerIds) {
                listOf(coreRageBite())
            } else emptyList()) + if (coreMonkLevel > 0 || "unarmed_combatant" in selectedFeatIds) {
                listOf(elephantUnarmedStrike(coreMonkLevel))
            } else {
                emptyList()
            } + if (
                "alchemist_discovery_feral_mutagen" in selectedOptionIds &&
                character.activeEffects.any { it.active && it.effectId?.startsWith("alchemist_mutagen_") == true }
            ) {
                alchemistFeralMutagenAttacks()
            } else {
                emptyList()
            } + BloodragerBloodlineEngine.naturalAttacks(
                character,
                computeClassFeatures(character, rules).toSet(),
            ) + BloodragerArchetypeEngine.naturalAttacks(character, bloodrageEffectActive) +
                WitchEngine.nailsNaturalAttacks(
                    WitchEngine.witchLevel(character),
                    selectedOptionIds,
                ) + if ("sorcerer_bloodline_power" in classFeatureIds) {
                    SorcererBloodlineEngine.naturalAttacks(character)
                } else {
                    emptyList()
                } + DragonDiscipleEngine.naturalAttacks(character),
            transformation.size,
            bab,
            abilityScores.modifier(Ability.STR),
            effectAttackBonus - defensiveStanceStep,
            effectDamageBonus,
            riskyStrikeStep,
            attackAbilityModifier = if (elephantRules) {
                maxOf(abilityScores.modifier(Ability.STR), abilityScores.modifier(Ability.DEX))
            } else {
                abilityScores.modifier(Ability.STR)
            },
            secondaryAttackPenalty = if (companionProgression?.hasMultiattack == true) -2 else -5,
            grantExtraPrimaryAttack = companionProgression?.hasMultiattack == true,
            improvedDamageKinds = (
                activeAnimalCompanionFeatChoices(character, companionProgression, rules)
                    .map { it.featId to it.optionId } +
                activeEidolonFeatChoices(character, companionProgression, rules)
                    .map { it.featId to it.optionId } +
                activePhantomFeatChoices(character, companionProgression, rules)
                    .map { it.featId to it.optionId }
                ).filter { it.first == "monster_improved_natural_attack" }
                .mapNotNull { (_, optionId) ->
                    optionId?.removePrefix("natural_attack_kind:")
                        ?.let { value -> runCatching { NaturalAttackKind.valueOf(value) }.getOrNull() }
                }.toSet(),
            focusedAttackKinds = (
                activeAnimalCompanionFeatChoices(character, companionProgression, rules)
                    .map { it.featId to it.optionId } +
                activeEidolonFeatChoices(character, companionProgression, rules)
                    .map { it.featId to it.optionId } +
                activePhantomFeatChoices(character, companionProgression, rules)
                    .map { it.featId to it.optionId }
                ).filter { it.first == "weapon_focus" }
                .mapNotNull { (_, optionId) ->
                    optionId?.removePrefix("natural_attack_kind:")
                        ?.let { value -> runCatching { NaturalAttackKind.valueOf(value) }.getOrNull() }
                }.toSet(),
        ),
        equipmentMelded = transformation.equipmentMelded,
        attackSizeModifier = sizeAttackModifier(transformation.size),
        companionProgression = companionProgression,
        weaponProficiencyCategories = (levelsByClass.keys
            .flatMap { rules.classes[it]?.weaponProficiencyCategories.orEmpty() }.toSet() +
            (if (MediumEngine.selectedSpiritKey(character) == "champion") setOf(WeaponProficiency.MARTIAL) else emptySet()) +
            (if ("simple_weapon_proficiency" in selectedFeatIds) setOf(WeaponProficiency.SIMPLE) else emptySet()) +
            (if (
                companionProgression?.role == com.grimlore.app.model.ActorRole.EIDOLON &&
                character.companionState?.eidolonEvolutions.orEmpty().any { it.evolutionId == "weapon_training" }
            ) setOf(WeaponProficiency.SIMPLE) else emptySet()) +
            (if (
                companionProgression?.role == com.grimlore.app.model.ActorRole.EIDOLON &&
                character.companionState?.eidolonEvolutions.orEmpty().any {
                    it.evolutionId == "weapon_training" && it.extraPoints >= 2
                }
            ) setOf(WeaponProficiency.MARTIAL) else emptySet()) +
            archetypeProficiencyDeltas.flatMap { it.addsWeaponProficiencyCategories }
            ) - archetypeProficiencyDeltas.flatMap { it.removesWeaponProficiencyCategories },
        specificWeaponProficiencyIds = levelsByClass.keys
            .flatMap { rules.classes[it]?.specificWeaponProficiencyIds.orEmpty() }.toSet() +
            (if (MediumEngine.selectedSpiritKey(character) == "champion") MediumEngine.selectedChampionExoticWeaponIds(character) else emptySet()) +
            effectiveFeatChoices(character).filter {
                    it.featId in setOf("martial_weapon_proficiency", "exotic_weapon_proficiency")
                }.mapNotNull { it.optionId?.removePrefix(CORE_WEAPON_SELECTION_PREFIX) } +
            character.patronDeity?.takeIf {
                it.name.isNotBlank() && levelsByClass.keys.any { classId ->
                    classId in setOf("cleric", "inquisitor", "warpriest")
                }
            }?.favoredWeaponId?.takeIf { rules.items[it] is ItemDef.Weapon }?.let(::setOf).orEmpty() +
            archetypeProficiencyDeltas.flatMap { it.addsSpecificWeaponProficiencyIds },
        armorProficiencyCategories = (levelsByClass.keys
            .flatMap { rules.classes[it]?.armorProficiencyCategories.orEmpty() }.toSet() +
            (if (MediumEngine.selectedSpiritKey(character) == "guardian") setOf(ArmorProficiency.HEAVY, ArmorProficiency.SHIELD) else emptySet()) +
            (if ("shield_proficiency" in selectedFeatIds) setOf(ArmorProficiency.SHIELD) else emptySet()) +
            (if ("magus_medium_armor" in computeClassFeatures(character, rules)) setOf(ArmorProficiency.MEDIUM) else emptySet()) +
            (if ("magus_heavy_armor" in computeClassFeatures(character, rules)) setOf(ArmorProficiency.HEAVY) else emptySet()) +
            BloodragerArchetypeEngine.extraArmorProficiencies(character) +
            archetypeProficiencyDeltas.flatMap { it.addsArmorProficiencyCategories }
            ) - archetypeProficiencyDeltas.flatMap { it.removesArmorProficiencyCategories },
        towerShieldProficient = (
            levelsByClass.keys.any { rules.classes[it]?.towerShieldProficient == true } ||
                MediumEngine.selectedSpiritKey(character) == "guardian" ||
                "tower_shield_proficiency" in selectedFeatIds ||
                archetypeProficiencyDeltas.any { it.addsTowerShieldProficiency }
            ) && archetypeProficiencyDeltas.none { it.removesTowerShieldProficiency },
        skillDefinitions = allSkillDefinitions(character, rules),
    )
}

private fun elephantUnarmedStrike(monkLevel: Int): NaturalAttackDef {
    val medium = when {
        monkLevel >= 20 -> "2d10"
        monkLevel >= 16 -> "2d8"
        monkLevel >= 12 -> "2d6"
        monkLevel >= 8 -> "1d10"
        monkLevel >= 4 -> "1d8"
        else -> "1d6"
    }
    val small = when {
        monkLevel >= 20 -> "2d8"
        monkLevel >= 16 -> "2d6"
        monkLevel >= 12 -> "1d10"
        monkLevel >= 8 -> "1d8"
        monkLevel >= 4 -> "1d6"
        else -> "1d4"
    }
    val large = when {
        monkLevel >= 20 -> "4d8"
        monkLevel >= 16 -> "3d8"
        monkLevel >= 12 -> "3d6"
        monkLevel >= 8 -> "2d8"
        monkLevel >= 4 -> "2d6"
        else -> "1d8"
    }
    return NaturalAttackDef(
        id = "elephant_unarmed_strike",
        name = "Unarmed Strike",
        kind = NaturalAttackKind.OTHER,
        role = NaturalAttackRole.PRIMARY,
        damageBySize = mapOf(Size.SMALL to small, Size.MEDIUM to medium, Size.LARGE to large),
        damageTypes = setOf("B"),
    )
}

private fun resolveCompanionModifiers(
    character: Character,
    race: RaceDef,
    progression: com.grimlore.app.model.CompanionProgressionSummary?,
    rules: RulesDatabase,
): List<StatModifier> {
    if (progression == null) return emptyList()
    val modifiers = progression.abilityModifiers.map { (ability, amount) ->
        StatModifier(ABILITY_STAT_TARGETS.getValue(ability), amount)
    }.toMutableList()
    if (progression.role == com.grimlore.app.model.ActorRole.FAMILIAR) {
        progression.intelligenceScore?.let { intelligence ->
            val unmodified = computeAbilityScores(character, race)[Ability.INT]
            modifiers += StatModifier(StatTarget.ABILITY_INT, intelligence - unmodified)
        }
    }
    val improvedNaturalArmorCount = (
        activeAnimalCompanionFeatChoices(character, progression, rules).map { it.featId } +
            activePhantomFeatChoices(character, progression, rules).map { it.featId }
        ).count { it == "monster_improved_natural_armor" }
    val naturalArmorBonus = progression.naturalArmorBonus + improvedNaturalArmorCount
    if (naturalArmorBonus != 0) {
        modifiers += StatModifier(
            StatTarget.ARMOR_CLASS,
            naturalArmorBonus,
            bonusType = BonusType.NATURAL_ARMOR,
        )
        modifiers += StatModifier(
            StatTarget.FLAT_FOOTED_ARMOR_CLASS,
            naturalArmorBonus,
            bonusType = BonusType.NATURAL_ARMOR,
        )
    }
    if (progression.hasDevotion) {
        modifiers += SavingThrow.entries.map { save ->
            StatModifier(
                target = when (save) {
                    SavingThrow.FORTITUDE -> StatTarget.SAVE_FORTITUDE
                    SavingThrow.REFLEX -> StatTarget.SAVE_REFLEX
                    SavingThrow.WILL -> StatTarget.SAVE_WILL
                },
                amount = if (save == SavingThrow.WILL) 4 else 0,
                bonusType = BonusType.MORALE,
                condition = ModifierCondition.AGAINST_ENCHANTMENT,
            )
        }.filter { it.amount != 0 }
    }
    modifiers += progression.evolutionModifiers
    return modifiers
}

private fun computeActorHitPoints(
    character: Character,
    rules: RulesDatabase,
    race: RaceDef,
    abilityScores: AbilityScores,
    progression: com.grimlore.app.model.CompanionProgressionSummary?,
): Int {
    progression?.hitPointsOverride?.let { return it }
    val hitDice = progression?.hitDice
    if (hitDice != null && character.levels.isEmpty()) {
        val constitutionHitPoints = hitDice * abilityScores.modifier(Ability.CON)
        val averageHitPoints = when (character.actorRole) {
            // Animal companions use d8 racial Hit Dice. Average the complete pool (4.5 per die),
            // rather than rounding every die up independently.
            com.grimlore.app.model.ActorRole.ANIMAL_COMPANION -> hitDice * 9 / 2
            // Eidolons and spiritualist phantoms use d10 Hit Dice (5.5 per die).
            com.grimlore.app.model.ActorRole.EIDOLON,
            com.grimlore.app.model.ActorRole.PHANTOM -> hitDice * 11 / 2
            else -> hitDice * 9 / 2
        }
        return maxOf(hitDice, averageHitPoints + constitutionHitPoints)
    }
    return computeHitPoints(character, rules, race, abilityScores)
}

/** Flattens every active [com.grimlore.app.model.ActiveEffectEntry] (curated or custom)
 * into a single modifier list. Inactive entries contribute nothing. */
private fun resolveActiveModifiers(character: Character, rules: RulesDatabase): List<StatModifier> =
    character.activeEffects.filter {
        it.active &&
            it.effectId != "rage" &&
            it.effectId != UnchainedClasses.RAGE_EFFECT_ID &&
            it.effectId != BloodragerClass.BLOODRAGE_EFFECT_ID
    }.flatMap { entry ->
        // Alchemist mutagen: tiered modifiers from discoveries (greater/grand/true).
        if (AlchemistEngine.isMutagenEffectId(entry.effectId)) {
            val primary = AlchemistEngine.primaryPhysicalFromEffectId(entry.effectId)
                ?: return@flatMap emptyList()
            val selected = character.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
            return@flatMap AlchemistEngine.mutagenModifiers(
                primary = primary,
                secondary = character.alchemistMutagenSecondary,
                tier = AlchemistEngine.mutagenTier(selected),
            )
        }
        val definition = entry.effectId?.let { rules.effects[it] }
        val modifiers = definition?.modifiers ?: entry.customModifiers
        val adjustmentDefinitions = definition?.adjustments.orEmpty().associateBy { it.id }
        modifiers
            .filter { it.condition == ModifierCondition.ALWAYS || it.condition in entry.enabledConditions }
            .map { modifier ->
                val adjustmentId = modifier.adjustmentId ?: return@map modifier
                val definitionForAdjustment = adjustmentDefinitions[adjustmentId]
                val requested = entry.adjustments[adjustmentId]
                    ?: definitionForAdjustment?.defaultValue
                    ?: modifier.amount
                modifier.copy(
                    amount = if (definitionForAdjustment == null) requested else requested.coerceIn(
                        definitionForAdjustment.minimum,
                        definitionForAdjustment.maximum,
                    ),
                )
            }
    }

/** Unlike active effects, traits are permanent once selected - there's no toggle to check. */
private fun resolveTraitModifiers(character: Character, rules: RulesDatabase): List<StatModifier> =
    character.selectedTraits.flatMap { traitId ->
        val trait = rules.traits[traitId] ?: return@flatMap emptyList()
        mergeModifiers(
            trait.modifiers.map { if (it.bonusType == BonusType.UNTYPED) it.copy(bonusType = BonusType.TRAIT) else it },
            compilePassiveMechanics(trait.description, rules.skills.values).modifiers,
        )
    }

/** Imported feats use the same conservative prose compiler as traits. Conditional and activated
 * benefits do not become permanent sheet bonuses; those require an explicit effect/toggle.
 * [tierAmount] lets Mythic Feats' "add your tier to X" phrasing resolve against the character's
 * actual mythic tier instead of a literal digit - it's simply ignored (no match) for feats that
 * don't mention "tier" at all. */
private fun resolveFeatModifiers(featIds: Collection<String>, rules: RulesDatabase, tierAmount: Int?): List<StatModifier> =
    featIds.flatMap { featId ->
        val feat = rules.feats[featId] ?: return@flatMap emptyList()
        mergeModifiers(
            feat.modifiers + curatedCoreAndMythicFeatModifiers(featId),
            compilePassiveMechanics(feat.benefit, rules.skills.values, tierAmount).modifiers,
        )
    }

/** Core feat wording predates the imported prose compiler's intentionally narrow grammar.
 * These are unconditional, sheet-wide values with no target/weapon choice to guess. */
private fun curatedCoreAndMythicFeatModifiers(featId: String): List<StatModifier> = when (featId) {
    "dodge" -> listOf(
        StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
        StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
    )
    "mythic_dodge" -> listOf(
        StatModifier(StatTarget.ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
        StatModifier(StatTarget.TOUCH_ARMOR_CLASS, 1, bonusType = BonusType.DODGE),
    )
    "improved_initiative" -> listOf(StatModifier(StatTarget.INITIATIVE, 4))
    "great_fortitude" -> listOf(StatModifier(StatTarget.SAVE_FORTITUDE, 2))
    "lightning_reflexes" -> listOf(StatModifier(StatTarget.SAVE_REFLEX, 2))
    "iron_will" -> listOf(StatModifier(StatTarget.SAVE_WILL, 2))
    "mobility" -> listOf(
        StatModifier(
            StatTarget.ARMOR_CLASS, 4, bonusType = BonusType.DODGE,
            condition = ModifierCondition.AGAINST_MOVEMENT_AOO,
        ),
        StatModifier(
            StatTarget.TOUCH_ARMOR_CLASS, 4, bonusType = BonusType.DODGE,
            condition = ModifierCondition.AGAINST_MOVEMENT_AOO,
        ),
    )
    "improved_trip", "greater_trip" -> coreManeuverFeatModifiers(ModifierCondition.AGAINST_TRIP)
    "improved_grapple", "greater_grapple" -> coreManeuverFeatModifiers(ModifierCondition.AGAINST_GRAPPLE)
    "improved_disarm", "greater_disarm" -> coreManeuverFeatModifiers(ModifierCondition.AGAINST_DISARM)
    "improved_sunder", "greater_sunder" -> coreManeuverFeatModifiers(ModifierCondition.AGAINST_SUNDER)
    "improved_bull_rush", "greater_bull_rush" -> coreManeuverFeatModifiers(ModifierCondition.AGAINST_BULL_RUSH)
    "improved_overrun", "greater_overrun" -> coreManeuverFeatModifiers(ModifierCondition.AGAINST_OVERRUN)
    else -> emptyList()
}

private fun coreManeuverFeatModifiers(condition: ModifierCondition): List<StatModifier> = listOf(
    StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, 2, condition = condition),
    StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, 2, condition = condition),
)

/** Toughness grants 3 HP or 1/HD, whichever is greater. Mythic Toughness doubles that feat's
 * contribution; it does not double class, Constitution, favored-class, or path hit points. */
private fun computeFeatBonusHitPoints(featIds: Collection<String>, characterLevel: Int): Int {
    if ("toughness" !in featIds) return 0
    val toughness = characterLevel.coerceAtLeast(3)
    return toughness * if ("mythic_toughness" in featIds) 2 else 1
}

/** Class features (including Mythic Adventures' base/path abilities) get the same conservative
 * compilation as feats/traits. A resolved feature id can come from either rules.classFeatures
 * (base abilities, and paths' fixed named 1st/10th-tier features) or rules.mythicPowers (a
 * character's chosen universal/path ability picks each tier) - both are checked, since most of
 * what a real mythic character actually selects lives in the latter map. Most path/universal
 * powers are triggered or resource-spending abilities the compiler correctly leaves textual -
 * only unconditional flat/tier-scaled bonuses become real sheet modifiers here. */
private fun resolveClassFeatureModifiers(character: Character, rules: RulesDatabase, tierAmount: Int?): List<StatModifier> {
    val featureIds = computeClassFeatures(character, rules) + computeMythicFeatureIds(character, rules)
    val resolved = featureIds.filterNot(FighterEngine::isBraveryFeature).flatMap { featureId ->
        rules.classFeatures[featureId]?.let { feature ->
            mergeModifiers(feature.modifiers, compilePassiveMechanics(feature.description, rules.skills.values, tierAmount).modifiers)
        } ?: rules.mythicPowers[featureId]?.let { power ->
            mergeModifiers(power.modifiers, compilePassiveMechanics(power.description, rules.skills.values, tierAmount).modifiers)
        } ?: emptyList()
    }
    val curated = buildList {
        addAll(FighterEngine.braveryModifiers(featureIds))
        if ("loremaster_greater_lore" in featureIds) add(
            StatModifier(
                target = StatTarget.SKILL,
                amount = 10,
                skillId = "spellcraft",
                bonusType = BonusType.CIRCUMSTANCE,
                condition = ModifierCondition.IDENTIFY_MAGIC_ITEM,
            ),
        )
    }
    return mergeModifiers(resolved, curated)
}

private fun mergeModifiers(
    explicit: List<StatModifier>,
    compiled: List<StatModifier>,
): List<StatModifier> = (explicit + compiled).distinctBy {
    listOf(it.target, it.amount, it.skillId, it.bonusType, it.condition, it.descriptor)
}

/** ALWAYS modifiers always apply; scoped combat modifiers apply only when the player enables the context. */
private fun filterByEnabledContexts(
    modifiers: List<StatModifier>,
    enabled: Set<ModifierCondition>,
): List<StatModifier> = modifiers.filter {
    it.condition == ModifierCondition.ALWAYS || it.condition in enabled
}

private fun selectedArchetypes(character: Character, rules: RulesDatabase): List<Pair<Int, ArchetypeDef>> =
    character.levels.groupBy { it.classId }.flatMap { (_, levels) ->
        val classLevel = levels.size
        levels.minBy { it.level }.archetypeIds.mapNotNull { id -> rules.archetypes[id]?.let { classLevel to it } }
    }

private fun resolveArchetypeModifiers(character: Character, rules: RulesDatabase): List<StatModifier> {
    val selected = selectedArchetypes(character, rules)
    return selected.flatMap { (classLevel, archetype) ->
        val explicit = archetype.modifiersByLevel.filterKeys { it <= classLevel }.values.flatten()
        val compiled = rules.archetypeRulesText[archetype.id]?.let { source ->
            compileArchetypePassiveMechanics(archetype, source, classLevel, rules.skills.values).modifiers
        }.orEmpty()
        val legacy = mergeModifiers(explicit, compiled)
        val fighter = when (archetype.id) {
            "fighter_archer" -> FighterArchetypeEngine.archerHawkeyeModifiers(classLevel) +
                FighterArchetypeEngine.archerEvasiveModifiers(classLevel) +
                FighterArchetypeEngine.archerRangedDefenseModifiers(classLevel)
            "fighter_free_hand_fighter" -> FighterArchetypeEngine.freeHandDeceptiveStrikeModifiers(classLevel) +
                FighterArchetypeEngine.freeHandElusiveModifiers(classLevel)
            "fighter_mobile_fighter" -> FighterArchetypeEngine.mobileFleetFootedModifiers(classLevel)
            "fighter_phalanx_soldier" -> FighterArchetypeEngine.phalanxStandFirmModifiers(classLevel)
            "fighter_savage_warrior" -> FighterArchetypeEngine.savageWarriorNaturalSavageryModifiers(classLevel)
            "fighter_two_handed_fighter" -> FighterArchetypeEngine.twoHandedShatteringStrikeModifiers(classLevel)
            "fighter_weapon_master" -> FighterArchetypeEngine.weaponMasterWeaponGuardModifiers(classLevel) +
                FighterArchetypeEngine.weaponMasterWeaponTrainingModifiers(classLevel)
            "fighter_shielded_fighter" -> FighterArchetypeEngine.shieldedFighterShieldMasteryModifiers(classLevel)
            "fighter_roughrider" -> FighterArchetypeEngine.roughriderMountedMettleModifiers(classLevel) +
                FighterArchetypeEngine.roughriderIndomitableSteedModifiers(classLevel)
            else -> emptyList()
        }
        val declarative = rules.archetypeMechanics[archetype.id]?.let { definition ->
            DeclarativeArchetypeEngine.resolveModifiers(
                definition,
                classLevel,
                character.baseAbilityScores::modifier,
            )
        }.orEmpty()
        // Reviewed mechanics supersede prose candidates for the same archetype and stat channel,
        // even when the candidate lost a situational clause. Merge per archetype so an unrelated
        // multiclass archetype affecting the same stat remains an independent bonus source.
        val dedicatedKeys = fighter.map(::archetypeModifierChannel).toSet()
        val declarativeWithoutDedicatedChannels = declarative
            .filterNot { archetypeModifierChannel(it) in dedicatedKeys }
        val reviewed = mergeModifiers(fighter, declarativeWithoutDedicatedChannels)
        val reviewedSourceKeys = reviewed.map(::archetypeModifierSourceChannel).toSet()
        val legacyWithoutReviewedChannels = legacy
            .filterNot { archetypeModifierSourceChannel(it) in reviewedSourceKeys }
        mergeModifiers(legacyWithoutReviewedChannels, reviewed)
    }
}

private fun archetypeModifierChannel(modifier: StatModifier): List<Any?> = listOf(
    modifier.target,
    modifier.skillId,
    modifier.bonusType,
    modifier.condition,
    modifier.descriptor,
)

/** Same source channel as [archetypeModifierChannel], ignoring a condition lost by prose parsing. */
private fun archetypeModifierSourceChannel(modifier: StatModifier): List<Any?> = listOf(
    modifier.target,
    modifier.skillId,
    modifier.bonusType,
    modifier.descriptor,
)

/** Domains, hexes, rogue talents, discoveries, etc. picked via [CharacterLevel.selections].
 * Applied once per distinct chosen option regardless of pick count - the handful of pools where
 * picking the same option again stacks a bigger bonus (favored enemy, weapon training groups)
 * expose a dedicated per-target bonus map on [CharacterSheet] instead of a flat StatModifier,
 * since the bonus only matters against a specific creature type or weapon group, not everywhere. */
private fun resolveSelectionModifiers(character: Character, rules: RulesDatabase): List<StatModifier> =
    character.levels.flatMap { it.selections.values }
        .flatMap { it.keys }
        .distinct()
        .flatMap { optionId -> rules.selectableOptions[optionId]?.modifiers.orEmpty() }

/** Per-pick feat bonuses whose amount depends on the selected target and this character's ranks. */
private fun resolveParameterizedFeatModifiers(
    character: Character,
    selectedFeatIds: Collection<String>,
): List<StatModifier> = buildList {
    val ranksBySkill = character.levels.flatMap { level ->
        level.skillRanks.entries + if (character.backgroundSkillsEnabled) level.backgroundSkillRanks.entries else emptySet()
    }
        .groupingBy { it.key }
        .fold(0) { total, entry -> total + entry.value }
        .toMutableMap()
    character.companionState?.animalCompanionSkillRanks.orEmpty().forEach { (skillId, ranks) ->
        ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + ranks
    }
    character.companionState?.eidolonSkillRanks.orEmpty().forEach { (skillId, ranks) ->
        ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + ranks
    }
    character.companionState?.phantomSkillRanks.orEmpty().forEach { (skillId, ranks) ->
        ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + ranks
    }
    val choices = (
        effectiveFeatChoices(character).map { it.featId to it.optionId } +
            character.companionState?.animalCompanionFeatChoices.orEmpty().map { it.featId to it.optionId } +
            character.companionState?.eidolonFeatChoices.orEmpty().map { it.featId to it.optionId } +
            character.companionState?.phantomFeatChoices.orEmpty().map { it.featId to it.optionId } +
            selectedFeatIds.map { it to null }
        ).distinct()
    choices.forEach { (featId, optionId) ->
        if (featId == "skill_focus") {
            val skillId = optionId?.removePrefix("feat_skill_") ?: return@forEach
            val amount = if (ranksBySkill.getOrDefault(skillId, 0) >= 10) 6 else 3
            add(StatModifier(StatTarget.SKILL, amount, skillId = skillId))
        }
        CORE_PAIRED_SKILL_FEATS[featId].orEmpty().forEach { skillId ->
            val amount = if (ranksBySkill.getOrDefault(skillId, 0) >= 10) 4 else 2
            add(StatModifier(StatTarget.SKILL, amount, skillId = skillId))
        }
    }
}

private val CORE_PAIRED_SKILL_FEATS = mapOf(
    "alertness" to setOf("perception", "sense_motive"),
    "deceitful" to setOf("bluff", "disguise"),
    "persuasive" to setOf("diplomacy", "intimidate"),
    "stealthy" to setOf("escape_artist", "stealth"),
    "athletic" to setOf("climb", "swim"),
    "acrobatic" to setOf("acrobatics", "fly"),
    "animal_affinity" to setOf("handle_animal", "ride"),
    "deft_hands" to setOf("disable_device", "sleight_of_hand"),
    "magical_aptitude" to setOf("spellcraft", "use_magic_device"),
    "self_sufficient" to setOf("heal", "survival"),
)

/** Scaling, always-on effects from class choices that cannot be represented by one static
 * modifier on the option. Activated and target-conditional powers intentionally do not appear
 * here; making those permanent would produce an incorrect sheet. */
private fun resolveDynamicSelectionModifiers(
    character: Character,
    selectedOptionIds: Set<String>,
    rules: RulesDatabase,
): List<StatModifier> = buildList {
    if ("domain_travel" in selectedOptionIds) add(StatModifier(StatTarget.SPEED, 10))
    val protectionDomainLevel = domainEffectiveLevelForOption(character, "domain_protection", rules)
    if ("domain_protection" in selectedOptionIds && protectionDomainLevel > 0) {
        val resistance = 1 + protectionDomainLevel / 5
        listOf(StatTarget.SAVE_FORTITUDE, StatTarget.SAVE_REFLEX, StatTarget.SAVE_WILL).forEach {
            add(StatModifier(it, resistance, bonusType = BonusType.RESISTANCE))
        }
    }
    mapOf(
        "domain_air" to StatTarget.RESISTANCE_ELECTRICITY,
        "domain_earth" to StatTarget.RESISTANCE_ACID,
        "domain_fire" to StatTarget.RESISTANCE_FIRE,
        "domain_water" to StatTarget.RESISTANCE_COLD,
    ).forEach { (id, target) ->
        val domainLevel = domainEffectiveLevelForOption(character, id, rules)
        if (id in selectedOptionIds && domainLevel >= 6) {
            add(StatModifier(target, if (domainLevel >= 12) 20 else 10))
        }
    }

    // Oracle curses + always-on revelations (Sidestep Secret / Nature's Whispers stay in AC path).
    addAll(OracleEngine.resolveModifiers(character, selectedOptionIds))
    // Witch always-on hex modifiers (Cauldron, etc.).
    addAll(WitchEngine.resolveModifiers(character, selectedOptionIds))
}

private val fighterWeaponTrainingMilestones = listOf(5, 9, 13, 17)

/** Each later Fighter milestone adds a new group at +1 and raises every previously trained group. */
private fun computeFighterWeaponTrainingBonuses(character: Character, rules: RulesDatabase): Map<String, Int> {
    val fighterLevels = character.levels.sortedBy { it.level }.filter { it.classId == "fighter" }
    val reachedMilestones = fighterWeaponTrainingMilestones.filter {
        it <= fighterLevels.size &&
            FIGHTER_WEAPON_TRAINING_SELECTION_KEY in activeSelectionKeysAtClassLevel(fighterLevels, it, rules)
    }
    val bonuses = linkedMapOf<String, Int>()
    reachedMilestones.forEachIndexed { milestoneIndex, classLevel ->
        fighterLevels[classLevel - 1].selections[FIGHTER_WEAPON_TRAINING_SELECTION_KEY]
            .orEmpty()
            .filterValues { it > 0 }
            .keys
            .forEach { groupId ->
                bonuses.putIfAbsent(groupId, reachedMilestones.size - milestoneIndex)
            }
    }
    return bonuses
}

/** A Ranger starts each distinct favored enemy at +2, then assigns a separate +2 at 5th and
 * every five levels thereafter. An increase only applies to an enemy already acquired by that
 * milestone, including the new enemy selected at the same milestone. */
private fun computeRangerFavoredEnemyBonuses(character: Character, rules: RulesDatabase): Map<String, Int> {
    val rangerLevels = character.levels.sortedBy { it.level }.filter { it.classId == "ranger" }
    val acquired = linkedSetOf<String>()
    val bonuses = linkedMapOf<String, Int>()
    rangerLevels.forEachIndexed { index, level ->
        val activeKeys = activeSelectionKeysAtClassLevel(rangerLevels, index + 1, rules)
        level.selections[RANGER_FAVORED_ENEMY_SELECTION_KEY]
            .orEmpty()
            .filterValues { it > 0 }
            .keys
            .takeIf { RANGER_FAVORED_ENEMY_SELECTION_KEY in activeKeys }
            .orEmpty()
            .forEach { enemyId ->
                if (acquired.add(enemyId)) bonuses[enemyId] = 2
            }
        level.selections[RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY]
            .orEmpty()
            .filterValues { it > 0 }
            .takeIf { RANGER_FAVORED_ENEMY_INCREASE_SELECTION_KEY in activeKeys }
            .orEmpty()
            .forEach { (enemyId, count) ->
                if (enemyId in acquired) bonuses[enemyId] = bonuses.getValue(enemyId) + (2 * count)
            }
    }
    return bonuses
}

private fun activeSelectionKeysAtClassLevel(
    classLevels: List<CharacterLevel>,
    classRelativeLevel: Int,
    rules: RulesDatabase,
): Set<String> {
    val classDef = classLevels.firstOrNull()?.classId?.let(rules.classes::get) ?: return emptySet()
    val archetypes = classLevels.firstOrNull()?.archetypeIds.orEmpty().mapNotNull(rules.archetypes::get)
    val selectedOptionIds = classLevels.take(classRelativeLevel)
        .flatMap { it.selections.values }
        .flatMap { it.keys }
        .toSet()
    return (classDef.selectionGrantsByLevel[classRelativeLevel].orEmpty() +
        archetypes.flatMap { it.selectionGrantsByLevel[classRelativeLevel].orEmpty() })
        .filter { grant ->
            val featureId = grant.sourceFeatureId
            (grant.requiresSelectedOptionId == null || grant.requiresSelectedOptionId in selectedOptionIds) &&
                (featureId == null || archetypes.none {
                    featureId in it.removesFeaturesEverywhere ||
                        featureId in it.removesFeaturesAtLevel[classRelativeLevel].orEmpty()
                })
        }
        .mapTo(linkedSetOf()) { it.selectionKey }
}

private fun fighterWeaponMasteryWeaponId(character: Character, rules: RulesDatabase): ItemId? {
    val fighterLevels = character.levels.sortedBy { it.level }.filter { it.classId == "fighter" }
    if (fighterLevels.size < 20 || "fighter_weapon_mastery" !in computeClassFeatures(character, rules)) return null
    return fighterLevels[19].selections["fighter_weapon_mastery_weapon"]
        .orEmpty().filterValues { it > 0 }.keys.singleOrNull()?.removePrefix(CORE_WEAPON_SELECTION_PREFIX)
}

private fun computeArcanistExploitActions(
    selected: Set<String>,
    arcanistLevel: Int,
    charismaModifier: Int,
    rangedTouchAttackBonus: Int,
    rules: RulesDatabase,
): List<ArcanistExploitActionSummary> {
    if (selected.isEmpty()) return emptyList()
    val saveDc = 10 + arcanistLevel / 2 + charismaModifier
    val diceCount = (1 + (arcanistLevel - 1).coerceAtLeast(0) / 2).coerceAtMost(10)
    fun dice(die: String, bonus: Int = 0) = "$die" + when {
        bonus > 0 -> "+$bonus"
        bonus < 0 -> bonus.toString()
        else -> ""
    }
    fun summary(
        id: String,
        cost: Int? = null,
        action: String = "Special",
        attack: Int? = null,
        damage: String? = null,
        dc: Int? = null,
        effect: String? = null,
    ): ArcanistExploitActionSummary {
        val option = rules.selectableOptions.getValue(id)
        return ArcanistExploitActionSummary(id, option.name, cost, action, attack, damage, dc, effect ?: option.description)
    }
    val specialized = buildMap<String, ArcanistExploitActionSummary> {
        put(ArcanistExploits.ACID_JET, summary(ArcanistExploits.ACID_JET, 1, "Standard; ranged touch, 30 ft.", rangedTouchAttackBonus, dice("${diceCount}d6", charismaModifier), saveDc, "Fortitude negates sickened 1d4 rounds."))
        put(ArcanistExploits.ARCANE_BARRIER, summary(ArcanistExploits.ARCANE_BARRIER, 1, "Swift", effect = "${(arcanistLevel + charismaModifier).coerceAtLeast(0)} temporary HP for $arcanistLevel minutes; reservoir cost increases by 1 after each use that day."))
        val weaponBonus = if (arcanistLevel < 5) 0 else (1 + (arcanistLevel - 5) / 4).coerceAtMost(4)
        put(ArcanistExploits.ARCANE_WEAPON, summary(ArcanistExploits.ARCANE_WEAPON, 1, "Standard", effect = if (weaponBonus == 0) "Weapon counts as magic for overcoming DR." else "Allocate up to +$weaponBonus enhancement-equivalent for ${charismaModifier.coerceAtLeast(1)} minutes."))
        put(ArcanistExploits.COUNTERSPELL, summary(ArcanistExploits.COUNTERSPELL, 1, "Immediate", effect = "Identify and counter with a qualifying slot and caster-level dispel check."))
        put(ArcanistExploits.DIMENSIONAL_SLIDE, summary(ArcanistExploits.DIMENSIONAL_SLIDE, 1, "Part of move/withdraw", effect = "Teleport up to ${10 * arcanistLevel} ft.; counts as 5 ft. movement and does not provoke."))
        val resistance = (10 + 5 * (arcanistLevel / 5)).coerceAtMost(30)
        put(ArcanistExploits.ENERGY_SHIELD, summary(ArcanistExploits.ENERGY_SHIELD, 1, "Standard", effect = "Energy resistance $resistance against one chosen type for $arcanistLevel minutes."))
        put(ArcanistExploits.FLAME_ARC, summary(ArcanistExploits.FLAME_ARC, 1, "Standard; 30-ft. line", damage = dice("${diceCount}d6", charismaModifier), dc = saveDc, effect = "Reflex half."))
        put(ArcanistExploits.FORCE_STRIKE, summary(ArcanistExploits.FORCE_STRIKE, 1, "Standard; automatic, 30 ft.", damage = dice("1d4", arcanistLevel), effect = "Force damage; effects that negate magic missile negate this."))
        put(ArcanistExploits.ICE_MISSILE, summary(ArcanistExploits.ICE_MISSILE, 1, "Standard; ranged touch, 30 ft.", rangedTouchAttackBonus, dice("${diceCount}d6", charismaModifier), saveDc, "Fortitude negates staggered 1 round."))
        put(ArcanistExploits.LIGHTNING_LANCE, summary(ArcanistExploits.LIGHTNING_LANCE, 1, "Standard; ranged touch, 30 ft.", rangedTouchAttackBonus, dice("${diceCount}d6", charismaModifier), saveDc, "Fortitude negates 20% concealment against all creatures for 1 round."))
        put(ArcanistExploits.SEE_MAGIC, summary(ArcanistExploits.SEE_MAGIC, 1, "Standard", effect = "Detect and pre-study magic auras for 1 minute; Knowledge (arcana) d20 is treated as 15."))
        put(ArcanistExploits.SPELL_DISRUPTION, summary(ArcanistExploits.SPELL_DISRUPTION, 1, "Standard; touch", dc = saveDc, effect = "Dispel check suppresses the spell for Charisma-modifier rounds; Will negates on unwilling targets."))
        val spellResistance = arcanistLevel + if (ArcanistExploits.GREATER_SPELL_RESISTANCE in selected) 11 else 6
        put(ArcanistExploits.SPELL_RESISTANCE, summary(ArcanistExploits.SPELL_RESISTANCE, 1, "Standard", effect = "Spell resistance $spellResistance for ${charismaModifier.coerceAtLeast(1)} rounds."))
        put(ArcanistExploits.SPELL_TINKERER, summary(ArcanistExploits.SPELL_TINKERER, 1, "Standard; touch", dc = saveDc, effect = "Increase or decrease a spell's remaining duration by 50%; Will negates on unwilling targets."))
        put(ArcanistExploits.BURNING_FLAME, summary(ArcanistExploits.BURNING_FLAME, 2, "With Flame Arc", damage = "3d6/round", dc = saveDc, effect = "Failed Flame Arc save catches fire; full-round Reflex save extinguishes."))
        put(ArcanistExploits.DANCING_ELECTRICITY, summary(ArcanistExploits.DANCING_ELECTRICITY, 2, "With Lightning Lance", dc = saveDc, effect = "Adjacent creatures take half the initial electricity damage; Reflex halves again."))
        put(ArcanistExploits.GREATER_SPELL_DISRUPTION, summary(ArcanistExploits.GREATER_SPELL_DISRUPTION, 1, "Standard; touch", effect = "Targeted dispel check gains +$charismaModifier."))
        put(ArcanistExploits.ICY_TOMB, summary(ArcanistExploits.ICY_TOMB, 2, "With Ice Missile", dc = saveDc, effect = "Failed save entangles and deals 1 Dexterity damage each turn; break DC ${10 + charismaModifier}."))
        put(ArcanistExploits.LINGERING_ACID, summary(ArcanistExploits.LINGERING_ACID, 2, "With Acid Jet", dc = saveDc, effect = "Failed save deals diminishing follow-up acid dice beginning at ${diceCount / 2}d6."))
        put(ArcanistExploits.REDIRECT_SPELL, summary(ArcanistExploits.REDIRECT_SPELL, 1, "Standard", effect = "Opposed caster-level check controls a redirectable spell for 1 round; spend 1 each later round to retain control."))
        put(ArcanistExploits.SPELL_THIEF, summary(ArcanistExploits.SPELL_THIEF, 1, "Standard; melee touch", dc = saveDc, effect = "Will negates transfer of one nonpersonal, nonpermanent spell to the arcanist."))
        put(ArcanistExploits.SUFFERING_KNOWLEDGE, summary(ArcanistExploits.SUFFERING_KNOWLEDGE, 1, "Immediate after failed save", effect = "Temporarily prepare the qualifying enemy spell for ${charismaModifier.coerceAtLeast(1)} rounds."))
    }
    return selected.map { id -> specialized[id] ?: summary(id) }.sortedBy { it.name }
}

private fun computeClassOptionActions(
    character: Character,
    selectedOptionIds: Set<String>,
    baseAttackBonus: Int,
    meleeTouchAttackBonus: Int,
    rangedTouchAttackBonus: Int,
    dexterityModifier: Int,
    intelligenceModifier: Int,
    wisdomModifier: Int,
    charismaModifier: Int,
    rules: RulesDatabase,
): List<ClassOptionActionSummary> {
    val oracleLevel = character.levels.count { it.classId == "oracle" }
    val rogueLevel = character.levels.count { it.classId == "rogue" || it.classId == UnchainedClasses.ROGUE_ID }
    val alchemistLevel = character.levels.count { it.classId == "alchemist" }
    val magusLevel = character.levels.count { it.classId == "magus" }
    val investigatorLevel = character.levels.count { it.classId == "investigator" }
    val relevant = selectedOptionIds.mapNotNull(rules.selectableOptions::get).filter { option ->
        option.poolId in setOf(
            "cleric_domain", "oracle_revelation", "rogue_talent", "rogue_advanced_talent",
            "alchemist_discovery", "alchemist_grand_discovery", "magus_arcana",
        )
    }
    fun action(
        id: String,
        category: String,
        action: String,
        resourceId: String? = null,
        cost: Int = 1,
        attack: Int? = null,
        damage: String? = null,
        dc: Int? = null,
        effect: String? = null,
    ): ClassOptionActionSummary {
        val option = rules.selectableOptions.getValue(id)
        return ClassOptionActionSummary(
            id, category, option.name, action, resourceId, cost, attack, damage, dc,
            effect ?: option.description,
        )
    }
    fun domainActions(id: String): List<ClassOptionActionSummary> {
        val option = rules.selectableOptions.getValue(id)
        val domainLevel = domainEffectiveLevelForOption(character, id, rules)
        val apgReplacement = ApgSubdomainEngine.action(
            option, domainLevel, wisdomModifier, meleeTouchAttackBonus,
        )
        if (apgReplacement != null) return listOf(apgReplacement)
        val primary = CoreDomainEngine.action(
            option = option,
            domainLevel = domainLevel,
            wisdomModifier = wisdomModifier,
            baseAttackBonus = baseAttackBonus,
            meleeTouchAttackBonus = meleeTouchAttackBonus,
            rangedTouchAttackBonus = rangedTouchAttackBonus,
        ) ?: action(id, "Domain", "Domain power")
        return listOf(primary) + listOfNotNull(
            CoreDomainEngine.secondaryAction(option, domainLevel, wisdomModifier, meleeTouchAttackBonus),
        )
    }
    fun revelationAction(id: String): ClassOptionActionSummary {
        // Specialized combat revelations are owned by OracleEngine.classActions; this path
        // covers remaining catalog revelations as generic actions with the correct DC.
        val specialized = OracleEngine.classActions(
            character = character,
            selectedOptionIds = setOf(id),
            chaMod = charismaModifier,
            baseAttackBonus = baseAttackBonus,
            rangedTouchAttackBonus = rangedTouchAttackBonus,
            optionName = { optId -> rules.selectableOptions[optId]?.name ?: optId },
        ).firstOrNull { it.id == id }
        if (specialized != null && specialized.category == "Oracle Revelation") return specialized
        val dc = OracleEngine.revelationSaveDc(oracleLevel, charismaModifier)
        val resource = when {
            id.startsWith("oracle_revelation_") &&
                id in setOf(
                    "oracle_revelation_battle_battlefield_clarity",
                    "oracle_revelation_battle_surprising_charge",
                    "oracle_revelation_bones_raise_the_dead",
                    "oracle_revelation_battle_iron_skin",
                ) -> "revelation:$id"
            else -> null
        }
        return action(
            id, "Revelation", "Revelation", resource,
            dc = dc.takeIf { optionNeedsSave(rules.selectableOptions.getValue(id).description) },
        )
    }
    fun rogueAction(id: String): ClassOptionActionSummary {
        val sneakDice = sneakAttackDiceForLevel(rogueLevel)
        return RogueEngine.talentAction(id, rogueLevel, intelligenceModifier, sneakDice)
    }
    fun alchemistAction(id: String): ClassOptionActionSummary? {
        // Bomb throws / bomb discoveries are owned by AlchemistEngine.classActions.
        if (AlchemistEngine.isBombThrowDiscovery(id) ||
            id == "alchemist_discovery_fast_bombs" ||
            id == "alchemist_discovery_precise_bombs"
        ) {
            return null
        }
        return action(
            id,
            if (id.startsWith("alchemist_grand")) "Grand Discovery" else "Alchemist Discovery",
            "Discovery",
        )
    }
    fun magusAction(id: String): ClassOptionActionSummary {
        val option = rules.selectableOptions.getValue(id)
        val spendsPool = option.description.contains("Spend ", ignoreCase = true)
        val actionLabel = listOf("Immediate", "Swift", "Standard", "Free").firstOrNull {
            option.description.contains("$it action", ignoreCase = true)
        } ?: "Magus arcana"
        return when (id) {
            "magus_arcana_pool_strike" -> action(id, "Magus Arcana", "Standard; melee touch", "magus_arcane_pool", attack = baseAttackBonus, damage = "${(1 + magusLevel / 2).coerceAtMost(10)}d6 force")
            "magus_arcana_arcane_accuracy" -> action(id, "Magus Arcana", "Swift", "magus_arcane_pool", effect = "+$intelligenceModifier insight on attacks until end of turn.")
            "magus_arcana_spell_shield" -> action(id, "Magus Arcana", "Immediate", "magus_arcane_pool", effect = "+$intelligenceModifier shield AC until end of next turn.")
            else -> action(id, "Magus Arcana", actionLabel, if (spendsPool) "magus_arcane_pool" else null)
        }
    }
    val selectedActions = relevant.flatMap { option ->
        when (option.poolId) {
            "cleric_domain" -> if (domainEffectiveLevelForOption(character, option.id, rules) > 0) {
                domainActions(option.id)
            } else {
                emptyList()
            }
            "oracle_revelation" -> listOf(revelationAction(option.id))
            "rogue_talent", "rogue_advanced_talent" -> listOf(rogueAction(option.id))
            "alchemist_discovery", "alchemist_grand_discovery" -> listOfNotNull(alchemistAction(option.id))
            "magus_arcana" -> listOf(magusAction(option.id))
            else -> error("Unsupported class-option pool ${option.poolId}")
        }
    }
    val magusFeaturesForActions = if (magusLevel == 0) emptySet() else computeClassFeatures(character, rules).toSet()
    val magusCoreActions = if (magusLevel == 0) emptyList() else buildList {
        if ("magus_arcane_pool" in magusFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "magus_arcane_pool", category = "Magus", name = "Arcane Pool Weapon",
                action = "Swift", resourceId = "magus_arcane_pool",
                effect = "Grant a held weapon +${(1 + (magusLevel - 1) / 4).coerceAtMost(5)} enhancement-equivalent for 1 minute.",
            ),
        )
        if ("magus_spell_combat" in magusFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "magus_spell_combat", category = "Magus", name = "Spell Combat", action = "Full-round",
                effect = "Cast one qualifying magus spell and make all weapon attacks at -2; a free hand is required.",
            ),
        )
        if (magusLevel >= 2 && "magus_spellstrike" in magusFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "magus_spellstrike", category = "Magus", name = "Spellstrike", action = "With touch spell",
                effect = "Deliver the touch spell through a melee weapon attack; spell critical damage is x2.",
            ),
        )
        if (magusLevel >= 4 && "magus_spell_recall" in magusFeaturesForActions) {
            val recallCost = if (magusLevel >= 11) "half spell level (minimum 1)" else "spell level (minimum 1)"
            add(
                ClassOptionActionSummary(
                    id = "magus_spell_recall", category = "Magus", name = "Spell Recall", action = "Swift",
                    effect = "Recall an expended prepared spell; actual pool cost is $recallCost.",
                ),
            )
        }
    }
    val inquisitorLevel = character.levels.count { it.classId == "inquisitor" }
    val witchLevel = character.levels.count { it.classId == "witch" }
    val summonerLevelForActions = SummonerEngine.summonerLevel(character)
    val cavalierLevelForActions = character.levels.count { it.classId == "cavalier" }
    val paladinLevelForActions = PaladinEngine.paladinLevel(character)
    val monkLevelForActions = MonkEngine.monkLevel(character)
    val bardLevelForActions = BardPerformanceEngine.bardLevel(character)
    val needsHybridFeatures =
        magusLevel > 0 || rogueLevel > 0 || investigatorLevel > 0 || alchemistLevel > 0 || inquisitorLevel > 0 || oracleLevel > 0 ||
            witchLevel > 0 || summonerLevelForActions > 0 || cavalierLevelForActions > 0 ||
            paladinLevelForActions > 0 || monkLevelForActions > 0 || bardLevelForActions > 0 ||
            WildShapeEngine.druidLevel(character) > 0 ||
            character.levels.any { it.classId == "ranger" } ||
            character.levels.any {
                it.classId in setOf(
                    "brawler", "hunter", "shaman", "skald", "slayer", "warpriest", "swashbuckler",
                    "kineticist", "medium", "mesmerist", "occultist", "psychic", "spiritualist",
                )
            }
    val classFeaturesForActions = if (needsHybridFeatures) {
        computeClassFeatures(character, rules).toSet()
    } else {
        emptySet()
    }
    val investigatorCoreActions = InvestigatorEngine.classActions(
        character = character,
        features = classFeaturesForActions,
        intMod = intelligenceModifier,
        baseAttackBonus = baseAttackBonus,
        studiedCombatActive = character.investigatorStudiedCombatActive,
    )
    val alchemistCoreActions = AlchemistEngine.classActions(
        character = character,
        features = classFeaturesForActions,
        selectedOptionIds = selectedOptionIds,
        intMod = intelligenceModifier,
        rangedTouchAttackBonus = rangedTouchAttackBonus,
    )
    val inquisitorCoreActions = InquisitorEngine.classActions(
        character = character,
        features = classFeaturesForActions,
        wisdomModifier = wisdomModifier,
    )
    val oracleCoreActions = if (oracleLevel <= 0) {
        emptyList()
    } else {
        OracleEngine.classActions(
            character = character,
            selectedOptionIds = selectedOptionIds,
            chaMod = charismaModifier,
            baseAttackBonus = baseAttackBonus,
            rangedTouchAttackBonus = rangedTouchAttackBonus,
            optionName = { id -> rules.selectableOptions[id]?.name ?: id },
        )
    }
    val witchCoreActions = if (witchLevel <= 0) {
        emptyList()
    } else {
        WitchEngine.classActions(
            character = character,
            selectedHexIds = selectedOptionIds,
            intMod = intelligenceModifier,
            baseAttackBonus = baseAttackBonus,
            optionName = { id -> rules.selectableOptions[id]?.name ?: id },
        )
    }
    val summonerCoreActions = if (summonerLevelForActions <= 0) {
        emptyList()
    } else {
        SummonerEngine.classActions(
            character = character,
            features = classFeaturesForActions,
            chaMod = charismaModifier,
        )
    }
    val cavalierCoreActions = if (cavalierLevelForActions <= 0) {
        emptyList()
    } else {
        CavalierEngine.classActions(
            character = character,
            features = classFeaturesForActions,
            chaMod = charismaModifier,
        )
    }
    val hybridL3Actions = buildList {
        addAll(
            BrawlerEngine.classActions(
                character, classFeaturesForActions,
                strMod = character.baseAbilityScores.modifier(Ability.STR),
                dexMod = character.baseAbilityScores.modifier(Ability.DEX),
                bab = baseAttackBonus,
            ),
        )
        addAll(HunterEngine.classActions(character, classFeaturesForActions))
        addAll(MindbladeEngine.classActions(character, classFeaturesForActions))
        addAll(ShamanEngine.classActions(character, classFeaturesForActions, wisdomModifier))
        addAll(SkaldEngine.classActions(character, classFeaturesForActions, charismaModifier))
        addAll(
            SlayerEngine.classActions(
                character, classFeaturesForActions,
                studiedActive = character.slayerStudiedTargetActive,
                bab = baseAttackBonus,
            ),
        )
        addAll(WarpriestEngine.classActions(character, classFeaturesForActions, wisdomModifier))
        addAll(
            SwashbucklerEngine.classActions(
                character, classFeaturesForActions,
                chaMod = charismaModifier,
                bab = baseAttackBonus,
            ),
        )
        // Occult Adventures deep L3 action surfaces
        addAll(
            KineticistEngine.classActions(
                character, classFeaturesForActions,
                conMod = character.baseAbilityScores.modifier(Ability.CON),
                bab = baseAttackBonus,
                dexMod = character.baseAbilityScores.modifier(Ability.DEX),
            ),
        )
        addAll(MediumEngine.classActions(character, classFeaturesForActions, charismaModifier))
        addAll(
            MesmeristEngine.classActions(
                character, classFeaturesForActions,
                chaMod = charismaModifier,
                bab = baseAttackBonus,
            ),
        )
        addAll(
            OccultistEngine.classActions(
                character, classFeaturesForActions,
                intMod = intelligenceModifier,
                meleeTouchAttackBonus = meleeTouchAttackBonus,
                rangedTouchAttackBonus = rangedTouchAttackBonus,
            ),
        )
        addAll(
            PsychicEngine.classActions(
                character, classFeaturesForActions,
                sheetModifier = { ab ->
                    when (ab) {
                        Ability.INT -> intelligenceModifier
                        Ability.WIS -> wisdomModifier
                        Ability.CHA -> charismaModifier
                        else -> character.baseAbilityScores.modifier(ab)
                    }
                },
            ),
        )
        addAll(SpiritualistEngine.classActions(character, classFeaturesForActions))
    }
    // Deduplicate oracle revelations that appear both in selectedActions and oracleCoreActions.
    val oracleCoreIds = oracleCoreActions.map { it.id }.toSet()
    val selectedWithoutOracleDupes = selectedActions.filterNot {
        it.id in oracleCoreIds && it.id.startsWith("oracle_")
    }
    val druidLevelForActions = WildShapeEngine.druidLevel(character)
    val druidCoreActions = buildList {
        addAll(
            WildShapeEngine.classActions(
                druidLevelForActions,
                charismaModifier,
                classFeaturesForActions,
            ),
        )
        if (druidLevelForActions >= 4 && "druid_wild_shape" in classFeaturesForActions) {
            val uses = WildShapeEngine.usesPerDay(druidLevelForActions)
            val duration = WildShapeEngine.durationHours(druidLevelForActions)
            val atWill = WildShapeEngine.atWill(druidLevelForActions)
            add(
                ClassOptionActionSummary(
                    id = "druid_wild_shape",
                    category = "Druid",
                    name = "Wild Shape",
                    action = "Standard",
                    resourceId = if (atWill) null else "druid_wild_shape",
                    resourceCost = if (atWill) 0 else 1,
                    effect = buildString {
                        append("Assume an eligible animal form for $duration hour(s) (or until dismissed). ")
                        if (atWill) append("At will (20th).")
                        else append("$uses use(s)/day.")
                        append(" Pick the form under Current Form → Assume Form.")
                    },
                ),
            )
        }
    }
    val paladinCoreActions = if (paladinLevelForActions <= 0) emptyList() else buildList {
        if ("paladin_smite_evil" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "paladin_smite_evil", category = "Paladin", name = "Smite Evil",
                action = "Swift", resourceId = "paladin_smite_evil",
                damage = "+$paladinLevelForActions vs. chosen evil target",
                effect = "Add Charisma to attack and AC against the chosen target. Damage doubles against qualifying evil outsiders, dragons, and undead.",
            ),
        )
        if ("paladin_lay_on_hands" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "paladin_lay_on_hands", category = "Paladin", name = "Lay on Hands",
                action = "Swift (self) or standard (other)", resourceId = "paladin_lay_on_hands",
                damage = "${PaladinEngine.layOnHandsHealDiceCount(paladinLevelForActions)}d6 healing",
                effect = "Heal a living creature or damage undead with a melee touch; selected mercies also apply.",
            ),
        )
        if ("paladin_channel_positive_energy" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "paladin_channel_positive_energy", category = "Paladin", name = "Channel Positive Energy",
                action = "Standard", resourceId = "paladin_lay_on_hands", resourceCost = 2,
                damage = "${PaladinEngine.channelPositiveEnergyDiceCount(paladinLevelForActions)}d6",
                saveDc = PaladinEngine.channelPositiveEnergyDC(paladinLevelForActions, charismaModifier),
                effect = "Heal living creatures or harm undead in a 30-foot burst; Will halves damage to undead.",
            ),
        )
        if ("paladin_divine_bond" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "paladin_divine_bond", category = "Paladin", name = "Divine Bond",
                action = "Standard", resourceId = "paladin_divine_bond",
                effect = "Weapon bond grants +${PaladinEngine.divineBondWeaponEnhancementBonus(paladinLevelForActions)} enhancement-equivalent for 1 minute/level; mount bond calls the companion.",
            ),
        )
    }
    val monkCoreActions = if (monkLevelForActions <= 0) emptyList() else buildList {
        if ("monk_stunning_fist" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "monk_stunning_fist", category = "Monk", name = "Stunning Fist",
                action = "Declare before unarmed attack", resourceId = "monk_stunning_fist",
                saveDc = MonkEngine.stunningFistDC(character.levels.size, wisdomModifier),
                effect = "Fortitude negates. Higher monk levels unlock alternate conditions.",
            ),
        )
        if ("monk_wholeness_of_body" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "monk_wholeness_of_body", category = "Monk", name = "Wholeness of Body",
                action = "Standard", resourceId = "monk_ki", resourceCost = 2,
                damage = "${MonkEngine.wholenessOfBodyHealAmount(monkLevelForActions)} healing",
                effect = "Heal yourself by spending 2 ki.",
            ),
        )
        if ("monk_abundant_step" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "monk_abundant_step", category = "Monk", name = "Abundant Step",
                action = "Standard", resourceId = "monk_ki", resourceCost = 2,
                effect = "Use dimension door with caster level equal to monk level.",
            ),
        )
        if ("monk_quivering_palm" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "monk_quivering_palm", category = "Monk", name = "Quivering Palm",
                action = "Declare before attack", resourceId = "monk_quivering_palm",
                saveDc = MonkEngine.quiveringPalmDC(monkLevelForActions, wisdomModifier),
                effect = "On a successful unarmed hit, establish lethal vibrations; later trigger them as a standard action within the duration.",
            ),
        )
        if ("monk_empty_body" in classFeaturesForActions) add(
            ClassOptionActionSummary(
                id = "monk_empty_body", category = "Monk", name = "Empty Body",
                action = "Standard", resourceId = "monk_ki", resourceCost = 3,
                effect = "Become ethereal for 1 minute.",
            ),
        )
    }
    val masterStrikeFeature = classFeaturesForActions.firstOrNull { it.endsWith("_master_strike") }
    val rogueCoreActions = if (rogueLevel > 0 && masterStrikeFeature != null) {
        val unchained = masterStrikeFeature == "rogue_unchained_master_strike"
        listOf(
            RogueEngine.masterStrikeAction(
                rogueLevel,
                if (unchained) dexterityModifier else intelligenceModifier,
                unchained,
            ),
        )
    } else {
        emptyList()
    }
    val rangerCoreActions = RangerEngine.classActions(
        character.levels.count { it.classId == "ranger" },
        classFeaturesForActions,
        wisdomModifier,
    )
    val fighterAdvancedActions = FighterAdvancedTrainingEngine.actions(
        character.levels.count { it.classId == "fighter" },
        selectedOptionIds,
        computeFighterWeaponTrainingBonuses(character, rules).values.maxOrNull() ?: 0,
        baseAttackBonus,
    )
    val bardCoreActions = BardPerformanceEngine.classActions(
        bardLevelForActions,
        charismaModifier,
        classFeaturesForActions,
        selectedOptionIds,
    )
    val dragonDiscipleActions = DragonDiscipleEngine.classActions(character, charismaModifier)
    return (selectedWithoutOracleDupes + magusCoreActions + investigatorCoreActions + alchemistCoreActions +
        inquisitorCoreActions + oracleCoreActions + witchCoreActions + summonerCoreActions +
        cavalierCoreActions + hybridL3Actions + druidCoreActions + paladinCoreActions + monkCoreActions +
        rogueCoreActions + rangerCoreActions + fighterAdvancedActions + bardCoreActions + dragonDiscipleActions +
        DeclarativeArchetypeEngine.actions(character, rules))
        .sortedWith(compareBy(ClassOptionActionSummary::category, ClassOptionActionSummary::name))
}

private fun optionNeedsSave(description: String): Boolean =
    listOf("save", "Reflex", "Fortitude", "Will").any { description.contains(it, ignoreCase = true) }

/** Applies the Fighter capstone's +1 multiplier without changing the weapon's threat range. */
fun fighterWeaponMasteryCritical(critical: String, mastered: Boolean): String {
    if (!mastered) return critical
    val multiplier = Regex("x(\\d+)", RegexOption.IGNORE_CASE).find(critical) ?: return "$critical (auto-confirm)"
    val upgraded = multiplier.groupValues[1].toInt() + 1
    return critical.replaceRange(multiplier.range, "x$upgraded") + " (auto-confirm)"
}

private fun resolveCoreRageModifiers(
    character: Character,
    rules: RulesDatabase,
    powerCounts: Map<String, Int>,
    rageBenefitsActive: Boolean,
): List<StatModifier> = buildList {
    if (!rageBenefitsActive) return@buildList
    val coreBarbarianLevel = character.levels.count { it.classId == "barbarian" }
    val unchainedBarbarianLevel = character.levels.count { it.classId == UnchainedClasses.BARBARIAN_ID }
    val barbarianLevel = coreBarbarianLevel + unchainedBarbarianLevel
    if (barbarianLevel <= 0) return@buildList
    val features = computeClassFeatures(character, rules)
    val unchainedRage = character.activeEffects.any {
        it.active && it.effectId == UnchainedClasses.RAGE_EFFECT_ID
    }

    if (unchainedRage) {
        // Pathfinder Unchained: static bonuses, not ability-score boosts.
        val staticBonus = when {
            "barbarian_unchained_mighty_rage" in features -> 4
            "barbarian_unchained_greater_rage" in features -> 3
            else -> 2
        }
        add(StatModifier(StatTarget.ATTACK, staticBonus, bonusType = BonusType.UNTYPED))
        add(StatModifier(StatTarget.DAMAGE, staticBonus, bonusType = BonusType.UNTYPED))
        add(StatModifier(StatTarget.SAVE_WILL, staticBonus, bonusType = BonusType.UNTYPED))
        add(StatModifier(StatTarget.ARMOR_CLASS, -2))
        add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2))
        add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2))
        if ("barbarian_unchained_indomitable_will" in features) {
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, 4, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
    } else {
        val abilityBonus = when {
            "barbarian_mighty_rage" in features -> 8
            "barbarian_greater_rage" in features -> 6
            else -> 4
        }
        val willBonus = when {
            "barbarian_mighty_rage" in features -> 4
            "barbarian_greater_rage" in features -> 3
            else -> 2
        }
        add(StatModifier(StatTarget.ABILITY_STR, abilityBonus, bonusType = BonusType.MORALE))
        add(StatModifier(StatTarget.ABILITY_CON, abilityBonus, bonusType = BonusType.MORALE))
        add(StatModifier(StatTarget.SAVE_WILL, willBonus, bonusType = BonusType.MORALE))
        add(StatModifier(StatTarget.ARMOR_CLASS, -2))
        add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, -2))
        add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, -2))
    }

    powerCounts[CoreRagePowers.INCREASED_DR]?.let { picks ->
        val baseDr = features.asSequence()
            .mapNotNull { BARBARIAN_DR_FEATURE.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
            .maxOrNull() ?: 0
        add(StatModifier(StatTarget.DAMAGE_REDUCTION, baseDr + picks.coerceAtMost(3), descriptor = "-"))
    }
    powerCounts[CoreRagePowers.SWIFT_FOOT]?.let {
        add(StatModifier(StatTarget.SPEED, 5 * it.coerceAtMost(3), bonusType = BonusType.ENHANCEMENT))
    }
    if (CoreRagePowers.RAGING_CLIMBER in powerCounts) add(StatModifier(StatTarget.SKILL, barbarianLevel, "climb", BonusType.ENHANCEMENT))
    if (CoreRagePowers.RAGING_LEAPER in powerCounts) add(StatModifier(StatTarget.SKILL, barbarianLevel, "acrobatics", BonusType.ENHANCEMENT))
    if (CoreRagePowers.RAGING_SWIMMER in powerCounts) add(StatModifier(StatTarget.SKILL, barbarianLevel, "swim", BonusType.ENHANCEMENT))
    if (CoreRagePowers.SUPERSTITION in powerCounts) {
        val bonus = 2 + barbarianLevel / 4
        listOf(StatTarget.SAVE_FORTITUDE, StatTarget.SAVE_REFLEX, StatTarget.SAVE_WILL).forEach {
            add(StatModifier(it, bonus, bonusType = BonusType.MORALE, condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL))
        }
    }
    val stanceBonus = 1 + barbarianLevel / 6
    if (CoreRagePowers.GUARDED_STANCE in character.activeRagePowerIds) {
        add(StatModifier(StatTarget.ARMOR_CLASS, stanceBonus, bonusType = BonusType.DODGE))
        add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, stanceBonus, bonusType = BonusType.DODGE))
    }
    if (CoreRagePowers.ROLLING_DODGE in character.activeRagePowerIds) {
        add(StatModifier(StatTarget.ARMOR_CLASS, stanceBonus, bonusType = BonusType.DODGE, condition = ModifierCondition.AGAINST_RANGED_WEAPON))
        add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, stanceBonus, bonusType = BonusType.DODGE, condition = ModifierCondition.AGAINST_RANGED_WEAPON))
    }
    if (CoreRagePowers.SURPRISE_ACCURACY in character.activeRagePowerIds) add(StatModifier(StatTarget.ATTACK, 1 + barbarianLevel / 4, bonusType = BonusType.MORALE))
    if (CoreRagePowers.POWERFUL_BLOW in character.activeRagePowerIds) add(StatModifier(StatTarget.DAMAGE, 1 + barbarianLevel / 4))
    if (CoreRagePowers.STRENGTH_SURGE in character.activeRagePowerIds) {
        add(StatModifier(StatTarget.COMBAT_MANEUVER_BONUS, barbarianLevel))
        add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, barbarianLevel))
    }
}

private fun coreRageBite() = NaturalAttackDef(
    id = "rage_power_animal_fury_bite",
    name = "Bite (Animal Fury)",
    kind = NaturalAttackKind.BITE,
    damageBySize = mapOf(
        Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3", Size.SMALL to "1d3",
        Size.MEDIUM to "1d4", Size.LARGE to "1d6", Size.HUGE to "1d8", Size.GARGANTUAN to "2d6",
        Size.COLOSSAL to "2d8",
    ),
    damageTypes = setOf("piercing", "slashing", "bludgeoning"),
)

private fun alchemistFeralMutagenAttacks(): List<NaturalAttackDef> {
    val clawDamage = mapOf(
        Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3", Size.SMALL to "1d4",
        Size.MEDIUM to "1d6", Size.LARGE to "1d8", Size.HUGE to "2d6", Size.GARGANTUAN to "2d8",
        Size.COLOSSAL to "4d6",
    )
    val biteDamage = mapOf(
        Size.FINE to "1", Size.DIMINUTIVE to "1d2", Size.TINY to "1d3", Size.SMALL to "1d4",
        Size.MEDIUM to "1d8", Size.LARGE to "2d6", Size.HUGE to "3d6", Size.GARGANTUAN to "4d6",
        Size.COLOSSAL to "6d6",
    )
    return listOf(
        NaturalAttackDef(
            id = "alchemist_feral_mutagen_claws", name = "Claw (Feral Mutagen)", kind = NaturalAttackKind.CLAW,
            count = 2, role = NaturalAttackRole.PRIMARY, damageBySize = clawDamage, damageTypes = setOf("slashing"),
        ),
        NaturalAttackDef(
            id = "alchemist_feral_mutagen_bite", name = "Bite (Feral Mutagen)", kind = NaturalAttackKind.BITE,
            role = NaturalAttackRole.PRIMARY, damageBySize = biteDamage,
            damageTypes = setOf("piercing", "slashing", "bludgeoning"),
        ),
    )
}

/** Cleric domain spells become available when the cleric can cast that spell level. Inquisitors
 * use the same domain-power list but explicitly do not receive domain spells, so only selections
 * made on cleric levels participate here. */
internal fun computeDomainSpells(character: Character, rules: RulesDatabase): List<SpellId> {
    if ("cleric_domains" !in computeClassFeatures(character, rules)) return emptyList()
    return computeDomainSpellsForClass(character, "cleric", "cleric_domain", rules)
}

/** Nature-bond Druids use one of the seven Core nature domains at their full Druid level. */
internal fun computeDruidDomainSpells(character: Character, rules: RulesDatabase): List<SpellId> {
    if ("druid_nature_bond" !in computeClassFeatures(character, rules)) return emptyList()
    val selectedBond = character.levels
        .filter { it.classId == "druid" }
        .flatMap { it.selections[CoreCompanionChoices.DRUID_NATURE_BOND_POOL].orEmpty().keys }
        .toSet()
    if (CoreCompanionChoices.DRUID_DOMAIN !in selectedBond) return emptyList()
    return computeDomainSpellsForClass(
        character,
        "druid",
        CoreCompanionChoices.DRUID_DOMAIN_SELECTION,
        rules,
    )
}

private fun computeDomainSpellsForClass(
    character: Character,
    classId: ClassId,
    selectionKey: String,
    rules: RulesDatabase,
): List<SpellId> {
    val classLevels = character.levels.filter { it.classId == classId }
    if (classLevels.isEmpty()) return emptyList()
    val accessibleSpellLevels = rules.classes[classId]?.spellsPerDayTable
        ?.get(classLevels.size)
        ?.keys
        .orEmpty()
        .filter { it >= 1 }
        .toSet()
    val selectedDomainIds = classLevels
        .flatMap { it.selections[selectionKey].orEmpty().keys }
        .distinct()
    return selectedDomainIds.flatMap { domainId ->
        rules.selectableOptions[domainId]?.grantedSpellsByLevel.orEmpty()
            .filterKeys { it in accessibleSpellLevels }
            .toSortedMap()
            .values
    }.distinct()
}

/** Effective level is source-specific; unrelated domain-granting classes do not cross-scale. */
internal fun domainEffectiveLevelForOption(
    character: Character,
    optionId: String,
    rules: RulesDatabase,
): Int = listOf(
    "cleric" to "cleric_domain",
    "inquisitor" to "cleric_domain",
    "druid" to CoreCompanionChoices.DRUID_DOMAIN_SELECTION,
).maxOfOrNull { (classId, selectionKey) ->
    val levels = character.levels.filter { it.classId == classId }
    val features = computeClassFeatures(character, rules)
    val sourceEnabled = when (classId) {
        "cleric" -> "cleric_domains" in features
        "inquisitor" -> "inquisitor_domain" in features
        "druid" -> "druid_nature_bond" in features && levels.any {
            CoreCompanionChoices.DRUID_DOMAIN in
                it.selections[CoreCompanionChoices.DRUID_NATURE_BOND_POOL].orEmpty()
        }
        else -> false
    }
    if (sourceEnabled && levels.any { optionId in it.selections[selectionKey].orEmpty() }) levels.size else 0
} ?: 0

/** An oracle learns one bonus mystery spell at every even oracle level. The selected mystery's
 * [com.grimlore.app.model.SelectableOptionDef.grantedSpellsByLevel] keys are mystery-spell
 * ordinals 1-9, so oracle level 2 unlocks key 1, level 4 unlocks key 2, and so on. */
private fun computeOracleMysterySpells(character: Character, rules: RulesDatabase): List<SpellId> {
    val oracleLevels = character.levels.filter { it.classId == "oracle" }
    val highestMysterySpell = (oracleLevels.size / 2).coerceAtMost(9)
    if (highestMysterySpell == 0) return emptyList()
    val mysteryIds = oracleLevels
        .flatMap { it.selections["oracle_mystery_pick"].orEmpty().keys }
        .distinct()
    return mysteryIds.flatMap { mysteryId ->
        rules.selectableOptions[mysteryId]?.grantedSpellsByLevel.orEmpty()
            .filterKeys { it <= highestMysterySpell }
            .toSortedMap()
            .values
    }.distinct()
}

/**
 * Witch patron bonus spells at even levels (2–18). Same ordinal key convention as oracle
 * mystery spells (key 1 at witch 2nd, key 2 at 4th, …).
 */
private fun computeWitchPatronSpells(character: Character, rules: RulesDatabase): List<SpellId> {
    val witchLevels = character.levels.filter { it.classId == "witch" }
    val highestPatronSpell = (witchLevels.size / 2).coerceAtMost(9)
    if (highestPatronSpell == 0) return emptyList()
    val patronIds = witchLevels
        .flatMap { it.selections[WitchEngine.PATRON_SELECTION].orEmpty().keys }
        .distinct()
    return patronIds.flatMap { patronId ->
        rules.selectableOptions[patronId]?.grantedSpellsByLevel.orEmpty()
            .filterKeys { it <= highestPatronSpell }
            .toSortedMap()
            .values
    }.distinct()
}

/**
 * Bloodrager bloodline bonus spells: option [grantedSpellsByLevel] keys are bloodrager class levels
 * (7/10/13/16), values are spell ids auto-added to spells known at those thresholds.
 * Crossblooded: primary bloodline spells always; secondary bloodline spells also granted when selected
 * (crossblooded may learn from either list — granting both is the sheet-friendly reading).
 */
private fun computeBloodragerBloodlineSpells(character: Character, rules: RulesDatabase): List<SpellId> {
    val brLevel = character.levels.count { it.classId == "bloodrager" }
    if (brLevel < 7) return emptyList()
    val optionIds = buildSet {
        character.levels.forEach { level ->
            addAll(level.selections[BloodragerBloodlines.BLOODLINE_SELECTION].orEmpty().keys)
            if (BloodragerArchetypeEngine.has(character, BloodragerArchetypeEngine.CROSSBLOODED_ID)) {
                addAll(level.selections[BloodragerArchetypeEngine.CROSSBLOODED_SECOND_BLOODLINE].orEmpty().keys)
            }
        }
    }
    return optionIds.flatMap { optionId ->
        rules.selectableOptions[optionId]?.grantedSpellsByLevel.orEmpty()
            .filterKeys { classLevelKey -> classLevelKey <= brLevel }
            .values
    }.distinct()
}

/**
 * Sorcerer bloodline bonus spells: [grantedSpellsByLevel] keys are sorcerer class levels
 * (3/5/7/9/11/13/15/17/19). Auto-added to spells known once the threshold is reached.
 */
private fun computeSorcererBloodlineSpells(character: Character, rules: RulesDatabase): List<SpellId> {
    val sorcLevel = character.levels.count { it.classId == "sorcerer" }
    if (sorcLevel < 3 || "sorcerer_bloodline_spell" !in computeClassFeatures(character, rules)) return emptyList()
    val optionIds = character.levels
        .flatMap { it.selections[SorcererBloodlines.BLOODLINE_SELECTION].orEmpty().keys }
        .toSet()
    return optionIds.flatMap { optionId ->
        rules.selectableOptions[optionId]?.grantedSpellsByLevel.orEmpty()
            .filterKeys { classLevelKey -> classLevelKey <= sorcLevel }
            .values
    }.distinct()
}

/**
 * Psychic discipline bonus spells: option [grantedSpellsByLevel] keys are psychic class levels
 * (1st and every even level from 4th–18th). Formless / wildepath / duelist remove discipline spells.
 */
private fun computePsychicDisciplineSpells(character: Character, rules: RulesDatabase): List<SpellId> {
    val psyLevel = character.levels.count { it.classId == "psychic" }
    if (psyLevel <= 0) return emptyList()
    // Archetypes that remove discipline spell grants
    if (PsychicArchetypeEngine.has(character, PsychicArchetypeEngine.FORMLESS) ||
        PsychicArchetypeEngine.has(character, PsychicArchetypeEngine.WILDEPATH) ||
        PsychicArchetypeEngine.has(character, PsychicArchetypeEngine.DUELIST)
    ) {
        return emptyList()
    }
    val optionIds = character.levels.flatMap {
        it.selections[com.grimlore.app.content.PsychicDisciplines.DISCIPLINE_SELECTION].orEmpty().keys
    }.toSet()
    return optionIds.flatMap { optionId ->
        rules.selectableOptions[optionId]?.grantedSpellsByLevel.orEmpty()
            .filterKeys { classLevelKey -> classLevelKey <= psyLevel }
            .values
    }.distinct()
}

/** Spell-list exceptions such as domains and mysteries carry their casting level on the selected
 * option rather than on SpellDef.levelsByClass. Preserve that level for per-spell DC resolution. */
private fun computeGrantedSpellLevels(
    character: Character,
    classId: ClassId,
    rules: RulesDatabase,
): Map<SpellId, Int> {
    when (classId) {
        "cleric" -> {
            val allowed = computeDomainSpells(character, rules).toSet()
            return character.levels.filter { it.classId == classId }
                .flatMap { it.selections["cleric_domain"].orEmpty().keys }
                .distinct()
                .flatMap { optionId -> rules.selectableOptions[optionId]?.grantedSpellsByLevel.orEmpty().entries }
                .filter { it.value in allowed }
                .associate { (level, spellId) -> spellId to level }
        }
        "druid" -> {
            val allowed = computeDruidDomainSpells(character, rules).toSet()
            return character.levels.filter { it.classId == classId }
                .flatMap { it.selections[CoreCompanionChoices.DRUID_DOMAIN_SELECTION].orEmpty().keys }
                .distinct()
                .flatMap { optionId -> rules.selectableOptions[optionId]?.grantedSpellsByLevel.orEmpty().entries }
                .filter { it.value in allowed }
                .associate { (level, spellId) -> spellId to level }
        }
        "oracle" -> {
            val allowed = computeOracleMysterySpells(character, rules).toSet()
            return character.levels.filter { it.classId == classId }
                .flatMap { it.selections["oracle_mystery_pick"].orEmpty().keys }
                .distinct()
                .flatMap { optionId -> rules.selectableOptions[optionId]?.grantedSpellsByLevel.orEmpty().entries }
                .filter { it.value in allowed }
                .associate { (level, spellId) -> spellId to level }
        }
        "bloodrager" -> {
            // grantedSpellsByLevel keys are class levels 7/10/13/16; map to spell's bloodrager level.
            return computeBloodragerBloodlineSpells(character, rules).associateWith { spellId ->
                rules.spells[spellId]?.levelsByClass?.get("bloodrager") ?: 1
            }
        }
        "sorcerer" -> {
            // grantedSpellsByLevel keys are class levels 3/5/7/.../19; map to spell's sorcerer level.
            return computeSorcererBloodlineSpells(character, rules).associateWith { spellId ->
                rules.spells[spellId]?.levelsByClass?.get("sorcerer") ?: 1
            }
        }
        "psychic" -> {
            // Discipline bonus spells: grantedSpellsByLevel keys are psychic class levels
            // (1/4/6/8/10/12/14/16/18); map to spell's psychic list level when known.
            return computePsychicDisciplineSpells(character, rules).associateWith { spellId ->
                rules.spells[spellId]?.levelsByClass?.get("psychic") ?: 1
            }
        }
        else -> return emptyMap()
    }
}

/** Like traits, a magic item's effect is permanent while worn - gated on `equipped`, not a
 * separate toggle. */
private fun resolveMagicItemModifiers(character: Character, rules: RulesDatabase, equipmentMelded: Boolean): List<StatModifier> =
    if (equipmentMelded) emptyList() else character.equipment.filter { it.equipped }.flatMap { entry ->
        val luckIncrease =
            (if ("faith_fate_s_favored" in character.selectedTraits) 1 else 0) +
            (if ("fortune_child" in character.tags) 1 else 0)
        entry.magicItemId?.let { rules.magicItems[it]?.modifiers }.orEmpty().map { modifier ->
            if (modifier.bonusType == BonusType.LUCK && modifier.amount > 0) {
                modifier.copy(amount = modifier.amount + luckIncrease)
            } else modifier
        }
    }

private fun resolveMundaneGearModifiers(character: Character, rules: RulesDatabase, equipmentMelded: Boolean): List<StatModifier> =
    if (equipmentMelded) emptyList() else character.equipment.filter { it.equipped }.flatMap { entry ->
        (entry.itemId?.let { rules.items[it] } as? ItemDef.Gear)?.modifiers.orEmpty()
    }

/** A custom-enchanted weapon/armor's non-enhancement effects (e.g. a resistance bonus from a
 * player-made magic item), permanent while equipped. The enhancement bonus itself is handled
 * separately - see the doc comment on computeCharacterSheet's activeModifiers. */
private fun resolveCustomEquipmentModifiers(character: Character, equipmentMelded: Boolean): List<StatModifier> =
    if (equipmentMelded) emptyList() else character.equipment.filter { it.equipped }.flatMap { it.customModifiers }

/** Curated weapon/armor special abilities (Flaming, Shadow, etc.) picked onto a custom-enchanted
 * item via EquipmentEntry.specialAbilityIds. Each ability's own `modifiers` fold in exactly like
 * resolveMagicItemModifiers above - permanent while the item is equipped, not a separate toggle.
 * Abilities with no flat-number effect (e.g. Flaming's dice damage) contribute nothing here. */
private fun resolveSpecialAbilityModifiers(character: Character, rules: RulesDatabase, equipmentMelded: Boolean): List<StatModifier> =
    if (equipmentMelded) emptyList() else character.equipment.filter { it.equipped }.flatMap { entry ->
        entry.specialAbilityIds.flatMap { abilityId ->
            val base = rules.magicItems[abilityId]?.modifiers.orEmpty()
            val resistance = ENERGY_RESISTANCE_ABILITY_AMOUNTS[abilityId]
                ?.let { amount -> entry.specialAbilityEnergyTypes[abilityId]?.let { type ->
                    StatModifier(ENERGY_RESISTANCE_TARGETS.getValue(type), amount)
                } }
            base + listOfNotNull(resistance)
        }
    }

private val ENERGY_RESISTANCE_ABILITY_AMOUNTS = mapOf(
    "energy_resistance" to 10,
    "energy_resistance_improved" to 20,
    "energy_resistance_greater" to 30,
)

private val ENERGY_RESISTANCE_TARGETS = mapOf(
    EnergyType.ACID to StatTarget.RESISTANCE_ACID,
    EnergyType.COLD to StatTarget.RESISTANCE_COLD,
    EnergyType.ELECTRICITY to StatTarget.RESISTANCE_ELECTRICITY,
    EnergyType.FIRE to StatTarget.RESISTANCE_FIRE,
    EnergyType.SONIC to StatTarget.RESISTANCE_SONIC,
)

private fun resolveRacialTraitModifiers(character: Character, race: RaceDef): List<StatModifier> {
    val selectedAlternates = race.alternateTraits.filter { it.id in character.selectedAlternateTraits }
    val replaced = selectedAlternates.flatMap { it.replaces }.toSet()
    val activeTraitIds = race.standardTraits.filterNot { it in replaced } + selectedAlternates.map { it.id }
    return activeTraitIds.flatMap { race.traitModifiers[it].orEmpty() }
}

/** Core class/path defences whose amount is encoded by feature progression or repeat count. */
private fun resolveBuiltInDefenceModifiers(
    character: Character,
    rules: RulesDatabase,
    equipmentMelded: Boolean,
): List<StatModifier> = buildList {
    val classFeatures = computeClassFeatures(character, rules)
    val mythicFeatures = computeMythicFeatureIds(character, rules)

    classFeatures.asSequence()
        .mapNotNull { BARBARIAN_DR_FEATURE.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
        .maxOrNull()
        ?.let { amount -> add(StatModifier(StatTarget.DAMAGE_REDUCTION, amount, descriptor = "-")) }

    classFeatures.asSequence()
        .mapNotNull { BLOODRAGER_DR_FEATURE.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
        .maxOrNull()
        ?.let { amount -> add(StatModifier(StatTarget.DAMAGE_REDUCTION, amount, descriptor = "-")) }

    if (
        "fighter_armor_mastery" in classFeatures && !equipmentMelded &&
        character.equipment.any { entry -> entry.equipped && entry.itemId?.let { rules.items[it] } is ItemDef.Armor }
    ) {
        add(StatModifier(StatTarget.DAMAGE_REDUCTION, 5, descriptor = "-"))
    }

    // Gunslinger Nimble: highest rank only (dodge to AC/touch; lost if flat-footed / no Dex).
    classFeatures.asSequence()
        .mapNotNull { GUNSLINGER_NIMBLE_FEATURE.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
        .maxOrNull()
        ?.let { amount ->
            add(StatModifier(StatTarget.ARMOR_CLASS, amount, bonusType = BonusType.DODGE))
            add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, amount, bonusType = BonusType.DODGE))
        }

    // Swashbuckler Nimble is re-granted at multiple levels; count milestones for +1 each (max +5).
    // Features are listed as "swashbuckler_nimble" at 3/7/11/15/19 — five grants.
    val swashNimble = classFeatures.count { it == "swashbuckler_nimble" }.coerceAtMost(5)
    if (swashNimble > 0) {
        add(StatModifier(StatTarget.ARMOR_CLASS, swashNimble, bonusType = BonusType.DODGE))
        add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, swashNimble, bonusType = BonusType.DODGE))
    }

    // Ninja No Trace: highest rank → insight Disguise/Stealth (stationary clause approximated as always-on).
    classFeatures.asSequence()
        .mapNotNull { NINJA_NO_TRACE_FEATURE.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
        .maxOrNull()
        ?.let { amount ->
            add(StatModifier(StatTarget.SKILL, amount, skillId = "disguise", bonusType = BonusType.INSIGHT))
            add(StatModifier(StatTarget.SKILL, amount, skillId = "stealth", bonusType = BonusType.INSIGHT))
        }

    if ("monk_perfect_self" in classFeatures || "monk_unchained_perfect_self" in classFeatures) {
        add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "chaotic"))
    }

    // Unchained / shared danger sense: highest rank → Perception to avoid surprise (always-on approximation).
    classFeatures.asSequence()
        .mapNotNull { DANGER_SENSE_FEATURE.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
        .maxOrNull()
        ?.let { amount ->
            add(StatModifier(StatTarget.SKILL, amount, skillId = "perception", bonusType = BonusType.UNTYPED))
        }

    // Unchained monk AC bonus (Wis + progressive) when unarmored.
    val unchainedMonkLevel = character.levels.count { it.classId == UnchainedClasses.MONK_ID }
    if (unchainedMonkLevel > 0 && "monk_unchained_ac_bonus" in classFeatures) {
        val hasArmor = !equipmentMelded && character.equipment.any { entry ->
            entry.equipped && entry.itemId?.let { rules.items[it] } is ItemDef.Armor
        }
        if (!hasArmor) {
            val race = rules.races[character.raceId]
            val wisMod = if (race != null) {
                computeAbilityScores(character, race).modifier(Ability.WIS).coerceAtLeast(0)
            } else {
                0
            }
            val levelBonus = when {
                unchainedMonkLevel >= 20 -> 5
                unchainedMonkLevel >= 16 -> 4
                unchainedMonkLevel >= 12 -> 3
                unchainedMonkLevel >= 8 -> 2
                unchainedMonkLevel >= 4 -> 1
                else -> 0
            }
            val total = wisMod + levelBonus
            if (total > 0) {
                add(StatModifier(StatTarget.ARMOR_CLASS, total, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, total, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, total, bonusType = BonusType.UNTYPED))
                add(StatModifier(StatTarget.COMBAT_MANEUVER_DEFENSE, total, bonusType = BonusType.UNTYPED))
            }
        }
    }

    // Unchained monk fast movement by level (enhancement to speed).
    if (unchainedMonkLevel >= 3 && "monk_unchained_fast_movement" in classFeatures) {
        val speedBonus = when {
            unchainedMonkLevel >= 18 -> 60
            unchainedMonkLevel >= 15 -> 50
            unchainedMonkLevel >= 12 -> 40
            unchainedMonkLevel >= 9 -> 30
            unchainedMonkLevel >= 6 -> 20
            else -> 10
        }
        add(StatModifier(StatTarget.SPEED, speedBonus, bonusType = BonusType.ENHANCEMENT))
    }

    val imperviousBodyPicks = mythicFeatures.count { it == "impervious_body" }
    if (imperviousBodyPicks > 0) {
        add(StatModifier(StatTarget.DAMAGE_REDUCTION, imperviousBodyPicks * 5, descriptor = "epic"))
    }
    if ("hierophant_divine_vessel" in mythicFeatures) {
        add(StatModifier(StatTarget.DAMAGE_REDUCTION, 10, descriptor = "epic"))
    }
}

private val BARBARIAN_DR_FEATURE = Regex("(?:barbarian|barbarian_unchained)_damage_reduction_([1-5])")
private val BLOODRAGER_DR_FEATURE = Regex("bloodrager_damage_reduction_([1-5])")
private val GUNSLINGER_NIMBLE_FEATURE = Regex("gunslinger_nimble_([1-5])")
private val NINJA_NO_TRACE_FEATURE = Regex("ninja_no_trace_([1-6])")
private val DANGER_SENSE_FEATURE = Regex("(?:barbarian_unchained|rogue_unchained)_danger_sense_([1-6])")

/** Energy resistance does not stack with itself: the highest value for each energy applies. */
private fun resolveEnergyResistances(modifiers: List<StatModifier>): Map<EnergyType, Int> =
    ENERGY_RESISTANCE_TARGETS.mapNotNull { (type, target) ->
        modifiers.filter { it.target == target }.maxOfOrNull { it.amount }
            ?.takeIf { it > 0 }
            ?.let { type to it }
    }.toMap()

/** Distinct DR bypass clauses coexist; duplicate clauses use only their highest amount. */
private fun resolveDamageReductions(modifiers: List<StatModifier>): List<DamageReduction> =
    modifiers.filter { it.target == StatTarget.DAMAGE_REDUCTION && it.amount > 0 }
        .groupBy { it.descriptor?.trim()?.lowercase().takeUnless { value -> value.isNullOrBlank() } ?: "-" }
        .map { (bypass, entries) -> DamageReduction(entries.maxOf { it.amount }, bypass) }
        .sortedWith(compareByDescending<DamageReduction> { it.amount }.thenBy { it.bypass })

private fun sumModifiers(modifiers: List<StatModifier>, target: StatTarget): Int =
    stackModifiers(modifiers.filter { it.target == target })

private fun stackModifiers(modifiers: List<StatModifier>): Int {
    val (stacking, typed) = modifiers.partition {
        it.amount <= 0 || it.bonusType in setOf(
            BonusType.UNTYPED,
            BonusType.DODGE,
            BonusType.CIRCUMSTANCE,
        )
    }
    return stacking.sumOf { it.amount } + typed.groupBy { it.bonusType }.values.sumOf { group ->
        group.maxOf { it.amount }
    }
}

private val ABILITY_STAT_TARGETS = mapOf(
    Ability.STR to StatTarget.ABILITY_STR,
    Ability.DEX to StatTarget.ABILITY_DEX,
    Ability.CON to StatTarget.ABILITY_CON,
    Ability.INT to StatTarget.ABILITY_INT,
    Ability.WIS to StatTarget.ABILITY_WIS,
    Ability.CHA to StatTarget.ABILITY_CHA,
)

/** The "full cascade" step: folding active-effect ability bonuses into the base ability
 * scores here, before anything else is derived from them, is what makes e.g. Rage's +4
 * Constitution automatically ripple into hit points, Fortitude saves, and CMB instead of
 * being a bonus the player has to remember to add everywhere by hand. */
private fun applyAbilityModifiers(base: AbilityScores, modifiers: List<StatModifier>): AbilityScores {
    val adjusted = Ability.entries.associateWith { ability ->
        base[ability] + sumModifiers(modifiers, ABILITY_STAT_TARGETS.getValue(ability))
    }
    return AbilityScores(adjusted)
}

/**
 * Some prestige classes (e.g. Mystic Theurge, Eldritch Knight, Arcane Trickster) don't
 * cast on their own progression — instead, each level grants +1 effective caster level
 * in a spellcasting class of a given tradition the character already possesses (the
 * book requires the recipient to be a class the character had *before* entering the
 * prestige class; the earliest-taken qualifying class per tradition is used here since
 * the model has no explicit "which class benefits" picker for the rare ambiguous case
 * of multiple same-tradition casting classes).
 */
internal fun computeCasterLevelStackingBonuses(
    levelsByClass: Map<ClassId, List<CharacterLevel>>,
    rules: RulesDatabase,
): Map<ClassId, Int> {
    val allLevelsInOrder = levelsByClass.values.flatten().sortedBy { it.level }
    val recipientByTradition = mutableMapOf<CasterTradition, ClassId>()
    var firstAnyRecipient: ClassId? = null
    for (charLevel in allLevelsInOrder) {
        val classDef = rules.classes[charLevel.classId] ?: continue
        val override = effectiveArchetypeSpellcasting(levelsByClass[charLevel.classId].orEmpty(), rules)
        val tradition = override?.casterTradition ?: classDef.casterTradition ?: continue
        if ((override?.spellsPerDayTable ?: classDef.spellsPerDayTable).isEmpty()) continue
        recipientByTradition.putIfAbsent(tradition, charLevel.classId)
        if (firstAnyRecipient == null) firstAnyRecipient = charLevel.classId
    }

    val bonuses = mutableMapOf<ClassId, Int>()
    for ((stackingClassId, levels) in levelsByClass) {
        val classDef = rules.classes.getValue(stackingClassId)
        if (classDef.casterLevelStackingByLevel.isEmpty()) continue
        for (levelNum in 1..levels.size) {
            val traditions = classDef.casterLevelStackingByLevel[levelNum] ?: continue
            for (tradition in traditions) {
                val recipient = if (tradition == CasterTradition.ANY) {
                    firstAnyRecipient
                } else {
                    recipientByTradition[tradition]
                } ?: continue
                bonuses[recipient] = (bonuses[recipient] ?: 0) + 1
            }
        }
    }
    return bonuses
}

private fun computeSpellsPerDay(
    levelsByClass: Map<ClassId, List<CharacterLevel>>,
    rules: RulesDatabase,
    abilityScores: AbilityScores,
): Map<Int, Int> {
    val stackingBonuses = computeCasterLevelStackingBonuses(levelsByClass, rules)
    val totals = mutableMapOf<Int, Int>()
    for ((classId, levels) in levelsByClass) {
        val classDef = rules.classes.getValue(classId)
        val override = effectiveArchetypeSpellcasting(levels, rules)
        val spellcastingAbility = override?.spellcastingAbility ?: classDef.spellcastingAbility ?: continue
        val effectiveLevel = levels.size + (stackingBonuses[classId] ?: 0)
        val baseSlotsAtLevel = progressionAtOrBelow(
            override?.spellsPerDayTable ?: classDef.spellsPerDayTable,
            effectiveLevel,
        ) ?: continue
        val abilityMod = abilityScores.modifier(spellcastingAbility)
        // Clerics always prepare 2 domains, each granting one extra domain-spell slot
        // per spell level (not cantrips) - unlike the class's spellcastingAbility etc.,
        // this doesn't depend on which domains were chosen, only that the class has any.
        val domainBonus = if (classId == "cleric") 1 else 0
        for ((spellLevel, baseSlots) in baseSlotsAtLevel) {
            val abilityBonus = bonusSpellsForAbility(abilityMod, spellLevel)
            val domainSlot = if (spellLevel >= 1) domainBonus else 0
            totals[spellLevel] = (totals[spellLevel] ?: 0) + baseSlots + abilityBonus + domainSlot
        }
    }
    return totals
}

/** Pathfinder bonus spells: one when the ability modifier reaches the spell level, plus another
 * for each additional four points of modifier. Cantrips never gain ability-score bonus slots. */
internal fun bonusSpellsForAbility(abilityModifier: Int, spellLevel: Int): Int =
    if (spellLevel < 1 || abilityModifier < spellLevel) 0 else 1 + (abilityModifier - spellLevel) / 4

/**
 * Prestige classes can continue advancing caster level after the base class's published
 * progression table ends. Pathfinder does not invent epic spell slots in that case: retain
 * the final published row while caster level, concentration, spell scaling, and checks keep
 * increasing. This also tolerates intentionally sparse progression tables.
 */
private fun <T> progressionAtOrBelow(table: Map<Int, T>, effectiveLevel: Int): T? =
    table.entries.asSequence()
        .filter { it.key <= effectiveLevel }
        .maxByOrNull { it.key }
        ?.value

private fun effectiveArchetypeSpellcasting(
    levels: List<CharacterLevel>,
    rules: RulesDatabase,
) = levels.asSequence()
    .flatMap { it.archetypeIds.asSequence() }
    .distinct()
    .sorted()
    .mapNotNull { rules.archetypes[it]?.spellcastingOverride }
    .firstOrNull()

internal fun spellPreparationSource(classId: String, casterType: com.grimlore.app.model.CasterType): SpellPreparationSource =
    when {
        casterType == com.grimlore.app.model.CasterType.HYBRID -> SpellPreparationSource.SPELLBOOK
        casterType == com.grimlore.app.model.CasterType.SPONTANEOUS -> SpellPreparationSource.SPELLS_KNOWN
        classId in setOf("wizard", "magus", "arcanist") -> SpellPreparationSource.SPELLBOOK
        classId == "witch" -> SpellPreparationSource.FAMILIAR
        classId in setOf("alchemist", "investigator") -> SpellPreparationSource.FORMULA_BOOK
        else -> SpellPreparationSource.FULL_CLASS_LIST
    }

private data class MetamagicResult(val effectiveLevel: Int, val slotLevel: Int, val legal: Boolean)

private fun resolveMetamagic(
    baseLevel: Int,
    applications: List<MetamagicApplication>,
    selectedFeatIds: Set<String>,
    rules: RulesDatabase,
): MetamagicResult {
    var effectiveLevel = baseLevel
    var fixedAdjustment = 0
    var legal = applications.map { it.featId }.distinct().size == applications.size
    for (application in applications) {
        val feat = rules.feats[application.featId]
        if (feat == null || application.featId !in selectedFeatIds ||
            com.grimlore.app.model.FeatType.METAMAGIC !in feat.types || feat.metamagicLevelAdjustment == null
        ) {
            legal = false
            continue
        }
        if (feat.heightensSpellLevel) {
            val target = application.heightenedToLevel
            if (target == null || target < baseLevel || target > 9) legal = false else effectiveLevel = maxOf(effectiveLevel, target)
        } else {
            fixedAdjustment += feat.metamagicLevelAdjustment
        }
    }
    val slotLevel = effectiveLevel + fixedAdjustment
    return MetamagicResult(effectiveLevel, slotLevel, legal && slotLevel in 0..9)
}

internal fun computeSpellcastingSummaries(
    character: Character,
    rules: RulesDatabase,
    abilityScores: AbilityScores,
    levelsByClass: Map<ClassId, List<CharacterLevel>> = character.levels.groupBy { it.classId },
    globalSpellDcBonus: Int = 0,
    arcanistCasterLevelBonus: Int = 0,
    arcanistSpellDcBonus: Int = 0,
): Map<ClassId, SpellcastingSummary> {
    val stacking = computeCasterLevelStackingBonuses(levelsByClass, rules)
    val selectedFeatIds = effectiveFeatChoices(character).mapNotNull { it.featId }.toSet()
    val selectedOptionIds = character.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
    val activeClassFeatures = computeClassFeatures(character, rules).toSet()
    val loremasterRecipient = character.levels.sortedBy { it.level }.firstNotNullOfOrNull { level ->
        rules.classes[level.classId]?.takeIf { it.casterType != null && it.spellsPerDayTable.isNotEmpty() }?.id
    }
    return levelsByClass.mapNotNull { (classId, levels) ->
        val classDef = rules.classes[classId] ?: return@mapNotNull null
        val override = effectiveArchetypeSpellcasting(levels, rules)
        val casterTradition = override?.casterTradition ?: classDef.casterTradition ?: CasterTradition.ANY
        val casterType = override?.casterType ?: classDef.casterType ?: return@mapNotNull null
        val castingAbility = override?.spellcastingAbility ?: classDef.spellcastingAbility ?: return@mapNotNull null
        val state = character.spellcasting[classId] ?: com.grimlore.app.model.SpellcastingState()
        val effectiveClassLevel = levels.size + (stacking[classId] ?: 0)
        val effectiveSlotsTable = if (classId == "medium" && MediumSpiritCasting.usesMesmeristSlots(character)) {
            SpellcastingProgressions.sixLevelSpontaneous
        } else {
            override?.spellsPerDayTable ?: classDef.spellsPerDayTable
        }
        val publishedBaseSlots = progressionAtOrBelow(
            effectiveSlotsTable,
            effectiveClassLevel,
        ).orEmpty()
        val hasCantrips = override?.let { replacement ->
            replacement.spellsPerDayTable.values.any { 0 in it } ||
                replacement.spellsKnownTable.values.any { 0 in it } ||
                replacement.spellsPreparedTable.values.any { 0 in it }
        } ?: when (classId) {
            "bard" -> "bard_cantrips" in activeClassFeatures
            "inquisitor" -> "inquisitor_orisons" in activeClassFeatures
            "oracle" -> "oracle_orisons" in activeClassFeatures
            "wizard" -> "wizard_cantrips" in activeClassFeatures
            "sorcerer" -> "sorcerer_cantrips" in activeClassFeatures
            "summoner" -> "summoner_cantrips" in activeClassFeatures
            "summoner_unchained" -> "summoner_unchained_cantrips" in activeClassFeatures
            "witch" -> "witch_cantrips" in activeClassFeatures
            else -> true
        }
        val baseSlots = if (!hasCantrips) {
            publishedBaseSlots - 0
        } else {
            publishedBaseSlots
        }
        val publishedKnownLimits = progressionAtOrBelow(
            override?.spellsKnownTable ?: classDef.spellsKnownTable,
            effectiveClassLevel,
        ).orEmpty()
        val knownSpellLimits = if (hasCantrips) publishedKnownLimits else publishedKnownLimits - 0
        val preparationLimits = progressionAtOrBelow(
            override?.spellsPreparedTable ?: classDef.spellsPreparedTable,
            effectiveClassLevel,
        ).orEmpty()
        val baseAvailableSpellLevels = override?.spellLevels ?: classDef.spellList.mapNotNull { spellId ->
            rules.spells[spellId]?.levelForCastingClass(classId)?.let { spellId to it }
        }.toMap()
        val availableSpellLevels = if (
            classId == "magus" && levels.firstOrNull()?.archetypeIds.orEmpty().contains(MindbladeSpellcasting.ARCHETYPE_ID)
        ) {
            baseAvailableSpellLevels + MindbladeSpellcasting.selectedPsychicAccessSpellLevels(character)
        } else if (classId == "medium") {
            baseAvailableSpellLevels +
                MediumSpiritCasting.selectedBonusSpellLevels(character) +
                MediumSpiritCasting.energyFontSpellLevels(character)
        } else {
            baseAvailableSpellLevels
        }
        val abilityMod = abilityScores.modifier(castingAbility)
        val spiritMagicEnabled = classId == "shaman" && (
            "shaman_spirit_magic" in activeClassFeatures ||
                "shaman_unsworn_shaman_spirit_magic" in activeClassFeatures
            )
        val spiritMagicSpellLevels = if (spiritMagicEnabled) {
            ShamanSpiritMagic.grantedSpellLevels(character, rules.spells)
        } else {
            emptyMap()
        }
        val bonusSpontaneousSlots = if (spiritMagicEnabled) {
            baseSlots.keys.filter { it > 0 }.associateWith { 1 }
        } else {
            emptyMap()
        }
        val domainSpells = when (classId) {
            "cleric" -> computeDomainSpells(character, rules).toSet()
            "druid" -> computeDruidDomainSpells(character, rules).toSet()
            else -> emptySet()
        }
        // Cleric's published table always includes its dedicated domain slot; old/imported
        // fixtures may omit the mandatory domain picks. Druid gains that slot only after choosing
        // the domain branch of Nature Bond.
        val hasDedicatedDomainSlots =
            (classId == "cleric" && "cleric_domains" in activeClassFeatures) || domainSpells.isNotEmpty()
        val clericSpontaneousMode = if (classId == "cleric") {
            ClericSpontaneousCasting.resolvedMode(
                character.alignment,
                state.clericSpontaneousMode,
                character.patronDeity?.alignment,
            )
        } else null
        val clericSpontaneousSpells = ClericSpontaneousCasting.spells(clericSpontaneousMode).values.toSet()
        val hasWizardSchool = classId == "wizard" && "wizard_arcane_school" in activeClassFeatures
        val wizardSchoolOptionId = if (hasWizardSchool) character.wizardSchoolOptionId() else null
        val wizardSpecialistSchool = if (hasWizardSchool) character.wizardSpecialistSchool() else null
        val wizardOppositionSchools = if (hasWizardSchool) character.wizardOppositionSchools() else emptySet()
        val researchedOppositionSchool = if (hasWizardSchool) effectiveFeatChoices(character)
            .firstOrNull { it.featId == WizardArcaneDiscoveries.OPPOSITION_RESEARCH }
            ?.optionId?.removePrefix("wizard_opposition_")?.uppercase()
            ?.let { runCatching { com.grimlore.app.model.SpellSchool.valueOf(it) }.getOrNull() }
        else null
        val specialistSlots = baseSlots.keys.associateWith { if (wizardSpecialistSchool != null) 1 else 0 }
        val slots = baseSlots.mapValues { (spellLevel, base) ->
            base + bonusSpellsForAbility(abilityMod, spellLevel) +
                (if (hasDedicatedDomainSlots && spellLevel > 0) 1 else 0) +
                (specialistSlots[spellLevel] ?: 0) +
                (if (classId == loremasterRecipient && spellLevel == 1 && LOREMASTER_NEWFOUND_ARCANA_ID in selectedOptionIds) 1 else 0) +
                (if (classId == loremasterRecipient && spellLevel == 2 && LOREMASTER_MORE_NEWFOUND_ARCANA_ID in selectedOptionIds) 1 else 0)
        }
        val legacySpells = levels.flatMap { it.spellsSelected }.toSet()
        val grantedSpellLevels = computeGrantedSpellLevels(character, classId, rules)
        val grantedSpells = when (classId) {
            "cleric" -> computeDomainSpells(character, rules).toSet()
            "druid" -> computeDruidDomainSpells(character, rules).toSet()
            "oracle" -> if (
                "oracle_mystery" in activeClassFeatures && "oracle_mystery_spell" in activeClassFeatures
            ) computeOracleMysterySpells(character, rules).toSet() else emptySet()
            "witch" -> computeWitchPatronSpells(character, rules).toSet()
            "bloodrager" -> if (
                "bloodrager_bloodline_spell" in activeClassFeatures
            ) computeBloodragerBloodlineSpells(character, rules).toSet() else emptySet()
            "sorcerer" -> computeSorcererBloodlineSpells(character, rules).toSet()
            "psychic" -> computePsychicDisciplineSpells(character, rules).toSet()
            "medium" -> (
                MediumSpiritCasting.selectedBonusSpellLevels(character) +
                    MediumSpiritCasting.energyFontSpellLevels(character)
                ).keys
            "shaman" -> spiritMagicSpellLevels.keys
            else -> emptySet()
        }
        val rawSelectedKnownSpells = state.knownSpells + legacySpells
        val selectedKnownSpells = if (hasCantrips) {
            rawSelectedKnownSpells
        } else {
            rawSelectedKnownSpells.filterTo(mutableSetOf()) { spellId ->
                rules.spells[spellId]?.levelForCastingClass(classId) != 0
            }
        }
        val known = selectedKnownSpells + grantedSpells
        val selectedKnownCounts = selectedKnownSpells
            .mapNotNull(availableSpellLevels::get)
            .filter { it in knownSpellLimits }
            .groupingBy { it }
            .eachCount()
        val knownOverLimit = selectedKnownCounts.mapNotNull { (spellLevel, count) ->
            val excess = count - (knownSpellLimits[spellLevel] ?: count)
            if (excess > 0) spellLevel to excess else null
        }.toMap()
        val dcAdjustment = state.spellDcAdjustment + globalSpellDcBonus + if (classId == "arcanist") arcanistSpellDcBonus else 0
        fun baseLevel(spellId: String): Int? = spiritMagicSpellLevels[spellId]
            ?: grantedSpellLevels[spellId]
            ?: availableSpellLevels[spellId]
            ?: rules.spells[spellId]?.levelForCastingClass(classId)
        val preparedCounts = mutableMapOf<Int, Int>()
        val clericDomainCounts = mutableMapOf<Int, Int>()
        val wizardGeneralSlotCosts = mutableMapOf<Int, Int>()
        val wizardSpecialistSlotUsed = mutableSetOf<Int>()
        val prepared = state.preparedSpells.map { entry ->
            val base = baseLevel(entry.spellId) ?: -1
            val meta = resolveMetamagic(base, entry.metamagic, selectedFeatIds, rules)
            val available = when (spellPreparationSource(classId, casterType)) {
                SpellPreparationSource.SPELLBOOK, SpellPreparationSource.FAMILIAR, SpellPreparationSource.FORMULA_BOOK ->
                    entry.spellId in state.spellbook
                SpellPreparationSource.FULL_CLASS_LIST -> base >= 0
                SpellPreparationSource.SPELLS_KNOWN -> false
            }
            val preparationLevel = if (casterType == com.grimlore.app.model.CasterType.HYBRID) base else meta.slotLevel
            val spellSchool = rules.spells[entry.spellId]?.school
            val slotCost = if (
                classId == "wizard" && spellSchool in wizardOppositionSchools && spellSchool != researchedOppositionSchool
            ) 2 else 1
            val usesSpecialistSlot = classId == "wizard" &&
                wizardSpecialistSchool != null && spellSchool == wizardSpecialistSchool &&
                preparationLevel !in wizardSpecialistSlotUsed
            val preparedNumber = if (classId in setOf("cleric", "druid") && entry.domainSlot) {
                val updated = (clericDomainCounts[preparationLevel] ?: 0) + slotCost
                clericDomainCounts[preparationLevel] = updated
                updated
            } else if (classId == "wizard" && casterType == com.grimlore.app.model.CasterType.PREPARED) {
                if (usesSpecialistSlot) wizardSpecialistSlotUsed += preparationLevel
                val generalCost = slotCost - if (usesSpecialistSlot) 1 else 0
                val updated = (wizardGeneralSlotCosts[preparationLevel] ?: 0) + generalCost
                wizardGeneralSlotCosts[preparationLevel] = updated
                updated
            } else {
                val updated = (preparedCounts[preparationLevel] ?: 0) + slotCost
                preparedCounts[preparationLevel] = updated
                updated
            }
            val preparationLimit = if (classId in setOf("cleric", "druid") && entry.domainSlot) {
                1
            } else if (casterType == com.grimlore.app.model.CasterType.HYBRID) {
                preparationLimits[preparationLevel] ?: 0
            } else {
                (slots[preparationLevel] ?: 0) - when (classId) {
                    "wizard" -> specialistSlots[preparationLevel] ?: 0
                    "cleric", "druid" -> if (hasDedicatedDomainSlots && preparationLevel > 0) 1 else 0
                    else -> 0
                }
            }
            PreparedSpellSummary(
                entry, base, meta.effectiveLevel, meta.slotLevel,
                10 + meta.effectiveLevel + abilityMod + dcAdjustment,
                base >= 0 && available && meta.legal && preparedNumber <= preparationLimit &&
                    (!entry.domainSlot || classId in setOf("cleric", "druid") && entry.spellId in domainSpells),
                slotCost,
            )
        }
        val castCounts = mutableMapOf<Int, Int>()
        val bonusSpontaneousCastCounts = mutableMapOf<Int, Int>()
        val quintessentialistCasting = classId == "spiritualist" &&
            SpiritualistArchetypeEngine.has(character, SpiritualistArchetypeEngine.QUINTESSENTIALIST)
        val minimumCastingTime = "1 round".takeIf { quintessentialistCasting }
        val castingDisabledReason = "The quintessentialist cannot cast while the exemplar is manifested."
            .takeIf { quintessentialistCasting && SpiritualistEngine.phantomManifested(character) }
        val conversionSourcesUsed = mutableSetOf<String>()
        val casts = state.castsToday.map { entry ->
            val base = baseLevel(entry.spellId) ?: -1
            val meta = resolveMetamagic(base, entry.metamagic, selectedFeatIds, rules)
            val conversionRequested = entry.convertedFromPreparedEntryId != null
            val conversionSource = entry.convertedFromPreparedEntryId?.let { sourceId ->
                prepared.firstOrNull { it.entry.id == sourceId }
            }
            val isClericConversion = conversionRequested && classId == "cleric"
            val resolvedSlotLevel = entry.slotLevelOverride ?: meta.slotLevel
            val isBonusSpontaneous = entry.spellId in spiritMagicSpellLevels
            val relevantCounts = if (isBonusSpontaneous) bonusSpontaneousCastCounts else castCounts
            val castNumber = if (isClericConversion || resolvedSlotLevel == 0) 0 else (relevantCounts[resolvedSlotLevel] ?: 0) + 1
            if (!isClericConversion && resolvedSlotLevel > 0) relevantCounts[resolvedSlotLevel] = castNumber
            val conversionSourceUnique = conversionSource?.entry?.id?.let(conversionSourcesUsed::add) ?: false
            val conversionLegal = isClericConversion && conversionSourceUnique && conversionSource?.let { source ->
                source.legal && source.entry.expended && !source.entry.domainSlot &&
                    entry.spellId in clericSpontaneousSpells && resolvedSlotLevel == source.slotLevel &&
                    meta.legal && meta.slotLevel <= resolvedSlotLevel
            } == true
            val spellAvailableToCast = if (isBonusSpontaneous) {
                true
            } else if (isClericConversion) {
                conversionLegal
            } else if (casterType == com.grimlore.app.model.CasterType.HYBRID) {
                state.preparedSpells.any { it.spellId == entry.spellId }
            } else {
                entry.spellId in known
            }
            val withinAvailableSlots = when {
                isClericConversion -> conversionLegal
                resolvedSlotLevel == 0 -> true
                isBonusSpontaneous -> castNumber <= (bonusSpontaneousSlots[resolvedSlotLevel] ?: 0)
                else -> castNumber <= (slots[resolvedSlotLevel] ?: 0)
            }
            SpellCastSummary(
                entry, base, meta.effectiveLevel, resolvedSlotLevel,
                10 + meta.effectiveLevel + abilityMod + dcAdjustment,
                castingDisabledReason == null && base >= 0 && spellAvailableToCast && meta.legal && withinAvailableSlots &&
                    (isClericConversion || entry.slotLevelOverride == null) &&
                    (!conversionRequested || isClericConversion),
            )
        }
        val used = if (casterType == com.grimlore.app.model.CasterType.PREPARED) {
            prepared.filter { it.entry.expended && it.slotLevel > 0 }
                .groupBy { it.slotLevel }
                .mapValues { (_, spells) -> spells.sumOf { it.slotCost } }
        } else {
            casts.filter { it.slotLevel > 0 }.groupingBy { it.slotLevel }.eachCount()
        }
        val remaining = slots.mapValues { (level, count) ->
            if (level == 0) count else maxOf(0, count - (used[level] ?: 0))
        }
        val bonusSpontaneousUsed = bonusSpontaneousCastCounts.toMap()
        val bonusSpontaneousRemaining = bonusSpontaneousSlots.mapValues { (level, count) ->
            maxOf(0, count - (bonusSpontaneousUsed[level] ?: 0))
        }
        classId to SpellcastingSummary(
            classId, casterTradition, casterType, spellPreparationSource(classId, casterType), castingAbility,
            maxOf(0, effectiveClassLevel + state.casterLevelAdjustment + if (classId == "arcanist") arcanistCasterLevelBonus else 0), slots, preparationLimits, used, remaining,
            slots.keys.associateWith { 10 + it + abilityMod + dcAdjustment }, known, state.spellbook,
            prepared, casts, wizardSchoolOptionId,
            wizardOppositionSchools.mapTo(mutableSetOf()) { "wizard_opposition_${it.name.lowercase()}" },
            if (classId == "wizard" && "wizard_arcane_bond" in activeClassFeatures) character.wizardArcaneBondOptionId() else null,
            specialistSlots.filterValues { it > 0 },
            spiritMagicSpellLevels.keys,
            bonusSpontaneousSlots,
            bonusSpontaneousUsed,
            bonusSpontaneousRemaining,
            clericSpontaneousMode,
            clericSpontaneousSpells,
            domainSpells,
            knownSpellLimits,
            selectedKnownCounts,
            knownOverLimit,
            grantedSpells,
            availableSpellLevels,
            minimumCastingTime,
            castingDisabledReason,
        )
    }.toMap()
}

/**
 * Monk ki pool size.
 * - Core monk: from 4th (Elephant toggle treats core monk as unchained for the level gate only).
 * - Unchained monk class (`monk_unchained`): always from 3rd, separate class id.
 * Pool = 1/2 monk levels (same id) + Wis, min 1 once the gate is met. Levels from both
 * core and unchained monk classes do not stack into one pool; the larger valid pool wins.
 */
private fun computeMonkKiPool(
    levelsByClass: Map<ClassId, List<CharacterLevel>>,
    abilityScores: AbilityScores,
    elephantUnchainedCoreMonk: Boolean,
): Int {
    val wis = abilityScores.modifier(Ability.WIS)
    val coreMonk = levelsByClass["monk"]?.size ?: 0
    val unchainedMonk = levelsByClass[UnchainedClasses.MONK_ID]?.size ?: 0
    val corePool = if (coreMonk >= if (elephantUnchainedCoreMonk) 3 else 4) {
        maxOf(1, coreMonk / 2 + wis)
    } else {
        0
    }
    val unchainedPool = if (unchainedMonk >= 3) {
        maxOf(1, unchainedMonk / 2 + wis)
    } else {
        0
    }
    return maxOf(corePool, unchainedPool)
}

/** +1 at 5th level, +1 more every 4 levels thereafter, capping at +4 (17th level). */
private fun weaponTrainingBonusForLevel(fighterLevel: Int): Int =
    if (fighterLevel >= 5) minOf(4, 1 + (fighterLevel - 5) / 4) else 0

/** 1 use/day at 1st level, +1 more every 3 levels thereafter (4th, 7th, 10th, ...). */
private fun smiteEvilUsesForLevel(paladinLevel: Int): Int =
    if (paladinLevel >= 1) 1 + (paladinLevel - 1) / 3 else 0

/** One pick at 1st level, one more every 5 levels thereafter (5th/10th/15th/20th). Each
 * pick is worth +2 against a chosen creature type (or +2 more to a prior pick) - which
 * creature type isn't tracked, so this is a count of +2 picks, not an applied bonus. */
private fun favoredEnemyPicksForLevel(rangerLevel: Int): Int =
    if (rangerLevel >= 1) 1 + rangerLevel / 5 else 0

/** +1d6 every 2 levels starting at 1st. */
private fun sneakAttackDiceForLevel(rogueLevel: Int): Int = (rogueLevel + 1) / 2

private fun computeCasterLevel(
    levelsByClass: Map<ClassId, List<CharacterLevel>>,
    rules: RulesDatabase,
): Int {
    val stackingBonuses = computeCasterLevelStackingBonuses(levelsByClass, rules)
    return levelsByClass.entries.sumOf { (classId, levels) ->
        val classDef = rules.classes.getValue(classId)
        if (classDef.casterType != null) levels.size + (stackingBonuses[classId] ?: 0) else 0
    }
}

internal fun computeAbilityScores(
    character: Character,
    race: RaceDef,
    uptoLevel: Int = Int.MAX_VALUE,
): AbilityScores {
    val levelIncreases = character.levels
        .filter { it.level <= uptoLevel }
        .mapNotNull { it.abilityIncrease }
        .groupingBy { it }
        .eachCount()
    val floatingBonuses = character.raceAbilityChoices
        .take(race.floatingAbilityBonuses)
        .groupingBy { it }
        .eachCount()
    // Base Mythic Abilities: +2 to a chosen ability at 2nd/4th/6th/8th/10th tier (not +1 like
    // an ordinary class-level ability increase). Mythic tiers aren't gained "at" a character
    // level, so unlike levelIncreases above, these aren't filtered by uptoLevel.
    val mythicIncreases = character.mythicTiers
        .mapNotNull { it.abilityIncrease }
        .groupingBy { it }
        .eachCount()

    val combined = Ability.entries.associateWith { ability ->
        character.baseAbilityScores[ability] +
            (race.abilityModifiers[ability] ?: 0) +
            (floatingBonuses[ability] ?: 0) * 2 +
            (levelIncreases[ability] ?: 0) +
            (mythicIncreases[ability] ?: 0) * 2
    }
    return AbilityScores(combined)
}

private fun babForLevel(progression: BabProgression, levelsInClass: Int): Int = when (progression) {
    BabProgression.FULL -> levelsInClass
    BabProgression.THREE_QUARTER -> (levelsInClass * 3) / 4
    BabProgression.HALF -> levelsInClass / 2
}

private fun computeBaseAttackBonus(
    levelsByClass: Map<ClassId, List<CharacterLevel>>,
    rules: RulesDatabase,
    fractional: Boolean,
): Int = if (fractional) {
    levelsByClass.entries.sumOf { (classId, levels) ->
        when (rules.classes.getValue(classId).babProgression) {
            BabProgression.FULL -> levels.size * 4
            BabProgression.THREE_QUARTER -> levels.size * 3
            BabProgression.HALF -> levels.size * 2
        }
    } / 4
} else {
    levelsByClass.entries.sumOf { (classId, levels) ->
        val classDef = rules.classes.getValue(classId)
        classDef.babByLevel[levels.size] ?: babForLevel(classDef.babProgression, levels.size)
    }
}

/**
 * A full attack's iterative attack bonuses (e.g. BAB +11 -> [11, 6, 1]): a second attack at
 * -5 once BAB reaches +6, a third at -10 once it reaches +11, and so on. Public so the UI can
 * render each weapon's full attack sequence instead of a single number. Two-weapon fighting's
 * separate (and lower) off-hand attack sequence isn't modeled - this is the single-weapon/
 * primary-hand sequence only.
 */
fun iterativeAttackBonuses(baseAttackBonus: Int): List<Int> {
    val bonuses = mutableListOf(baseAttackBonus)
    var next = baseAttackBonus - 5
    while (next >= 1) {
        bonuses.add(next)
        next -= 5
    }
    return bonuses
}

/**
 * True if [sheet] has weapon proficiency with [weapon] - either via its whole
 * [WeaponProficiency] category (simple/martial/exotic) or by the weapon's specific id, for
 * classes limited to a hand-picked list (monk, druid, wizard) rather than a full category.
 * Doesn't account for Martial/Exotic Weapon Proficiency feats: those don't record which weapon
 * was chosen (no selection pool wired to them), so there's nothing structural to check them
 * against - same "don't compute what isn't knowable" rule as elsewhere in this project.
 */
fun isProficientWithWeapon(sheet: CharacterSheet, weapon: ItemDef.Weapon): Boolean =
    weapon.proficiency in sheet.weaponProficiencyCategories || weapon.id in sheet.specificWeaponProficiencyIds

/**
 * True if [sheet] has armor proficiency with [armor]. Tower shields are carved out of the
 * ordinary [ArmorProficiency.SHIELD] category (only Fighter is proficient by default; everyone
 * else needs the Tower Shield Proficiency feat) since the category itself doesn't distinguish
 * them from ordinary shields.
 */
fun isProficientWithArmor(sheet: CharacterSheet, armor: ItemDef.Armor): Boolean =
    if (armor.id == "tower_shield") sheet.towerShieldProficient else armor.proficiency in sheet.armorProficiencyCategories

private fun saveForLevel(quality: SaveQuality, levelsInClass: Int): Int = when (quality) {
    SaveQuality.GOOD -> 2 + (levelsInClass / 2)
    SaveQuality.POOR -> levelsInClass / 3
}

private val SAVE_KEY_ABILITY = mapOf(
    SavingThrow.FORTITUDE to Ability.CON,
    SavingThrow.REFLEX to Ability.DEX,
    SavingThrow.WILL to Ability.WIS,
)

private fun computeSavingThrows(
    levelsByClass: Map<ClassId, List<CharacterLevel>>,
    rules: RulesDatabase,
    abilityScores: AbilityScores,
    fractional: Boolean,
): Map<SavingThrow, Int> = SavingThrow.entries.associateWith { save ->
    val base = if (fractional) {
        val hasGoodSave = levelsByClass.any { (classId, _) ->
            rules.classes.getValue(classId).saveProgression.getValue(save) == SaveQuality.GOOD
        }
        val sixths = levelsByClass.entries.sumOf { (classId, levels) ->
            when (rules.classes.getValue(classId).saveProgression.getValue(save)) {
                SaveQuality.GOOD -> levels.size * 3
                SaveQuality.POOR -> levels.size * 2
            }
        } + if (hasGoodSave) 12 else 0
        sixths / 6
    } else {
        levelsByClass.entries.sumOf { (classId, levels) ->
            val classDef = rules.classes.getValue(classId)
            classDef.savesByLevel[levels.size]?.get(save)
                ?: saveForLevel(classDef.saveProgression.getValue(save), levels.size)
        }
    }
    base + abilityScores.modifier(SAVE_KEY_ABILITY.getValue(save))
}

/** Whether [level]'s class is [race]'s favored class - null [RaceDef.favoredClassId] means any
 * class qualifies (the Human/Half-Elf/Half-Orc pattern), otherwise only that one class does. */
fun isFavoredClass(level: CharacterLevel, race: RaceDef): Boolean =
    race.favoredClassId == null || race.favoredClassId == level.classId

private fun computeHitPoints(
    character: Character,
    rules: RulesDatabase,
    race: RaceDef,
    abilityScores: AbilityScores,
): Int {
    val conMod = abilityScores.modifier(Ability.CON)
    val rolledTotal = character.levels.sumOf { level ->
        val hitDie = rules.classes.getValue(level.classId).hitDie
        val rolled = level.hitPointsRolled ?: (hitDie / 2 + 1)
        rolled + conMod
    }
    val favoredClassHp = character.levels.count {
        it.favoredClassBonus == FavoredClassBonus.HIT_POINT && isFavoredClass(it, race)
    }
    return rolledTotal + favoredClassHp
}

private fun acSizeModifier(size: Size): Int = sizeAttackModifier(size)

private fun maneuverSizeModifier(size: Size): Int = -acSizeModifier(size)

private fun computeCombatManeuvers(
    bab: Int,
    abilityScores: AbilityScores,
    size: Size,
    cmdAbilityMod: Int = abilityScores.modifier(Ability.DEX),
    cmbAbilityMod: Int = abilityScores.modifier(Ability.STR),
): Pair<Int, Int> {
    val sizeMod = maneuverSizeModifier(size)
    val strMod = abilityScores.modifier(Ability.STR)
    val cmb = bab + cmbAbilityMod + sizeMod
    val cmd = 10 + bab + strMod + cmdAbilityMod + sizeMod
    return cmb to cmd
}

private fun computeArmorClass(
    character: Character,
    rules: RulesDatabase,
    abilityScores: AbilityScores,
    size: Size,
    encumbrance: EncumbranceResult,
    losesDexToAc: Boolean,
    defensiveAbilityMod: Int = abilityScores.modifier(Ability.DEX),
    equipmentMelded: Boolean = false,
    selectedFeatIds: Collection<String> = emptyList(),
    fighterArmorTrainingBonus: Int = 0,
): ArmorClassBreakdown {
    // Paired with its EquipmentEntry (rather than just the ItemDef) so a custom-enchanted
    // armor/shield's own enhancementBonus can be added on top of its base armorBonus - that
    // bonus belongs to this specific item, not a sheet-wide StatTarget.ARMOR_CLASS modifier.
    val equippedArmor = if (equipmentMelded) emptyList() else character.equipment
        .filter { it.equipped }
        .mapNotNull { entry ->
            val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor
            if (armor != null) entry to armor else null
        }

    val armorBonus = if (equipmentMelded) {
        0
    } else {
        character.equipment.withIndex()
            .mapNotNull { (idx, entry) ->
                if (!entry.equipped) return@mapNotNull null
                val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor ?: return@mapNotNull null
                if (armor.proficiency == ArmorProficiency.SHIELD) return@mapNotNull null
                val enh = effectiveEquipmentEnhancement(character, idx, entry.enhancementBonus)
                armor.armorBonus + enh
            }
            .sum()
    }
    val shieldBonus = if (equipmentMelded) {
        0
    } else {
        character.equipment.withIndex()
            .mapNotNull { (idx, entry) ->
                if (!entry.equipped) return@mapNotNull null
                val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor ?: return@mapNotNull null
                if (armor.proficiency != ArmorProficiency.SHIELD) return@mapNotNull null
                val enh = effectiveEquipmentEnhancement(character, idx, entry.enhancementBonus)
                armor.armorBonus + enh
            }
            .sum()
    }
    val elephantShieldFeatBonus = if (shieldBonus > 0 && rules.usesElephantInTheRoomRules()) {
        (if ("shield_focus" in selectedFeatIds) 1 else 0) +
            (if ("greater_shield_focus" in selectedFeatIds) 1 else 0)
    } else 0
    val isDualWielding = if (equipmentMelded) false else {
        val equippedHands = character.equipment.filter { it.equipped }.mapNotNull { it.handSlot }.toSet()
        HandSlot.MAIN in equippedHands && HandSlot.OFF in equippedHands
    }
    // Two-Weapon Defense survives the Elephant consolidation unchanged. Its ordinary +1 shield
    // bonus is sheet-computable whenever both weapon hands are occupied; the doubled value while
    // fighting defensively/using total defense remains tactical until those combat stances have
    // first-class state instead of being silently treated as always active.
    val twoWeaponDefenseBonus = if (isDualWielding && "two_weapon_defense" in selectedFeatIds) 1 else 0
    val armorMaxDex = equippedArmor.mapNotNull { (entry, armor) ->
        val materialMaxDex = SpecialMaterialEngine.effectiveArmorMaxDex(entry, armor)
        if (armor.proficiency == ArmorProficiency.SHIELD) materialMaxDex
        else FighterEngine.adjustedArmorMaxDex(materialMaxDex, fighterArmorTrainingBonus)
    }.minOrNull()
    val encumbranceMaxDex = maxDexBonusForEncumbrance(encumbrance.level)
    val effectiveMaxDex = listOfNotNull(armorMaxDex, encumbranceMaxDex).minOrNull()
    val cappedDexBonus = effectiveMaxDex?.let { minOf(defensiveAbilityMod, it) } ?: defensiveAbilityMod
    // A condition like Flat-Footed/Paralyzed/Stunned that "loses Dex bonus to AC" gets the exact
    // same treatment flat-footed AC always has: any positive Dex bonus is dropped, but a Dex
    // penalty still applies (minOf(_, 0), not zeroing outright).
    val dexBonus = if (losesDexToAc) minOf(cappedDexBonus, 0) else cappedDexBonus
    val sizeMod = acSizeModifier(size)

    return ArmorClassBreakdown(
        normal = 10 + armorBonus + shieldBonus + elephantShieldFeatBonus + twoWeaponDefenseBonus + dexBonus + sizeMod,
        touch = 10 + dexBonus + sizeMod,
        flatFooted = 10 + armorBonus + shieldBonus + elephantShieldFeatBonus + twoWeaponDefenseBonus + sizeMod + minOf(cappedDexBonus, 0),
    )
}

private fun computeSkills(
    character: Character,
    rules: RulesDatabase,
    abilityScores: AbilityScores,
    encumbrance: EncumbranceResult,
    modifiers: List<StatModifier>,
    selectedFeatIds: Collection<String>,
    size: Size,
    companionProgression: CompanionProgressionSummary? = null,
    fighterArmorTrainingBonus: Int = 0,
): Map<SkillId, SkillResult> {
    val skillDefinitions = allSkillDefinitions(character, rules)
    val classFeatures = computeClassFeatures(character, rules).toSet()
    val loremasterLevel = character.levels.count { it.classId == "loremaster" }
    // Hero Lab exposes this as "Lore +N". It applies to every Knowledge skill and also
    // permits untrained Knowledge checks; Grimlore already keeps every Knowledge skill
    // rollable, so the missing mechanical piece here is the level-scaled bonus.
    val loremasterLoreBonus = if ("loremaster_lore" in classFeatures) loremasterLevel / 2 else 0
    val bardLevel = character.levels.count { it.classId == "bard" }
    val jackAllClassSkills = "bard_jack_of_all_trades" in classFeatures &&
        BardPerformanceEngine.jackOfAllTradesAllSkillsAreClassSkills(bardLevel)
    val jackUntrainedSkills = "bard_jack_of_all_trades" in classFeatures &&
        BardPerformanceEngine.jackOfAllTradesUntrainedSkills(bardLevel)
    val classSkillIds = character.levels
        .groupBy { it.classId }
        .flatMap { (classId, levels) ->
            val classDef = rules.classes.getValue(classId)
            val archetypes = levels.flatMap { it.archetypeIds }.distinct().mapNotNull(rules.archetypes::get)
            val replacement = archetypes
                .filter { it.replacesClassSkillIds != null }
                .sortedBy { it.id }
                .firstOrNull()
                ?.replacesClassSkillIds
            (replacement ?: classDef.classSkills) + archetypes.flatMap { it.grantedClassSkillIds }
        }
        .toSet() + character.levels
        .flatMap { it.selections.values }
        .flatMap { it.keys }
        .flatMap { rules.selectableOptions[it]?.grantedClassSkillIds.orEmpty() } +
        character.selectedTraits.flatMap { traitId ->
            val trait = rules.traits[traitId] ?: return@flatMap emptyList()
            trait.grantedClassSkillIds + compilePassiveMechanics(trait.description, skillDefinitions.values).grantedClassSkillIds
        } +
        selectedFeatIds.flatMap { featId ->
            val feat = rules.feats[featId] ?: return@flatMap emptyList()
            feat.grantedClassSkillIds + compilePassiveMechanics(feat.benefit, skillDefinitions.values).grantedClassSkillIds
        } +
        (if (character.godlingProfile != null) setOf("perception") else emptySet()) +
        (if (character.actorRole == com.grimlore.app.model.ActorRole.ANIMAL_COMPANION) {
            ANIMAL_COMPANION_CLASS_SKILL_IDS
        } else emptySet()) +
        (if (character.actorRole == com.grimlore.app.model.ActorRole.EIDOLON) {
            EIDOLON_BASE_CLASS_SKILL_IDS +
                character.companionState?.eidolonAdditionalClassSkillIds.orEmpty() +
                if (com.grimlore.app.model.MovementMode.FLY in companionProgression?.movementSpeeds.orEmpty()) {
                    setOf("fly")
                } else emptySet()
        } else emptySet()) +
        (if (character.actorRole == com.grimlore.app.model.ActorRole.FAMILIAR) {
            FAMILIAR_CLASS_SKILL_IDS
        } else emptySet()) +
        (if (character.actorRole == com.grimlore.app.model.ActorRole.PHANTOM) {
            val focusSkills = companionProgression?.phantomEmotionalFocusKey
                ?.let { key -> com.grimlore.app.content.SpiritualistEmotionalFoci.specs.firstOrNull { it.key == key } }
                ?.skillIds
                .orEmpty()
            PHANTOM_CLASS_SKILL_IDS +
                character.companionState?.phantomAdditionalClassSkillId?.let(::setOf).orEmpty() +
                focusSkills
        } else emptySet()) +
        (if (MediumEngine.selectedSpiritKey(character) == "trickster") MediumEngine.tricksterEdgeSkillIds(character) else emptySet())

    val ranksBySkill = character.levels
        .flatMap { level ->
            level.skillRanks.entries +
                if (character.backgroundSkillsEnabled) level.backgroundSkillRanks.entries else emptySet()
        }
        .groupingBy { it.key }
        .fold(0) { acc, entry -> acc + entry.value }
        .toMutableMap()
    if (character.actorRole == com.grimlore.app.model.ActorRole.ANIMAL_COMPANION) {
        val legalSkillIds = animalCompanionLegalSkillIds(abilityScores[Ability.INT], rules)
        val rankCap = companionProgression?.hitDice ?: 0
        var ranksRemaining = companionProgression?.skillRanksAvailable ?: 0
        character.companionState?.animalCompanionSkillRanks.orEmpty()
            .toSortedMap()
            .forEach { (skillId, requestedRanks) ->
                if (skillId !in legalSkillIds || ranksRemaining <= 0) return@forEach
                val appliedRanks = requestedRanks.coerceIn(0, rankCap).coerceAtMost(ranksRemaining)
                ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + appliedRanks
                ranksRemaining -= appliedRanks
        }
    }
    if (character.actorRole == com.grimlore.app.model.ActorRole.EIDOLON) {
        val rankCap = companionProgression?.hitDice ?: 0
        var ranksRemaining = companionProgression?.skillRanksAvailable ?: 0
        character.companionState?.eidolonSkillRanks.orEmpty().toSortedMap().forEach { (skillId, requestedRanks) ->
            if (skillId !in rules.skills || ranksRemaining <= 0) return@forEach
            val appliedRanks = requestedRanks.coerceIn(0, rankCap).coerceAtMost(ranksRemaining)
            ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + appliedRanks
            ranksRemaining -= appliedRanks
        }
    }
    if (character.actorRole == com.grimlore.app.model.ActorRole.PHANTOM) {
        val rankCap = companionProgression?.hitDice ?: 0
        var ranksRemaining = companionProgression?.skillRanksAvailable ?: 0
        character.companionState?.phantomSkillRanks.orEmpty().toSortedMap().forEach { (skillId, requestedRanks) ->
            if (skillId !in rules.skills || ranksRemaining <= 0) return@forEach
            val appliedRanks = requestedRanks.coerceIn(0, rankCap).coerceAtMost(ranksRemaining)
            ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + appliedRanks
            ranksRemaining -= appliedRanks
        }
        val focusSkills = companionProgression?.phantomEmotionalFocusKey
            ?.let { key -> com.grimlore.app.content.SpiritualistEmotionalFoci.specs.firstOrNull { it.key == key } }
            ?.skillIds
            .orEmpty()
        focusSkills.forEach { skillId ->
            ranksBySkill[skillId] = maxOf(ranksBySkill.getOrDefault(skillId, 0), rankCap)
        }
    }
    if (character.actorRole == com.grimlore.app.model.ActorRole.FAMILIAR) {
        val nativeRanks = companionProgression?.nativeSkillRanks.orEmpty()
        val masterRanks = companionProgression?.inheritedMasterSkillRanks.orEmpty()
        (nativeRanks.keys + masterRanks.keys).forEach { skillId ->
            ranksBySkill[skillId] = maxOf(nativeRanks[skillId] ?: 0, masterRanks[skillId] ?: 0)
        }
    }
    loremasterInstantMasterySkill(character)?.let { skillId ->
        ranksBySkill[skillId] = ranksBySkill.getOrDefault(skillId, 0) + 4
    }
    if (MediumEngine.selectedSpiritKey(character) == "trickster") {
        val mediumLevel = MediumEngine.mediumLevel(character)
        val characterLevel = character.levels.size
        MediumEngine.tricksterEdgeSkillIds(character).forEach { skillId ->
            ranksBySkill[skillId] = (ranksBySkill.getOrDefault(skillId, 0) + mediumLevel).coerceAtMost(characterLevel)
        }
    }

    val armorCheckPenalty = character.equipment
        .filter { it.equipped }
        .mapNotNull { entry ->
            val armor = entry.itemId?.let { rules.items[it] } as? ItemDef.Armor
            if (armor != null) entry to armor else null
        }
        .sumOf { (entry, armor) ->
            val materialPenalty = SpecialMaterialEngine.effectiveArmorCheckPenalty(entry, armor)
            if (armor.proficiency == ArmorProficiency.SHIELD) materialPenalty
            else FighterEngine.adjustedArmorCheckPenalty(materialPenalty, fighterArmorTrainingBonus)
        }
    val totalCheckPenalty = armorCheckPenalty + checkPenaltyForEncumbrance(encumbrance.level)

    val customById = character.customSkills.associateBy { it.id }
    return skillDefinitions.values.associate { skillDef ->
        val ranks = ranksBySkill[skillDef.id] ?: 0
        val custom = customById[skillDef.id]
        val inheritedBaseSkillId = custom?.let(::customSkillBaseId)
        val isClassSkill = jackAllClassSkills ||
            skillDef.id in classSkillIds ||
            (skillDef.id == "craft_ritual" && "craft" in classSkillIds) ||
            (skillDef.id == "profession_sailor" && "profession" in classSkillIds) ||
            custom?.alwaysClassSkill == true ||
            custom?.category == com.grimlore.app.model.CustomSkillCategory.LORE ||
            (custom?.category == com.grimlore.app.model.CustomSkillCategory.ARTISTRY &&
                ("craft" in classSkillIds || "perform" in classSkillIds)) ||
            (inheritedBaseSkillId != null && inheritedBaseSkillId in classSkillIds)
        val classSkillBonus = if (isClassSkill && ranks > 0) 3 else 0
        val checkPenalty = if (skillDef.armorCheckPenalty) totalCheckPenalty else 0
        val skillBonus = stackModifiers(modifiers.filter {
            it.target == StatTarget.ALL_SKILLS ||
                (it.target == StatTarget.SKILL &&
                    (it.skillId == skillDef.id || it.skillId == inheritedBaseSkillId))
        })
        val sizeBonus = when (skillDef.id) {
            "stealth" -> (Size.MEDIUM.ordinal - size.ordinal) * 4
            "fly" -> (Size.MEDIUM.ordinal - size.ordinal) * 2
            else -> 0
        }
        val loreBonus = if (skillDef.id.startsWith("knowledge_")) loremasterLoreBonus else 0
        val total = ranks + abilityScores.modifier(skillDef.keyAbility) + classSkillBonus +
            checkPenalty + skillBonus + sizeBonus + loreBonus
        val bardicKnowledgeUntrained = "bard_bardic_knowledge" in classFeatures &&
            skillDef.id.startsWith("knowledge_")
        val rebirthKnowledgeUntrained = PsychicEngine.canUseKnowledgeUntrained(character) &&
            skillDef.id.startsWith("knowledge_")
        val trainedOnly = skillDef.trainedOnly && !jackUntrainedSkills && !bardicKnowledgeUntrained &&
            !rebirthKnowledgeUntrained &&
            !(custom?.category == com.grimlore.app.model.CustomSkillCategory.LORE)
        skillDef.id to SkillResult(ranks, total, isClassSkill, trainedOnly = trainedOnly)
    }
}

private fun computeAvailableEffectIds(
    character: Character,
    featIds: Collection<String>,
    rules: RulesDatabase,
): Set<String> {
    val spellIds = character.levels.flatMap { it.spellsSelected } + computeDomainSpells(character, rules) +
        computeOracleMysterySpells(character, rules) + computeWitchPatronSpells(character, rules)
    val spellEffects = spellIds.flatMap { spellId ->
        rules.spells[spellId]?.effectIds.orEmpty() + if (spellId in rules.effects) setOf(spellId) else emptySet()
    }
    val featEffects = featIds.flatMap { rules.feats[it]?.grantedEffectIds.orEmpty() }
    val traitEffects = character.selectedTraits.flatMap { rules.traits[it]?.grantedEffectIds.orEmpty() }
    val classFeatureEffects = computeClassFeatures(character, rules).flatMap { featureId ->
        rules.classFeatures[featureId]?.grantedEffectIds.orEmpty()
    }
    val archetypeEffects = selectedArchetypes(character, rules).flatMap { (classLevel, archetype) ->
        archetype.grantedEffectIdsByLevel.filterKeys { it <= classLevel }.values.flatten()
    } + DeclarativeArchetypeEngine.grantedEffectIds(character, rules)
    val equipmentEffects = character.equipment.filter { it.equipped }.flatMap { entry ->
        entry.magicItemId?.let { rules.magicItems[it]?.grantedEffectIds }.orEmpty() +
            ((entry.itemId?.let { rules.items[it] } as? ItemDef.Gear)?.grantedEffectIds.orEmpty())
    }
    return (spellEffects + featEffects + traitEffects + classFeatureEffects + archetypeEffects + equipmentEffects)
        .filter { it in rules.effects }
        .toSet()
}

/**
 * An archetype choice applies to the whole class, chosen once (when a character first takes a
 * level in that class) rather than re-pickable per level - so only the earliest-taken
 * [CharacterLevel] of each class is consulted here, not a union across every level. This also
 * means clearing the picker back to "None" on that first level actually removes the archetype's
 * effect, instead of it lingering because some later level still carried the id.
 */
private fun computeClassFeatures(character: Character, rules: RulesDatabase): List<FeatureId> =
    character.levels.groupBy { it.classId }.flatMap { (classId, levels) ->
        val classDef = rules.classes.getValue(classId)
        val archetypes = levels.minBy { it.level }.archetypeIds.map { rules.archetypes.getValue(it) }

        val removedEverywhere = archetypes.flatMap { it.removesFeaturesEverywhere }.toSet()
        val removedAtLevel = archetypes
            .flatMap { it.removesFeaturesAtLevel.entries }
            .groupingBy { it.key }
            .aggregate { _, acc: Set<FeatureId>?, entry, _ -> (acc ?: emptySet()) + entry.value }

        val added = archetypes.flatMap { archetype ->
            archetype.addsFeaturesByLevel
                .filterKeys { it <= levels.size }
                .values
                .flatten()
        }
        val standard = classDef.classFeaturesByLevel
            .filterKeys { it <= levels.size }
            .flatMap { (level, features) ->
                val removedHere = removedAtLevel[level].orEmpty()
                features.filterNot { it in removedEverywhere || it in removedHere }
            }
        val bloodlinePowers = if (classId == "bloodrager") {
            bloodragerBloodlinePowerFeatures(character, levels.size)
                .filterNot { it in removedEverywhere }
        } else {
            emptyList()
        }
        val disciplinePowers = if (classId == "psychic") {
            // Formless / dream disciple remove discipline powers via removesFeaturesEverywhere.
            if ("psychic_discipline_power" in removedEverywhere ||
                "psychic_psychic_discipline" in removedEverywhere
            ) {
                emptyList()
            } else {
                PsychicEngine.injectedPowerFeatureIds(character)
                    .filterNot { it in removedEverywhere }
            }
        } else {
            emptyList()
        }
        val phantomFocusPowers = if (classId == "spiritualist") {
            if ("spiritualist_phantom" in removedEverywhere ||
                SpiritualistArchetypeEngine.replacesPhantom(character)
            ) {
                emptyList()
            } else {
                SpiritualistEngine.injectedPowerFeatureIds(character)
                    .filterNot { it in removedEverywhere }
            }
        } else {
            emptyList()
        }
        standard + added + bloodlinePowers + disciplinePowers + phantomFocusPowers
    }

// (bloodline power injection continues below)

/**
 * Inject selected bloodline power feature ids by bloodrager level.
 * Primalist: levels where two rage powers were chosen instead suppress that tier's power.
 * Crossblooded: both 1st-level powers; later tiers pick primary or secondary bloodline.
 */
private fun bloodragerBloodlinePowerFeatures(character: Character, bloodragerLevel: Int): List<FeatureId> {
    val suppressed = BloodragerArchetypeEngine.primalistSuppressedPowerLevels(character)
    val primary = BloodragerBloodlineEngine.selectedBloodlineKey(character) ?: return emptyList()
    val secondary = BloodragerBloodlineEngine.selectedSecondaryBloodlineKey(character)
    val crossblooded = BloodragerArchetypeEngine.has(character, BloodragerArchetypeEngine.CROSSBLOODED_ID)

    if (!crossblooded || secondary == null) {
        return BloodragerBloodlines.powerIdsFor(primary, bloodragerLevel)
            .filter { id ->
                val powerLevel = BloodragerBloodlines.powerLevelFromFeatureId(id) ?: return@filter true
                powerLevel !in suppressed
            }
    }

    // Crossblooded: both 1st-level powers, then one power per later tier.
    return buildList {
        BloodragerBloodlines.POWER_LEVELS.filter { it <= bloodragerLevel }.forEach { tier ->
            if (tier in suppressed) return@forEach
            if (tier == 1) {
                addAll(BloodragerBloodlines.powerIdsFor(primary, 1))
                addAll(BloodragerBloodlines.powerIdsFor(secondary, 1))
            } else {
                val chosen = BloodragerArchetypeEngine.crossbloodedPowerBloodlineAt(character, tier)
                    ?: primary
                val key = if (chosen == secondary) secondary else primary
                addAll(
                    BloodragerBloodlines.specs.firstOrNull { it.key == key }?.powers
                        ?.filter { it.level == tier }
                        ?.map { BloodragerBloodlines.powerFeatureId(key, it.key) }
                        .orEmpty(),
                )
            }
        }
    }.distinct()
}

/**
 * Bloodrage ability bonuses (+4/+6/+8 Str/Con, +2/+3/+4 Will, −2 AC) while raging, plus
 * in-depth bloodline mechanics (always for capstones; raging powers only while bloodrage is on).
 */
private fun resolveBloodragerModifiers(
    character: Character,
    rules: RulesDatabase,
    bloodrageActive: Boolean,
): List<StatModifier> = buildList {
    val bloodragerLevel = character.levels.count { it.classId == "bloodrager" }
    if (bloodragerLevel <= 0) return@buildList
    val features = computeClassFeatures(character, rules).toSet()

    val bloodlineKey = BloodragerBloodlineEngine.selectedBloodlineKey(character)
    val bloodragerLvl = BloodragerBloodlineEngine.bloodragerLevel(character)

    if (bloodrageActive) {
        var abilityBonus = when {
            "bloodrager_mighty_bloodrage" in features -> 8
            "bloodrager_greater_bloodrage" in features -> 6
            else -> 4
        }
        val willBonus = when {
            "bloodrager_mighty_bloodrage" in features -> 4
            "bloodrager_greater_bloodrage" in features -> 3
            else -> 2
        }
        // Abyssal Bloodrage: increases the bloodrage Str morale bonus (not a second stacking morale).
        var acPenalty = -2
        if (bloodlineKey == "abyssal" && bloodragerLvl >= 12) {
            abilityBonus += when {
                bloodragerLvl >= 20 -> 6
                bloodragerLvl >= 16 -> 4
                else -> 2
            }
            acPenalty = -4
        }
        val urban = "bloodrager_urban_bloodrager_controlled_bloodrage" in features ||
            BloodragerArchetypeEngine.has(character, BloodragerArchetypeEngine.URBAN_ID)
        // Urban Controlled Bloodrage: +4/+6/+8 morale split among Str/Dex/Con in steps of 2;
        // no Will bonus, no AC penalty. Default sheet apply: full bonus to Strength.
        if (urban) {
            acPenalty = 0
            val urbanBonus = abilityBonus // already 4/6/8 from greater/mighty
            val allocation = BloodragerArchetypeEngine.urbanControlledAllocation(character, urbanBonus)
            allocation.forEach { (ability, bonus) ->
                if (bonus != 0) {
                    val target = when (ability) {
                        Ability.STR -> StatTarget.ABILITY_STR
                        Ability.DEX -> StatTarget.ABILITY_DEX
                        Ability.CON -> StatTarget.ABILITY_CON
                        else -> StatTarget.ABILITY_STR
                    }
                    add(StatModifier(target, bonus, bonusType = BonusType.MORALE))
                }
            }
            // No Will from controlled bloodrage (crossblooded Will also 0 while urban)
        } else {
            // Abyssal only increases Strength, not Constitution.
            val conBonus = when {
                "bloodrager_mighty_bloodrage" in features -> 8
                "bloodrager_greater_bloodrage" in features -> 6
                else -> 4
            }
            val crossWill = BloodragerArchetypeEngine.crossbloodedBloodrageWillBonus(character, features)
            val finalWill = crossWill ?: willBonus

            add(StatModifier(StatTarget.ABILITY_STR, abilityBonus, bonusType = BonusType.MORALE))
            add(StatModifier(StatTarget.ABILITY_CON, conBonus, bonusType = BonusType.MORALE))
            if (finalWill != 0) {
                add(StatModifier(StatTarget.SAVE_WILL, finalWill, bonusType = BonusType.MORALE))
            }
            if (acPenalty != 0) {
                add(StatModifier(StatTarget.ARMOR_CLASS, acPenalty))
                add(StatModifier(StatTarget.TOUCH_ARMOR_CLASS, acPenalty))
                add(StatModifier(StatTarget.FLAT_FOOTED_ARMOR_CLASS, acPenalty))
            }
        }
        if ("bloodrager_indomitable_will" in features) {
            add(
                StatModifier(
                    StatTarget.SAVE_WILL, 4, bonusType = BonusType.UNTYPED,
                    condition = ModifierCondition.AGAINST_SPELL_OR_SUPERNATURAL,
                ),
            )
        }
    }

    // Full bloodline matrix: resistances, DR, nat armor, haste, luck, claws, capstones, …
    addAll(BloodragerBloodlineEngine.resolveModifiers(character, features, bloodrageActive))
    // Archetype matrix: steelblood, spelleater, untouchable, conduit, rageshaper, …
    addAll(BloodragerArchetypeEngine.resolveModifiers(character, features, bloodrageActive))
}

/**
 * Psychic discipline powers, self-perfection Wis AC, and archetype modifiers.
 * Self-Perfection AC uses the character's final Wis modifier (after other modifiers), so it is
 * computed from base ability + already-applied ability mods when available on the sheet path.
 * Here we use raw base Wis from the character for a conservative always-on bonus; the sheet
 * re-applies via ability scores after ability mods land.
 */
private fun resolvePsychicModifiers(
    character: Character,
    rules: RulesDatabase,
): List<StatModifier> = buildList {
    val psychicLevel = character.levels.count { it.classId == "psychic" }
    if (psychicLevel <= 0) return@buildList
    val features = computeClassFeatures(character, rules).toSet()
    addAll(PsychicEngine.resolveModifiers(character, features, rules))
    // Self-Perfection: Wis to AC while unarmored (sheet approximation always-on).
    val wisMod = character.baseAbilityScores.modifier(Ability.WIS)
    addAll(PsychicEngine.selfPerfectionAcBonus(character, wisMod))
    addAll(PsychicArchetypeEngine.resolveModifiers(character, features))
}

/** Spiritualist shared consciousness, interference, focus, and archetype modifiers. */
private fun resolveSpiritualistModifiers(
    character: Character,
    rules: RulesDatabase,
    phantomForm: com.grimlore.app.model.PhantomManifestationForm?,
): List<StatModifier> = buildList {
    val level = character.levels.count { it.classId == "spiritualist" }
    if (level <= 0) return@buildList
    val features = computeClassFeatures(character, rules).toSet()
    addAll(SpiritualistEngine.resolveModifiers(character, features, phantomForm))
    addAll(SpiritualistArchetypeEngine.resolveModifiers(character, features))
}

/** Kineticist / Medium / Mesmerist / Occultist mechanical modifiers. */
private fun resolveOccultClassModifiers(
    character: Character,
    rules: RulesDatabase,
): List<StatModifier> = buildList {
    val features = computeClassFeatures(character, rules).toSet()
    if (character.levels.any { it.classId == "kineticist" }) {
        addAll(KineticistEngine.resolveModifiers(character, features, character.baseAbilityScores.modifier(Ability.CON)))
    }
    if (character.levels.any { it.classId == "medium" }) {
        addAll(MediumEngine.resolveModifiers(character, features, rules))
    }
    if (character.levels.any { it.classId == "mesmerist" }) {
        addAll(MesmeristEngine.resolveModifiers(character, features))
    }
    if (character.levels.any { it.classId == "occultist" }) {
        addAll(OccultistEngine.resolveModifiers(character, features, rules))
    }
}

/** Investigator trapfinding (Disable Device) and poison resistance (conditional saves). */
private fun resolveInvestigatorModifiers(
    character: Character,
    rules: RulesDatabase,
): List<StatModifier> {
    if (character.levels.none { it.classId == "investigator" }) return emptyList()
    val features = computeClassFeatures(character, rules).toSet()
    return InvestigatorEngine.resolveModifiers(character, features)
}

/**
 * Inquisitor Stern Gaze, Cunning Initiative, and preferred-judgment sheet modifiers.
 * Preferred judgment is a stored default for sheet tracking (combat re-declare is free).
 */
private fun resolveInquisitorModifiers(
    character: Character,
    rules: RulesDatabase,
): List<StatModifier> {
    if (character.levels.none { it.classId == "inquisitor" }) return emptyList()
    val features = computeClassFeatures(character, rules).toSet()
    val wisMod = character.baseAbilityScores.modifier(Ability.WIS)
    return InquisitorEngine.resolveModifiers(character, features, wisMod)
}

/** Cavalier Expert Trainer and Banner always-on modifiers. */
private fun resolveCavalierModifiers(
    character: Character,
    rules: RulesDatabase,
): List<StatModifier> {
    if (character.levels.none { it.classId == "cavalier" }) return emptyList()
    val features = computeClassFeatures(character, rules).toSet()
    return CavalierEngine.resolveModifiers(character, features)
}

/** Core sorcerer bloodline always-on powers (resistances, nat armor, Fated luck, etc.). */
private fun resolveSorcererModifiers(character: Character, rules: RulesDatabase): List<StatModifier> {
    val hasSorcererPowers = character.levels.any { it.classId == "sorcerer" } &&
        "sorcerer_bloodline_power" in computeClassFeatures(character, rules)
    val hasDragonDisciple = DragonDiscipleEngine.level(character) > 0
    if (!hasSorcererPowers && !hasDragonDisciple) return emptyList()
    return SorcererBloodlineEngine.resolveModifiers(character)
}

/** Preferred/active bardic performance type key (inspire_courage, fascinate, …). */
private fun selectedBardActivePerformance(character: Character): String? =
    character.levels
        .flatMap { it.selections[BardPerformances.PERFORMANCE_SELECTION].orEmpty().keys }
        .firstOrNull()
        ?.removePrefix("bard_performance_")
        ?.takeIf { it.isNotEmpty() }

/**
 * Bardic Knowledge (always on) + Inspire Courage while performance is **maintained**
 * ([Character.bardPerformanceActive]) and preferred type is inspire_courage.
 */
private fun resolveBardModifiers(character: Character, rules: RulesDatabase): List<StatModifier> {
    val level = BardPerformanceEngine.bardLevel(character)
    if (level <= 0) return emptyList()
    val features = computeClassFeatures(character, rules).toSet()
    return buildList {
        if ("bard_bardic_knowledge" in features) {
            val knowledgeIds = rules.skills.keys.filter { it.startsWith("knowledge_") }.sorted()
            addAll(BardPerformanceEngine.bardicKnowledgeModifiers(level, knowledgeIds))
        }
        if ("bard_well_versed" in features) {
            addAll(BardPerformanceEngine.wellVersedModifiers(level))
        }
        if (character.bardPerformanceActive &&
            ("bard_bardic_performance" in features || "bard_inspire_courage" in features)
        ) {
            addAll(
                BardPerformanceEngine.activePerformanceModifiers(
                    level,
                    selectedBardActivePerformance(character),
                ),
            )
        }
    }
}

/** Abjuration Resistance energy type key (acid/cold/…), preferred while preparing spells. */
private fun selectedWizardResistanceEnergy(character: Character): String? =
    character.levels
        .flatMap { it.selections[WizardArcaneSchools.RESISTANCE_ENERGY_SELECTION].orEmpty().keys }
        .firstOrNull()
        ?.removePrefix("wizard_abjuration_resistance_")
        ?.takeIf { it.isNotEmpty() }

/** Transmutation Physical Enhancement ability picks (up to two at 20th). */
private fun selectedWizardPhysicalAbilities(character: Character): List<Ability> =
    character.levels
        .flatMap { it.selections[WizardArcaneSchools.PHYSICAL_ABILITY_SELECTION].orEmpty().keys }
        .mapNotNull { optionId ->
            when (optionId.removePrefix("wizard_transmutation_physical_")) {
                "str" -> Ability.STR
                "dex" -> Ability.DEX
                "con" -> Ability.CON
                else -> null
            }
        }
        .distinct()

private fun protectiveWardActive(character: Character): Boolean =
    character.activeEffects.any {
        it.active && it.effectId == WizardArcaneSchools.PROTECTIVE_WARD_EFFECT_ID
    }

/**
 * Always-on specialist school passives (Resistance / Forewarned / Enchanting Smile /
 * Physical Enhancement) plus Protective Ward while its effect toggle is active.
 */
private fun resolveWizardSchoolModifiers(character: Character, rules: RulesDatabase): List<StatModifier> {
    val level = WizardArcaneSchoolEngine.wizardLevel(character)
    if (level <= 0 || "wizard_arcane_school" !in computeClassFeatures(character, rules)) return emptyList()
    val school = character.wizardSpecialistSchool()
    return buildList {
        addAll(
            WizardArcaneSchoolEngine.schoolPassiveModifiers(
                school = school,
                level = level,
                resistanceEnergyType = selectedWizardResistanceEnergy(character),
                physicalAbilities = selectedWizardPhysicalAbilities(character),
            ),
        )
        if (school == SpellSchool.ABJURATION && protectiveWardActive(character)) {
            addAll(WizardArcaneSchoolEngine.protectiveWardModifiers(level))
        }
    }
}

/** Nature Sense and Resist Nature's Lure typed modifiers. */
private fun resolveDruidModifiers(character: Character, rules: RulesDatabase): List<StatModifier> {
    val level = WildShapeEngine.druidLevel(character)
    if (level <= 0) return emptyList()
    val features = computeClassFeatures(character, rules).toSet()
    return buildList {
        if ("druid_nature_sense" in features) {
            addAll(WildShapeEngine.natureSenseModifiers(level))
        }
        if ("druid_resist_natures_lure" in features) {
            addAll(WildShapeEngine.resistNaturesLureModifiers(level))
        }
    }
}

/** Core Monk conditional-save bonus; armor/load-sensitive AC and speed are resolved later. */
private fun resolveMonkModifiers(character: Character): List<StatModifier> =
    MonkEngine.stillMindModifiers(MonkEngine.monkLevel(character))

/** Paladin Aura of Righteousness / Holy Champion damage reduction. */
private fun resolvePaladinModifiers(character: Character): List<StatModifier> =
    PaladinEngine.damageReductionModifiers(PaladinEngine.paladinLevel(character))

private fun resolveFighterAdvancedTrainingModifiers(
    character: Character,
    rules: RulesDatabase,
    selectedOptionIds: Set<String>,
): List<StatModifier> = FighterAdvancedTrainingEngine.modifiers(
    character,
    rules,
    selectedOptionIds,
    computeClassFeatures(character, rules),
    computeFighterWeaponTrainingBonuses(character, rules).values.maxOrNull() ?: 0,
)

/** Rogue Trapfinding and Trap Sense are exposed through the player-toggleable trap context. */
private fun resolveRogueModifiers(character: Character, rules: RulesDatabase): List<StatModifier> =
    RogueEngine.modifiers(
        computeClassFeatures(character, rules),
        character.levels.count { it.classId == "rogue" },
        character.levels.count { it.classId == UnchainedClasses.ROGUE_ID },
    )

/**
 * Ranger Track, Favored Terrain, and the designated-quarry attack context.
 */
private fun resolveRangerModifiers(character: Character, rules: RulesDatabase): List<StatModifier> {
    val level = character.levels.count { it.classId == "ranger" }
    if (level <= 0) return emptyList()
    val features = computeClassFeatures(character, rules)
    return RangerEngine.trackModifiers(level, features) +
        RangerEngine.favoredTerrainModifiers(character, features) +
        RangerEngine.quarryModifiers(features)
}

/** Always-on hybrid defences that do not depend on equipment or encumbrance. */
private fun resolveHybridL3Modifiers(
    character: Character,
    rules: RulesDatabase,
): List<StatModifier> {
    val features = computeClassFeatures(character, rules).toSet()
    return buildList {
        if (character.levels.any { it.classId == "brawler" }) {
            addAll(BrawlerEngine.maneuverTrainingModifiers(character, features))
        }
        if (character.levels.any { it.classId == "skald" }) {
            addAll(SkaldEngine.resolveModifiers(character, features))
        }
    }
}

/**
 * Two archetypes for the same class can be taken together only if neither's replacements step on
 * the other's - i.e. Pathfinder's "as long as they don't replace the same class features" rule.
 * Compares both the set of base features each archetype swaps out and the set of new feature ids
 * each one grants, since two archetypes coincidentally adding the same feature id would otherwise
 * silently collide too.
 */
fun archetypesConflict(a: ArchetypeDef, b: ArchetypeDef): Boolean {
    val removedByA = a.removesFeaturesEverywhere + a.removesFeaturesAtLevel.values.flatten()
    val removedByB = b.removesFeaturesEverywhere + b.removesFeaturesAtLevel.values.flatten()
    if (removedByA.any { it in removedByB }) return true
    val addedByA = a.addsFeaturesByLevel.values.flatten().toSet()
    val addedByB = b.addsFeaturesByLevel.values.flatten().toSet()
    return addedByA.any { it in addedByB }
}

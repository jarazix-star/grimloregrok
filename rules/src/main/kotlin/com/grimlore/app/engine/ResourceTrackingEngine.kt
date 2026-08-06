package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterSheet
import com.grimlore.app.model.ResourceRecovery
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.TrackedResourceState
import com.grimlore.app.content.WIZARD_BONDED_OBJECT_OPTION_ID
import com.grimlore.app.content.CoreRagePowers
import com.grimlore.app.content.UnchainedClasses
import com.grimlore.app.content.selectedCoreRagePowerCounts
// BloodragerBloodlineEngine is in the same package

enum class TrackedResourceKind { CLASS_POOL, SPELL_SLOT, CHARGE, CUSTOM }

data class TrackedResourceDefinition(
    val id: String,
    val name: String,
    val maximum: Int,
    val restoredTo: Int = maximum,
    val recovery: ResourceRecovery,
    val recoveryText: String,
    val source: String,
    val kind: TrackedResourceKind = TrackedResourceKind.CLASS_POOL,
)

data class TrackedResource(
    val definition: TrackedResourceDefinition,
    val current: Int,
)

private fun Character.classLevel(classId: String): Int = levels.count { it.classId == classId }

private fun CharacterSheet.modifier(ability: Ability): Int = Math.floorDiv(abilityScores[ability] - 10, 2)

/**
 * Formula-backed pools whose limits are uniform in the Pathfinder class rules. Feature checks
 * happen against the final computed sheet so an archetype that replaces a pool does not receive it.
 * Ability-specific domain powers, hexes, discoveries, and revelations deliberately remain custom
 * trackers unless their imported rules are promoted to a typed resource rule.
 */
fun computeTrackedResourceDefinitions(
    character: Character,
    sheet: CharacterSheet,
    rules: RulesDatabase? = null,
): List<TrackedResourceDefinition> = buildList {
    val features = sheet.classFeatures.toSet()
    fun addPool(
        id: String,
        name: String,
        maximum: Int,
        recoveryText: String,
        restoredTo: Int = maximum,
        recovery: ResourceRecovery = ResourceRecovery.DAILY_PREPARATION,
        source: String,
    ) {
        if (maximum > 0) add(
            TrackedResourceDefinition(
                id = id,
                name = name,
                maximum = maximum,
                restoredTo = restoredTo.coerceIn(0, maximum),
                recovery = recovery,
                recoveryText = recoveryText,
                source = source,
            ),
        )
    }

    if (sheet.mythicPowerPointsMax > 0) addPool(
        "mythic_power", "Mythic Power", sheet.mythicPowerPointsMax,
        "Restores to full each day after 8 hours of rest.", source = "Mythic tier",
    )
    // P3: per-bond (or Resonant shared) legendary power pools.
    for ((id, name, maximum) in legendaryPowerPoolDefinitions(character)) {
        addPool(
            id, name, maximum,
            "Restores to full each day after 8 hours of rest. Spent by that legendary item's " +
                "abilities and Legendary Surge while worn/wielded.",
            source = "Legendary item",
        )
    }
    if (("monk_ki_pool" in features || "monk_unchained_ki_pool" in features) && sheet.monkKiPool > 0) addPool(
        "monk_ki", "Ki", sheet.monkKiPool,
        "Restores after 8 hours of rest or meditation.", recovery = ResourceRecovery.NIGHT_REST,
        source = if ("monk_unchained_ki_pool" in features) "Monk (Unchained) ki pool" else "Monk ki pool",
    )
    if ("paladin_smite_evil" in features && sheet.paladinSmiteEvilUsesPerDay > 0) addPool(
        "paladin_smite_evil", "Smite Evil", sheet.paladinSmiteEvilUsesPerDay,
        "Restores with daily preparation after rest.", source = "Paladin smite evil",
    )
    if ("paladin_lay_on_hands" in features && sheet.paladinLayOnHandsUsesPerDay > 0) addPool(
        "paladin_lay_on_hands", "Lay on Hands", sheet.paladinLayOnHandsUsesPerDay,
        "Restores with daily preparation after rest. Channel Positive Energy consumes 2 uses.",
        source = "Paladin lay on hands",
    )
    if ("paladin_divine_bond" in features && sheet.paladinDivineBondUsesPerDay > 0) addPool(
        "paladin_divine_bond", "Divine Bond", sheet.paladinDivineBondUsesPerDay,
        "Restores with daily preparation after rest.", source = "Paladin divine bond",
    )
    if ("monk_stunning_fist" in features && sheet.monkStunningFistUsesPerDay > 0) addPool(
        "monk_stunning_fist", "Stunning Fist", sheet.monkStunningFistUsesPerDay,
        "Restores with daily preparation after rest.", source = "Monk stunning fist",
    )
    if (sheet.monkQuiveringPalmDc != null) addPool(
        "monk_quivering_palm", "Quivering Palm", 1,
        "Restores manually after the weekly limit resets.", recovery = ResourceRecovery.MANUAL,
        source = "Monk quivering palm",
    )
    if ("loremaster_true_lore" in features) addPool(
        "loremaster_true_lore", "True Lore", 1,
        "Restores with daily preparation after rest.", source = "Loremaster true lore",
    )
    if ((sheet.companionProgression?.scryUsesPerDay ?: 0) > 0) addPool(
        "familiar_scry", "Scry on Familiar", sheet.companionProgression!!.scryUsesPerDay,
        "Restores with daily preparation after rest. The master scries on this familiar as the scrying spell.",
        source = "Familiar progression",
    )
    if (
        "wizard_arcane_bond" in features &&
        character.wizardArcaneBondOptionId() == WIZARD_BONDED_OBJECT_OPTION_ID
    ) addPool(
        "wizard_bonded_object", "Bonded Object Spell", 1,
        "Restores when the wizard prepares spells after rest. Casts one spell from the spellbook without preparing it.",
        source = "Wizard arcane bond",
    )
    if (
        com.grimlore.app.content.SorcererBloodlines.hasArcaneBloodline(character) &&
        character.sorcererArcaneBondOptionId() == WIZARD_BONDED_OBJECT_OPTION_ID
    ) addPool(
        "sorcerer_bonded_object", "Bonded Object Spell", 1,
        "Restores after 8 hours of rest. Casts one sorcerer spell known without expending a spell slot.",
        source = "Sorcerer Arcane bloodline",
    )
    if ("powerful_stride" in sheet.feats) addPool(
        "elephant_powerful_stride", "Powerful Stride", 1,
        "Restores with daily preparation after rest.", source = "Powerful Stride feat",
    )
    if ("parting_shot" in sheet.feats) addPool(
        "elephant_parting_shot", "Parting Shot", 1,
        "Restores at the start of a new encounter.", recovery = ResourceRecovery.MANUAL,
        source = "Parting Shot feat",
    )

    if (rules != null) {
        character.equipment.filter { it.equipped }.forEachIndexed { index, entry ->
            val item = entry.magicItemId?.let { rules.magicItems[it] } ?: return@forEachIndexed
            item.trackedResources.forEach { resource ->
                addPool(
                    id = "item:$index:${resource.id}",
                    name = resource.name,
                    maximum = resource.maximum,
                    recoveryText = resource.recoveryText,
                    source = item.name,
                )
            }
        }
    }

    val barbarian = character.classLevel("barbarian")
    val unchainedBarbarian = character.classLevel(UnchainedClasses.BARBARIAN_ID)
    val extraRagePicks = character.levels.sumOf { level ->
        level.featChoices.count { it.featId == "extra_rage" }
    }
    val mythicExtraRage = character.mythicTiers.any {
        it.mythicFeatChoice in setOf("mythic_hh_feat_extra_rage", "mythic_rgg_feat_extra_rage")
    }
    if (barbarian > 0 && "barbarian_rage" in features) addPool(
        "barbarian_rage", "Rage",
        (4 + sheet.modifier(Ability.CON) + 2 * (barbarian - 1) + 6 * extraRagePicks +
            if (mythicExtraRage) 8 else 0).coerceAtLeast(1),
        if (mythicExtraRage) {
            "Rounds restore after 8 hours of rest. Mythic Extra Rage can spend 1 mythic power as a swift action to regain 2 spent rounds."
        } else {
            "Rounds restore after 8 hours of rest."
        }, recovery = ResourceRecovery.NIGHT_REST,
        source = "Barbarian rage",
    )
    if (unchainedBarbarian > 0 && "barbarian_unchained_rage" in features) addPool(
        "barbarian_unchained_rage", "Rage (Unchained)",
        (4 + sheet.modifier(Ability.CON) + 2 * (unchainedBarbarian - 1) + 6 * extraRagePicks +
            if (mythicExtraRage) 8 else 0).coerceAtLeast(1),
        "Rounds restore after 8 hours of rest. Static attack/damage/Will bonuses and temp HP while raging " +
            "(toggle unchained_rage). Temp HP = 2/3/4 × HD at base/Greater/Mighty.",
        recovery = ResourceRecovery.NIGHT_REST,
        source = "Barbarian (Unchained) rage",
    )
    val selectedRagePowers = selectedCoreRagePowerCounts(character).keys
    CoreRagePowers.oncePerRage.filter { it in selectedRagePowers }.forEach { powerId ->
        val name = rules?.selectableOptions?.get(powerId)?.name
            ?: CoreRagePowers.all.first { it.id == powerId }.name
        addPool(
            "rage_power:$powerId", name, 1,
            "Restores when a new rage begins.", recovery = ResourceRecovery.MANUAL,
            source = "Core rage power",
        )
    }
    if (CoreRagePowers.RENEWED_VIGOR in selectedRagePowers) addPool(
        "rage_power:${CoreRagePowers.RENEWED_VIGOR}", "Renewed Vigor", 1,
        "Restores after 24 hours.", recovery = ResourceRecovery.DAILY_PREPARATION,
        source = "Core rage power",
    )
    val bloodrager = character.classLevel("bloodrager")
    if (bloodrager > 0 && "bloodrager_bloodrage" in features) addPool(
        "bloodrager_bloodrage", "Bloodrage", (4 + sheet.modifier(Ability.CON) + 2 * (bloodrager - 1)).coerceAtLeast(1),
        "Rounds restore after 8 hours of rest.", recovery = ResourceRecovery.NIGHT_REST,
        source = "Bloodrager bloodrage",
    )
    if (bloodrager > 0 && "bloodrager_greater_bloodrage" in features) {
        val empowered = character.levels.any { level ->
            level.selections[com.grimlore.app.content.BloodragerClass.EMPOWERED_BLOODRAGE_SELECTION]
                .orEmpty()
                .containsKey(com.grimlore.app.content.BloodragerClass.EMPOWERED_BLOODRAGE_OPTION)
        }
        val maxSpells = if (empowered) 2 else 1
        val levelCap = if ("bloodrager_mighty_bloodrage" in features) {
            "any level you can cast"
        } else {
            "2nd or lower"
        }
        addPool(
            "bloodrager_rage_free_spell",
            if (maxSpells == 2) "Empowered Bloodrage Spells" else "Greater Bloodrage Spell",
            maxSpells,
            "When entering bloodrage: apply up to $maxSpells personal/touch bloodrager spell(s) ($levelCap) " +
                "to yourself for the rage duration, consuming slot(s). Manual track.",
            recovery = ResourceRecovery.MANUAL,
            source = "Greater/Empowered bloodrage",
        )
    }
    if (bloodrager > 0) {
        BloodragerBloodlineEngine.resourcePools(
            character,
            sheet.modifier(Ability.CON),
            features,
        ).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
        BloodragerArchetypeEngine.resourcePools(character, features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val psychic = character.classLevel("psychic")
    if (psychic > 0) {
        val skipPhrenic = PsychicArchetypeEngine.replacesPhrenicPool(character)
        PsychicEngine.resourcePools(
            character,
            { ability -> sheet.modifier(ability) },
            features,
            skipPhrenicPool = skipPhrenic,
        ).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
        PsychicArchetypeEngine.resourcePools(
            character,
            { ability -> sheet.modifier(ability) },
            features,
        ).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val spiritualist = character.classLevel("spiritualist")
    if (spiritualist > 0) {
        SpiritualistEngine.resourcePools(character, features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
        SpiritualistArchetypeEngine.resourcePools(
            character,
            features,
            chaMod = sheet.modifier(Ability.CHA),
        ).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val kineticist = character.classLevel("kineticist")
    if (kineticist > 0) {
        KineticistEngine.resourcePools(character, sheet.modifier(Ability.CON), features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val medium = character.classLevel("medium")
    if (medium > 0) {
        MediumEngine.resourcePools(character, sheet.modifier(Ability.CHA), features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, restoredTo = pool.restoredTo,
                recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val mesmerist = character.classLevel("mesmerist")
    if (mesmerist > 0) {
        MesmeristEngine.resourcePools(character, sheet.modifier(Ability.CHA), features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val occultist = character.classLevel("occultist")
    if (occultist > 0) {
        OccultistEngine.resourcePools(character, sheet.modifier(Ability.INT), features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, restoredTo = pool.restoredTo,
                recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val bard = character.classLevel("bard")
    if (bard > 0 && "bard_bardic_performance" in features) {
        val rounds = BardPerformanceEngine.roundsPerDay(bard, sheet.modifier(Ability.CHA))
        if (rounds > 0) {
            addPool(
                "bard_performance",
                "Bardic Performance",
                rounds,
                "Rounds restore with daily preparation after rest. " +
                    "Start: ${BardPerformanceEngine.performanceStartAction(bard)} action.",
                source = "Bardic performance",
            )
        }
        val loreMaster = BardPerformanceEngine.loreMasterUsesPerDay(bard)
        if (loreMaster > 0 && "bard_lore_master" in features) {
            addPool(
                "bard_lore_master",
                "Lore Master",
                loreMaster,
                "Take 20 on a Knowledge check that day. Restores with daily preparation.",
                source = "Bard Lore Master",
            )
        }
    }
    val druid = character.classLevel("druid")
    if (druid > 0 && "druid_wild_shape" in features) {
        if (WildShapeEngine.atWill(druid)) {
            // At will: no daily pool; duration still tracked via sheet field.
        } else {
            val uses = WildShapeEngine.usesPerDay(druid)
            if (uses > 0) {
                addPool(
                    "druid_wild_shape",
                    "Wild Shape",
                    uses,
                    "Duration ${WildShapeEngine.durationHours(druid)} hour(s)/use (or until dismissed). " +
                        "Restores with daily preparation.",
                    source = "Druid Wild Shape",
                )
            }
        }
    }
    val cleric = character.classLevel("cleric")
    if (cleric > 0 && "cleric_channel_energy" in features) addPool(
        "cleric_channel_energy", "Channel Energy", (3 + sheet.modifier(Ability.CHA)).coerceAtLeast(1),
        "Uses restore with daily prayer or preparation.", source = "Cleric channel energy",
    )
    val alchemist = character.classLevel("alchemist")
    if (alchemist > 0) {
        val selectedOptionIds = character.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
        AlchemistEngine.resourcePools(
            character, sheet.modifier(Ability.INT), features, selectedOptionIds,
        ).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val investigator = character.classLevel("investigator")
    if (investigator > 0) {
        InvestigatorEngine.resourcePools(character, sheet.modifier(Ability.INT), features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }

    val brawler = character.classLevel("brawler")
    if (brawler > 0) {
        BrawlerEngine.resourcePools(character, features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val hunter = character.classLevel("hunter")
    if (hunter > 0) {
        HunterEngine.resourcePools(character, features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val shaman = character.classLevel("shaman")
    if (shaman > 0) {
        ShamanEngine.resourcePools(character, features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val skald = character.classLevel("skald")
    if (skald > 0) {
        SkaldEngine.resourcePools(character, sheet.modifier(Ability.CHA), features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val slayer = character.classLevel("slayer")
    if (slayer > 0) {
        SlayerEngine.resourcePools(character, features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val warpriest = character.classLevel("warpriest")
    if (warpriest > 0) {
        WarpriestEngine.resourcePools(character, sheet.modifier(Ability.WIS), features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val swashbucklerDeep = character.classLevel("swashbuckler")
    if (swashbucklerDeep > 0) {
        SwashbucklerEngine.resourcePools(character, sheet.modifier(Ability.CHA), features).forEach { pool ->
            addPool(pool.id, pool.name, pool.maximum, pool.recoveryText, recovery = pool.recovery, source = pool.source)
        }
    }
    val selectedOptions = (
        character.levels.flatMap { it.selections.values }.flatMap { it.keys } +
            effectiveFeatChoices(character).mapNotNull { it.optionId }
        ).toSet()
    val fighter = character.classLevel("fighter")
    if (fighter > 0 && "fighter_aat_armored_sacrifice" in selectedOptions) addPool(
        "fighter_armored_sacrifice", "Armored Sacrifice",
        1 + (if (fighter >= 11) 1 else 0) + (if (fighter >= 19) 1 else 0),
        "Uses restore with daily preparation after rest.", source = "Advanced armor training",
    )
    if (fighter > 0 && "fighter_awt_inspiring_confidence" in selectedOptions) addPool(
        "fighter_inspiring_confidence", "Inspiring Confidence", sheet.fighterWeaponTrainingBonus,
        "Uses restore with daily preparation after rest.", source = "Advanced weapon training",
    )
    if (fighter > 0 && "fighter_awt_weapon_sacrifice" in selectedOptions) addPool(
        "fighter_weapon_sacrifice", "Weapon Sacrifice", sheet.fighterWeaponTrainingBonus,
        "Uses restore with daily preparation after rest.", source = "Advanced weapon training",
    )
    val rogue = character.classLevel("rogue") + character.classLevel(UnchainedClasses.ROGUE_ID)
    if (rogue > 0 && "rogue_talent_resiliency" in selectedOptions) addPool(
        "rogue_resiliency", "Resiliency", 1,
        "Restores with daily preparation after rest.", source = "Rogue talent",
    )
    if (rogue > 0 && "rogue_talent_minor_magic" in selectedOptions) addPool(
        "rogue_minor_magic", "Minor Magic", 3,
        "Uses restore with daily preparation after rest.", source = "Rogue talent",
    )
    if (rogue > 0 && "rogue_talent_major_magic" in selectedOptions) addPool(
        "rogue_major_magic", "Major Magic", 2,
        "Uses restore with daily preparation after rest.", source = "Rogue talent",
    )
    if (rogue > 0 && "rogue_advanced_talent_defensive_roll" in selectedOptions) addPool(
        "rogue_defensive_roll", "Defensive Roll", 1,
        "Restores with daily preparation after rest.", source = "Advanced rogue talent",
    )
    val oracle = character.classLevel("oracle")
    if (oracle > 0) {
        OracleEngine.resourcePools(
            character,
            selectedOptions,
            sheet.modifier(Ability.CHA),
            optionName = { id -> rules?.selectableOptions?.get(id)?.name ?: "Oracle Revelation" },
        ).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val witch = character.classLevel("witch")
    if (witch > 0) {
        WitchEngine.resourcePools(character, selectedOptions).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val arcanist = character.classLevel("arcanist")
    val extraReservoirPicks = character.levels.sumOf { level -> level.featChoices.count { it.featId == "general_extra_reservoir" } }
    if (arcanist > 0 && "arcanist_arcane_reservoir" in features) addPool(
        "arcanist_reservoir", "Arcane Reservoir", 3 + arcanist + 3 * extraReservoirPicks,
        "After preparing spells, begins at 3 + half arcanist level; it may be refilled up to its maximum.",
        restoredTo = 3 + arcanist / 2 + 3 * extraReservoirPicks, source = "Arcanist arcane reservoir",
    )
    val inquisitor = character.classLevel("inquisitor")
    if (inquisitor > 0) {
        InquisitorEngine.resourcePools(character, features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val sorcerer = character.classLevel("sorcerer")
    if (sorcerer > 0 && "sorcerer_bloodline_power" in features) {
        // Abyssal/Draconic claws: rounds/day = 3 + Cha mod (not consecutive).
        val clawsRounds = SorcererBloodlineEngine.clawsRoundsPerDay(
            character,
            sheet.modifier(Ability.CHA),
        )
        if (clawsRounds > 0) {
            addPool(
                "sorcerer_bloodline_claws",
                "Bloodline Claws",
                clawsRounds,
                "Rounds of claws per day (need not be consecutive). Restores with daily preparation.",
                source = "Sorcerer bloodline",
            )
        }
    }
    if (DragonDiscipleEngine.level(character) > 0) {
        addPool(
            DragonDiscipleEngine.BREATH_RESOURCE,
            "Breath Weapon",
            DragonDiscipleEngine.breathUsesPerDay(character),
            "Restores with daily preparation after rest.",
            source = "Dragon Disciple",
        )
        addPool(
            DragonDiscipleEngine.FORM_RESOURCE,
            "Dragon Form",
            DragonDiscipleEngine.dragonFormUsesPerDay(character),
            "Restores with daily preparation after rest.",
            source = "Dragon Disciple",
        )
    }
    val wizard = character.classLevel("wizard")
    if (wizard > 0 && "wizard_arcane_school" in features) {
        val intMod = sheet.modifier(Ability.INT)
        val school = character.wizardSpecialistSchool()
        val schoolOption = character.wizardSchoolOptionId()
        fun addSchoolPool(id: String, name: String, max: Int, note: String) {
            if (max > 0) {
                addPool(id, name, max, "$note Restores with daily preparation.", source = "Wizard arcane school")
            }
        }
        when {
            school == com.grimlore.app.model.SpellSchool.ABJURATION -> {
                addSchoolPool(
                    "wizard_protective_ward", "Protective Ward",
                    WizardArcaneSchoolEngine.protectiveWardUsesPerDay(intMod),
                    "Deflection AC field (${WizardArcaneSchoolEngine.protectiveWardDurationRounds(intMod)} rounds).",
                )
                addSchoolPool(
                    "wizard_energy_absorption", "Energy Absorption",
                    WizardArcaneSchoolEngine.energyAbsorptionPerDay(wizard),
                    "Absorb energy damage (3× wizard level pool).",
                )
            }
            school == com.grimlore.app.model.SpellSchool.CONJURATION -> {
                addSchoolPool(
                    "wizard_acid_dart", "Acid Dart",
                    WizardArcaneSchoolEngine.conjurationAcidDartUsesPerDay(intMod),
                    "Ranged touch acid damage.",
                )
            }
            school == com.grimlore.app.model.SpellSchool.DIVINATION -> {
                addSchoolPool(
                    "wizard_diviners_fortune", "Diviner's Fortune",
                    WizardArcaneSchoolEngine.divinationFortuneUsesPerDay(intMod),
                    "Touch ally for insight bonus.",
                )
            }
            school == com.grimlore.app.model.SpellSchool.ENCHANTMENT -> {
                addSchoolPool(
                    "wizard_dazing_touch", "Dazing Touch",
                    WizardArcaneSchoolEngine.enchantmentDazingTouchUsesPerDay(intMod),
                    "Melee touch dazes a living creature.",
                )
                addSchoolPool(
                    "wizard_aura_of_despair", "Aura of Despair",
                    WizardArcaneSchoolEngine.enchantmentAuraOfDespairRoundsPerDay(wizard),
                    "Rounds of 30-ft despair aura.",
                )
            }
            school == com.grimlore.app.model.SpellSchool.EVOCATION -> {
                addSchoolPool(
                    "wizard_force_missile", "Force Missile",
                    WizardArcaneSchoolEngine.evocationForceMissileUsesPerDay(intMod),
                    "Force missile (1d4 + Intense Spells).",
                )
                addSchoolPool(
                    "wizard_elemental_wall", "Elemental Wall",
                    WizardArcaneSchoolEngine.evocationElementalWallRoundsPerDay(wizard),
                    "Rounds of elemental wall.",
                )
            }
            school == com.grimlore.app.model.SpellSchool.ILLUSION -> {
                addSchoolPool(
                    "wizard_blinding_ray", "Blinding Ray",
                    WizardArcaneSchoolEngine.illusionBlindingRayUsesPerDay(intMod),
                    "Ranged touch blinds/dazzles.",
                )
                addSchoolPool(
                    "wizard_invisibility_field", "Invisibility Field",
                    WizardArcaneSchoolEngine.illusionInvisibilityFieldRoundsPerDay(wizard),
                    "Rounds of greater invisibility.",
                )
            }
            school == com.grimlore.app.model.SpellSchool.NECROMANCY -> {
                addSchoolPool(
                    "wizard_power_over_undead", "Power over Undead",
                    WizardArcaneSchoolEngine.necromancyPowerOverUndeadUsesPerDay(intMod),
                    "Command/Turn Undead uses.",
                )
                addSchoolPool(
                    "wizard_grave_touch", "Grave Touch",
                    WizardArcaneSchoolEngine.necromancyGraveTouchUsesPerDay(intMod),
                    "Melee touch shakes/frightens.",
                )
                addSchoolPool(
                    "wizard_life_sight", "Life Sight",
                    WizardArcaneSchoolEngine.necromancyLifeSightRoundsPerDay(wizard),
                    "Rounds of living/undead blindsight.",
                )
            }
            school == com.grimlore.app.model.SpellSchool.TRANSMUTATION -> {
                addSchoolPool(
                    "wizard_telekinetic_fist", "Telekinetic Fist",
                    WizardArcaneSchoolEngine.transmutationTelekineticFistUsesPerDay(intMod),
                    "Ranged touch force damage.",
                )
                addSchoolPool(
                    "wizard_change_shape", "Change Shape",
                    WizardArcaneSchoolEngine.transmutationChangeShapeRoundsPerDay(wizard),
                    "Rounds of change shape.",
                )
            }
            schoolOption == com.grimlore.app.content.WIZARD_UNIVERSALIST_OPTION_ID ||
                school == com.grimlore.app.model.SpellSchool.UNIVERSAL -> {
                addSchoolPool(
                    "wizard_hand_of_the_apprentice", "Hand of the Apprentice",
                    WizardArcaneSchoolEngine.universalistHandOfApprenticeUsesPerDay(intMod),
                    "Ranged melee-weapon attack using Int.",
                )
                addSchoolPool(
                    "wizard_metamagic_mastery", "Metamagic Mastery",
                    WizardArcaneSchoolEngine.universalistMetamagicMasteryUsesPerDay(wizard),
                    "Apply metamagic without increasing cast time.",
                )
            }
            else -> Unit
        }
    }
    val gunslinger = character.classLevel("gunslinger")
    if (gunslinger > 0 && "gunslinger_grit" in features) addPool(
        "gunslinger_grit", "Grit",
        sheet.modifier(Ability.WIS).coerceAtLeast(1),
        "Restores to full with daily preparation after rest. Regain grit on firearm criticals and killing blows in combat.",
        source = "Gunslinger grit",
    )
    // Swashbuckler panache + charmed life: owned by SwashbucklerEngine (above hybrid block).
    val magus = character.classLevel("magus")
    if (magus > 0) {
        MindbladeEngine.resourcePools(character, sheet.modifier(Ability.INT), features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum, pool.recoveryText,
                recovery = pool.recovery, source = pool.source,
            )
        }
    }
    if (magus > 0 && "magus_arcane_pool" in features) addPool(
        "magus_arcane_pool", "Arcane Pool",
        (magus / 2).coerceAtLeast(1) + sheet.modifier(Ability.INT),
        "Restores when preparing magus spells. Spent for weapon enhancement, spell recall, knowledge pool, and arcana.",
        source = "Magus arcane pool",
    )
    val ninja = character.classLevel("ninja")
    if (ninja > 0 && "ninja_ki_pool" in features) addPool(
        "ninja_ki", "Ki",
        (ninja / 2) + sheet.modifier(Ability.CHA),
        "Restores after 8 hours of rest or meditation. Spent for extra attacks, speed, Stealth, and tricks.",
        recovery = ResourceRecovery.NIGHT_REST,
        source = "Ninja ki pool",
    )
    val classicSummoner = character.classLevel("summoner")
    val unchainedSummoner = character.classLevel(UnchainedClasses.SUMMONER_ID)
    if (classicSummoner > 0 || unchainedSummoner > 0) {
        SummonerEngine.resourcePools(character, features, sheet.modifier(Ability.CHA)).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val cavalier = character.classLevel("cavalier")
    if (cavalier > 0) {
        CavalierEngine.resourcePools(character, features).forEach { pool ->
            addPool(
                pool.id, pool.name, pool.maximum,
                pool.recoveryText, recovery = pool.recovery, source = pool.source,
            )
        }
    }
    val samurai = character.classLevel("samurai")
    if (samurai > 0 && "samurai_challenge" in features) addPool(
        "samurai_challenge", "Challenge",
        1 + (samurai - 1) / 3,
        "Uses restore with daily preparation. Regain one use when you defeat the target of your challenge.",
        source = "Samurai challenge",
    )
    if (samurai > 0 && "samurai_resolve" in features) addPool(
        "samurai_resolve", "Resolve",
        1 + (samurai - 1) / 2,
        "Uses restore with daily preparation. Regain one use when you defeat the target of your challenge.",
        source = "Samurai resolve",
    )
    val antipaladin = character.classLevel("antipaladin")
    if (antipaladin > 0 && "antipaladin_smite_good" in features) addPool(
        "antipaladin_smite_good", "Smite Good",
        1 + (antipaladin - 1) / 3,
        "Uses restore with daily preparation after rest.",
        source = "Antipaladin smite good",
    )
    if (antipaladin > 0 && "antipaladin_touch_of_corruption" in features) addPool(
        "antipaladin_touch_of_corruption", "Touch of Corruption",
        (antipaladin / 2) + sheet.modifier(Ability.CHA),
        "Uses restore with daily preparation. Channel negative energy costs two uses.",
        source = "Antipaladin touch of corruption",
    )

    // Core domain options retain a concise typed frequency in their imported descriptions.
    // Only promote unambiguous global pools; per-target hex limits and prose-only discoveries
    // remain custom trackers so they cannot accidentally become one-use global counters.
    val maximumDomainLevel = maxOf(cleric, inquisitor, character.classLevel("druid"))
    if (rules != null && maximumDomainLevel > 0) {
        val selectedDomainIds = character.levels.flatMap { level ->
            level.selections.filterKeys { it.contains("domain") }.values.flatMap { it.keys }
        }.distinct()
        for (optionId in selectedDomainIds) {
            val option = rules.selectableOptions[optionId] ?: continue
            val domainLevel = domainEffectiveLevelForOption(character, optionId, rules)
            if (domainLevel <= 0) continue
            val text = option.description
            val reviewedSubdomainMaximum = ApgSubdomainEngine.resourceMaximum(
                optionId = optionId,
                domainLevel = domainLevel,
                wisdomModifier = sheet.modifier(Ability.WIS),
            )
            val primaryMaximum = reviewedSubdomainMaximum ?: CoreDomainEngine.primaryResourceMaximum(
                optionId = optionId,
                domainLevel = domainLevel,
                wisdomModifier = sheet.modifier(Ability.WIS),
            ) ?: when {
                Regex("3\\s*\\+\\s*Wis(?:dom)?(?:\\s+modifier)?(?:\\s+rounds?)?/day", RegexOption.IGNORE_CASE).containsMatchIn(text) ->
                    (3 + sheet.modifier(Ability.WIS)).coerceAtLeast(1)
                Regex("3\\s*\\+\\s*(?:cleric|inquisitor)\\s+level\\s+rounds/day", RegexOption.IGNORE_CASE).containsMatchIn(text) ->
                    3 + domainLevel
                Regex("(?:cleric|inquisitor)-level\\s+rounds/day", RegexOption.IGNORE_CASE).containsMatchIn(text) ->
                    domainLevel
                else -> null
            }
            if (primaryMaximum != null) {
                addPool(
                    id = "domain:$optionId",
                    name = ApgSubdomainEngine.powerName(optionId) ?: "${option.name} power",
                    maximum = primaryMaximum,
                    recoveryText = "Uses or rounds restore with daily prayer or preparation.",
                    source = option.name,
                )
            }
            if (reviewedSubdomainMaximum == null) CoreDomainEngine.secondaryResourceMaximum(optionId, domainLevel)?.let { maximum ->
                addPool(
                    id = "domain:$optionId:secondary",
                    name = CoreDomainEngine.secondaryPowerName(optionId) ?: "${option.name} greater power",
                    maximum = maximum,
                    recoveryText = "Uses, rounds, or distance units restore with daily prayer or preparation.",
                    source = option.name,
                )
            }
        }
    }
    if (rules != null) {
        addAll(DeclarativeArchetypeEngine.resourceDefinitions(character, sheet, rules))
    }
}

fun resolveTrackedResources(
    character: Character,
    sheet: CharacterSheet,
    rules: RulesDatabase? = null,
): List<TrackedResource> {
    val calculated = computeTrackedResourceDefinitions(character, sheet, rules).map { definition ->
        val state = character.trackedResources[definition.id]
        val inferredCurrent = if (definition.id == "occultist_mental_focus" && state == null) {
            OccultistEngine.uninvestedFocus(
                character,
                OccultistEngine.occultistLevel(character),
                sheet.abilityScores.modifier(Ability.INT),
            )
        } else {
            state?.current ?: definition.restoredTo
        }
        TrackedResource(definition, inferredCurrent.coerceIn(0, definition.maximum))
    }
    val custom = character.trackedResources.mapNotNull { (id, state) ->
        val maximum = state.customMaximum ?: return@mapNotNull null
        if (!id.startsWith("custom:") || state.customName.isBlank()) return@mapNotNull null
        TrackedResource(
            TrackedResourceDefinition(
                id = id,
                name = state.customName,
                maximum = maximum.coerceAtLeast(1),
                recovery = state.customRecovery,
                recoveryText = state.customRecoveryText.ifBlank { "Restores manually." },
                source = "Custom limited-use ability",
                kind = TrackedResourceKind.CUSTOM,
            ),
            state.current.coerceIn(0, maximum.coerceAtLeast(1)),
        )
    }
    return (calculated + custom).sortedWith(compareBy({ it.definition.kind }, { it.definition.name }))
}

fun resetTrackedResources(
    character: Character,
    sheet: CharacterSheet,
    includeManual: Boolean = false,
    rules: RulesDatabase? = null,
): Character {
    val definitions = resolveTrackedResources(character, sheet, rules).associateBy { it.definition.id }
    val updated = character.trackedResources.toMutableMap()
    for ((id, resource) in definitions) {
        if (resource.definition.recovery == ResourceRecovery.MANUAL && !includeManual) continue
        updated[id] = (updated[id] ?: TrackedResourceState(resource.definition.restoredTo)).copy(
            current = resource.definition.restoredTo,
        )
    }
    return character.copy(trackedResources = updated)
}

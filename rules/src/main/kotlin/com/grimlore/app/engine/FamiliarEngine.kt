package com.grimlore.app.engine

import com.grimlore.app.model.Ability
import com.grimlore.app.model.ActorRole
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Character
import com.grimlore.app.model.CharacterSheet
import com.grimlore.app.model.Alignment
import com.grimlore.app.model.FamiliarSpeciesDef
import com.grimlore.app.model.MovementMode
import com.grimlore.app.model.RaceDef
import com.grimlore.app.model.RulesDatabase
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

val FAMILIAR_CLASS_SKILL_IDS: Set<String> = setOf(
    "acrobatics", "climb", "fly", "perception", "stealth", "swim",
)

fun resolveFamiliarSpecies(actor: Character, rules: RulesDatabase): FamiliarSpeciesDef? {
    if (actor.actorRole != ActorRole.FAMILIAR) return null
    return actor.companionState?.familiarSpeciesId?.let(rules.familiarSpecies::get)
}

/** Whether this build has a presently active feature that can acquire a new familiar. */
fun canAcquireFamiliar(character: Character, sheet: com.grimlore.app.model.CharacterSheet): Boolean {
    val selectedOptions = character.levels.flatMap { it.selections.values }.flatMap { it.keys }.toSet()
    val features = sheet.classFeatures.toSet()
    return (
        com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID in selectedOptions &&
            "wizard_arcane_bond" in features
        ) || (
        com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID in selectedOptions &&
            com.grimlore.app.content.SorcererBloodlines.hasArcaneBloodline(character) &&
            character.sorcererArcaneBondOptionId() == com.grimlore.app.content.WIZARD_FAMILIAR_OPTION_ID
        ) || "witch_witchs_familiar" in features ||
        ShamanEngine.FEATURE_SPIRIT_ANIMAL in features ||
        com.grimlore.app.content.ArcanistExploits.FAMILIAR in
            com.grimlore.app.content.selectedArcanistExploitIds(character) ||
        "magus_arcana_familiar" in selectedOptions ||
        features.any { "familiar" in it && "familiarity" !in it }
}

private fun Alignment.axes(): Pair<Int, Int> = when (this) {
    Alignment.LAWFUL_GOOD -> -1 to 1
    Alignment.NEUTRAL_GOOD -> 0 to 1
    Alignment.CHAOTIC_GOOD -> 1 to 1
    Alignment.LAWFUL_NEUTRAL -> -1 to 0
    Alignment.TRUE_NEUTRAL -> 0 to 0
    Alignment.CHAOTIC_NEUTRAL -> 1 to 0
    Alignment.LAWFUL_EVIL -> -1 to -1
    Alignment.NEUTRAL_EVIL -> 0 to -1
    Alignment.CHAOTIC_EVIL -> 1 to -1
}

/** Improved Familiar permits no more than one alignment step on either alignment axis. */
fun familiarAlignmentCompatible(master: Alignment, familiar: Alignment?): Boolean {
    if (familiar == null) return true
    val (masterLaw, masterGood) = master.axes()
    val (familiarLaw, familiarGood) = familiar.axes()
    return kotlin.math.abs(masterLaw - familiarLaw) <= 1 &&
        kotlin.math.abs(masterGood - familiarGood) <= 1
}

fun isFamiliarSpeciesLegalFor(
    owner: Character,
    ownerSheet: CharacterSheet,
    species: FamiliarSpeciesDef,
): Boolean {
    if (!species.requiresImprovedFamiliar) return canAcquireFamiliar(owner, ownerSheet)
    return canAcquireFamiliar(owner, ownerSheet) &&
        "improved_familiar" in ownerSheet.feats &&
        ownerSheet.arcaneCasterLevel >= species.minimumArcaneCasterLevel &&
        familiarAlignmentCompatible(owner.alignment, species.alignment)
}

fun legalFamiliarSpeciesFor(owner: Character, rules: RulesDatabase): List<FamiliarSpeciesDef> {
    val sheet = com.grimlore.app.engine.computeCharacterSheet(owner, rules)
    return rules.familiarSpecies.values
        .filter { isFamiliarSpeciesLegalFor(owner, sheet, it) }
        .sortedBy { it.name }
}

/** A private race facade lets native size, speed, and attacks use the normal sheet pipeline. */
fun FamiliarSpeciesDef.asRaceDef(): RaceDef = RaceDef(
    id = "familiar_species:$id",
    name = name,
    size = size,
    baseSpeed = movementSpeeds[MovementMode.LAND] ?: 0,
    standardTraits = emptyList(),
    naturalAttacks = naturalAttacks,
)

fun familiarNativeModifiers(species: FamiliarSpeciesDef?): List<StatModifier> = buildList {
    species?.skillModifiers.orEmpty().forEach { (skillId, amount) ->
        add(StatModifier(StatTarget.SKILL, amount, skillId, BonusType.RACIAL))
    }
    addAll(species?.nativeModifiers.orEmpty())
}

/** Benefits a linked familiar imparts to its master while the bond is valid. */
fun familiarMasterModifiers(
    master: Character,
    portfolioActors: Collection<Character>,
    rules: RulesDatabase,
): List<StatModifier> = portfolioActors.asSequence()
    .filter { actor -> actor.actorRole == ActorRole.FAMILIAR && actor.companionState?.ownerActorId == master.id }
    .mapNotNull { actor ->
        val progression = computeCompanionProgression(actor, master, rules)
        val species = resolveFamiliarSpecies(actor, rules)
        if (progression?.ownershipValid == true && progression.effectiveLevel > 0) species else null
    }
    .flatMap { it.masterModifiers.asSequence() }
    .toList()

fun familiarMasterHitPointBonus(
    master: Character,
    portfolioActors: Collection<Character>,
    rules: RulesDatabase,
): Int = portfolioActors.asSequence()
    .filter { actor -> actor.actorRole == ActorRole.FAMILIAR && actor.companionState?.ownerActorId == master.id }
    .mapNotNull { actor ->
        val progression = computeCompanionProgression(actor, master, rules)
        val species = resolveFamiliarSpecies(actor, rules)
        species?.masterHitPointBonus?.takeIf { progression?.ownershipValid == true && progression.effectiveLevel > 0 }
    }
    .sum()

fun masterHasFamiliarAlertness(
    master: Character,
    portfolioActors: Collection<Character>,
    rules: RulesDatabase,
): Boolean = portfolioActors.any { actor ->
    actor.actorRole == ActorRole.FAMILIAR &&
        actor.companionState?.ownerActorId == master.id &&
        actor.companionState?.familiarWithinArmsReach == true &&
        computeCompanionProgression(actor, master, rules)?.let { it.ownershipValid && it.hasAlertness } == true
}

fun FamiliarSpeciesDef.nativeAbilityScore(ability: Ability): Int = abilityScores[ability] ?: 0

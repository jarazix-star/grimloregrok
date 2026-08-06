package com.grimlore.app.engine

import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.BonusType
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectionGrant
import com.grimlore.app.model.SelectableOptionDef
import com.grimlore.app.model.StatModifier
import com.grimlore.app.model.StatTarget

/** Executable replacement powers for source-reviewed APG subdomains. */
object ApgSubdomainEngine {
    const val RAGE_POWER_SELECTION_KEY = "apg_rage_subdomain_power_choice"

    private data class Power(
        val name: String,
        val minimumLevel: Int,
        val action: String,
        val maximum: (Int, Int) -> Int,
        val damage: (Int) -> String? = { null },
        val meleeTouchAttack: Boolean = false,
        val domainCombatManeuver: Boolean = false,
        val saveDc: Boolean = false,
        val effect: (Int) -> String,
    )

    private val powers = mapOf(
        "domain_agathion_subdomain" to Power("Protective Aura", 8, "Standard; 30-ft. aura", { level, _ -> level }) { "Allies gain +2 deflection AC, +2 resistance on saves, and protection from evil." },
        "domain_ancestors_subdomain" to Power("Speak With Dead", 8, "Standard", { level, _ -> level }) { "Ask one question as speak with dead; differing alignment grants no Will save." },
        "domain_arcane_subdomain" to Power("Arcane Beacon", 1, "Standard; 15-ft. aura", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Until end of your next turn, each arcane spell cast in the aura gains either +1 caster level or +1 save DC." },
        "domain_archon_subdomain_good" to Power("Aura of Menace", 8, "Standard; 30-ft. aura", { level, _ -> level }) { "Enemies in the aura take -2 AC, attacks, and saves." },
        "domain_archon_subdomain_law" to Power("Aura of Menace", 8, "Standard; 30-ft. aura", { level, _ -> level }) { "Enemies in the aura take -2 AC, attacks, and saves." },
        "domain_ash_subdomain" to Power("Wall of Ashes", 8, "Standard; within 100 ft.", { level, _ -> level }, saveDc = true) { level -> "Create a sight-blocking wall up to 20 ft. high and ${level * 10} ft. long; crossing creatures save or are blinded 1d4 rounds. Pool units are minutes." },
        "domain_azata_subdomain_chaos" to Power("Elysium's Call", 1, "Standard; touch", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "Immediately reroll a failed charm/compulsion save; for ${maxOf(1, level / 2)} rounds gain +2 on those saves and grapple escape CMB and ignore 5 ft. difficult terrain. Pool units are rounds." },
        "domain_azata_subdomain_good" to Power("Elysium's Call", 1, "Standard; touch", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "Immediately reroll a failed charm/compulsion save; for ${maxOf(1, level / 2)} rounds gain +2 on those saves and grapple escape CMB and ignore 5 ft. difficult terrain. Pool units are rounds." },
        "domain_blood_subdomain" to Power("Wounding Blade", 8, "Standard; touch", { level, _ -> 1 + (level - 8) / 4 }) { level -> "Touched weapon gains wounding for ${level / 2} rounds." },
        "domain_catastrophe_subdomain" to Power("Deadly Weather", 8, "Standard; storm", { level, _ -> level }) { level -> "Create a ${level * 5}-ft.-radius storm; choose driving rain, howling wind, heavy snow, or a call-lightning bolt each round and do not repeat an effect consecutively." },
        "domain_caves_subdomain" to Power("Tunnel Runner", 8, "Standard; personal", { level, _ -> level }) { level -> "For minute units: spider climb on stone, darkvision 60 ft. (or +60 ft.), +$level Stealth underground, and +Wisdom initiative underground." },
        "domain_cloud_subdomain" to Power("Thundercloud", 8, "Standard; movable cloud", { level, _ -> level }, damage = { "2d6 electricity/round" }) { "Create fog cloud; creatures inside are deafened and take the listed damage. Concentrate to move it 30 ft. each round." },
        "domain_construct_subdomain" to Power("Animate Servant", 8, "Standard", { level, _ -> 1 + (level - 8) / 4 }) { "Animate objects using domain level as caster level." },
        "domain_curse_subdomain" to Power("Malign Eye", 1, "Standard; 30 ft.", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Target takes -2 on saves against your spells for 1 minute or until it hits you." },
        "domain_daemon_subdomain" to Power("Whispering Evil", 8, "Standard; 30-ft. emanation", { level, _ -> level }, saveDc = true) { "Hearing enemies that fail Will are fascinated while you continue the litany; mind-affecting." },
        "domain_day_subdomain" to Power("Day's Resurgence", 8, "10 minutes; touch", { level, _ -> 1 + (level - 8) / 2 }) { "Willing target regains nightly hit points and retries effects permitting one save/day; does not refresh spell preparation." },
        "domain_decay_subdomain" to Power("Aura of Decay", 8, "Standard; 30-ft. aura", { level, _ -> level }, damage = { "1d6/round; 2d6/round plants" }) { "Living creatures except you take cumulative -1 Strength per round; the penalty fades 1/round outside." },
        "domain_deception_subdomain" to Power("Sudden Shift", 1, "Immediate; after melee miss", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Teleport up to 10 ft. to a visible space still within the attacker's reach." },
        "domain_defense_subdomain" to Power("Deflection Aura", 1, "Standard; 20-ft. aura", { _, _ -> 1 }) { level -> "For $level rounds, allies gain +2 deflection AC and CMD." },
        "domain_demon_subdomain_chaos" to Power("Fury of the Abyss", 1, "Swift; personal", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "For 1 round, gain +${maxOf(1, level / 2)} enhancement on melee attacks, melee damage, and CMB; take -2 AC." },
        "domain_demon_subdomain_evil" to Power("Fury of the Abyss", 1, "Swift; personal", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "For 1 round, gain +${maxOf(1, level / 2)} enhancement on melee attacks, melee damage, and CMB; take -2 AC." },
        "domain_devil_subdomain_evil" to Power("Hell's Corruption", 1, "Standard; melee touch", { _, wis -> (3 + wis).coerceAtLeast(1) }, meleeTouchAttack = true) { level -> "For ${maxOf(1, level / 2)} rounds, target takes -2 on all saves and rolls opposed skill checks twice, taking the worse result." },
        "domain_devil_subdomain_law" to Power("Hell's Corruption", 1, "Standard; melee touch", { _, wis -> (3 + wis).coerceAtLeast(1) }, meleeTouchAttack = true) { level -> "For ${maxOf(1, level / 2)} rounds, target takes -2 on all saves and rolls opposed skill checks twice, taking the worse result." },
        "domain_divine_subdomain" to Power("Divine Vessel", 1, "Swift; after targeted by divine spell", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Allies within 15 ft. gain +2 on their next attack, skill, or ability check before the end of their next turn." },
        "domain_exploration_subdomain" to Power("Door Sight", 1, "1 minute; touch surface", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "See through up to ${6 + level} inches of material as clairvoyance for up to 10 minutes while touching it and taking no other action." },
        "domain_family_subdomain" to Power("Binding Ties", 1, "Standard; touch ally", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "Transfer one condition from the ally to yourself for up to $level rounds; the ally is immune to it until the transfer ends." },
        "domain_fate_subdomain" to Power("Tugging Strands", 8, "Immediate; line of sight", { level, _ -> 1 + (level - 8) / 6 }) { "Force a just-made roll to be rerolled before its result is revealed; the new result must be used." },
        "domain_feather_subdomain" to Power("Eyes of the Hawk", 1, "Passive", { _, _ -> 0 }) { level -> "+${maxOf(1, level / 2)} racial Perception; if able to act in a surprise round, +2 racial initiative. Flight spells improve maneuverability one step." },
        "domain_ferocity_subdomain" to Power("Ferocious Strike", 1, "Declare before melee attack", { _, wis -> (3 + wis).coerceAtLeast(1) }, damage = { level -> "+${maxOf(1, level / 2)} melee damage" }) { "If the designated melee attack hits, apply the listed additional damage." },
        "domain_freedom_subdomain" to Power("Liberty's Blessing", 1, "Standard; touch willing creature", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "For 1 minute, target may make one swift-action save against an ongoing effect that originally allowed a save; success ends it." },
        "domain_fur_subdomain" to Power("Predator's Grace", 1, "Swift; personal", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "For 1 round gain +${10 + 5 * (level / 5)} ft. base speed and low-light vision; existing low-light vision improves to three times human dim-light range." },
        "domain_growth_subdomain" to Power("Enlarge", 1, "Swift; personal", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "For 1 round, enlarge as enlarge person." },
        "domain_heroism_subdomain" to Power("Aura of Heroism", 8, "Swift; 30-ft. aura", { level, _ -> level }) { "Allies in the aura receive heroism; rounds need not be consecutive." },
        "domain_home_subdomain" to Power("Guarded Hearth", 8, "10 minutes; ward area", { _, _ -> 1 }) { level -> "Ward a ${5 * (level / 2)}-ft.-radius area for $level hours. Chosen creatures are alerted to intruders and gain +Wisdom sacred attacks and saves while inside; leaving ends it." },
        "domain_honor_subdomain" to Power("Honor Bound", 1, "Standard touch or immediate personal", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Grant one new save against each affecting charm/compulsion that allows a save, or immediately retry one you just failed; one retry per effect." },
        "domain_ice_subdomain" to Power("Body of Ice", 8, "Standard; personal (free to end)", { level, _ -> level }) { "Gain cold immunity and DR 5/-, but take twice normal fire damage; rounds need not be consecutive." },
        "domain_inevitable_subdomain" to Power("Command", 1, "Standard", { _, wis -> (3 + wis).coerceAtLeast(1) }, saveDc = true) { "As command; Will negates. A creature cannot be targeted by this power more than once per day." },
        "domain_insanity_subdomain" to Power("Insane Focus", 1, "Standard; touch willing creature", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "For 1 minute gain +4 on saves against mind-affecting effects and immunity to confusion; failing such a save ends the immunity and causes confusion for 1 round." },
        "domain_language_subdomain" to Power("Rune Shift", 6, "Swift", { _, _ -> 0 }) { "Move one of your blast runes within 30 ft. to any square adjacent to you, including an occupied square." },
        "domain_leadership_subdomain" to Power("Inspiring Command", 1, "Standard; allies within 30 ft.", { _, _ -> 0 }) { level -> "${1 + level / 3} allies gain +2 insight on attacks, AC, CMD, and skill checks for 1 round; language-dependent and mind-affecting." },
        "domain_light_subdomain" to Power("Blinding Flash", 1, "Standard; 20-ft. burst", { _, wis -> (3 + wis).coerceAtLeast(1) }, saveDc = true) { level -> "Creatures with fewer than $level HD are blinded 1d4 rounds unless Fortitude succeeds; all creatures are dazzled ${maxOf(1, level / 2)} rounds." },
        "domain_loss_subdomain" to Power("Aura of Forgetfulness", 8, "Standard; 30-ft. aura", { level, _ -> level }, saveDc = true) { "Chosen creatures failing Will forget time in the aura; spellcasters separately save each round or lose one prepared spell/slot, escalating from 1st level." },
        "domain_love_subdomain" to Power("Adoration", 1, "Immediate; after attack declared", { _, wis -> (3 + wis).coerceAtLeast(1) }, saveDc = true) { "As sanctuary against that single melee or ranged attack; attacker Will negates. Mind-affecting." },
        "domain_lust_subdomain" to Power("Anything to Please", 8, "Standard; 30 ft.", { level, _ -> 1 + (level - 8) / 4 }, saveDc = true) { "On failed Will, target attacks your enemies for 1 round, gives you its most valuable item, or grovels 1d4 rounds (GM choice); mind-affecting." },
        "domain_martyr_subdomain" to Power("Sacrificial Bond", 8, "Immediate; ally within 30 ft.", { level, _ -> 1 + (if (level >= 14) 1 else 0) + (if (level >= 20) 1 else 0) }) { "Transfer an ally's attack damage and accompanying effects to yourself; this damage cannot be reduced in any way." },
        "domain_memory_subdomain" to Power("Recall", 1, "Standard; touch", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Retry one Knowledge check made within the past minute with an insight bonus equal to your Wisdom modifier." },
        "domain_metal_subdomain" to Power("Metal Fist", 1, "Swift; personal", { _, wis -> (3 + wis).coerceAtLeast(1) }, damage = { "1d6 + Strength bludgeoning" }) { "For 1 round unarmed strikes do not provoke and ignore object hardness 10 or less; attacking with both fists follows two-weapon fighting." },
        "domain_murder_subdomain" to Power("Killing Blow", 8, "On confirmed weapon critical", { level, _ -> 1 + (level - 8) / 4 }, damage = { level -> "${maxOf(1, level / 2)} bleed" }) { "Apply the listed additional bleed damage after confirming a melee or ranged weapon critical." },
        "domain_night_subdomain" to Power("Night Hunter", 1, "Standard; personal", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "For ${maxOf(1, level / 2)} rounds in dim light or darkness, you are invisible to creatures without darkvision." },
        "domain_nightmare_subdomain" to Power("Fearful Touch", 1, "Standard; melee touch", { _, wis -> (3 + wis).coerceAtLeast(1) }, meleeTouchAttack = true) { level -> "For 1 round target loses fear immunity, takes -2 attacks against you, and -${maxOf(1, level / 2)} Will against fear; mind-affecting." },
        "domain_oceans_subdomain" to Power("Surge", 1, "Standard; bull rush or drag", { _, wis -> (3 + wis).coerceAtLeast(1) }, domainCombatManeuver = true) { "Push or pull one creature using domain level + Wisdom modifier as CMB." },
        "domain_protean_subdomain" to Power("Aura of Chaos", 8, "Standard; 30-ft. aura", { level, _ -> level }, saveDc = true) { "Enemies declare an action type at turn start; failed Will requires a different legal type, while success requires the declared action." },
        "domain_purity_subdomain" to Power("Purifying Touch", 8, "Standard; touch willing creature", { level, _ -> 1 + (if (level >= 14) 1 else 0) + (if (level >= 20) 1 else 0) }) { "Target may save against each current effect at its original DC; each success ends that effect, and the target may decline individual saves." },
        "domain_rage_subdomain" to Power("Rage", 8, "Free; personal", { level, _ -> level }) { level -> "Rage as a barbarian for round units; effective barbarian level ${level / 2}. At domain levels 12 and 16, select one rage power without a level prerequisite." },
        "domain_resolve_subdomain" to Power("Bestow Resolve", 8, "Standard; allies within 20 ft.", { level, _ -> 1 + (level - 8) / 4 }) { level -> "All allies gain $level + Wisdom modifier temporary hit points for 1 minute." },
        "domain_restoration_subdomain" to Power("Restorative Touch", 1, "Standard; touch", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Remove one of: dazed, fatigued, shaken, sickened, or staggered." },
        "domain_resurrection_subdomain" to Power("Gift of Life", 8, "Standard; touch recent corpse", { level, _ -> 1 + (level - 8) / 4 }) { level -> "A creature dead no more than 1 minute returns for $level rounds with ${maxOf(1, level / 2)} hp, retaining active effects, then dies again." },
        "domain_revolution_subdomain" to Power("Powerful Persuader", 8, "Free; before Diplomacy/Intimidate", { level, _ -> 1 + (level - 8) / 2 }) { "Roll the check twice and take the higher result." },
        "domain_seasons_subdomain" to Power("Untouched by the Seasons", 1, "Standard; touch", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "Target gains endure elements for $level hours." },
        "domain_smoke_subdomain" to Power("Cloud of Smoke", 1, "Standard; 30-ft. range", { _, wis -> (3 + wis).coerceAtLeast(1) }) { "Create a 5-ft.-radius smoke cloud. Inside and for 1 round after leaving: -2 attacks and Perception; nonadjacent attackers treat occupants as concealed." },
        "domain_souls_subdomain" to Power("Touch the Spirit World", 1, "Standard; touch weapon", { _, wis -> (3 + wis).coerceAtLeast(1) }) { level -> "For $level rounds, weapon deals half damage to incorporeal creatures, or full damage if it is magic." },
    )

    val supportedOptionIds: Set<String> get() = powers.keys

    fun resourceMaximum(optionId: String, domainLevel: Int, wisdomModifier: Int): Int? {
        val power = powers[optionId] ?: return null
        if (domainLevel < power.minimumLevel) return null
        return power.maximum(domainLevel, wisdomModifier).takeIf { it > 0 }
    }

    fun powerName(optionId: String): String? = powers[optionId]?.name

    fun action(
        option: SelectableOptionDef,
        domainLevel: Int,
        wisdomModifier: Int,
        meleeTouchAttackBonus: Int,
    ): ClassOptionActionSummary? {
        val power = powers[option.id] ?: return null
        if (domainLevel < power.minimumLevel) return null
        return ClassOptionActionSummary(
            id = option.id,
            category = "Subdomain",
            name = power.name,
            action = power.action,
            resourceId = "domain:${option.id}".takeIf { power.maximum(domainLevel, wisdomModifier) > 0 },
            attackBonus = when {
                power.meleeTouchAttack -> meleeTouchAttackBonus
                power.domainCombatManeuver -> domainLevel + wisdomModifier
                else -> null
            },
            damage = power.damage(domainLevel),
            saveDc = (10 + domainLevel / 2 + wisdomModifier).takeIf { power.saveDc },
            effect = power.effect(domainLevel),
        )
    }

    fun passiveModifiers(selectedOptionIds: Set<String>, domainLevel: Int): List<StatModifier> = buildList {
        if ("domain_feather_subdomain" in selectedOptionIds) {
            add(
                StatModifier(
                    target = StatTarget.SKILL,
                    amount = maxOf(1, domainLevel / 2),
                    skillId = "perception",
                    bonusType = BonusType.RACIAL,
                ),
            )
        }
    }

    /** Character-dependent grants cannot live on the Cleric ClassDef: they exist only when Rage
     * was actually selected as a domain replacement. Keep this typed helper shared by Android and
     * validation so persisted characters and the picker see the exact same slots. */
    fun additionalSelectionGrants(
        classId: String,
        classRelativeLevel: Int,
        selectedOptionIdsThroughLevel: Set<String>,
    ): List<SelectionGrant> = if (
        classId == "cleric" &&
        classRelativeLevel in setOf(12, 16) &&
        "domain_rage_subdomain" in selectedOptionIdsThroughLevel
    ) {
        listOf(
            SelectionGrant(
                selectionKey = RAGE_POWER_SELECTION_KEY,
                optionPoolIds = setOf(com.grimlore.app.content.CORE_RAGE_POWER_POOL),
                label = "Rage Subdomain Power",
            ),
        )
    } else {
        emptyList()
    }

    /** APG forbids a Rage-subdomain pick from having any level requirement. Dependency-only
     * prerequisites such as Night Vision -> Low-Light Vision remain legal and are validated. */
    fun isEligibleRagePower(option: SelectableOptionDef): Boolean =
        option.poolId == com.grimlore.app.content.CORE_RAGE_POWER_POOL &&
            option.prerequisites.none(::containsClassLevelRequirement)

    private fun containsClassLevelRequirement(prerequisite: Prerequisite): Boolean = when (prerequisite) {
        is Prerequisite.HasClassLevel -> true
        is Prerequisite.AnyOf -> prerequisite.options.any(::containsClassLevelRequirement)
        else -> false
    }
}

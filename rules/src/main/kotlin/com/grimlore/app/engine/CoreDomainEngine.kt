package com.grimlore.app.engine

import com.grimlore.app.content.CoreDomains
import com.grimlore.app.model.ClassOptionActionSummary
import com.grimlore.app.model.SelectableOptionDef

/** Executable live-play metadata for the Core cleric-domain granted powers.
 *
 * Domain spell access remains on [CoreDomains]. This consumer owns the primary power's action
 * economy, calculated attack/damage/DC, and daily pool so the live sheet does not degrade into a
 * prose-only "Domain power" row. Higher-level powers remain in the exact option effect text until
 * their distinct toggles and duration pools are promoted independently.
 */
object CoreDomainEngine {
    private enum class Pool { NONE, THREE_PLUS_WIS, THREE_PLUS_LEVEL, LEVEL }
    private enum class Attack { NONE, MELEE_TOUCH, RANGED_TOUCH, BASE, BASE_PLUS_WIS }

    private data class Power(
        val action: String,
        val pool: Pool = Pool.THREE_PLUS_WIS,
        val attack: Attack = Attack.NONE,
        val damage: (Int) -> String? = { null },
        val dc: (Int, Int) -> Int? = { _, _ -> null },
        val effect: ((Int) -> String)? = null,
    )

    private data class SecondaryPower(
        val name: String,
        val minimumLevel: Int,
        val action: String,
        val maximum: (Int) -> Int? = { null },
        val saveDc: Boolean = false,
        val effect: (Int) -> String,
    )

    private val powers = mapOf(
        "domain_air" to Power("Standard; ranged touch", attack = Attack.RANGED_TOUCH, damage = { "1d6+${it / 2} electricity" }),
        "domain_animal" to Power("Standard; personal", Pool.THREE_PLUS_LEVEL, effect = { "Speak with animals for up to ${3 + it} rounds/day." }),
        "domain_artifice" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, damage = { "1d6+${it / 2} vs. objects/constructs" }),
        "domain_chaos" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH),
        "domain_charm" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, effect = { "Daze a living creature of $it HD or fewer for 1 round." }),
        "domain_community" to Power("Standard; touch", damage = { "1d6+$it nonlethal healing" }, effect = { "Heal nonlethal damage and remove fatigued, shaken, and sickened." }),
        "domain_darkness" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, effect = { "Target treats all creatures as concealed for ${maxOf(1, it / 2)} rounds." }),
        "domain_death" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, damage = { "1d6 bleed/round" }),
        "domain_destruction" to Power("Swift; before melee attack", damage = { "+${it / 2} melee damage" }),
        "domain_earth" to Power("Standard; ranged touch", attack = Attack.RANGED_TOUCH, damage = { "1d6+${it / 2} acid" }),
        "domain_evil" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, effect = { "Sicken the target for ${maxOf(1, it / 2)} rounds." }),
        "domain_fire" to Power("Standard; ranged touch", attack = Attack.RANGED_TOUCH, damage = { "1d6+${it / 2} fire" }),
        "domain_glory" to Power("Standard; touch", effect = { "+$it on one Charisma-based skill check or Charisma ability check within 1 hour." }),
        "domain_good" to Power("Standard; touch", effect = { "+${it / 2} sacred on one attack roll, skill check, ability check, or save for 1 round." }),
        "domain_healing" to Power("Standard; touch", damage = { "1d4+${it / 2} healing" }, effect = { "Heal a living creature below 0 HP." }),
        "domain_knowledge" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, effect = { "Learn information as a Knowledge check result of ${15 + it} + Wisdom modifier." }),
        "domain_law" to Power("Standard; touch", effect = { "Target treats every d20 roll as 11 for 1 round." }),
        "domain_liberation" to Power("Automatic when impeded", Pool.LEVEL, effect = { "Act as if under freedom of movement for up to $it rounds/day." }),
        "domain_luck" to Power("Standard; touch", effect = { "For the next round, whenever the target rolls a d20, roll twice and use the better result." }),
        "domain_madness" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, effect = { "+${it / 2} to one of attacks, saves, or skills and the same penalty to the other two for 3 rounds." }),
        "domain_magic" to Power("Standard; ranged weapon attack, 30 ft.", attack = Attack.BASE_PLUS_WIS),
        "domain_nobility" to Power("Standard; touch", effect = { "+2 morale on attacks, saves, ability checks, and skill checks for ${maxOf(1, it / 2)} rounds." }),
        "domain_plant" to Power("Free; personal", Pool.THREE_PLUS_WIS, effect = { "Lethal unarmed strikes without provoking; add +${it / 2} damage for the activated round." }),
        "domain_protection" to Power("Standard; touch", effect = { "Transfer your +${1 + it / 5} resistance bonus on saves to an ally for 1 minute; you lose that bonus during the transfer." }),
        "domain_repose" to Power("Standard; melee touch", attack = Attack.MELEE_TOUCH, effect = { "Stagger a living or undead target for 1 round; a sleeping living target does not wake for $it rounds." }),
        "domain_rune" to Power("Standard; place rune", damage = { "1d6+${it / 2} energy" }, dc = { level, wis -> 10 + level / 2 + wis }),
        "domain_strength" to Power("Standard; touch", effect = { "+${it / 2} enhancement on melee attacks, CMB using Strength, and Strength checks for 1 round." }),
        "domain_sun" to Power("Passive", Pool.NONE, effect = { "+$it positive channel damage against undead; undead do not add channel resistance." }),
        "domain_travel" to Power("Free; personal", effect = { "Ignore difficult terrain for 1 round." }),
        "domain_trickery" to Power("Move; personal", effect = { "Create one mirror-image double that lasts up to $it rounds or until destroyed." }),
        "domain_war" to Power("Standard; touch", damage = { "+${it / 2} melee damage for 1 round" }),
        "domain_water" to Power("Standard; ranged touch", attack = Attack.RANGED_TOUCH, damage = { "1d6+${it / 2} cold" }),
        "domain_weather" to Power("Standard; ranged touch, 30 ft.", attack = Attack.RANGED_TOUCH, damage = { "1d6+${it / 2} nonlethal" }, effect = { "The struck creature takes -2 on attack rolls for 1 round." }),
    )

    private val secondaryPowers = mapOf(
        "domain_artifice" to SecondaryPower("Dancing Weapons", 8, "Standard; touch", { 1 + (it - 8) / 4 }) { "Grant a touched weapon the dancing quality for 4 rounds." },
        "domain_chaos" to SecondaryPower("Chaos Blade", 8, "Standard; touch", { 1 + (it - 8) / 4 }) { "Grant a touched weapon the anarchic quality for ${it / 2} rounds." },
        "domain_charm" to SecondaryPower("Charming Smile", 8, "Swift", { it }, saveDc = true) { "Cast charm person; only one creature can be charmed this way. Each attempt consumes at least 1 round." },
        "domain_community" to SecondaryPower("Unity", 8, "Immediate", { 1 + (it - 8) / 4 }) { "Allies within 30 ft. targeted by the same spell or effect may use your saving throw result instead of their own." },
        "domain_darkness" to SecondaryPower("Eyes of Darkness", 8, "Standard; personal", { maxOf(1, it / 2) }) { "See normally in every lighting condition, including magical and absolute darkness." },
        "domain_destruction" to SecondaryPower("Destructive Aura", 8, "Standard; 30-ft. aura", { it }) { "All attacks against targets in the aura, including you, gain +${it / 2} on damage and automatically confirm critical threats." },
        "domain_evil" to SecondaryPower("Scythe of Evil", 8, "Standard; touch", { 1 + (it - 8) / 4 }) { "Grant a touched weapon the unholy quality for ${it / 2} rounds." },
        "domain_glory" to SecondaryPower("Divine Presence", 8, "Standard; 30-ft. aura", { it }, saveDc = true) { "Allies are treated as under sanctuary; the save DC is shown on this action. Attacking ends the effect for that ally." },
        "domain_good" to SecondaryPower("Holy Lance", 8, "Standard; touch", { 1 + (it - 8) / 4 }) { "Grant a touched weapon the holy quality for ${it / 2} rounds." },
        "domain_knowledge" to SecondaryPower("Remote Viewing", 6, "Standard; personal", { it }) { "Use clairaudience/clairvoyance for rounds from this daily pool." },
        "domain_law" to SecondaryPower("Staff of Order", 8, "Standard; touch", { 1 + (it - 8) / 4 }) { "Grant a touched weapon the axiomatic quality for ${it / 2} rounds." },
        "domain_liberation" to SecondaryPower("Freedom's Call", 8, "Standard; 30-ft. aura", { it }) { "Suppress confused, grappled, frightened, panicked, paralyzed, pinned, and shaken on allies while they remain in the aura." },
        "domain_luck" to SecondaryPower("Good Fortune", 6, "Immediate", { 1 + (it - 6) / 6 }) { "Reroll one d20 you just rolled before its result is revealed; use the reroll even if worse." },
        "domain_madness" to SecondaryPower("Aura of Madness", 8, "Standard; 30-ft. aura", { it }, saveDc = true) { "Enemies entering the aura must save or become confused while within it." },
        "domain_magic" to SecondaryPower("Dispelling Touch", 8, "Standard; melee touch", { 1 + (it - 8) / 4 }) { "Resolve a targeted dispel magic effect using your domain level as caster level." },
        "domain_plant" to SecondaryPower("Bramble Armor", 6, "Free; personal", { it }) { "Unarmed and non-reach melee attackers take 1d6 + ${it / 2} piercing damage." },
        "domain_protection" to SecondaryPower("Aura of Protection", 8, "Standard; 30-ft. aura", { it }) { "You and allies gain +${1 + (it - 8) / 4} deflection AC and resistance ${if (it >= 14) 10 else 5} against acid, cold, electricity, fire, and sonic." },
        "domain_repose" to SecondaryPower("Ward Against Death", 8, "Standard; 30-ft. aura", { it }) { "Allies gain immunity to death effects, energy drain, and effects that cause negative levels." },
        "domain_rune" to SecondaryPower("Spell Rune", 8, "With Blast Rune") { "Attach a qualifying cast cleric spell to a blast rune; it affects only the creature triggering the rune." },
        "domain_strength" to SecondaryPower("Might of the Gods", 8, "Free; personal", { it }) { "Add +$it enhancement to Strength, but only when resolving Strength checks and Strength-based skill checks." },
        "domain_sun" to SecondaryPower("Nimbus of Light", 8, "Standard; 30-ft. aura", { it }) { "Emit daylight; undead in the nimbus take $it damage each round, and darkness spells entering it are dispelled." },
        "domain_travel" to SecondaryPower("Dimensional Hop", 8, "Move; teleport", { it * 2 }) { "Spend 1 unit per 5 feet teleported; daily distance is ${it * 10} feet." },
        "domain_trickery" to SecondaryPower("Master's Illusion", 8, "Standard; 30-ft. aura", { it }, saveDc = true) { "Create a veil-like illusion that conceals your appearance and that of allies in the aura." },
        "domain_war" to SecondaryPower("Weapon Master", 8, "Swift; personal", { it }) { "Gain one combat feat you qualify for, chosen when activated, for rounds from this pool." },
        "domain_weather" to SecondaryPower("Lightning Lord", 8, "Standard", { it }) { "Spend any number of bolts; each functions as call lightning, no target can receive two, and targets must be within 30 ft. of one another." },
    )

    val supportedOptionIds: Set<String> get() = powers.keys

    fun grantedFeatIds(selectedOptionIds: Set<String>, domainLevel: Int): Set<String> =
        if (domainLevel >= 8 && "domain_nobility" in selectedOptionIds) setOf("leadership") else emptySet()

    fun primaryResourceMaximum(optionId: String, domainLevel: Int, wisdomModifier: Int): Int? =
        when (powers[optionId]?.pool) {
            Pool.THREE_PLUS_WIS -> (3 + wisdomModifier).coerceAtLeast(1)
            Pool.THREE_PLUS_LEVEL -> 3 + domainLevel
            Pool.LEVEL -> domainLevel.coerceAtLeast(1)
            Pool.NONE, null -> null
        }

    fun secondaryResourceMaximum(optionId: String, domainLevel: Int): Int? {
        val power = secondaryPowers[optionId] ?: return null
        if (domainLevel < power.minimumLevel) return null
        return power.maximum(domainLevel)
    }

    fun secondaryPowerName(optionId: String): String? = secondaryPowers[optionId]?.name

    fun action(
        option: SelectableOptionDef,
        domainLevel: Int,
        wisdomModifier: Int,
        baseAttackBonus: Int,
        meleeTouchAttackBonus: Int,
        rangedTouchAttackBonus: Int,
    ): ClassOptionActionSummary? {
        val power = powers[option.id] ?: return null
        val attackBonus = when (power.attack) {
            Attack.NONE -> null
            Attack.MELEE_TOUCH -> meleeTouchAttackBonus
            Attack.RANGED_TOUCH -> rangedTouchAttackBonus
            Attack.BASE -> baseAttackBonus
            Attack.BASE_PLUS_WIS -> baseAttackBonus + wisdomModifier
        }
        return ClassOptionActionSummary(
            id = option.id,
            category = "Domain",
            name = option.name,
            action = power.action,
            resourceId = primaryResourceMaximum(option.id, domainLevel, wisdomModifier)?.let { "domain:${option.id}" },
            attackBonus = attackBonus,
            damage = power.damage(domainLevel),
            saveDc = power.dc(domainLevel, wisdomModifier),
            effect = power.effect?.invoke(domainLevel) ?: option.description,
        )
    }

    fun secondaryAction(
        option: SelectableOptionDef,
        domainLevel: Int,
        wisdomModifier: Int,
        meleeTouchAttackBonus: Int,
    ): ClassOptionActionSummary? {
        val power = secondaryPowers[option.id] ?: return null
        if (domainLevel < power.minimumLevel) return null
        val resourceMaximum = power.maximum(domainLevel)
        return ClassOptionActionSummary(
            id = "${option.id}:secondary",
            category = "Domain",
            name = power.name,
            action = power.action,
            resourceId = resourceMaximum?.let { "domain:${option.id}:secondary" },
            attackBonus = meleeTouchAttackBonus.takeIf { "melee touch" in power.action },
            saveDc = (10 + domainLevel / 2 + wisdomModifier).takeIf { power.saveDc },
            effect = power.effect(domainLevel),
        )
    }
}

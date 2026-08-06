package com.grimlore.app.content

import com.grimlore.app.model.SelectableOptionDef

/**
 * Cavalier orders from Advanced Player's Guide (original six). Also usable by samurai who pick
 * a cavalier order.
 *
 * Order abilities at 2nd / 8th / 15th are **automatic** once the order is chosen (not separate
 * picks). [com.grimlore.app.engine.CavalierEngine] gates them by level and surfaces actions/pools.
 *
 * Challenge rider bonus: +1, +1 per 4 cavalier levels (same shape for all six APG orders).
 */
object CavalierOrders {
    const val POOL = "cavalier_order"
    const val SELECTION = "cavalier_order_pick"

    /** Optional pick for Order of the Sword — By My Honor save (fort/reflex/will). */
    const val HONOR_SAVE_POOL = "cavalier_order_sword_honor_save"
    const val HONOR_SAVE_SELECTION = "cavalier_order_sword_honor_save_pick"

    data class OrderDef(
        val key: String,
        val name: String,
        val skills: Set<String>,
        val skillBonusNote: String,
        val edicts: String,
        /** Short challenge rider (bonus type + condition). Magnitude from [challengeRiderBonus]. */
        val challengeRider: String,
        val ability2: AbilityDef,
        val ability8: AbilityDef,
        val ability15: AbilityDef,
    )

    data class AbilityDef(
        val id: String,
        val name: String,
        val minimumLevel: Int,
        val description: String,
        val grantedFeatIds: Set<String> = emptySet(),
    )

    fun challengeRiderBonus(cavalierLevel: Int): Int =
        if (cavalierLevel < 1) 0 else 1 + (cavalierLevel - 1) / 4

    val orderDefs: List<OrderDef> = listOf(
        OrderDef(
            key = "cockatrice",
            name = "Cockatrice",
            skills = setOf("appraise", "perform"),
            skillBonusNote = "Add Cha (in addition to Wis) to the DC to demoralize you with Intimidate.",
            edicts = "Keep own interests above others; accept payment/rewards; increase own stature and power.",
            challengeRider = "+N morale melee damage vs challenge target while you alone threaten it (not counting mount).",
            ability2 = AbilityDef(
                "braggart", "Braggart", 2,
                "Standard action: Dazzling Display without a weapon in hand. +2 morale on melee attacks vs demoralized targets.",
                grantedFeatIds = setOf("dazzling_display"),
            ),
            ability8 = AbilityDef(
                "steal_glory", "Steal Glory", 8,
                "When another creature scores a critical hit against a target you threaten, make an attack of opportunity against that same target.",
            ),
            ability15 = AbilityDef(
                "moment_of_triumph", "Moment of Triumph", 15,
                "Free action 1/day: for 1 round, competence bonus = Cha mod on ability checks, attacks, damage, saves, skills, and AC; critical threats auto-confirm.",
            ),
        ),
        OrderDef(
            key = "dragon",
            name = "Dragon",
            skills = setOf("perception", "survival"),
            skillBonusNote = "+½ level (min +1) on Survival to feed allies or protect them from harsh weather.",
            edicts = "Remain loyal to allies; further the group's aims; protect allies and their honor.",
            challengeRider = "Allies gain +N circumstance on melee attacks vs your challenge target while you threaten it.",
            ability2 = AbilityDef(
                "aid_allies", "Aid Allies", 2,
                "Aid another grants +3 (not +2) to AC, attack, save, or skill. +1 at 8th and every 6 levels thereafter (+3/+4/+5/+6).",
            ),
            ability8 = AbilityDef(
                "strategy", "Strategy", 8,
                "Standard action: grant allies within 30 ft (who see/hear you) for 1 round: +2 dodge AC, or +2 morale attacks, or move up to speed as immediate once. Different allies may get different bonuses; once per combat per ally.",
            ),
            ability15 = AbilityDef(
                "act_as_one", "Act as One", 15,
                "Standard 1/combat: move up to speed and melee attack; allies within 30 ft may do the same as immediate (charge if valid). All attacks +2 (stacks with charge); +2 dodge AC for 1 round.",
            ),
        ),
        OrderDef(
            key = "lion",
            name = "Lion",
            skills = setOf("knowledge_local", "knowledge_nobility"),
            skillBonusNote = "Knowledge (nobility) untrained; +½ level (min +1) when the check involves your sovereign.",
            edicts = "Protect sovereign's life and lands; obey sovereign; expand realm power and prestige.",
            challengeRider = "+N dodge AC vs attacks from your challenge target.",
            ability2 = AbilityDef(
                "lions_call", "Lion's Call", 2,
                "Standard: allies within 60 ft gain competence on fear saves = Cha mod and +1 competence on attacks for rounds = cavalier level; frightened/panicked allies may re-save immediately if allowed.",
            ),
            ability8 = AbilityDef(
                "for_the_king", "For the King", 8,
                "Swift 1/combat: allies within 30 ft gain competence = Cha mod on attack and damage for 1 round.",
            ),
            ability15 = AbilityDef(
                "shield_of_the_liege", "Shield of the Liege", 15,
                "Adjacent allies +2 shield AC. Immediate: redirect an attack aimed at an adjacent creature to yourself (declare before roll; attack uses your AC/defenses).",
            ),
        ),
        OrderDef(
            key = "shield",
            name = "Shield",
            skills = setOf("heal", "knowledge_local"),
            skillBonusNote = "+½ level (min +1) on Heal when used on a creature other than yourself.",
            edicts = "Protect common folk; give charity when warranted; do not harm those who cannot defend themselves.",
            challengeRider = "+N morale on attacks vs challenge target if it attacked someone other than you (1 minute).",
            ability2 = AbilityDef(
                "resolute", "Resolute", 2,
                "When hit by a weapon attack while in heavy armor, convert 1 lethal to nonlethal (once per hit). Amount +1 at 6th and every 4 levels (1→2→3→4→5).",
            ),
            ability8 = AbilityDef(
                "stem_the_tide", "Stem the Tide", 8,
                "Gain Stand Still as a bonus feat. May make a normal attack instead of a combat maneuver; if it hits and deals damage, target must stop moving.",
                grantedFeatIds = setOf("stand_still"),
            ),
            ability15 = AbilityDef(
                "protect_the_meek", "Protect the Meek", 15,
                "Immediate: move up to your (or mount's) speed and make one melee attack; end adjacent to an enemy. Next turn you are staggered and cannot use this again for 1 round.",
            ),
        ),
        OrderDef(
            key = "star",
            name = "Star",
            skills = setOf("heal", "knowledge_religion"),
            skillBonusNote = "Knowledge (religion) untrained; +½ level (min +1) when the check involves your chosen faith.",
            edicts = "Protect the faith and its followers; adhere to strictures; serve agents of the divine.",
            challengeRider = "+N morale on all saves while you threaten your challenge target.",
            ability2 = AbilityDef(
                "calling", "Calling", 2,
                "Standard prayer: within 1 minute, before a roll, gain competence = Cha mod on one ability check, attack, save, or skill. Up to 4/day (once per roll type). Also +½ cavalier level to cleric/paladin levels for channel energy / lay on hands effects.",
            ),
            ability8 = AbilityDef(
                "for_the_faith", "For the Faith", 8,
                "Free action: morale on attacks = Cha mod for 1 round; allies within 30 ft of same faith get half (min +1). 1/day +1 at 12th and every 4 levels.",
            ),
            ability15 = AbilityDef(
                "retribution", "Retribution", 15,
                "When an enemy hits you or an adjacent same-faith ally with melee, it provokes an AoO from you (+2 morale). If their hit was a crit, treat them as your challenge target for that AoO. 1/round.",
            ),
        ),
        OrderDef(
            key = "sword",
            name = "Sword",
            skills = setOf("knowledge_nobility", "knowledge_religion"),
            skillBonusNote = "+½ level (min +1) competence on Sense Motive to oppose Bluff.",
            edicts = "Courage, mercy, charity; just and honorable; defend honor of self and those served.",
            challengeRider = "+N morale on attacks vs challenge target while astride your mount.",
            ability2 = AbilityDef(
                "by_my_honor", "By My Honor", 2,
                "Select one alignment to maintain and one save. While you keep that alignment, +2 morale on the chosen save (Fort/Ref/Will pick).",
            ),
            ability8 = AbilityDef(
                "mounted_mastery", "Mounted Mastery", 8,
                "Ignore armor check penalty on Ride. On mounted charge: +4 dodge AC vs set-against-charge attacks; add mount Str to damage; bonus feat from Mounted Combat / Ride-By Attack / Skill Focus (Ride) / Spirited Charge / Trample / Unseat (must qualify).",
            ),
            ability15 = AbilityDef(
                "knights_challenge", "Knight's Challenge", 15,
                "1/day challenge: add Cha mod on attack and damage vs target; +4 circumstance to confirm criticals vs that target.",
            ),
        ),
    )

    private fun asSelectable(def: OrderDef): SelectableOptionDef {
        val n = challengeRiderBonus(1) // placeholder in text; engine uses live level
        return SelectableOptionDef(
            id = "cavalier_order_${def.key}",
            poolId = POOL,
            name = "Order of the ${def.name}",
            description = "Class skills: ${def.skills.joinToString { it.replace('_', ' ') }}. " +
                "${def.skillBonusNote} Edicts: ${def.edicts} " +
                "Challenge: ${def.challengeRider.replace("+N", "+1 (+1/4 levels)")} " +
                "2nd: ${def.ability2.name}. 8th: ${def.ability8.name}. 15th: ${def.ability15.name}.",
            grantedClassSkillIds = def.skills,
        )
    }

    val honorSaveOptions: List<SelectableOptionDef> = listOf(
        SelectableOptionDef(
            id = "cavalier_order_sword_honor_fortitude",
            poolId = HONOR_SAVE_POOL,
            name = "By My Honor — Fortitude",
            description = "Order of the Sword: +2 morale on Fortitude while you maintain your chosen alignment.",
            parentOptionId = "cavalier_order_sword",
        ),
        SelectableOptionDef(
            id = "cavalier_order_sword_honor_reflex",
            poolId = HONOR_SAVE_POOL,
            name = "By My Honor — Reflex",
            description = "Order of the Sword: +2 morale on Reflex while you maintain your chosen alignment.",
            parentOptionId = "cavalier_order_sword",
        ),
        SelectableOptionDef(
            id = "cavalier_order_sword_honor_will",
            poolId = HONOR_SAVE_POOL,
            name = "By My Honor — Will",
            description = "Order of the Sword: +2 morale on Will while you maintain your chosen alignment.",
            parentOptionId = "cavalier_order_sword",
        ),
    )

    val orders: List<SelectableOptionDef> = orderDefs.map(::asSelectable)

    fun defForKey(key: String?): OrderDef? = orderDefs.find { it.key == key }

    val all: List<SelectableOptionDef> = orders + honorSaveOptions
}

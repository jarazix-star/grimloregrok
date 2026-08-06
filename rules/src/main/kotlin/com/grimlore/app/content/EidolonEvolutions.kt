package com.grimlore.app.content

import com.grimlore.app.model.EidolonBaseForm
import com.grimlore.app.model.EidolonEvolutionDef
import com.grimlore.app.model.EidolonEvolutionOptionType

/** Complete original Summoner evolution catalog from Advanced Player's Guide pages 60-64. */
object EidolonEvolutions {
    private fun evolution(
        id: String,
        name: String,
        cost: Int,
        text: String,
        level: Int = 1,
        repeatable: Boolean = false,
        forms: Set<EidolonBaseForm> = emptySet(),
        requires: Set<String> = emptySet(),
        option: EidolonEvolutionOptionType = EidolonEvolutionOptionType.NONE,
        maxExtra: Int = 0,
        extraStep: Int = 1,
    ) = EidolonEvolutionDef(id, name, cost, text, level, repeatable, forms, requires, option, maxExtra, extraStep)

    private val bipedOrQuadruped = setOf(EidolonBaseForm.BIPED, EidolonBaseForm.QUADRUPED)
    private val quadrupedOrSerpentine = setOf(EidolonBaseForm.QUADRUPED, EidolonBaseForm.SERPENTINE)

    val all: List<EidolonEvolutionDef> = listOf(
        // 1-point evolutions
        evolution("bite", "Bite", 1, "Gain a primary bite (1d6 Medium); an existing bite adds 1-1/2 Strength to damage."),
        evolution("claws", "Claws", 1, "Gain two primary claw attacks (1d4 Medium); requires limbs.", repeatable = true, requires = setOf("limbs")),
        evolution("climb", "Climb", 1, "Gain a climb speed equal to base speed; each repeat adds 20 feet.", repeatable = true),
        evolution("gills", "Gills", 1, "Breathe underwater indefinitely."),
        evolution("improved_damage", "Improved Damage", 1, "Increase one natural attack's damage die by one step.", repeatable = true, option = EidolonEvolutionOptionType.NATURAL_ATTACK),
        evolution("improved_natural_armor", "Improved Natural Armor", 1, "+2 natural armor; once per five summoner levels.", repeatable = true),
        evolution("magic_attacks", "Magic Attacks", 1, "Natural attacks count as magic; at level 10 they also count as the eidolon's alignment."),
        evolution("mount", "Mount", 1, "The eidolon is trained as a combat mount.", forms = quadrupedOrSerpentine),
        evolution("pincers", "Pincers", 1, "Gain two secondary pincer attacks (1d6 Medium); requires arm limbs.", repeatable = true, requires = setOf("limbs")),
        evolution("pounce", "Pounce", 1, "Make a full attack after a charge.", forms = setOf(EidolonBaseForm.QUADRUPED)),
        evolution("pull", "Pull", 1, "A chosen attack can pull a foe 5 feet after a successful maneuver check.", repeatable = true, option = EidolonEvolutionOptionType.NATURAL_ATTACK),
        evolution("push", "Push", 1, "A chosen attack can push a foe 5 feet after a successful maneuver check.", repeatable = true, option = EidolonEvolutionOptionType.NATURAL_ATTACK),
        evolution("reach", "Reach", 1, "Increase one chosen attack's reach by 5 feet.", repeatable = true, option = EidolonEvolutionOptionType.NATURAL_ATTACK),
        evolution("resistance", "Resistance", 1, "Gain energy resistance 5, increasing to 10 at level 5 and 15 at level 10.", repeatable = true, option = EidolonEvolutionOptionType.ENERGY),
        evolution("scent", "Scent", 1, "Gain scent."),
        evolution("skilled", "Skilled", 1, "Gain a +8 racial bonus on one skill.", repeatable = true, option = EidolonEvolutionOptionType.SKILL),
        evolution("slam", "Slam", 1, "Gain one primary slam attack (1d8 Medium); requires arm limbs.", repeatable = true, requires = setOf("limbs")),
        evolution("sting", "Sting", 1, "Gain one primary sting attack (1d4 Medium); requires a tail.", repeatable = true, requires = setOf("tail")),
        evolution("swim", "Swim", 1, "Gain a swim speed equal to base speed; each repeat adds 20 feet.", repeatable = true),
        evolution("tail", "Tail", 1, "Gain a tail and +2 racial Acrobatics to balance.", repeatable = true),
        evolution("tail_slap", "Tail Slap", 1, "Gain one secondary tail slap (1d6 Medium); requires a tail.", repeatable = true, requires = setOf("tail")),
        evolution("tentacle", "Tentacle", 1, "Gain one secondary tentacle attack (1d4 Medium).", repeatable = true),
        evolution("wing_buffet", "Wing Buffet", 1, "Gain two secondary wing buffet attacks (1d4 Medium); requires winged flight.", requires = setOf("flight")),

        // 2-point evolutions
        evolution("ability_increase", "Ability Increase", 2, "Increase one ability score by +2; repeat limit scales every six levels.", repeatable = true, option = EidolonEvolutionOptionType.ABILITY),
        evolution("constrict", "Constrict", 2, "Deal the grab-linked attack's damage after a successful grapple.", forms = setOf(EidolonBaseForm.SERPENTINE), requires = setOf("grab")),
        evolution("energy_attacks", "Energy Attacks", 2, "All natural attacks deal +1d6 acid, cold, electricity, or fire.", level = 5, option = EidolonEvolutionOptionType.ENERGY),
        evolution("flight", "Flight", 2, "Gain flight at base speed; magical flight costs 2 more points; extra points add 20 feet.", level = 5, option = EidolonEvolutionOptionType.FLIGHT_TYPE, maxExtra = 8),
        evolution("gore", "Gore", 2, "Gain one primary gore attack (1d6 Medium)."),
        evolution("grab", "Grab", 2, "A chosen natural attack gains grab and +4 CMB to grapple.", repeatable = true, option = EidolonEvolutionOptionType.NATURAL_ATTACK),
        evolution("immunity", "Immunity", 2, "Gain immunity to one energy type.", level = 7, repeatable = true, option = EidolonEvolutionOptionType.ENERGY),
        evolution("limbs", "Limbs", 2, "Gain a pair of arms or legs; legs increase base speed by 10 feet.", repeatable = true, option = EidolonEvolutionOptionType.LIMB_TYPE),
        evolution("poison", "Poison", 2, "A bite or sting inflicts Strength poison; 2 extra points change it to Constitution poison.", level = 7, option = EidolonEvolutionOptionType.NATURAL_ATTACK, maxExtra = 2, extraStep = 2),
        evolution("rake", "Rake", 2, "Gain two grapple-only rake claws; counts as one attack toward the maximum.", level = 4, forms = setOf(EidolonBaseForm.QUADRUPED)),
        evolution("rend", "Rend", 2, "Two claw hits rend for one claw's damage plus 1-1/2 Strength.", level = 6, requires = setOf("claws")),
        evolution("trample", "Trample", 2, "Trample smaller foes for size-based damage plus 1-1/2 Strength.", forms = bipedOrQuadruped),
        evolution("tremorsense", "Tremorsense", 2, "Gain tremorsense 30 feet while both creatures touch the ground.", level = 7),
        evolution("trip", "Trip", 2, "A bite can make a free trip attempt.", requires = setOf("bite")),
        evolution("weapon_training", "Weapon Training", 2, "Gain simple weapon proficiency; 2 extra points grant all martial weapons.", option = EidolonEvolutionOptionType.NONE, maxExtra = 2, extraStep = 2),

        // 3-point evolutions
        evolution("blindsense", "Blindsense", 3, "Gain blindsense 30 feet.", level = 9),
        evolution("burrow", "Burrow", 3, "Gain a burrow speed equal to half base speed.", level = 9),
        evolution("damage_reduction", "Damage Reduction", 3, "Gain DR 5/alignment; at level 12 spend 2 more for DR 10.", level = 9, option = EidolonEvolutionOptionType.ALIGNMENT, maxExtra = 2, extraStep = 2),
        evolution("frightful_presence", "Frightful Presence", 3, "Offensive actions can shake or frighten foes within 30 feet; Will negates.", level = 11),
        evolution("swallow_whole", "Swallow Whole", 3, "Swallow a creature held by bite-linked grab.", level = 9, requires = setOf("grab", "bite")),
        evolution("web", "Web", 3, "Throw webs 8/day and move across them; requires climb.", level = 7, requires = setOf("climb")),

        // 4-point evolutions
        evolution("blindsight", "Blindsight", 4, "Gain blindsight 30 feet.", level = 11, requires = setOf("blindsense")),
        evolution("breath_weapon", "Breath Weapon", 4, "30-foot cone or 60-foot line deals 1d6 energy damage per HD; extra points add uses/day.", level = 9, option = EidolonEvolutionOptionType.BREATH_WEAPON, maxExtra = 2),
        evolution("fast_healing", "Fast Healing", 4, "Gain fast healing 1; every 2 extra points adds 1, maximum 5.", level = 11, maxExtra = 8, extraStep = 2),
        evolution("large", "Large", 4, "Become Large; 6 extra points instead makes the eidolon Huge.", level = 8, maxExtra = 6, extraStep = 6),
        evolution("spell_resistance", "Spell Resistance", 4, "Gain spell resistance equal to 11 + summoner level.", level = 9),
    )

    val byId = all.associateBy { it.id }
}

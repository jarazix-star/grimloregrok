package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef

/** Mythic Hero's Handbook Chapter 6: Mythic Curses (player-facing reference).
 * Skills/traps/GM advice left as triage notes in CONTENT_WORKFLOW only. */
object MythicHeroHandbookCurses {
    val all = listOf(
        ClassFeatureDef(
            id = "hh_curse_anoris_curse",
            name = "Mythic Curse: Anoris Curse",
            description = "Type curse, spellblight [major]; Save Fortitude DC or as major spellblight Frequency immediate and 1/day; see text The anoris curse causes the flesh of the victim's mouth to knit together and seal itself shut. The victim can breathe through its nostrils or similar orifices but cannot speak or use a bite attack. The victim is unable to eat or drink unless a system of drip tubes is devised and used to deliver liquefied nutrition, requiring successful DC 20 Craft (metalworking) and Knowledge (engineering) checks to create the system and one hour of care and a successful DC 20 Heal check once per day to deliver the nutrition. The anoris curse can be ameliorated by slicing open the flesh of the victim's face, dealing 1d6 points of damage, 1 point of bleed damage, and 2 points of Charisma damage, though unless a regenerate spell is applied the victim's oral tissues remain ragged and malformed, causing a 50% chance of spell failure on spells with a verbal component and reducing the save DC of language-dependent effects used by the victim by 4. If the Charisma damage and bleed damage dealt by this spell are cured, this spell failure chance is reduced to 20% and the reduction in save DC for language-dependent effects is reduced to 2. This remedy is only temporary, however, as if the curse is not removed the victim must succeed at a Fortitude save each day with the same DC as the effect that caused the curse or its mouth will seal itself shut again. In non-mythic creatures, the anoris curse is more severe, causing not only the target's flesh but the bones (including chitin and similar exoskeletons) of its jaws and face to knit together. Cutting open the victim's mouth is of no help to a non-mythic creature. The anoris curse has no effect against creatures without flesh (or bones, for non-mythic creatures).",
        ),
        ClassFeatureDef(
            id = "hh_curse_frequency_immediate",
            name = "Mythic Curse: Frequency immediate",
            description = "Cruciatic sympathy causes the target to feel the pain and suffering it inflicts on others. Whenever the accursed deals damage to a living creature, it takes 1d6 points of nonlethal damage, and as long as the victim has this nonlethal damage it is fatigued with pain. If the victim confirms a critical hit on an adjacent creature, this damage is multiplied by the attack's critical multiplier and the target becomes sickened with pain for 1 minute as well. If the victim deals damage to multiple creatures with the same attack or effect, it takes 1d6 points of nonlethal damage + 1 point per creature after the first. If the victim deals bleed damage or other continuing damage to another creature, the victim takes 1d6 points of nonlethal damage for the initial attack, + 1 point per round after the first that the target continues taking damage. In addition to the above, if the victim successfully affects another creature with a fear or pain effect, the victim must succeed at a Will save against the effect's DC or be affected by the same effect for as long as the creature it affected remains afraid or in pain. If the fear or pain effect successfully affected multiple creatures, the victim must succeed on a number of saves equal to the number of creatures affected. If any save fails, the victim is affected, and the duration is increased by 1 round for each additional failed save.",
        ),
        ClassFeatureDef(
            id = "hh_curse_polypollex_curse",
            name = "Mythic Curse: Polypollex Curse",
            description = "Type curse, spellblight [major]; Save DC 18 Fortitude or DC 18 Reflex (see text) or as major spellblight",
        ),
        ClassFeatureDef(
            id = "hh_curse_regressive_rejuvenation",
            name = "Mythic Curse: Regressive Rejuvenation",
            description = "Type curse [major]; Save Fortitude DC 17 Frequency immediate and 1/day The victim begins to age in reverse at an accelerated rate. The immediate effect functions as lesser age resistanceUM, but the victim does not retain age-related bonuses to Intelligence, Wisdom, or Charisma. In addition to this initial effect, with each failed save the victim grows 1d6 years younger and takes 1 point of Intelligence, Wisdom, or Charisma drain (determine randomly). If the reduction in its age causes it to move to a lower age category, it loses both the physical ability score penalties and the mental ability score bonuses that applied to its former age. If the victim's age is reduced below the standard adult age for a creature of its type, it gains the young simple template. If the curse is removed, the victim begins rapidly aging back to its former age, aging 2d6 years and taking 1 point of Strength, Dexterity, and Constitution damage per round. When it finally reaches its former age, the victim must succeed on a DC 17 Fortitude save or die from the traumatic shock of its sudden aging.",
        ),
        ClassFeatureDef(
            id = "hh_curse_sectum_sanguinum",
            name = "Mythic Curse: Sectum Sanguinum",
            description = "Type spellblight [major]; Save as major spellblight",
        ),
        ClassFeatureDef(
            id = "hh_curse_skinscription",
            name = "Mythic Curse: Skinscription",
            description = "Type spellblight; Save as minor spellblight",
        ),
    )
}

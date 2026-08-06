package com.grimlore.app.content

import com.grimlore.app.model.ClassFeatureDef

/** Mythic Minis 80: Inherent Advancement (campaign option replacing expected magic-item bonuses with inherent character progression). */
object MythicMinisInherentAdvancement {
    val all = listOf(
        ClassFeatureDef(
            id = "minis_inherent_inherent_advancement_overview",
            name = "Inherent Advancement Overview",
            description = "One of the challenges in a Pathfinder game, especially as characters advance in power level and wealth, is what is sometimes called the Christmas tree effect, wherein characters are defined as much or more by their gear as by the qualities and abilities that are inherent to them as characters. The game assumes certain commonplace equipment will be readily available, and that certain benchmark numbers will be aided and abetted by those items presumed to be commonplace. Some magic items merely provide incremental change, small bonuses or additions to existing abilities. Others provide quantum shifts that change game-play, like items allowing flight and invisibiliy. In all cases, the core items are well understood and expected to be found. The problem with this assumption is that it creates its own reality; the assumption that those commonplace items will be there becomes instantiated in the expectation and belief that those items must be there. In quest of these presumably necessary core bonuses, PCs and NPCs alike demur when offered exotic or unusual items in favor of getting the maximum possible bonus on their so-called \"Big Six\" items: magical weapons, magical armor and shields, cloaks of resistance, rings of protection, amulets of natural armor, and ability-score boosting belts and headbands (or similar items that duplicate the effects of these items). Those items that most efficiently get them their bonuses are selected by players for their use and by GMs building their NPCs in order to get the most bang for their buck. It's a rational program of benefitmaximization, but it also is deadly dull. The mythic rules offer several conceptual options for moving away from this style of treasure distribution. Mythic Tiers Instead of Treasure What PCs do in a typical adventure is rather different from the classic heroes of fantasy. With rare exceptions, the dead in battle are rarely stripped, searched, and salvaged in a fantasy novel or movie. The PCs win the day and move on, stopping only to pick up a rare or unique item with some plot purpose. Strict monetary rewards are often gifted by a patron or benefactor or found in a chest or hoard, rather than peeled from the cold, dead fingers of the slain. You could adopt the same strategy in a Pathfinder game. In encounter-building terms, moving an NPC from standard NPC-level gear to PC-level wealth results in a +1 CR increase. If you accept the algorithm that mythic tiers are worth approximately 1/2 of an experience level, you could drastically dial down the level of treasure awarded to an NPC-like amount while replacing the advantages gained from such treasure with 1-2 mythic tiers, gradually increasing this amount as PCs continue to gain levels.",
        ),
        // Note (2026-08-04): the source article (Mythic Minis 80) also has two more sections not
        // pulled here - "Concentrate Your Treasure" and "Inherent Bonuses and Other Items" - plus
        // a 12-option "Character Options" list (Ability Enhancement, Competent Casting, Enhanced
        // Armor/Shield/Weapon/Resistance/Skill/Toughness, Extra Feat, Insightful, Lucky, Perfected
        // Ability, Spell Knowledge). Left as a known gap; see CONTENT_WORKFLOW.md.
        ClassFeatureDef(
            id = "minis_inherent_inherent_to",
            name = "Bonuses Inherent to Characters, Not Items",
            description = "You can simply eliminate status numerical bonus items, and replace them with the ability for characters to advance their basic statistical modifiers based on a menu of options. These options are in addition to gaining a +1 increase to an ability score at 4th level and every 4 levels thereafter and gaining feats at 1st level and every 2 levels thereafter. Each time a character gains a level, he can choose one of the following benefits. The minimum level to take one of these benefits is listed in parentheses. You can take these abilities more than once each and the effects stack, though many have limits.",
        ),
        ClassFeatureDef(
            id = "minis_inherent_inherent_bonuses_and_magic_arms_and_armor",
            name = "Inherent Bonuses and Magic Arms and Armor",
            description = "This system presupposes that magical weapons, armor, and shields exist but possess no enhancement bonus except when wielded by a character with an inherent bonus. You can treat such items as+1 weapons for the purpose of calculating enhancement bonus,crafting time, hardness, and hit points, and as magical weapons for the purpose of overcoming damage reduction. However, unless a character chooses the enhanced armor and shield or enhanced weapon abilities, their enhancement bonus is +0.",
        ),
    )
}

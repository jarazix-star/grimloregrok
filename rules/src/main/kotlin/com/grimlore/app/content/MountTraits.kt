package com.grimlore.app.content

import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object MountTraits {
    val cleverMount = TraitDef(
        id = "mount_clever_mount",
        name = "Clever Mount",
        category = TraitCategory.MOUNT,
        description = "Any animal can be a clever mount. Too Clever by Half : This mount can learn four tricks per point of Intelligence , instead of the typical three. Commanding the mount with the Handle an Animal use of the Handle Animal skill requires a successful DC 15 skill check instead of the usual DC 10, however, as it is willful and easily bored.",
    )
    val highMountainGoat = TraitDef(
        id = "mount_high_mountain_goat",
        name = "High Mountain Goat",
        category = TraitCategory.MOUNT,
        description = "Ram mount. Climber : High mountain goats gain a +2 trait bonus on Climb checks, and Climb is a class skill for them.",
    )
    val luckyHound = TraitDef(
        id = "mount_lucky_hound",
        name = "Lucky Hound",
        category = TraitCategory.MOUNT,
        description = "Riding dog . Blessed Mutt : Lucky hounds gain a +1 luck bonus on saves against spells or effects with the evil descriptor or which originate from evil outsiders or undead .",
    )
    val tradeCamel = TraitDef(
        id = "mount_trade_camel",
        name = "Trade Camel",
        category = TraitCategory.MOUNT,
        description = "Camel . Nauseating Spit : Once per hour, a trade camel can regurgitate the contents of its stomach, spitting the foul material at a single target within 10 feet as a ranged touch attack . The target must succeed at a Fortitude save (DC = 10 + half the camel’s Hit Dice + the camel’s Constitution modifier) or be nauseated for 1 round.",
    )
    val warthog = TraitDef(
        id = "mount_warthog",
        name = "Warthog",
        category = TraitCategory.MOUNT,
        description = "Boar . Running Pig : Warthogs are quicker than they look, with a base speed of 45 feet instead of the boar’s 40 feet.",
    )

    val all: List<TraitDef> = listOf(
        cleverMount, highMountainGoat, luckyHound, tradeCamel, warthog,
    )
}

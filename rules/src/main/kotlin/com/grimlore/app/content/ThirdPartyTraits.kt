package com.grimlore.app.content

import com.grimlore.app.model.TraitCategory
import com.grimlore.app.model.TraitDef

object ThirdPartyTraits {
    val rogueGeniusGames = TraitDef(
        id = "third_party_rogue_genius_games",
        name = "Rogue Genius Games",
        category = TraitCategory.THIRD_PARTY,
        description = "Subpages",
        source = "Christina Stiles Presents Ultimate Options – Minor and Major Drawbacks",
    )
    val dreamscarredPress = TraitDef(
        id = "third_party_dreamscarred_press",
        name = "Traits – Dreamscarred Press",
        category = TraitCategory.THIRD_PARTY,
        description = "Subpages",
    )

    val all: List<TraitDef> = listOf(
        rogueGeniusGames, dreamscarredPress,
    )
}

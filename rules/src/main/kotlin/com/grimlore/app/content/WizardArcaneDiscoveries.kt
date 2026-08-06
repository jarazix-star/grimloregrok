package com.grimlore.app.content

import com.grimlore.app.model.FeatDef
import com.grimlore.app.model.FeatType
import com.grimlore.app.model.MagicItemCategory
import com.grimlore.app.model.Prerequisite
import com.grimlore.app.model.SelectableOptionDef

const val WIZARD_ARCANE_BUILDER_POOL = "wizard_arcane_builder_category"
const val WIZARD_DISCOVERY_PREFIX = "wizard_discovery_"

object WizardArcaneDiscoveries {
    const val ARCANE_BUILDER = "wizard_discovery_arcane_builder"
    const val FAST_STUDY = "wizard_discovery_fast_study"
    const val FERAL_SPEECH = "wizard_discovery_feral_speech"
    const val GOLEM_CONSTRUCTOR = "wizard_discovery_golem_constructor"
    const val IMMORTALITY = "wizard_discovery_immortality"
    const val MULTIMORPH = "wizard_discovery_multimorph"
    const val OPPOSITION_RESEARCH = "wizard_discovery_opposition_research"
    const val SPLIT_SLOT = "wizard_discovery_split_slot"
    const val TRUE_NAME = "wizard_discovery_true_name"
    const val STAFF_LIKE_WAND = "wizard_discovery_staff_like_wand"

    private fun discovery(
        id: String,
        name: String,
        benefit: String,
        minWizardLevel: Int = 1,
        stacks: Boolean = false,
        selectionPoolId: String? = null,
        extraPrerequisites: List<Prerequisite> = emptyList(),
    ) = FeatDef(
        id = id,
        name = name,
        types = setOf(FeatType.GENERAL),
        prerequisites = listOf(Prerequisite.HasClassLevel("wizard", minWizardLevel)) + extraPrerequisites,
        benefit = benefit,
        stacks = stacks,
        selectionPoolId = selectionPoolId,
    )

    val feats = listOf(
        discovery(
            ARCANE_BUILDER, "Arcane Builder",
            "Select one magic-item category. Items of that category take 25% less time to create and gain +4 on the crafting check. Selectable more than once for different categories.",
            stacks = true, selectionPoolId = WIZARD_ARCANE_BUILDER_POOL,
        ),
        discovery(FAST_STUDY, "Fast Study", "Prepare all wizard spells in 15 minutes; partial preparation has a 1-minute minimum.", 5),
        discovery(FERAL_SPEECH, "Feral Speech", "Speak with one animal category at a time as speak with animals; at wizard level 12 this also works on vermin.", 5),
        discovery(GOLEM_CONSTRUCTOR, "Golem Constructor", "Choose a golem type. For that type, count as possessing Craft Wondrous Item, Craft Magic Arms and Armor, and Craft Construct; other requirements still apply.", 9, stacks = true),
        discovery(IMMORTALITY, "Immortality", "Stop taking physical ability penalties from aging and remove existing age penalties.", 20),
        discovery(MULTIMORPH, "Multimorph", "While a self-cast polymorph-subschooled spell lasts, spend 1 minute of duration as a standard action to assume another form allowed by that spell.", 5),
        discovery(
            OPPOSITION_RESEARCH, "Opposition Research",
            "Choose one of your opposition schools. Its spells require only one preparation slot and no longer impose the opposition-school crafting penalty.",
            9, selectionPoolId = WIZARD_OPPOSITION_SCHOOL_POOL,
        ),
        discovery(SPLIT_SLOT, "Split Slot", "Once per day per selection, turn one open spell slot into two slots two spell levels lower while preparing spells.", 5, stacks = true),
        discovery(TRUE_NAME, "True Name", "Learn one outsider's true name. Call it once per day as planar binding; at wizard level 15 the limit becomes 18 HD and greater planar binding.", 11, stacks = true),
        discovery(
            STAFF_LIKE_WAND, "Staff-Like Wand",
            "Wands use your Intelligence and relevant feats for save DCs and may use your caster level when it is higher than the wand's.",
            11, extraPrerequisites = listOf(Prerequisite.HasFeat("craft_staff")),
        ),
    )

    val arcaneBuilderCategories = MagicItemCategory.entries.map { category ->
        SelectableOptionDef(
            id = "wizard_arcane_builder_${category.name.lowercase()}",
            poolId = WIZARD_ARCANE_BUILDER_POOL,
            name = category.name.lowercase().replace('_', ' ').replaceFirstChar(Char::uppercase),
            description = "Arcane Builder applies its crafting speed and check bonus to this item category.",
        )
    }

    fun categoryOptionId(category: MagicItemCategory) = "wizard_arcane_builder_${category.name.lowercase()}"
}

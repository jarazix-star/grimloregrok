package com.grimlore.app.content

import org.junit.Assert.assertEquals
import org.junit.Test

class PcgenParityCorrectionsTest {
    @Test
    fun `mass owls wisdom remains a sixth level wizard spell`() {
        assertEquals(6, CoreSpells.owlsWisdomMass.levelsByClass["wizard"])
    }

    @Test
    fun `deep slumber inherits sleep casting time and duration`() {
        assertEquals("1 round", CoreSpells.deepSlumber.castingTime)
        assertEquals("1 min./level", CoreSpells.deepSlumber.duration)
    }

    @Test
    fun `make whole retains its long casting and object defenses`() {
        assertEquals("10 minutes", CoreSpells.makeWhole.castingTime)
        assertEquals("Will negates (harmless, object)", CoreSpells.makeWhole.savingThrow)
        assertEquals("yes (harmless, object)", CoreSpells.makeWhole.spellResistance)
    }

    @Test
    fun `inherited force hand and undeath spells permit spell resistance`() {
        assertEquals("yes", CoreSpells.forcefulHand.spellResistance)
        assertEquals("yes", CoreSpells.graspingHand.spellResistance)
        assertEquals("yes", CoreSpells.undeathToDeath.spellResistance)
    }
}

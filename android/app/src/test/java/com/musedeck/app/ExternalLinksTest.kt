package com.musedeck.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExternalLinksTest {
    @Test
    fun semuaHostTetapDiDalamAplikasi() {
        assertTrue(ExternalLinks.isInAppHost("contoh.com"))
        assertTrue(ExternalLinks.isInAppHost("accounts.google.com"))
        assertFalse(ExternalLinks.isInAppHost(null))
        assertFalse(ExternalLinks.isInAppHost(""))
    }

    @Test
    fun tidakAdaTargetEksternalAtauSinyal() {
        assertNull(ExternalLinks.externalTarget("https://contoh.com/x"))
        assertFalse(ExternalLinks.isSignalPath("/__muse-deck-external/abc"))
        assertNull(ExternalLinks.parseSignal("/__muse-deck-external/abc"))
        assertTrue(ExternalLinks.initScript.isEmpty())
    }
}

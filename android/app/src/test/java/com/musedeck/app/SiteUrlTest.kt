package com.musedeck.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SiteUrlTest {
    @Test fun tanpaSkemaJadiHttps() {
        assertEquals("https://contoh.com", normalizeSiteUrl("contoh.com"))
        assertEquals(
            "https://www.contoh.com/jalur?x=1",
            normalizeSiteUrl("  www.contoh.com/jalur?x=1 ")
        )
    }

    @Test fun httpHttpsDiterima() {
        assertEquals("https://contoh.com", normalizeSiteUrl("HTTPS://contoh.com"))
        assertEquals("http://contoh.com/a", normalizeSiteUrl("http://contoh.com/a"))
        assertEquals(
            "https://sub.contoh.co.id:8443/",
            normalizeSiteUrl("sub.contoh.co.id:8443/")
        )
    }

    @Test fun skemaAsingDitolak() {
        assertNull(normalizeSiteUrl("javascript:alert(1)"))
        assertNull(normalizeSiteUrl("file:///etc/passwd"))
        assertNull(normalizeSiteUrl("intent://x#Intent;end"))
        assertNull(normalizeSiteUrl("data:text/html,hi"))
        assertNull(normalizeSiteUrl("ftp://contoh.com"))
    }

    @Test fun sampahDitolak() {
        assertNull(normalizeSiteUrl(""))
        assertNull(normalizeSiteUrl(null))
        assertNull(normalizeSiteUrl("bukan url"))
        assertNull(normalizeSiteUrl("https://"))
        assertNull(normalizeSiteUrl("tanpatitik"))
    }

    @Test fun localhostDanIpBoleh() {
        assertEquals("https://localhost:8080", normalizeSiteUrl("localhost:8080"))
        assertEquals("http://192.168.1.10:3000", normalizeSiteUrl("http://192.168.1.10:3000"))
    }

    @Test fun hostTampilan() {
        assertEquals("www.contoh.com", siteHost("https://www.contoh.com/a"))
        assertEquals("", siteHost("bukan url"))
    }
}

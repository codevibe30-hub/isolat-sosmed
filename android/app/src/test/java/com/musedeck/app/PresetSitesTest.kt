package com.musedeck.app

import org.junit.Assert.assertEquals
import org.junit.Test

class PresetSitesTest {
    @Test fun presetSosmed() {
        assertEquals(
            listOf(
                "Instagram" to "https://www.instagram.com",
                "TikTok" to "https://www.tiktok.com",
                "X" to "https://x.com",
                "Facebook" to "https://www.facebook.com",
                "Threads" to "https://www.threads.net",
                "YouTube" to "https://www.youtube.com"
            ),
            PRESET_SITES.map { it.name to it.url }
        )
    }

    @Test fun installBaruDapatEnamPreset() {
        assertEquals(PRESET_SITES, presetsToSeed(emptyList(), false))
    }

    @Test fun installOverTidakDuplikatHostYangSudahAda() {
        val seeded = presetsToSeed(
            listOf("https://www.instagram.com", "https://contoh.com"),
            alreadySeeded = false
        )
        assertEquals(
            listOf("TikTok", "X", "Facebook", "Threads", "YouTube"),
            seeded.map { it.name })
    }

    @Test fun hostWwwDianggapSama() {
        val seeded = presetsToSeed(
            listOf("https://instagram.com/seseorang"),
            alreadySeeded = false
        )
        assertEquals(
            listOf("TikTok", "X", "Facebook", "Threads", "YouTube"),
            seeded.map { it.name })
    }

    @Test fun sesudahSekaliJalanTidakHidupLagi() {
        assertEquals(emptyList<PresetSite>(), presetsToSeed(emptyList(), true))
        assertEquals(
            emptyList<PresetSite>(),
            presetsToSeed(listOf("https://contoh.com"), true)
        )
    }

    @Test fun namaUnikUntukAkunKedua() {
        assertEquals("Instagram", uniqueSiteName("Instagram", listOf("Toko 1")))
        assertEquals(
            "Instagram 2",
            uniqueSiteName("Instagram", listOf("Instagram", "TikTok"))
        )
        assertEquals(
            "Instagram 3",
            uniqueSiteName("Instagram", listOf("instagram", "Instagram 2"))
        )
    }
}

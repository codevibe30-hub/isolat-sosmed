package com.musedeck.app

/**
 * Isolat Sosmed (web bebas): semua tautan http/https tetap dibuka di
 * dalam WebView situs itu sendiri (sesi terisolasi per kartu), tidak
 * dilempar ke browser sistem. Modul ini dipertahankan supaya jalur
 * pemanggilan lama tetap kompilasi, tapi tidak ada lagi sinyal
 * tautan eksternal dan tidak ada interceptor klik.
 */
object ExternalLinks {
    const val SIGNAL_PREFIX = "/__muse-deck-external/"

    /** Semua host http/https boleh tampil di dalam aplikasi. */
    fun isInAppHost(host: String?): Boolean = !host.isNullOrBlank()

    fun externalTarget(raw: String): String? = null

    fun isSignalPath(path: String?): Boolean = false

    fun parseSignal(path: String?): String? = null

    /** Tidak ada interceptor: tautan bebas tetap di dalam situs. */
    val initScript: String = ""
}

package com.musedeck.app

/**
 * Situs bawaan/preset Isolat Sosmed (perintah pemilik 2026-12-26:
 * "Bikin apk khusus islat web khusus sosmed").
 *
 * Preset hanya kartu awal + pilihan cepat di Tambah situs; tiap
 * kartu tetap profil WebView terisolasi sendiri seperti situs bebas
 * lain, dan pengguna tetap bisa isi nama + URL sendiri.
 * Modul murni supaya bisa di-unit-test.
 */
data class PresetSite(val name: String, val url: String) {
    val host: String get() = siteHost(url)
}

val PRESET_SITES: List<PresetSite> = listOf(
    PresetSite("Instagram", "https://www.instagram.com"),
    PresetSite("TikTok", "https://www.tiktok.com"),
    PresetSite("X", "https://x.com"),
    PresetSite("Facebook", "https://www.facebook.com"),
    PresetSite("Threads", "https://www.threads.net"),
    PresetSite("YouTube", "https://www.youtube.com")
)
)

/** Host tanpa awalan www. supaya www.instagram.com = instagram.com. */
private fun bareHost(url: String): String =
    siteHost(url).removePrefix("www.")

/**
 * Preset yang perlu ditambahkan sekali jalan.
 *
 * - [alreadySeeded] true (penanda persisten sudah terpasang):
 *   tidak ada lagi, selamanya — termasuk bila pengguna menghapus
 *   kartu preset sesudahnya, preset tidak hidup lagi sendiri.
 * - Belum pernah: preset yang host-nya belum ada di kartu pengguna
 *   ditambahkan; kartu lama tidak ditimpa/dihapus. Install baru
 *   (belum ada kartu) = keenam preset langsung ada.
 */
fun presetsToSeed(
    existingUrls: List<String>,
    alreadySeeded: Boolean
): List<PresetSite> {
    if (alreadySeeded) return emptyList()
    val existingHosts = existingUrls.map { bareHost(it) }.toSet()
    return PRESET_SITES.filter { bareHost(it.url) !in existingHosts }
}

/**
 * Nama unik untuk pilihan cepat preset: "Instagram" bila belum dipakai,
 * selain itu "Instagram 2", "Instagram 3", ... supaya akun kedua gampang
 * dibedakan. Perbandingan nama tidak peka huruf besar/kecil.
 */
fun uniqueSiteName(base: String, existingNames: List<String>): String {
    val taken = existingNames.map { it.trim().lowercase() }.toSet()
    if (base.trim().lowercase() !in taken) return base
    var n = 2
    while ("$base $n".trim().lowercase() in taken) n++
    return "$base $n"
}

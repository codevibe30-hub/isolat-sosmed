package com.musedeck.app

import java.net.URI

/**
 * Normalisasi URL target web bebas yang diisi pengguna.
 * - Tanpa skema ("contoh.com", "www.contoh.com/jalur") -> https://
 * - http:// dan https:// diterima apa adanya (host wajib ada).
 * - Skema lain (file:, javascript:, intent:, data:, dst.) ditolak.
 * - Spasi di dalam URL ditolak; spasi tepi dipangkas.
 * Modul murni supaya bisa di-unit-test.
 */
fun normalizeSiteUrl(raw: String?): String? {
    val text = raw?.trim().orEmpty()
    if (text.isEmpty() || text.any { it.isWhitespace() }) return null
    val withScheme = when {
        text.startsWith("https://", ignoreCase = true) ->
            "https://" + text.substring(8)
        text.startsWith("http://", ignoreCase = true) ->
            "http://" + text.substring(7)
        // Skema lain yang eksplisit (ada "://" atau ":" sebelum "/")
        // ditolak, bukan ditebak jadi https.
        text.contains("://") -> return null
        Regex("^[A-Za-z][A-Za-z0-9+.-]*:").containsMatchIn(text) -> {
            // "localhost:8080" / "127.0.0.1:3000" adalah host:port,
            // bukan skema; selain itu skema asing ditolak.
            val beforeColon = text.substringBefore(':')
            val afterColon = text.substringAfter(':')
            if (beforeColon == "localhost" ||
                beforeColon.all { it.isDigit() || it == '.' } ||
                // domain:port[/jalur] juga host, bukan skema.
                (beforeColon.contains('.') &&
                    afterColon.takeWhile { it.isDigit() }.isNotEmpty() &&
                    (afterColon.length ==
                        afterColon.takeWhile { it.isDigit() }.length ||
                        afterColon[afterColon.takeWhile { it.isDigit() }.length] == '/'))
            ) {
                "https://$text"
            } else {
                return null
            }
        }
        else -> "https://$text"
    }
    val uri = try {
        URI(withScheme)
    } catch (e: Exception) {
        return null
    }
    val host = uri.host?.lowercase() ?: return null
    if (host.isBlank()) return null
    // Host harus berbentuk domain/IP/localhost; tolak sisa sampah
    // seperti "https://?x" atau host tanpa titik yang bukan localhost.
    if (host != "localhost" && !host.contains('.')) return null
    return withScheme
}

/** Host tampilan kartu dari URL tersimpan; kosong bila tidak valid. */
fun siteHost(url: String): String =
    try {
        URI(url).host?.lowercase().orEmpty()
    } catch (e: Exception) {
        ""
    }

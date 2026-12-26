package com.musedeck.app

/**
 * Keputusan memunculkan keyboard saat elemen halaman web menerima
 * fokus/ketukan. Dipakai script [KEYBOARD_FOCUS_SCRIPT] di halaman
 * dan dicerminkan di sini supaya logikanya bisa diuji unit test.
 *
 * Hanya sinyal fokus yang dikirim ke native; script TIDAK membaca
 * nilai kolom apa pun (email/password tidak pernah disentuh).
 */
object KeyboardFocusPolicy {
    private val nonTextInputTypes = setOf(
        "checkbox", "radio", "button", "submit", "reset",
        "hidden", "file", "image", "range", "color"
    )

    fun shouldShowKeyboard(
        tagName: String?,
        inputType: String?,
        isContentEditable: Boolean
    ): Boolean {
        if (isContentEditable) return true
        return when (tagName?.uppercase()) {
            "TEXTAREA" -> true
            "INPUT" -> (inputType?.lowercase() ?: "text") !in nonTextInputTypes
            else -> false
        }
    }
}

/**
 * Script document-start: saat kolom teks menerima fokus (focusin)
 * atau diketuk ulang saat sudah fokus (click, focusin tidak terpicu
 * lagi), beri sinyal ke native lewat bridge MuseDeckKeyboard supaya
 * native requestFocus + showSoftInput eksplisit. Ini menutup celah
 * fokus DOM yang tidak diikuti IME, terutama di popup login Google.
 */
const val KEYBOARD_FOCUS_SCRIPT = """
(function(){
  if (window.__deckKb) return;
  window.__deckKb = 1;
  function ok(t){
    if (!t) return false;
    if (t.isContentEditable) return true;
    var g = (t.tagName || '').toUpperCase();
    if (g === 'TEXTAREA') return true;
    if (g !== 'INPUT') return false;
    var y = (t.type || 'text').toLowerCase();
    return ['checkbox','radio','button','submit','reset','hidden','file','image','range','color'].indexOf(y) < 0;
  }
  function sig(e){
    try {
      if (ok(e.target) && window.MuseDeckKeyboard) {
        window.MuseDeckKeyboard.inputFocused();
      }
    } catch (_) {}
  }
  document.addEventListener('focusin', sig, true);
  document.addEventListener('click', sig, true);
})();
"""

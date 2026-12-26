package com.musedeck.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KeyboardFocusTest {
    @Test
    fun `kolom teks memunculkan keyboard`() {
        assertTrue(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", "email", false))
        assertTrue(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", "password", false))
        assertTrue(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", "text", false))
        assertTrue(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", null, false))
        assertTrue(KeyboardFocusPolicy.shouldShowKeyboard("TEXTAREA", null, false))
        assertTrue(KeyboardFocusPolicy.shouldShowKeyboard("DIV", null, true))
    }

    @Test
    fun `elemen bukan teks tidak memunculkan keyboard`() {
        assertFalse(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", "checkbox", false))
        assertFalse(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", "submit", false))
        assertFalse(KeyboardFocusPolicy.shouldShowKeyboard("INPUT", "hidden", false))
        assertFalse(KeyboardFocusPolicy.shouldShowKeyboard("BUTTON", null, false))
        assertFalse(KeyboardFocusPolicy.shouldShowKeyboard("A", null, false))
        assertFalse(KeyboardFocusPolicy.shouldShowKeyboard(null, null, false))
    }

    @Test
    fun `script hanya sinyal fokus tanpa membaca nilai`() {
        assertTrue(KEYBOARD_FOCUS_SCRIPT.contains("focusin"))
        assertTrue(KEYBOARD_FOCUS_SCRIPT.contains("MuseDeckKeyboard"))
        assertFalse(KEYBOARD_FOCUS_SCRIPT.contains(".value"))
    }
}

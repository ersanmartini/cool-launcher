package com.vibe.retralauncher

import android.content.Context
import android.graphics.Color

object ThemeManager {
    private const val PREFS = "retro_prefs"
    const val KEY_THEME = "theme_index"
    const val KEY_ACCENT = "accent_color"

    data class Palette(
        val name: String,
        val bg: Int,
        val panel: Int,
        val fg: Int,
        val accent: Int,
        val dim: Int
    )

    val themes: List<Palette> = listOf(
        Palette("LCD GREEN", parse("#9BBC0F"), parse("#8BAC0F"), parse("#0F380F"), parse("#306230"), parse("#306230")),
        Palette("LCD DARK", parse("#0F380F"), parse("#1E4A1E"), parse("#9BBC0F"), parse("#C4E07A"), parse("#306230")),
        Palette("AMBER", parse("#140A00"), parse("#2A1500"), parse("#FFB000"), parse("#FFD060"), parse("#7A4A00")),
        Palette("ICE BLUE", parse("#081420"), parse("#0F2438"), parse("#8FD8FF"), parse("#C8ECFF"), parse("#2E6A8A")),
        Palette("MONO", parse("#000000"), parse("#161616"), parse("#F2F2F2"), parse("#FFFFFF"), parse("#666666")),
        Palette("SUNSET", parse("#20081A"), parse("#38102C"), parse("#FF9E6D"), parse("#FFC49B"), parse("#8A3A5E"))
    )

    val accentChoices: List<Int> = listOf(
        parse("#9BBC0F"), parse("#FFB000"), parse("#FF5C5C"), parse("#FF8AC2"),
        parse("#8A7CFF"), parse("#5CD6FF"), parse("#7CFF6B"), parse("#FFFFFF")
    )

    fun current(context: Context): Palette {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val index = prefs.getInt(KEY_THEME, 0).coerceIn(0, themes.lastIndex)
        val theme = themes[index]
        return if (prefs.contains(KEY_ACCENT)) {
            theme.copy(accent = prefs.getInt(KEY_ACCENT, theme.accent))
        } else {
            theme
        }
    }

    fun saveTheme(context: Context, index: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(KEY_THEME, index.coerceIn(0, themes.lastIndex))
            .apply()
    }

    fun saveAccent(context: Context, color: Int?) {
        val editor = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
        if (color == null) editor.remove(KEY_ACCENT) else editor.putInt(KEY_ACCENT, color)
        editor.apply()
    }

    private fun parse(hex: String): Int = Color.parseColor(hex)
}

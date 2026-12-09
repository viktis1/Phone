package org.fossify.phone.ringtones

import android.content.Context
import android.net.Uri
import java.util.Locale

/** Device-local contact preferences, independent of the selected Firebase account. */
internal class ContactLanguage(context: Context) {
    private val preferences = context.getSharedPreferences("contact-languages", Context.MODE_PRIVATE)
    private fun key(uri: String): String {
        val segments = Uri.parse(uri).pathSegments
        val lookup = segments.indexOf("lookup")
        return if (lookup >= 0) segments.getOrNull(lookup + 1) ?: uri else uri
    }
    fun get(uri: String): String = preferences.getString(key(uri), "auto") ?: "auto"
    fun set(uri: String, language: String) {
        if (uri.isNotBlank()) preferences.edit().putString(key(uri), language).apply()
    }
}

internal fun contactLanguageName(code: String): String =
    if (code == "auto") "Automatic (voice language)"
    else Locale.forLanguageTag(code).getDisplayLanguage(Locale.getDefault())

internal fun contactLanguageCodes(): List<String> = listOf("auto") +
    Locale.getISOLanguages().sortedBy(::contactLanguageName)

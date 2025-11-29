package com.debaloko.community.utils

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

object LanguageManager {
    
    private const val PREF_NAME = "language_prefs"
    private const val KEY_LANGUAGE = "selected_language"
    
    const val LANGUAGE_OROMO = "om"
    const val LANGUAGE_AMHARIC = "am"
    const val LANGUAGE_ENGLISH = "en"
    
    fun setLanguage(context: Context, languageCode: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LANGUAGE, languageCode).apply()
        
        updateResources(context, languageCode)
    }
    
    fun getLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_LANGUAGE, LANGUAGE_OROMO) ?: LANGUAGE_OROMO
    }
    
    fun updateResources(context: Context, languageCode: String): Context {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            context.createConfigurationContext(config)
        } else {
            @Suppress("DEPRECATION")
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
            context
        }
    }
    
    fun getLanguageName(languageCode: String): String {
        return when (languageCode) {
            LANGUAGE_OROMO -> "Afaan Oromoo"
            LANGUAGE_AMHARIC -> "አማርኛ"
            LANGUAGE_ENGLISH -> "English"
            else -> "Afaan Oromoo"
        }
    }
}

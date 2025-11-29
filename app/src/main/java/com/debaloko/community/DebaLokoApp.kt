package com.debaloko.community

import android.app.Application
import android.content.Context
import com.debaloko.community.data.local.AppDatabase
import com.debaloko.community.utils.LanguageManager

class DebaLokoApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate() {
        super.onCreate()
        // Apply saved language
        val languageCode = LanguageManager.getLanguage(this)
        LanguageManager.updateResources(this, languageCode)
    }

    override fun attachBaseContext(base: Context) {
        val languageCode = LanguageManager.getLanguage(base)
        val context = LanguageManager.updateResources(base, languageCode)
        super.attachBaseContext(context)
    }
}

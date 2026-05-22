package com.beybladeX.app

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class BeybladeApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Apply saved night mode before any Activity is created (avoids theme flash)
        val prefs = getSharedPreferences("bbx_settings", MODE_PRIVATE)
        val isDark = prefs.getBoolean("dark_mode", true)
        AppCompatDelegate.setDefaultNightMode(
            if (isDark) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        )
    }
}

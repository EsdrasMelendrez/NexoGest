package com.example.app_movil_04

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatDelegate

class NexoGestApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val modo = getSharedPreferences("vista", 0).getInt("modo", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        AppCompatDelegate.setDefaultNightMode(modo)
    }
}

fun alternarTema(contexto: Context) {
    val oscuro = (contexto.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
    val modo = if (oscuro) AppCompatDelegate.MODE_NIGHT_NO else AppCompatDelegate.MODE_NIGHT_YES
    contexto.getSharedPreferences("vista", 0).edit().putInt("modo", modo).apply()
    AppCompatDelegate.setDefaultNightMode(modo)
}

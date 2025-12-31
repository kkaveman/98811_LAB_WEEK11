package com.example.a98811_lab_week11

import android.app.Application

class SettingsApplication : Application() {
    lateinit var settingsStore: SettingsStore
    override fun onCreate() {
        super.onCreate()
// Initialize the settings store
// The settings store is used to access the data store
        settingsStore = SettingsStore(this)
    }
}

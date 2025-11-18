package com.example.baithuchanhcuoi


import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.themeDataStore by preferencesDataStore("theme_prefs")

class ThemeDataStore(private val context: Context) {

    companion object {
        val THEME_KEY = intPreferencesKey("theme_key")
    }

    val getTheme: Flow<Int> = context.themeDataStore.data.map { preferences ->
        preferences[THEME_KEY] ?: 0   // default theme = 0
    }

    suspend fun saveTheme(themeValue: Int) {
        context.themeDataStore.edit { prefs ->
            prefs[THEME_KEY] = themeValue
        }
    }
}

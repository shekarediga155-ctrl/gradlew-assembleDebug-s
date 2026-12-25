package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.PlanTier
import com.example.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.shekharDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "shekhar_boy_prefs"
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val VOICE_ENABLED = booleanPreferencesKey("voice_enabled")
        val AUTO_SPEAK = booleanPreferencesKey("auto_speak")
        val SAVE_HISTORY = booleanPreferencesKey("save_history")
        val SELECTED_PLAN = stringPreferencesKey("selected_plan")
        val SAFETY_ACK = booleanPreferencesKey("safety_ack")
    }

    val preferencesFlow: Flow<UserPreferences> = context.shekharDataStore.data.map { prefs ->
        UserPreferences(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            voiceEnabled = prefs[Keys.VOICE_ENABLED] ?: true,
            autoSpeakReplies = prefs[Keys.AUTO_SPEAK] ?: true,
            saveChatHistory = prefs[Keys.SAVE_HISTORY] ?: true,
            selectedPlan = PlanTier.fromId(prefs[Keys.SELECTED_PLAN]),
            hasAcknowledgedSafetyNotice = prefs[Keys.SAFETY_ACK] ?: false
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.shekharDataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setVoiceEnabled(enabled: Boolean) {
        context.shekharDataStore.edit { it[Keys.VOICE_ENABLED] = enabled }
    }

    suspend fun setAutoSpeakReplies(enabled: Boolean) {
        context.shekharDataStore.edit { it[Keys.AUTO_SPEAK] = enabled }
    }

    suspend fun setSaveChatHistory(enabled: Boolean) {
        context.shekharDataStore.edit { it[Keys.SAVE_HISTORY] = enabled }
    }

    suspend fun setSelectedPlanWithConsent(plan: PlanTier) {
        context.shekharDataStore.edit { it[Keys.SELECTED_PLAN] = plan.id }
    }

    suspend fun resetAllPreferences() {
        context.shekharDataStore.edit { it.clear() }
    }
}

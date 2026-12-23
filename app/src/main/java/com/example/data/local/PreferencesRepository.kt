package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.data.model.UserPreferences
import com.example.ui.theme.ThemeContrastMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.TimeUnit

private val Context.agriDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "agri_lens_prefs"
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val CONTRAST_MODE = stringPreferencesKey("contrast_mode")
        val TEXT_SCALE = floatPreferencesKey("text_scale")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val SPEECH_PITCH = floatPreferencesKey("speech_pitch")
        val AUDIO_FEEDBACK = booleanPreferencesKey("audio_feedback")
        val AUTO_PROCEED_SEC = intPreferencesKey("auto_proceed_sec")
        val SIMPLE_MODE = booleanPreferencesKey("simple_mode")
        val AUTO_READ_MODULE = booleanPreferencesKey("auto_read_module")
        val LANGUAGE = stringPreferencesKey("language")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val EXAM_DATE_MILLIS = longPreferencesKey("exam_date_millis")
        val USED_ACCESSIBILITY = booleanPreferencesKey("used_accessibility")
        val USED_VOICE_COMMAND = booleanPreferencesKey("used_voice_command")
        val AUDIO_LISTENED_COUNT = intPreferencesKey("audio_listened_count")
        val CUSTOM_APP_NAME = stringPreferencesKey("custom_app_name")
        val CUSTOM_APP_SUBTITLE = stringPreferencesKey("custom_app_subtitle")
        val CUSTOM_APP_TAGLINE = stringPreferencesKey("custom_app_tagline")
        val CUSTOM_MOCK_EXAM_NAME = stringPreferencesKey("custom_mock_exam_name")
        val CUSTOM_COUNTDOWN_NAME = stringPreferencesKey("custom_countdown_name")
        val CUSTOM_MODULES_NAME = stringPreferencesKey("custom_modules_name")
        val CUSTOM_FLASHCARDS_NAME = stringPreferencesKey("custom_flashcards_name")
        val CUSTOM_FORMULAS_NAME = stringPreferencesKey("custom_formulas_name")
        val CUSTOM_MNEMONICS_NAME = stringPreferencesKey("custom_mnemonics_name")
    }

    private val defaultExamDateMillis: Long by lazy {
        System.currentTimeMillis() + TimeUnit.DAYS.toMillis(118)
    }

    val preferencesFlow: Flow<UserPreferences> = context.agriDataStore.data.map { prefs ->
        val mode = prefs[Keys.CONTRAST_MODE]?.let { name ->
            runCatching { ThemeContrastMode.valueOf(name) }.getOrNull()
        } ?: ThemeContrastMode.LIGHT
        val lang = prefs[Keys.LANGUAGE]?.let { code ->
            AppLanguage.entries.firstOrNull { it.code == code }
        } ?: AppLanguage.ENGLISH
        val storedExam = prefs[Keys.EXAM_DATE_MILLIS] ?: 0L

        UserPreferences(
            contrastMode = mode,
            textScaleFactor = prefs[Keys.TEXT_SCALE] ?: 1.0f,
            speechRate = prefs[Keys.SPEECH_RATE] ?: 1.0f,
            speechPitch = prefs[Keys.SPEECH_PITCH] ?: 1.0f,
            audioFeedbackEnabled = prefs[Keys.AUDIO_FEEDBACK] ?: true,
            autoProceedSeconds = prefs[Keys.AUTO_PROCEED_SEC] ?: 0,
            simpleModeEnabled = prefs[Keys.SIMPLE_MODE] ?: false,
            autoReadModule = prefs[Keys.AUTO_READ_MODULE] ?: false,
            language = lang,
            reminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 19,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 0,
            examDateMillis = if (storedExam > 0L) storedExam else defaultExamDateMillis,
            usedAccessibilityFeature = prefs[Keys.USED_ACCESSIBILITY] ?: false,
            usedVoiceCommand = prefs[Keys.USED_VOICE_COMMAND] ?: false,
            audioLessonsListened = prefs[Keys.AUDIO_LISTENED_COUNT] ?: 0,
            customAppName = prefs[Keys.CUSTOM_APP_NAME] ?: "Agri Lens Review",
            customAppSubtitle = prefs[Keys.CUSTOM_APP_SUBTITLE] ?: "By MFRC",
            customAppTagline = prefs[Keys.CUSTOM_APP_TAGLINE] ?: "Move, Fight, Reach, Champion",
            customMockExamName = prefs[Keys.CUSTOM_MOCK_EXAM_NAME] ?: "AgLE Mock Board Exam",
            customCountdownName = prefs[Keys.CUSTOM_COUNTDOWN_NAME] ?: "AgLE Examination Countdown",
            customModulesName = prefs[Keys.CUSTOM_MODULES_NAME] ?: "6 Licensure Exam Areas",
            customFlashcardsName = prefs[Keys.CUSTOM_FLASHCARDS_NAME] ?: "Flashcards",
            customFormulasName = prefs[Keys.CUSTOM_FORMULAS_NAME] ?: "Formulas & Calculators",
            customMnemonicsName = prefs[Keys.CUSTOM_MNEMONICS_NAME] ?: "Mnemonics & Memory Aids"
        )
    }

    suspend fun setContrastMode(mode: ThemeContrastMode) {
        context.agriDataStore.edit {
            it[Keys.CONTRAST_MODE] = mode.name
            if (mode != ThemeContrastMode.LIGHT) {
                it[Keys.USED_ACCESSIBILITY] = true
            }
        }
    }

    suspend fun setTextScale(scale: Float) {
        context.agriDataStore.edit {
            it[Keys.TEXT_SCALE] = scale.coerceIn(1.0f, 1.75f)
            if (scale > 1.0f) it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.agriDataStore.edit {
            it[Keys.SPEECH_RATE] = rate.coerceIn(0.6f, 1.6f)
            it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun setSpeechPitch(pitch: Float) {
        context.agriDataStore.edit {
            it[Keys.SPEECH_PITCH] = pitch.coerceIn(0.7f, 1.4f)
            it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun setAudioFeedback(enabled: Boolean) {
        context.agriDataStore.edit { it[Keys.AUDIO_FEEDBACK] = enabled }
    }

    suspend fun setAutoProceedSeconds(seconds: Int) {
        context.agriDataStore.edit {
            it[Keys.AUTO_PROCEED_SEC] = seconds
            if (seconds > 0) it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun setSimpleMode(enabled: Boolean) {
        context.agriDataStore.edit {
            it[Keys.SIMPLE_MODE] = enabled
            if (enabled) it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun setAutoReadModule(enabled: Boolean) {
        context.agriDataStore.edit {
            it[Keys.AUTO_READ_MODULE] = enabled
            if (enabled) it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.agriDataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.agriDataStore.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
        }
    }

    suspend fun setExamDateMillis(millis: Long) {
        context.agriDataStore.edit { it[Keys.EXAM_DATE_MILLIS] = millis }
    }

    suspend fun markVoiceCommandUsed() {
        context.agriDataStore.edit {
            it[Keys.USED_VOICE_COMMAND] = true
            it[Keys.USED_ACCESSIBILITY] = true
        }
    }

    suspend fun incrementAudioListened() {
        context.agriDataStore.edit {
            it[Keys.AUDIO_LISTENED_COUNT] = (it[Keys.AUDIO_LISTENED_COUNT] ?: 0) + 1
        }
    }

    suspend fun updateCustomNames(
        appName: String,
        appSubtitle: String,
        appTagline: String,
        mockExamName: String,
        countdownName: String,
        modulesName: String,
        flashcardsName: String,
        formulasName: String,
        mnemonicsName: String
    ) {
        context.agriDataStore.edit {
            it[Keys.CUSTOM_APP_NAME] = appName.trim()
            it[Keys.CUSTOM_APP_SUBTITLE] = appSubtitle.trim()
            it[Keys.CUSTOM_APP_TAGLINE] = appTagline.trim()
            it[Keys.CUSTOM_MOCK_EXAM_NAME] = mockExamName.trim()
            it[Keys.CUSTOM_COUNTDOWN_NAME] = countdownName.trim()
            it[Keys.CUSTOM_MODULES_NAME] = modulesName.trim()
            it[Keys.CUSTOM_FLASHCARDS_NAME] = flashcardsName.trim()
            it[Keys.CUSTOM_FORMULAS_NAME] = formulasName.trim()
            it[Keys.CUSTOM_MNEMONICS_NAME] = mnemonicsName.trim()
        }
    }

    suspend fun resetCustomNames() {
        context.agriDataStore.edit {
            it.remove(Keys.CUSTOM_APP_NAME)
            it.remove(Keys.CUSTOM_APP_SUBTITLE)
            it.remove(Keys.CUSTOM_APP_TAGLINE)
            it.remove(Keys.CUSTOM_MOCK_EXAM_NAME)
            it.remove(Keys.CUSTOM_COUNTDOWN_NAME)
            it.remove(Keys.CUSTOM_MODULES_NAME)
            it.remove(Keys.CUSTOM_FLASHCARDS_NAME)
            it.remove(Keys.CUSTOM_FORMULAS_NAME)
            it.remove(Keys.CUSTOM_MNEMONICS_NAME)
        }
    }

    suspend fun applyCloudSettings(
        contrastMode: ThemeContrastMode,
        textScaleFactor: Float,
        speechRate: Float,
        speechPitch: Float,
        audioFeedbackEnabled: Boolean,
        autoProceedSeconds: Int,
        simpleModeEnabled: Boolean,
        autoReadModule: Boolean,
        language: AppLanguage,
        examDateMillis: Long,
        customAppName: String,
        customAppSubtitle: String,
        customAppTagline: String,
        customMockExamName: String,
        customCountdownName: String,
        customModulesName: String,
        customFlashcardsName: String,
        customFormulasName: String,
        customMnemonicsName: String
    ) {
        context.agriDataStore.edit {
            it[Keys.CONTRAST_MODE] = contrastMode.name
            it[Keys.TEXT_SCALE] = textScaleFactor.coerceIn(1.0f, 1.75f)
            it[Keys.SPEECH_RATE] = speechRate.coerceIn(0.6f, 1.6f)
            it[Keys.SPEECH_PITCH] = speechPitch.coerceIn(0.7f, 1.4f)
            it[Keys.AUDIO_FEEDBACK] = audioFeedbackEnabled
            it[Keys.AUTO_PROCEED_SEC] = autoProceedSeconds.coerceIn(0, 60)
            it[Keys.SIMPLE_MODE] = simpleModeEnabled
            it[Keys.AUTO_READ_MODULE] = autoReadModule
            it[Keys.LANGUAGE] = language.code
            if (examDateMillis > 0L) it[Keys.EXAM_DATE_MILLIS] = examDateMillis
            it[Keys.CUSTOM_APP_NAME] = customAppName
            it[Keys.CUSTOM_APP_SUBTITLE] = customAppSubtitle
            it[Keys.CUSTOM_APP_TAGLINE] = customAppTagline
            it[Keys.CUSTOM_MOCK_EXAM_NAME] = customMockExamName
            it[Keys.CUSTOM_COUNTDOWN_NAME] = customCountdownName
            it[Keys.CUSTOM_MODULES_NAME] = customModulesName
            it[Keys.CUSTOM_FLASHCARDS_NAME] = customFlashcardsName
            it[Keys.CUSTOM_FORMULAS_NAME] = customFormulasName
            it[Keys.CUSTOM_MNEMONICS_NAME] = customMnemonicsName
        }
    }
}

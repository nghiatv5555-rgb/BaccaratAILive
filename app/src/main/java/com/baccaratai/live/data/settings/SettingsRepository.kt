package com.baccaratai.live.data.settings

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class FloatingCloseAction(val label: String) {
    ASK("Hỏi mỗi lần đóng"),
    STOP_LIVE("Dừng phiên LIVE"),
    KEEP_RUNNING("Giữ LIVE chạy nền (có thông báo)"),
}

data class AppSettings(
    val deckCount: Int = 8,
    val captureFps: Int = 2,
    val floatingCloseAction: FloatingCloseAction = FloatingCloseAction.ASK,
) {
    companion object {
        val DECK_OPTIONS = listOf(1, 2, 4, 6, 8)
        val FPS_OPTIONS = listOf(1, 2, 3, 5)
    }
}

/** Small preference store. Room is added later for session/round history. */
class SettingsRepository private constructor(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("baccarat_ai_settings", Context.MODE_PRIVATE)

    private val _settings = MutableStateFlow(load())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    private fun load(): AppSettings = AppSettings(
        deckCount = prefs.getInt(KEY_DECKS, 8).takeIf { it in AppSettings.DECK_OPTIONS } ?: 8,
        captureFps = prefs.getInt(KEY_FPS, 2).takeIf { it in AppSettings.FPS_OPTIONS } ?: 2,
        floatingCloseAction = runCatching {
            FloatingCloseAction.valueOf(prefs.getString(KEY_CLOSE, null) ?: FloatingCloseAction.ASK.name)
        }.getOrDefault(FloatingCloseAction.ASK),
    )

    fun update(transform: (AppSettings) -> AppSettings) {
        val next = transform(_settings.value)
        prefs.edit()
            .putInt(KEY_DECKS, next.deckCount)
            .putInt(KEY_FPS, next.captureFps)
            .putString(KEY_CLOSE, next.floatingCloseAction.name)
            .apply()
        _settings.value = next
    }

    companion object {
        private const val KEY_DECKS = "deck_count"
        private const val KEY_FPS = "capture_fps"
        private const val KEY_CLOSE = "floating_close_action"

        @Volatile private var instance: SettingsRepository? = null

        fun get(context: Context): SettingsRepository =
            instance ?: synchronized(this) {
                instance ?: SettingsRepository(context).also { instance = it }
            }
    }
}

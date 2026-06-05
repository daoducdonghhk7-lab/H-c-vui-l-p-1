package com.example.data

import android.content.Context
import android.content.SharedPreferences

class UserManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("GradeOneKidsPrefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_STARS = "user_stars"
        private const val KEY_SOUND_ENABLED = "sound_enabled"
        private const val PREFIX_TOPIC_COMPLETED = "completed_topic_"
    }

    fun getStars(): Int {
        return prefs.getInt(KEY_STARS, 0)
    }

    fun addStars(count: Int) {
        val current = getStars()
        prefs.edit().putInt(KEY_STARS, current + count).apply()
    }

    fun setTopicCompleted(topicId: String) {
        prefs.edit().putBoolean(PREFIX_TOPIC_COMPLETED + topicId, true).apply()
    }

    fun isTopicCompleted(topicId: String): Boolean {
        return prefs.getBoolean(PREFIX_TOPIC_COMPLETED + topicId, false)
    }

    fun getSoundEnabled(): Boolean {
        return prefs.getBoolean(KEY_SOUND_ENABLED, true)
    }

    fun setSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply()
    }

    fun resetProgress() {
        prefs.edit().clear().apply()
    }
}

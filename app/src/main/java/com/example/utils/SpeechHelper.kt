package com.example.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class SpeechHelper(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = TextToSpeech(context, this)
    private var isInitialized = false

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("vi", "VN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Fallback to default
                tts?.language = Locale.getDefault()
                Log.e("SpeechHelper", "Vietnamese language is not supported, falling back to default.")
            } else {
                isInitialized = true
                tts?.setPitch(1.1f) // Kids friendly slightly higher pitch
                tts?.setSpeechRate(0.85f) // Slightly slower for 1st graders
            }
        } else {
            Log.e("SpeechHelper", "Initialization of TextToSpeech failed.")
        }
    }

    fun speak(text: String, isEnglish: Boolean = false) {
        if (!isInitialized || tts == null) {
            Log.e("SpeechHelper", "TTS not initialized yet.")
            return
        }
        try {
            val locale = if (isEnglish) Locale.US else Locale("vi", "VN")
            val langResult = tts?.setLanguage(locale)
            if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(if (isEnglish) Locale.US else Locale.getDefault())
            }
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "UtteranceId")
        } catch (e: Exception) {
            Log.e("SpeechHelper", "Error during speech: ${e.message}")
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}

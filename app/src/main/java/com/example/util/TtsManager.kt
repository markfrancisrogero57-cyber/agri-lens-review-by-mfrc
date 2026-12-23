package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class TtsManager(context: Context) {

    private var tts: TextToSpeech? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _currentLabel = MutableStateFlow("")
    val currentLabel: StateFlow<String> = _currentLabel.asStateFlow()

    private val _lastError = MutableStateFlow<String?>(null)
    val lastError: StateFlow<String?> = _lastError.asStateFlow()

    private var currentRate = 1.0f
    private var currentPitch = 1.0f
    private var queueTotal = 0
    private var onQueueComplete: (() -> Unit)? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val langResult = tts?.setLanguage(Locale.US)
                if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.getDefault())
                }
                tts?.setSpeechRate(currentRate)
                tts?.setPitch(currentPitch)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId?.endsWith("_LAST") == true) {
                            _isSpeaking.value = false
                            _currentLabel.value = ""
                            onQueueComplete?.invoke()
                            onQueueComplete = null
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        _currentLabel.value = ""
                    }
                })
                _isReady.value = true
                _lastError.value = null
            } else {
                _isReady.value = false
                _lastError.value = "Text-to-Speech engine unavailable on this device."
            }
        }
    }

    fun updateSettings(rate: Float, pitch: Float) {
        currentRate = rate.coerceIn(0.6f, 1.6f)
        currentPitch = pitch.coerceIn(0.7f, 1.4f)
        tts?.setSpeechRate(currentRate)
        tts?.setPitch(currentPitch)
    }

    fun speak(text: String, label: String = "Reading aloud", onDone: (() -> Unit)? = null) {
        if (text.isBlank()) return
        val engine = tts ?: return
        if (!_isReady.value) {
            _lastError.value = "Voice engine is still starting. Please try again."
            return
        }
        onQueueComplete = onDone
        _currentLabel.value = label
        _isSpeaking.value = true
        engine.setSpeechRate(currentRate)
        engine.setPitch(currentPitch)

        val chunks = splitIntoChunks(text, 2800)
        queueTotal = chunks.size
        chunks.forEachIndexed { index, chunk ->
            val mode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val suffix = if (index == chunks.lastIndex) "_LAST" else "_$index"
            engine.speak(chunk, mode, null, "${UUID.randomUUID()}$suffix")
        }
    }

    fun speakSequence(items: List<Pair<String, String>>, onDone: (() -> Unit)? = null) {
        if (items.isEmpty()) return
        val combined = items.joinToString(separator = ". \n") { (title, body) -> "$title. $body" }
        speak(combined, items.first().first, onDone)
    }

    fun stop() {
        onQueueComplete = null
        tts?.stop()
        _isSpeaking.value = false
        _currentLabel.value = ""
    }

    fun shutdown() {
        stop()
        tts?.shutdown()
        tts = null
    }

    private fun splitIntoChunks(text: String, maxLen: Int): List<String> {
        val clean = text.replace("\n", ". ").trim()
        if (clean.length <= maxLen) return listOf(clean)
        val result = mutableListOf<String>()
        var start = 0
        while (start < clean.length) {
            var end = (start + maxLen).coerceAtMost(clean.length)
            if (end < clean.length) {
                val period = clean.lastIndexOf('.', end)
                if (period > start + maxLen / 2) end = period + 1
            }
            result.add(clean.substring(start, end).trim())
            start = end
        }
        return result.filter { it.isNotEmpty() }
    }
}

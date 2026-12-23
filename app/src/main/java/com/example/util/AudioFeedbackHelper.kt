package com.example.util

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator

class AudioFeedbackHelper(context: Context) {
    private val audioManager = context.applicationContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    private var toneGenerator: ToneGenerator? = null

    private fun getTone(): ToneGenerator? {
        if (toneGenerator == null) {
            toneGenerator = runCatching { ToneGenerator(AudioManager.STREAM_SYSTEM, 40) }.getOrNull()
        }
        return toneGenerator
    }

    fun playTap(enabled: Boolean) {
        if (!enabled) return
        runCatching {
            audioManager?.playSoundEffect(AudioManager.FX_KEY_CLICK, 0.55f)
        }
    }

    fun playSuccess(enabled: Boolean) {
        if (!enabled) return
        runCatching {
            getTone()?.startTone(ToneGenerator.TONE_PROP_BEEP2, 110)
        }
    }

    fun playError(enabled: Boolean) {
        if (!enabled) return
        runCatching {
            getTone()?.startTone(ToneGenerator.TONE_PROP_NACK, 150)
        }
    }

    fun release() {
        runCatching { toneGenerator?.release() }
        toneGenerator = null
    }
}

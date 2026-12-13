package com.example.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface SpeechUiState {
    data object Idle : SpeechUiState
    data object Listening : SpeechUiState
    data class Result(val transcript: String, val matchPercent: Int, val passed: Boolean) : SpeechUiState
    data class Error(val message: String) : SpeechUiState
}

class SpeechRecognizerHelper(private val context: Context) {
    private var recognizer: SpeechRecognizer? = null

    private val _state = MutableStateFlow<SpeechUiState>(SpeechUiState.Idle)
    val state: StateFlow<SpeechUiState> = _state.asStateFlow()

    val isAvailable: Boolean
        get() = SpeechRecognizer.isRecognitionAvailable(context)

    fun startListening(expectedPhrase: String) {
        if (!isAvailable) {
            _state.value = SpeechUiState.Error("Reconhecimento de voz indisponível neste dispositivo. Use 'Não posso falar agora'.")
            return
        }
        destroyRecognizer()
        val sr = SpeechRecognizer.createSpeechRecognizer(context)
        recognizer = sr

        sr.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                _state.value = SpeechUiState.Listening
            }

            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}

            override fun onError(error: Int) {
                val msg = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "Erro de captura de áudio."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Permissão de microfone necessária."
                    SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Sem conexão para reconhecimento de voz."
                    SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "Não ouvimos fala clara. Tente novamente ou pule."
                    else -> "Não foi possível reconhecer agora. Tente novamente."
                }
                _state.value = SpeechUiState.Error(msg)
            }

            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
                val best = matches.firstOrNull().orEmpty()
                if (best.isBlank()) {
                    _state.value = SpeechUiState.Error("Nenhuma fala detectada.")
                    return
                }
                val score = computeMatchPercent(expectedPhrase, best)
                _state.value = SpeechUiState.Result(
                    transcript = best,
                    matchPercent = score,
                    passed = score >= 65
                )
            }

            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "en-US")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
        }
        _state.value = SpeechUiState.Listening
        sr.startListening(intent)
    }

    fun stopListening() {
        recognizer?.stopListening()
        if (_state.value is SpeechUiState.Listening) {
            _state.value = SpeechUiState.Idle
        }
    }

    fun reset() {
        _state.value = SpeechUiState.Idle
    }

    fun destroyRecognizer() {
        recognizer?.destroy()
        recognizer = null
    }

    companion object {
        fun computeMatchPercent(expected: String, actual: String): Int {
            val cleanExpected = normalizeWords(expected)
            val cleanActual = normalizeWords(actual)
            if (cleanExpected.isEmpty()) return 100
            if (cleanActual.isEmpty()) return 0
            val matched = cleanExpected.count { token -> cleanActual.contains(token) }
            return ((matched.toFloat() / cleanExpected.size.toFloat()) * 100f).toInt().coerceIn(0, 100)
        }

        private fun normalizeWords(text: String): List<String> =
            text.lowercase()
                .replace("i'm", "i am")
                .replace("don't", "do not")
                .replace("doesn't", "does not")
                .replace("isn't", "is not")
                .replace("aren't", "are not")
                .replace("won't", "will not")
                .replace("can't", "cannot")
                .replace("i'd", "i would")
                .replace("we're", "we are")
                .replace("you're", "you are")
                .replace(Regex("[^a-z0-9\\s]"), "")
                .split(Regex("\\s+"))
                .filter { it.isNotBlank() }
    }
}

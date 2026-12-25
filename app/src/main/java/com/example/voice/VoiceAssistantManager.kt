package com.example.voice

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.example.model.AppLanguage
import com.example.model.VoiceUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale
import java.util.UUID

private const val TAG = "VoiceAssistant"

class VoiceAssistantManager(
    private val context: Context,
    private val onFinalCommand: (String) -> Unit
) {
    private val _state = MutableStateFlow(VoiceUiState())
    val state: StateFlow<VoiceUiState> = _state.asStateFlow()

    private var speechRecognizer: SpeechRecognizer? = null
    private var textToSpeech: TextToSpeech? = null
    private var ttsReady = false
    private var pendingSpeakText: Pair<String, AppLanguage>? = null

    init {
        initTts()
    }

    private fun initTts() {
        try {
            textToSpeech = TextToSpeech(context.applicationContext) { status ->
                ttsReady = (status == TextToSpeech.SUCCESS)
                if (ttsReady) {
                    textToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _state.update { it.copy(isSpeaking = true) }
                        }

                        override fun onDone(utteranceId: String?) {
                            _state.update { it.copy(isSpeaking = false) }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _state.update { it.copy(isSpeaking = false) }
                        }
                    })
                    pendingSpeakText?.let { (text, lang) ->
                        pendingSpeakText = null
                        speak(text, lang)
                    }
                } else {
                    Log.w(TAG, "TextToSpeech initialization failed with status $status")
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Unable to initialize TextToSpeech", e)
        }
    }

    fun startListening(language: AppLanguage) {
        stopSpeaking()
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _state.update {
                it.copy(
                    isListening = false,
                    errorMessage = when (language) {
                        AppLanguage.ENGLISH -> "Speech recognition service is not available on this device. You can still type your question."
                        AppLanguage.TELUGU -> "ఈ ఫోన్‌లో వాయిస్ గుర్తింపు సేవ అందుబాటులో లేదు. మీరు టైప్ చేసి అడగవచ్చు."
                        AppLanguage.HINDI -> "इस डिवाइस पर वॉइस पहचान सेवा उपलब्ध नहीं है। आप टाइप करके पूछ सकते हैं।"
                        AppLanguage.KANNADA -> "ಈ ಸಾಧನದಲ್ಲಿ ಧ್ವನಿ ಗುರುತಿಸುವಿಕೆ ಸೇವೆ ಲಭ್ಯವಿಲ್ಲ. ನೀವು ಟೈಪ್ ಮಾಡಿ ಕೇಳಬಹುದು."
                    }
                )
            }
            return
        }

        try {
            speechRecognizer?.destroy()
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context.applicationContext).apply {
                setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _state.update {
                            it.copy(isListening = true, partialTranscript = "", errorMessage = null)
                        }
                    }

                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}

                    override fun onEndOfSpeech() {
                        _state.update { it.copy(isListening = false) }
                    }

                    override fun onError(error: Int) {
                        val message = mapRecognizerError(error, language)
                        _state.update {
                            it.copy(isListening = false, errorMessage = message)
                        }
                    }

                    override fun onResults(results: Bundle?) {
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val best = matches?.firstOrNull()?.trim().orEmpty()
                        _state.update {
                            it.copy(
                                isListening = false,
                                partialTranscript = "",
                                lastTranscript = best,
                                errorMessage = if (best.isEmpty()) mapRecognizerError(SpeechRecognizer.ERROR_NO_MATCH, language) else null
                            )
                        }
                        if (best.isNotEmpty()) {
                            onFinalCommand(best)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull().orEmpty()
                        if (partial.isNotEmpty()) {
                            _state.update { it.copy(partialTranscript = partial) }
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })
            }

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.bcp47Locale)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, language.bcp47Locale)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            }
            speechRecognizer?.startListening(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start listening", e)
            _state.update {
                it.copy(
                    isListening = false,
                    errorMessage = e.localizedMessage ?: "Unable to access microphone."
                )
            }
        }
    }

    fun stopListening() {
        try {
            speechRecognizer?.stopListening()
        } catch (e: Exception) {
            Log.w(TAG, "stopListening ignored", e)
        }
        _state.update { it.copy(isListening = false) }
    }

    fun speak(rawText: String, language: AppLanguage) {
        val cleanText = rawText
            .replace(Regex("[*_#`]+"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
            .take(1200)
        if (cleanText.isEmpty()) return

        if (!ttsReady) {
            pendingSpeakText = cleanText to language
            return
        }

        try {
            val tts = textToSpeech ?: return
            val locale = Locale.forLanguageTag(language.bcp47Locale)
            val result = tts.setLanguage(locale)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.w(TAG, "TTS locale ${language.bcp47Locale} missing; falling back to default")
                tts.setLanguage(Locale.forLanguageTag("en-IN"))
            }
            tts.setSpeechRate(0.95f)
            tts.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
        } catch (e: Exception) {
            Log.e(TAG, "TTS speak failed", e)
        }
    }

    fun stopSpeaking() {
        try {
            textToSpeech?.stop()
        } catch (e: Exception) {
            Log.w(TAG, "TTS stop ignored", e)
        }
        _state.update { it.copy(isSpeaking = false) }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }

    private fun mapRecognizerError(error: Int, language: AppLanguage): String = when (error) {
        SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> when (language) {
            AppLanguage.ENGLISH -> "Microphone permission is needed for voice input."
            AppLanguage.TELUGU -> "వాయిస్ కోసం మైక్రోఫోన్ అనుమతి అవసరం."
            AppLanguage.HINDI -> "वॉइस इनपुट के लिए माइक्रोफोन अनुमति आवश्यक है।"
            AppLanguage.KANNADA -> "ಧ್ವನಿ ಇನ್‌ಪುಟ್‌ಗಾಗಿ ಮೈಕ್ರೊಫೋನ್ ಅನುಮತಿ ಅಗತ್ಯವಿದೆ."
        }
        SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> when (language) {
            AppLanguage.ENGLISH -> "Didn't catch that. Tap the mic and speak clearly."
            AppLanguage.TELUGU -> "సరిగా వినిపించలేదు. మైక్ నొక్కి స్పష్టంగా మాట్లాడండి."
            AppLanguage.HINDI -> "स्पष्ट सुनाई नहीं दिया। माइक दबाएं और साफ बोलें।"
            AppLanguage.KANNADA -> "ಸರಿಯಾಗಿ ಕೇಳಿಸಲಿಲ್ಲ. ಮೈಕ್ ಒತ್ತಿ ಸ್ಪಷ್ಟವಾಗಿ ಮಾತನಾಡಿ."
        }
        SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> when (language) {
            AppLanguage.ENGLISH -> "Network error while listening. Please check your connection."
            AppLanguage.TELUGU -> "నెట్‌వర్క్ సమస్య ఉంది. దయచేసి ఇంటర్నెట్ తనిఖీ చేయండి."
            AppLanguage.HINDI -> "नेटवर्क त्रुटि। कृपया अपना इंटरनेट कनेक्शन जांचें।"
            AppLanguage.KANNADA -> "ನೆಟ್‌ವರ್ಕ್ ದೋಷ. ದಯವಿಟ್ಟು ನಿಮ್ಮ ಇಂಟರ್ನೆಟ್ ಸಂಪರ್ಕ ಪರಿಶೀಲಿಸಿ."
        }
        else -> when (language) {
            AppLanguage.ENGLISH -> "Voice input paused. Please try again or type your message."
            AppLanguage.TELUGU -> "వాయిస్ ఇన్‌పుట్ ఆగిపోయింది. మళ్ళీ ప్రయత్నించండి లేదా టైప్ చేయండి."
            AppLanguage.HINDI -> "वॉइस इनपुट रुक गया। कृपया पुनः प्रयास करें या टाइप करें।"
            AppLanguage.KANNADA -> "ಧ್ವನಿ ಇನ್‌ಪುಟ್ ನಿಂತಿದೆ. ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ ಅಥವಾ ಟೈಪ್ ಮಾಡಿ."
        }
    }

    fun release() {
        try {
            speechRecognizer?.destroy()
            speechRecognizer = null
            textToSpeech?.stop()
            textToSpeech?.shutdown()
            textToSpeech = null
        } catch (e: Exception) {
            Log.w(TAG, "VoiceAssistant release warning", e)
        }
    }
}

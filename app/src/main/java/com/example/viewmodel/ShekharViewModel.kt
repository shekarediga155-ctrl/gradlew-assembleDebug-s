package com.example.viewmodel

import android.app.Application
import android.net.Uri
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.GeminiAiService
import com.example.data.ChatMessageEntity
import com.example.data.PreferencesRepository
import com.example.data.SavedDocumentEntity
import com.example.data.SavedMediaEntity
import com.example.data.ShekharDatabase
import com.example.data.VerifiedResources
import com.example.model.AiStreamState
import com.example.model.AppLanguage
import com.example.model.MediaEditState
import com.example.model.PlanTier
import com.example.model.ServiceSection
import com.example.model.UserPreferences
import com.example.model.VerifiedResource
import com.example.model.VoiceUiState
import com.example.ui.utils.copyDocumentToUri
import com.example.ui.utils.exportEditedImageToUri
import com.example.ui.utils.loadScaledBitmap
import com.example.ui.utils.queryDocumentMeta
import com.example.ui.utils.readTextPreviewFromUri
import com.example.ui.utils.tryTakePersistableReadPermission
import com.example.voice.VoiceAssistantManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "ShekharViewModel"

@OptIn(ExperimentalCoroutinesApi::class)
class ShekharViewModel(application: Application) : AndroidViewModel(application) {

    private val db = ShekharDatabase.getInstance(application)
    private val prefsRepo = PreferencesRepository(application)
    private val aiService = GeminiAiService()

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserPreferences()
    )

    private val _activeChatSection = MutableStateFlow(ServiceSection.GENERAL)
    val activeChatSection: StateFlow<ServiceSection> = _activeChatSection.asStateFlow()

    val activeMessages: StateFlow<List<ChatMessageEntity>> = _activeChatSection
        .flatMapLatest { section -> db.chatDao().observeMessagesForSection(section.key) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _aiStreamState = MutableStateFlow<AiStreamState>(AiStreamState.Idle)
    val aiStreamState: StateFlow<AiStreamState> = _aiStreamState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<VerifiedResource>>(emptyList())
    val searchResults: StateFlow<List<VerifiedResource>> = _searchResults.asStateFlow()

    val savedMedia: StateFlow<List<SavedMediaEntity>> = db.mediaDao().observeAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val savedDocuments: StateFlow<List<SavedDocumentEntity>> = db.documentDao().observeAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _selectedMediaId = MutableStateFlow<Long?>(null)
    val selectedMediaId: StateFlow<Long?> = _selectedMediaId.asStateFlow()

    private val _mediaEditState = MutableStateFlow(MediaEditState())
    val mediaEditState: StateFlow<MediaEditState> = _mediaEditState.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _pendingChatImageUri = MutableStateFlow<String?>(null)
    val pendingChatImageUri: StateFlow<String?> = _pendingChatImageUri.asStateFlow()

    private val _lastVoiceReply = MutableStateFlow<String?>(null)
    val lastVoiceReply: StateFlow<String?> = _lastVoiceReply.asStateFlow()

    private val _documentPreviewText = MutableStateFlow<Pair<String, String>?>(null)
    val documentPreviewText: StateFlow<Pair<String, String>?> = _documentPreviewText.asStateFlow()

    // --- Translator state ---
    private val _translatorSource = MutableStateFlow(AppLanguage.ENGLISH)
    val translatorSource: StateFlow<AppLanguage> = _translatorSource.asStateFlow()

    private val _translatorTarget = MutableStateFlow(AppLanguage.TELUGU)
    val translatorTarget: StateFlow<AppLanguage> = _translatorTarget.asStateFlow()

    private val _translatedText = MutableStateFlow("")
    val translatedText: StateFlow<String> = _translatedText.asStateFlow()

    private val _translatorState = MutableStateFlow<AiStreamState>(AiStreamState.Idle)
    val translatorState: StateFlow<AiStreamState> = _translatorState.asStateFlow()

    // --- Voice Typing state ---
    private var voiceTypingActive = false
    private val _dictatedText = MutableStateFlow("")
    val dictatedText: StateFlow<String> = _dictatedText.asStateFlow()

    private val voiceManager = VoiceAssistantManager(
        context = application,
        onFinalCommand = { command ->
            if (voiceTypingActive) {
                voiceTypingActive = false
            } else if (preferences.value.voiceEnabled) {
                sendMessage(
                    prompt = command,
                    section = _activeChatSection.value,
                    speakReplyOverride = preferences.value.autoSpeakReplies,
                    isVoiceCommand = true
                )
            }
        }
    )
    val voiceState: StateFlow<VoiceUiState> = voiceManager.state

    // --- Preferences ---
    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch { prefsRepo.setLanguage(language) }
    }

    fun setVoiceEnabled(enabled: Boolean) {
        if (!enabled) {
            voiceManager.stopListening()
            voiceManager.stopSpeaking()
        }
        viewModelScope.launch { prefsRepo.setVoiceEnabled(enabled) }
    }

    fun setAutoSpeakReplies(enabled: Boolean) {
        if (!enabled) voiceManager.stopSpeaking()
        viewModelScope.launch { prefsRepo.setAutoSpeakReplies(enabled) }
    }

    fun setSaveChatHistory(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setSaveChatHistory(enabled) }
    }

    fun confirmPlanSelection(plan: PlanTier) {
        viewModelScope.launch {
            prefsRepo.setSelectedPlanWithConsent(plan)
            _statusMessage.value = when (plan) {
                PlanTier.FREE -> "Free plan active. Essential AI features are free."
                PlanTier.PREMIUM_MONTHLY -> "Selected ₹99/month preview. No payment has been charged."
                PlanTier.PREMIUM_YEARLY -> "Selected ₹799/year preview. No payment has been charged."
            }
        }
    }

    // --- Search ---
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        _searchResults.value = VerifiedResources.search(query)
    }

    // --- Chat & AI ---
    fun setActiveChatSection(section: ServiceSection) {
        _activeChatSection.value = section
        _aiStreamState.value = AiStreamState.Idle
    }

    fun setPendingChatImage(uri: Uri?) {
        _pendingChatImageUri.value = uri?.toString()
    }

    fun sendMessage(
        prompt: String,
        section: ServiceSection = _activeChatSection.value,
        imageUriString: String? = _pendingChatImageUri.value,
        speakReplyOverride: Boolean? = null,
        isVoiceCommand: Boolean = false
    ) {
        val cleanPrompt = prompt.trim()
        if (cleanPrompt.isEmpty()) return

        _activeChatSection.value = section
        _pendingChatImageUri.value = null

        val lang = preferences.value.language
        val shouldPersist = preferences.value.saveChatHistory
        val historySnapshot = activeMessages.value

        viewModelScope.launch {
            _aiStreamState.value = AiStreamState.Loading
            try {
                if (shouldPersist) {
                    db.chatDao().insertMessage(
                        ChatMessageEntity(
                            sectionKey = section.key,
                            isFromUser = true,
                            text = cleanPrompt,
                            isAiGenerated = false,
                            attachedImageUri = imageUriString
                        )
                    )
                }

                val bitmap = imageUriString?.let {
                    loadScaledBitmap(getApplication(), Uri.parse(it), maxDimPx = 1024)
                }

                val reply = aiService.streamReply(
                    prompt = cleanPrompt,
                    history = historySnapshot,
                    language = lang,
                    section = section,
                    attachedImage = bitmap,
                    onChunk = { accumulated ->
                        _aiStreamState.value = AiStreamState.Streaming(accumulated)
                        if (isVoiceCommand) _lastVoiceReply.value = accumulated
                    }
                )

                if (reply.isNotBlank()) {
                    if (shouldPersist) {
                        db.chatDao().insertMessage(
                            ChatMessageEntity(
                                sectionKey = section.key,
                                isFromUser = false,
                                text = reply,
                                isAiGenerated = true
                            )
                        )
                    }
                    if (isVoiceCommand) {
                        _lastVoiceReply.value = reply
                    }
                    _aiStreamState.value = AiStreamState.Idle
                    val shouldSpeak = speakReplyOverride ?: (isVoiceCommand && preferences.value.autoSpeakReplies)
                    if (shouldSpeak && preferences.value.voiceEnabled) {
                        voiceManager.speak(reply, lang)
                    }
                } else {
                    _aiStreamState.value = AiStreamState.Error(
                        message = "The AI returned an empty response. Please try again.",
                        lastPrompt = cleanPrompt
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI generation timed out", e)
                _aiStreamState.value = AiStreamState.Error(
                    message = when (lang) {
                        AppLanguage.ENGLISH -> "Response timed out. Please check your connection and tap Retry."
                        AppLanguage.TELUGU -> "సమాధానం ఆలస్యమైంది. ఇంటర్నెట్ తనిఖీ చేసి మళ్ళీ ప్రయత్నించండి."
                        AppLanguage.HINDI -> "उत्तर में समय अधिक लगा। कृपया इंटरनेट जांचें और पुनः प्रयास करें।"
                        AppLanguage.KANNADA -> "ಉತ್ತರ ಬರಲು ಸಮಯ ಹೆಚ್ಚಾಯಿತು. ಇಂಟರ್ನೆಟ್ ಪರಿಶೀಲಿಸಿ ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ."
                    },
                    lastPrompt = cleanPrompt
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI generation failed", e)
                _aiStreamState.value = AiStreamState.Error(
                    message = e.localizedMessage ?: "Unable to reach AI service. Please try again.",
                    lastPrompt = cleanPrompt
                )
            }
        }
    }

    fun clearChatSection(section: ServiceSection) {
        viewModelScope.launch {
            db.chatDao().clearSection(section.key)
            _aiStreamState.value = AiStreamState.Idle
            _statusMessage.value = "Chat history cleared."
        }
    }

    fun clearAllUserData() {
        viewModelScope.launch {
            db.chatDao().clearAll()
            db.mediaDao().clearAll()
            db.documentDao().clearAll()
            prefsRepo.resetAllPreferences()
            _selectedMediaId.value = null
            _mediaEditState.value = MediaEditState()
            _lastVoiceReply.value = null
            _statusMessage.value = "All app-saved local records were cleared. Your original device files were untouched."
        }
    }

    fun dismissAiError() {
        _aiStreamState.value = AiStreamState.Idle
    }

    // --- Voice ---
    fun startVoiceListening() {
        voiceTypingActive = false
        if (!preferences.value.voiceEnabled) {
            _statusMessage.value = "Voice features are currently turned off in Privacy settings."
            return
        }
        voiceManager.startListening(preferences.value.language)
    }

    fun startVoiceTypingDictation() {
        voiceTypingActive = true
        if (!preferences.value.voiceEnabled) {
            _statusMessage.value = "Voice features are currently turned off in Privacy settings."
            return
        }
        voiceManager.startListening(preferences.value.language)
    }

    fun updateDictatedText(text: String) {
        _dictatedText.value = text
    }

    fun stopVoiceListening() = voiceManager.stopListening()
    fun speakText(text: String) {
        if (preferences.value.voiceEnabled) {
            voiceManager.speak(text, preferences.value.language)
        }
    }
    fun speakInLanguage(text: String, language: AppLanguage) {
        if (preferences.value.voiceEnabled) {
            voiceManager.speak(text, language)
        }
    }
    fun stopSpeaking() = voiceManager.stopSpeaking()
    fun clearVoiceError() = voiceManager.clearError()

    // --- Translator ---
    fun setTranslatorSource(lang: AppLanguage) {
        _translatorSource.value = lang
    }

    fun setTranslatorTarget(lang: AppLanguage) {
        _translatorTarget.value = lang
    }

    fun swapTranslatorLanguages() {
        val oldSrc = _translatorSource.value
        _translatorSource.value = _translatorTarget.value
        _translatorTarget.value = oldSrc
    }

    fun dismissTranslatorError() {
        _translatorState.value = AiStreamState.Idle
    }

    fun translate(sourceText: String) {
        val clean = sourceText.trim()
        if (clean.isEmpty()) return
        val src = _translatorSource.value
        val tgt = _translatorTarget.value
        viewModelScope.launch {
            _translatorState.value = AiStreamState.Loading
            _translatedText.value = ""
            try {
                val result = aiService.translateText(
                    sourceText = clean,
                    sourceLanguage = src,
                    targetLanguage = tgt,
                    onChunk = { partial ->
                        _translatedText.value = partial
                        _translatorState.value = AiStreamState.Streaming(partial)
                    }
                )
                if (result.isNotBlank()) {
                    _translatedText.value = result
                    _translatorState.value = AiStreamState.Idle
                } else {
                    _translatorState.value = AiStreamState.Error("Empty translation returned. Please try again.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Translation timed out", e)
                _translatorState.value = AiStreamState.Error("Translation timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Translation failed", e)
                _translatorState.value = AiStreamState.Error(e.localizedMessage ?: "Translation failed.")
            }
        }
    }

    // --- Media (Photo Picker) ---
    fun addMediaUri(uri: Uri, isVideo: Boolean) {
        viewModelScope.launch {
            tryTakePersistableReadPermission(getApplication(), uri)
            val meta = queryDocumentMeta(getApplication(), uri)
            val id = db.mediaDao().insert(
                SavedMediaEntity(
                    uriString = uri.toString(),
                    displayName = meta.displayName.ifBlank { if (isVideo) "Video" else "Photo" },
                    isVideo = isVideo
                )
            )
            _selectedMediaId.value = id
            _mediaEditState.value = MediaEditState()
        }
    }

    fun selectMedia(id: Long?) {
        _selectedMediaId.value = id
        _mediaEditState.value = MediaEditState()
    }

    fun updateMediaEdit(transform: (MediaEditState) -> MediaEditState) {
        _mediaEditState.value = transform(_mediaEditState.value)
    }

    fun exportSelectedPhoto(destinationUri: Uri) {
        val id = _selectedMediaId.value ?: return
        val item = savedMedia.value.firstOrNull { it.id == id } ?: return
        viewModelScope.launch {
            val ok = exportEditedImageToUri(
                context = getApplication(),
                sourceUri = Uri.parse(item.uriString),
                destinationUri = destinationUri,
                editState = _mediaEditState.value
            )
            _statusMessage.value = if (ok) {
                "Edited photo saved successfully."
            } else {
                "Could not save photo. Please try a different location."
            }
        }
    }

    fun exportMediaCopy(item: SavedMediaEntity, destinationUri: Uri) {
        viewModelScope.launch {
            val ok = copyDocumentToUri(
                context = getApplication(),
                sourceUri = Uri.parse(item.uriString),
                destinationUri = destinationUri
            )
            _statusMessage.value = if (ok) {
                "Media file saved successfully."
            } else {
                "Could not export media file."
            }
        }
    }

    fun removeMediaReference(id: Long) {
        viewModelScope.launch {
            db.mediaDao().deleteById(id)
            if (_selectedMediaId.value == id) _selectedMediaId.value = null
            _statusMessage.value = "Removed from SHEKHAR BHAI. Original device file is safe."
        }
    }

    // --- Documents (SAF) ---
    fun addDocumentUri(uri: Uri) {
        viewModelScope.launch {
            tryTakePersistableReadPermission(getApplication(), uri)
            val meta = queryDocumentMeta(getApplication(), uri)
            db.documentDao().insert(
                SavedDocumentEntity(
                    uriString = uri.toString(),
                    displayName = meta.displayName,
                    mimeType = meta.mimeType,
                    sizeBytes = meta.sizeBytes
                )
            )
            _statusMessage.value = "Added \"${meta.displayName}\"."
        }
    }

    fun previewTextDocument(doc: SavedDocumentEntity) {
        viewModelScope.launch {
            val content = readTextPreviewFromUri(getApplication(), Uri.parse(doc.uriString))
            if (!content.isNullOrBlank()) {
                _documentPreviewText.value = doc.displayName to content
            } else {
                _statusMessage.value = "No inline text preview available for this file type."
            }
        }
    }

    fun dismissDocumentPreview() {
        _documentPreviewText.value = null
    }

    fun exportDocumentCopy(doc: SavedDocumentEntity, destinationUri: Uri) {
        viewModelScope.launch {
            val ok = copyDocumentToUri(
                context = getApplication(),
                sourceUri = Uri.parse(doc.uriString),
                destinationUri = destinationUri
            )
            _statusMessage.value = if (ok) {
                "Document saved successfully."
            } else {
                "Could not save document copy."
            }
        }
    }

    fun removeDocumentReference(id: Long) {
        viewModelScope.launch {
            db.documentDao().deleteById(id)
            _statusMessage.value = "Removed from list. Original device file is untouched."
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    override fun onCleared() {
        super.onCleared()
        voiceManager.release()
    }
}

package com.example.model

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val englishName: String,
    val bcp47Locale: String
) {
    ENGLISH("en", "English", "English", "en-IN"),
    TELUGU("te", "తెలుగు", "Telugu", "te-IN"),
    HINDI("hi", "हिन्दी", "Hindi", "hi-IN"),
    KANNADA("kn", "ಕನ್ನಡ", "Kannada", "kn-IN");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class ServiceSection(val key: String) {
    GENERAL("general"),
    EDUCATION("education"),
    JOBS("jobs"),
    SCHEMES("schemes"),
    SAFETY("safety"),
    HEALTH("health"),
    MEDIA("media"),
    DOCUMENTS("documents");

    companion object {
        fun fromKey(key: String?): ServiceSection =
            entries.firstOrNull { it.key == key } ?: GENERAL

        val primarySeven: List<ServiceSection> = listOf(
            EDUCATION, JOBS, SCHEMES, SAFETY, HEALTH, MEDIA, DOCUMENTS
        )
    }
}

enum class PlanTier(val id: String, val monthlyPriceInr: Int, val yearlyPriceInr: Int) {
    FREE("free", 0, 0),
    PREMIUM_MONTHLY("premium_monthly", 99, 0),
    PREMIUM_YEARLY("premium_yearly", 0, 799);

    companion object {
        fun fromId(id: String?): PlanTier =
            entries.firstOrNull { it.id == id } ?: FREE
    }
}

data class UserPreferences(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val voiceEnabled: Boolean = true,
    val autoSpeakReplies: Boolean = true,
    val saveChatHistory: Boolean = true,
    val selectedPlan: PlanTier = PlanTier.FREE,
    val hasAcknowledgedSafetyNotice: Boolean = false
)

data class VerifiedResource(
    val id: String,
    val section: ServiceSection,
    val titleEn: String,
    val titleTe: String,
    val titleHi: String,
    val titleKn: String = titleEn,
    val summaryEn: String,
    val summaryTe: String,
    val summaryHi: String,
    val summaryKn: String = summaryEn,
    val sourceOrg: String,
    val url: String? = null,
    val phoneNumber: String? = null
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> titleEn
        AppLanguage.TELUGU -> titleTe
        AppLanguage.HINDI -> titleHi
        AppLanguage.KANNADA -> titleKn
    }

    fun summary(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> summaryEn
        AppLanguage.TELUGU -> summaryTe
        AppLanguage.HINDI -> summaryHi
        AppLanguage.KANNADA -> summaryKn
    }
}

data class MediaEditState(
    val rotationDegrees: Float = 0f,
    val brightness: Float = 0f, // -100f..100f
    val contrast: Float = 1f,   // 0.5f..1.8f
    val grayscale: Boolean = false,
    val warmTint: Boolean = false
)

sealed interface AiStreamState {
    data object Idle : AiStreamState
    data object Loading : AiStreamState
    data class Streaming(val partialText: String) : AiStreamState
    data class Error(val message: String, val lastPrompt: String? = null) : AiStreamState
}

data class VoiceUiState(
    val isListening: Boolean = false,
    val isSpeaking: Boolean = false,
    val partialTranscript: String = "",
    val lastTranscript: String = "",
    val errorMessage: String? = null
)

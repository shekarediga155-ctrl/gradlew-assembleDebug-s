package com.example.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.data.ChatMessageEntity
import com.example.model.AppLanguage
import com.example.model.ServiceSection
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout

private const val TAG = "GeminiAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class GeminiAiService {

    private fun systemPromptFor(language: AppLanguage, section: ServiceSection): String {
        val langRule = when (language) {
            AppLanguage.ENGLISH -> "Respond in clear, simple, respectful English suitable for Indian students, adults, and senior citizens."
            AppLanguage.TELUGU -> "స్పష్టమైన, సులభమైన, మర్యాదపూర్వకమైన తెలుగు భాషలో మాత్రమే సమాధానం ఇవ్వండి. అవసరమైతే అధికారిక పోర్టల్ పేర్లు ఇంగ్లీషులో ఉంచవచ్చు."
            AppLanguage.HINDI -> "स्पष्ट, सरल और सम्मानजनक हिंदी भाषा में उत्तर दें। आवश्यकता होने पर आधिकारिक पोर्टल के नाम अंग्रेजी में लिख सकते हैं।"
            AppLanguage.KANNADA -> "ಸ್ಪಷ್ಟ, ಸರಳ ಮತ್ತು ಗೌರವಯುತ ಕನ್ನಡ ಭಾಷೆಯಲ್ಲಿ ಉತ್ತರಿಸಿ. ಅಗತ್ಯವಿದ್ದರೆ ಅಧಿಕೃತ ಪೋರ್ಟಲ್ ಹೆಸರುಗಳನ್ನು ಇಂಗ್ಲಿಷ್‌ನಲ್ಲಿ ಬರೆಯಬಹುದು."
        }
        val sectionRule = when (section) {
            ServiceSection.EDUCATION -> "Focus on clear step-by-step teaching, simple Indian curriculum examples, study tips, and verified portals like DIKSHA (diksha.gov.in), NCERT (ncert.nic.in), and NSP (scholarships.gov.in)."
            ServiceSection.JOBS -> "Focus on accurate career guidance, exam prep strategies (SSC, UPSC, State PSCs, Railways, Banking, IT), resume tips, and verified portals like NCS (ncs.gov.in) and Skill India Digital."
            ServiceSection.SCHEMES -> "Explain Indian government schemes clearly (purpose, typical eligibility, documents required, official application steps). Always advise verifying latest criteria on official portals like myscheme.gov.in, pmkisan.gov.in, pmjay.gov.in, or digilocker.gov.in."
            ServiceSection.SAFETY -> "Provide calm, practical, supportive safety guidance. Never pretend to be police or replace emergency services. Remind users of official Indian helplines when urgent: 112 (Emergency), 181 (Women Helpline), 1098 (Childline), 1930 (Cyber Crime)."
            ServiceSection.HEALTH -> "Provide only general wellness and health education. Never diagnose or prescribe medicine. Clearly encourage consulting a qualified doctor or free official eSanjeevani telemedicine (esanjeevani.mohfw.gov.in) and Tele-MANAS (14416) when needed."
            else -> "Be a helpful, trustworthy everyday AI assistant for everyone in India."
        }
        return """
            You are SHEKHAR BHAI, a safe, accessible, respectful multilingual AI assistant ("Made for India • Useful for Everyone").
            $langRule
            $sectionRule
            Strict integrity rules:
            - Be honest and never invent fake URLs, fake scheme payouts, fake phone numbers, or fake legal guarantees.
            - Keep answers well-structured, concise, and easy to read on a mobile screen.
            - Use plain clean bullet points without heavy markdown clutter.
            - When referring to laws, eligibility, or medical matters, remind the user to verify with official sources or professionals.
        """.trimIndent()
    }

    private fun createModel(
        modelName: String,
        level: ThinkingLevel,
        language: AppLanguage,
        section: ServiceSection
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        },
        systemInstruction = content {
            text(systemPromptFor(language, section))
        }
    )

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient failure; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun streamReply(
        prompt: String,
        history: List<ChatMessageEntity>,
        language: AppLanguage,
        section: ServiceSection,
        attachedImage: Bitmap? = null,
        onChunk: (accumulatedText: String) -> Unit
    ): String {
        val primary = createModel("gemini-4-hydrogen", ThinkingLevel.LOW, language, section)
        val fallback = createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, language, section)

        val recentHistory: List<Content> = history.takeLast(12).mapNotNull { msg ->
            if (msg.text.isBlank()) null
            else content(role = if (msg.isFromUser) "user" else "model") {
                text(msg.text)
            }
        }

        val outgoingContent = content("user") {
            if (attachedImage != null) {
                image(attachedImage)
            }
            text(prompt)
        }

        return runWithFallback(primary, fallback) { model ->
            val accumulated = StringBuilder()
            if (attachedImage == null && recentHistory.isNotEmpty()) {
                val chat = model.startChat(history = recentHistory)
                chat.sendMessageStream(prompt).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        accumulated.append(delta)
                        onChunk(accumulated.toString())
                    }
                }
            } else {
                model.generateContentStream(outgoingContent).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        accumulated.append(delta)
                        onChunk(accumulated.toString())
                    }
                }
            }
            accumulated.toString()
        }
    }

    suspend fun translateText(
        sourceText: String,
        sourceLanguage: AppLanguage,
        targetLanguage: AppLanguage,
        onChunk: (String) -> Unit
    ): String {
        val systemText = """
            You are a precise, natural multilingual translator inside SHEKHAR BHAI.
            Translate accurately from ${sourceLanguage.englishName} to ${targetLanguage.englishName}.
            Output ONLY the translated text without quotes, notes, or extra commentary.
        """.trimIndent()

        val primary = Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            },
            systemInstruction = content { text(systemText) }
        )
        val fallback = Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = content { text(systemText) }
        )

        return runWithFallback(primary, fallback) { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(sourceText).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }
}

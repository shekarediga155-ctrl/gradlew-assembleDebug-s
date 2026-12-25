package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.Strings
import com.example.model.AiStreamState
import com.example.model.AppLanguage
import com.example.model.ServiceSection
import com.example.model.VoiceUiState
import com.example.ui.components.ErrorRetryBanner
import com.example.ui.components.LanguageSelectorRow
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.SourceBadge
import com.example.ui.theme.SaffronBright

@Composable
fun VoiceAssistantScreen(
    language: AppLanguage,
    voiceEnabled: Boolean,
    autoSpeakReplies: Boolean,
    voiceState: VoiceUiState,
    aiState: AiStreamState,
    lastVoiceReply: String?,
    onLanguageSelected: (AppLanguage) -> Unit,
    onToggleVoiceEnabled: (Boolean) -> Unit,
    onToggleAutoSpeak: (Boolean) -> Unit,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onSendVoiceCommand: (String) -> Unit,
    onSpeakReply: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onClearVoiceError: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var showPermissionRationale by remember { mutableStateOf(false) }

    val micPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) onStartListening()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "voice_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.18f,
        animationSpec = infiniteRepeatable(tween(750), RepeatMode.Reverse),
        label = "pulse_scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = Strings.voiceAssistant(language),
            subtitle = "${language.nativeLabel} • Speech & Voice",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                LanguageSelectorRow(selected = language, onSelect = onLanguageSelected)
            }

            // Master Voice Controls
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Enable Voice Features", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Turn microphone & voice replies on or off anytime.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Switch(
                                checked = voiceEnabled,
                                onCheckedChange = onToggleVoiceEnabled,
                                modifier = Modifier.testTag("voice_master_switch")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Speak Replies Aloud", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
                                Text("Reads AI answers naturally in ${language.englishName}.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Switch(
                                checked = autoSpeakReplies,
                                enabled = voiceEnabled,
                                onCheckedChange = onToggleAutoSpeak,
                                modifier = Modifier.testTag("voice_autospeak_switch")
                            )
                        }
                    }
                }
            }

            // Large Interactive Microphone Orb
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(164.dp)
                ) {
                    if (voiceState.isListening) {
                        Box(
                            modifier = Modifier
                                .size(152.dp)
                                .scale(pulseScale)
                                .clip(CircleShape)
                                .background(SaffronBright.copy(alpha = 0.22f))
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = when {
                            !voiceEnabled -> MaterialTheme.colorScheme.surfaceVariant
                            voiceState.isListening -> SaffronBright
                            else -> MaterialTheme.colorScheme.primary
                        },
                        shadowElevation = 6.dp,
                        modifier = Modifier
                            .size(116.dp)
                            .clip(CircleShape)
                            .clickable(enabled = voiceEnabled) {
                                if (voiceState.isListening) {
                                    onStopListening()
                                } else {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.RECORD_AUDIO
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) onStartListening()
                                    else showPermissionRationale = true
                                }
                            }
                            .testTag("voice_main_mic_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = when {
                                    !voiceEnabled -> Icons.Filled.MicOff
                                    voiceState.isListening -> Icons.Filled.Stop
                                    else -> Icons.Filled.Mic
                                },
                                contentDescription = if (voiceState.isListening) "Stop listening" else "Tap to speak",
                                tint = Color.White,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = when {
                        !voiceEnabled -> "Voice features are turned off."
                        voiceState.isListening -> when (language) {
                            AppLanguage.ENGLISH -> "Listening... Tap to stop"
                            AppLanguage.TELUGU -> "వింటున్నాను... ఆపడానికి నొక్కండి"
                            AppLanguage.HINDI -> "सुन रहा हूँ... रोकने के लिए टैप करें"
                            AppLanguage.KANNADA -> "ಕೇಳುತ್ತಿದ್ದೇನೆ... ನಿಲ್ಲಿಸಲು ಟ್ಯಾಪ್ ಮಾಡಿ"
                        }
                        else -> when (language) {
                            AppLanguage.ENGLISH -> "Tap the microphone & ask in ${language.englishName}"
                            AppLanguage.TELUGU -> "మైక్రోఫోన్ నొక్కి తెలుగులో అడగండి"
                            AppLanguage.HINDI -> "माइक्रोफ़ोन दबाएं और हिंदी में पूछें"
                            AppLanguage.KANNADA -> "ಮೈಕ್ರೊಫೋನ್ ಒತ್ತಿ ಕನ್ನಡದಲ್ಲಿ ಕೇಳಿ"
                        }
                    },
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (voiceState.partialTranscript.isNotBlank() || voiceState.lastTranscript.isNotBlank()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("You said:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = voiceState.partialTranscript.ifBlank { voiceState.lastTranscript },
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            if (voiceState.errorMessage != null) {
                item {
                    ErrorRetryBanner(
                        message = voiceState.errorMessage,
                        onDismiss = onClearVoiceError
                    )
                }
            }

            if (aiState is AiStreamState.Loading) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                        Text("Preparing answer...", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            if (!lastVoiceReply.isNullOrBlank()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SourceBadge(isVerifiedOfficial = false, language = language)
                            Text(text = lastVoiceReply, style = MaterialTheme.typography.bodyLarge)
                            Button(
                                onClick = {
                                    if (voiceState.isSpeaking) onStopSpeaking()
                                    else onSpeakReply(lastVoiceReply)
                                },
                                modifier = Modifier.heightIn(min = 48.dp).testTag("voice_speak_button")
                            ) {
                                Icon(
                                    imageVector = if (voiceState.isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (voiceState.isSpeaking) "Stop Voice" else "Listen Again")
                            }
                        }
                    }
                }
            }

            // Sample tap-to-try voice commands
            item {
                Text(
                    text = "Try saying or tap a command:",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            items(Strings.quickPrompts(ServiceSection.GENERAL, language)) { sample ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSendVoiceCommand(sample) }
                ) {
                    Text(sample, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
                }
            }
        }
    }

    if (showPermissionRationale) {
        AlertDialog(
            onDismissRequest = { showPermissionRationale = false },
            title = { Text("Microphone Permission") },
            text = {
                Text("SHEKHAR BHAI asks for microphone access only when you tap the mic to speak your question. Audio is never recorded in the background.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPermissionRationale = false
                        micPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    }
                ) { Text("Allow & Listen") }
            },
            dismissButton = {
                TextButton(onClick = { showPermissionRationale = false }) { Text("Not now") }
            }
        )
    }
}

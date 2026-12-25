package com.example.ui.screens

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.SavedDocumentEntity
import com.example.data.SavedMediaEntity
import com.example.model.AiStreamState
import com.example.model.AppLanguage
import com.example.model.VoiceUiState
import com.example.ui.components.ErrorRetryBanner
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.SourceBadge
import com.example.ui.utils.formatFileSize
import com.example.ui.utils.openDocumentWithViewer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun LanguageTranslatorScreen(
    appLanguage: AppLanguage,
    sourceLanguage: AppLanguage,
    targetLanguage: AppLanguage,
    translatedText: String,
    streamState: AiStreamState,
    onSelectSource: (AppLanguage) -> Unit,
    onSelectTarget: (AppLanguage) -> Unit,
    onSwapLanguages: () -> Unit,
    onTranslate: (String) -> Unit,
    onSpeakTarget: (String, AppLanguage) -> Unit,
    onDismissError: () -> Unit,
    onFeedback: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = when (appLanguage) {
                AppLanguage.ENGLISH -> "Language Translator"
                AppLanguage.TELUGU -> "భాష అనువాదం"
                AppLanguage.HINDI -> "भाषा अनुवादक"
                AppLanguage.KANNADA -> "ಭಾಷಾ ಅನುವಾದಕ"
            },
            subtitle = "English • తెలుగు • हिन्दी • ಕನ್ನಡ",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("From", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            AppLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = lang == sourceLanguage,
                                    onClick = { onSelectSource(lang) },
                                    label = { Text(lang.nativeLabel, maxLines = 1) },
                                    modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            FilledTonalButton(
                                onClick = onSwapLanguages,
                                modifier = Modifier.heightIn(min = 48.dp).testTag("translator_swap_button")
                            ) {
                                Icon(Icons.Filled.SwapHoriz, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Swap")
                            }
                        }

                        Text("To", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            AppLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = lang == targetLanguage,
                                    onClick = { onSelectTarget(lang) },
                                    label = { Text(lang.nativeLabel, maxLines = 1) },
                                    modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    label = { Text("Enter text in ${sourceLanguage.nativeLabel}") },
                    minLines = 3,
                    maxLines = 6,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("translator_input")
                )
            }

            item {
                Button(
                    onClick = { onTranslate(inputText.trim()) },
                    enabled = inputText.isNotBlank() && streamState !is AiStreamState.Loading,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).testTag("translator_submit_button")
                ) {
                    if (streamState is AiStreamState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = Color.White)
                    } else {
                        Icon(Icons.Filled.Translate, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Translate to ${targetLanguage.nativeLabel}")
                }
            }

            if (streamState is AiStreamState.Error) {
                item {
                    ErrorRetryBanner(
                        message = streamState.message,
                        onRetry = { onTranslate(inputText.trim()) },
                        onDismiss = onDismissError
                    )
                }
            }

            if (translatedText.isNotBlank()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            SourceBadge(isVerifiedOfficial = false, language = appLanguage)
                            Text(
                                text = translatedText,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        copyToClipboard(context, translatedText)
                                        onFeedback("Translation copied.")
                                    },
                                    modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Copy")
                                }
                                FilledTonalButton(
                                    onClick = { onSpeakTarget(translatedText, targetLanguage) },
                                    modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Listen")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VoiceTypingScreen(
    language: AppLanguage,
    voiceEnabled: Boolean,
    voiceState: VoiceUiState,
    dictatedText: String,
    onDictatedTextChange: (String) -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onStartDictation: () -> Unit,
    onStopDictation: () -> Unit,
    onClearVoiceError: () -> Unit,
    onFeedback: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showClearDialog by remember { mutableStateOf(false) }

    val micPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) onStartDictation()
    }

    val saveTextLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/plain")
    ) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val ok = withContext(Dispatchers.IO) {
                    try {
                        context.contentResolver.openOutputStream(uri)?.use { out ->
                            out.write(dictatedText.toByteArray(Charsets.UTF_8))
                        } != null
                    } catch (e: Exception) {
                        false
                    }
                }
                onFeedback(if (ok) "Note saved successfully." else "Could not save note.")
            }
        }
    }

    LaunchedEffect(voiceState.lastTranscript) {
        if (voiceState.lastTranscript.isNotBlank()) {
            val next = if (dictatedText.isBlank()) voiceState.lastTranscript
            else "$dictatedText ${voiceState.lastTranscript}"
            onDictatedTextChange(next)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = when (language) {
                AppLanguage.ENGLISH -> "Voice Typing"
                AppLanguage.TELUGU -> "వాయిస్ టైపింగ్"
                AppLanguage.HINDI -> "वॉइस टाइपिंग"
                AppLanguage.KANNADA -> "ಧ್ವನಿ ಟೈಪಿಂಗ್"
            },
            subtitle = "Dictate in ${language.nativeLabel}",
            onBack = onBack,
            trailing = {
                IconButton(
                    onClick = { showClearDialog = true },
                    enabled = dictatedText.isNotBlank()
                ) {
                    Icon(Icons.Filled.DeleteOutline, contentDescription = "Clear text")
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                    AppLanguage.entries.forEach { lang ->
                        FilterChip(
                            selected = lang == language,
                            onClick = { onLanguageSelected(lang) },
                            label = { Text(lang.nativeLabel, maxLines = 1) },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                        )
                    }
                }
            }

            if (voiceState.errorMessage != null) {
                item {
                    ErrorRetryBanner(message = voiceState.errorMessage, onDismiss = onClearVoiceError)
                }
            }

            item {
                OutlinedTextField(
                    value = dictatedText,
                    onValueChange = onDictatedTextChange,
                    label = {
                        Text(
                            if (voiceState.isListening) voiceState.partialTranscript.ifBlank { "Listening..." }
                            else "Speak or edit your note here..."
                        )
                    },
                    minLines = 8,
                    maxLines = 16,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().testTag("voice_typing_notepad")
                )
            }

            item {
                Button(
                    onClick = {
                        if (!voiceEnabled) {
                            onFeedback("Enable Voice features in Privacy settings first.")
                            return@Button
                        }
                        if (voiceState.isListening) {
                            onStopDictation()
                        } else {
                            val granted = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (granted) onStartDictation()
                            else micPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp).testTag("voice_typing_mic_button")
                ) {
                    Icon(
                        imageVector = if (voiceState.isListening) Icons.Filled.Stop else Icons.Filled.Mic,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (voiceState.isListening) "Stop Listening" else "Tap to Dictate (${language.nativeLabel})")
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            copyToClipboard(context, dictatedText)
                            onFeedback("Copied to clipboard.")
                        },
                        enabled = dictatedText.isNotBlank(),
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Copy")
                    }
                    FilledTonalButton(
                        onClick = {
                            val share = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, dictatedText)
                                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            }
                            try {
                                context.startActivity(Intent.createChooser(share, "Share note"))
                            } catch (e: Exception) {
                                onFeedback("No app available to share this note.")
                            }
                        },
                        enabled = dictatedText.isNotBlank(),
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Share")
                    }
                    FilledTonalButton(
                        onClick = { saveTextLauncher.launch("shekhar_bhai_note_${System.currentTimeMillis()}.txt") },
                        enabled = dictatedText.isNotBlank(),
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Save")
                    }
                }
            }
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear note?") },
            text = { Text("Clear the text inside this Voice Typing notepad?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDialog = false
                        onDictatedTextChange("")
                    }
                ) { Text("Clear", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
fun DownloadCenterScreen(
    language: AppLanguage,
    mediaItems: List<SavedMediaEntity>,
    documents: List<SavedDocumentEntity>,
    onOpenMediaStudio: () -> Unit,
    onOpenDocuments: () -> Unit,
    onExportDoc: (SavedDocumentEntity, Uri) -> Unit,
    onExportMedia: (SavedMediaEntity, Uri) -> Unit,
    onFeedback: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var pendingDoc by remember { mutableStateOf<SavedDocumentEntity?>(null) }
    var pendingMedia by remember { mutableStateOf<SavedMediaEntity?>(null) }

    val docExporter = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument(pendingDoc?.mimeType ?: "*/*")
    ) { dest ->
        val doc = pendingDoc
        pendingDoc = null
        if (dest != null && doc != null) onExportDoc(doc, dest)
    }

    val mediaExporter = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument(if (pendingMedia?.isVideo == true) "video/mp4" else "image/jpeg")
    ) { dest ->
        val item = pendingMedia
        pendingMedia = null
        if (dest != null && item != null) onExportMedia(item, dest)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = when (language) {
                AppLanguage.ENGLISH -> "Download Center"
                AppLanguage.TELUGU -> "డౌన్‌లోడ్లు"
                AppLanguage.HINDI -> "डाउनलोड केंद्र"
                AppLanguage.KANNADA -> "ಡೌನ್‌ಲೋಡ್ ಕೇಂದ್ರ"
            },
            subtitle = "Permitted exports & saved shortcuts",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = onOpenMediaStudio,
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.Filled.Image, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Media (${mediaItems.size})")
                    }
                    FilledTonalButton(
                        onClick = onOpenDocuments,
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                    ) {
                        Icon(Icons.Filled.Description, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Docs (${documents.size})")
                    }
                }
            }

            if (mediaItems.isEmpty() && documents.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.Download, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            }
                            Text("Nothing saved yet", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                "Select photos, videos, or documents to save permitted copies anywhere on your phone.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            items(documents, key = { "d_${it.id}" }) { doc ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Filled.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(doc.displayName, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                            Text(formatFileSize(doc.sizeBytes), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        FilledTonalButton(
                            onClick = {
                                pendingDoc = doc
                                docExporter.launch(doc.displayName)
                            },
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) { Text("Save") }
                    }
                }
            }

            items(mediaItems, key = { "m_${it.id}" }) { item ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                        .clickable {
                            if (!openDocumentWithViewer(context, item.uriString, if (item.isVideo) "video/*" else "image/*")) {
                                onFeedback("No viewer found for this media file.")
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Filled.Image, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.displayName, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                            Text(if (item.isVideo) "Video" else "Photo", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        FilledTonalButton(
                            onClick = {
                                pendingMedia = item
                                mediaExporter.launch("shekhar_bhai_${item.displayName}")
                            },
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) { Text("Save") }
                    }
                }
            }
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    cm?.setPrimaryClip(ClipData.newPlainText("SHEKHAR BHAI", text))
}

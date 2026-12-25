package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.RotateRight
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.PermMedia
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.SavedMediaEntity
import com.example.data.Strings
import com.example.model.AppLanguage
import com.example.model.MediaEditState
import com.example.model.ServiceSection
import com.example.ui.components.ScreenTopBar
import com.example.ui.utils.buildColorMatrix
import com.example.ui.utils.openDocumentWithViewer

@Composable
fun MediaScreen(
    language: AppLanguage,
    mediaItems: List<SavedMediaEntity>,
    selectedMediaId: Long?,
    editState: MediaEditState,
    onAddMedia: (Uri, Boolean) -> Unit,
    onSelectMedia: (Long?) -> Unit,
    onUpdateEdit: ((MediaEditState) -> MediaEditState) -> Unit,
    onExportEditedPhoto: (Uri) -> Unit,
    onExportMediaCopy: (SavedMediaEntity, Uri) -> Unit,
    onDeleteMedia: (Long) -> Unit,
    onAskAiAboutPhoto: (Uri) -> Unit,
    onFeedback: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var pendingDelete by remember { mutableStateOf<SavedMediaEntity?>(null) }

    val selectedItem = mediaItems.firstOrNull { it.id == selectedMediaId } ?: mediaItems.firstOrNull()

    val pickPhotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onAddMedia(uri, false)
    }

    val pickVideoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onAddMedia(uri, true)
    }

    val savePhotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/jpeg")
    ) { destUri ->
        if (destUri != null) onExportEditedPhoto(destUri)
    }

    val saveVideoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("video/mp4")
    ) { destUri ->
        if (destUri != null && selectedItem != null) {
            onExportMediaCopy(selectedItem, destUri)
        }
    }

    // Compose ColorMatrix built from Android ColorMatrix so preview matches exported JPEG exactly.
    val previewColorFilter = remember(editState) {
        val cm: android.graphics.ColorMatrix = buildColorMatrix(editState)
        ColorFilter.colorMatrix(ColorMatrix(cm.array))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScreenTopBar(
            title = Strings.sectionTitle(ServiceSection.MEDIA, language),
            subtitle = "Zero-permission Photo Picker • Private to you",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Picker action row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            pickPhotoLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("media_pick_photo_button")
                    ) {
                        Icon(Icons.Filled.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Select Photo")
                    }
                    FilledTonalButton(
                        onClick = {
                            pickVideoLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.VideoOnly)
                            )
                        },
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("media_pick_video_button")
                    ) {
                        Icon(Icons.Filled.VideoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Select Video")
                    }
                }
            }

            if (mediaItems.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PermMedia,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(48.dp)
                            )
                            Text("No media selected yet", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                "SHEKHAR BHAI never scans your gallery in the background. Choose only the photos or videos you want to view, edit, or download.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                // Horizontal selector strip
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(mediaItems, key = { it.id }) { item ->
                            val isSelected = selectedItem?.id == item.id
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .border(
                                        width = if (isSelected) 2.5.dp else 1.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                    .clickable { onSelectMedia(item.id) }
                                    .testTag("media_thumb_${item.id}")
                            ) {
                                AsyncImage(
                                    model = Uri.parse(item.uriString),
                                    contentDescription = item.displayName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                                if (item.isVideo) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(Color.Black.copy(alpha = 0.35f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = "Video", tint = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }

                if (selectedItem != null) {
                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = selectedItem.displayName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { pendingDelete = selectedItem },
                                        modifier = Modifier.testTag("media_remove_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.DeleteOutline,
                                            contentDescription = "Remove from app list",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(4f / 3f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(MaterialTheme.colorScheme.surfaceVariant),
                                    contentAlignment = Alignment.Center
                                ) {
                                    AsyncImage(
                                        model = Uri.parse(selectedItem.uriString),
                                        contentDescription = selectedItem.displayName,
                                        contentScale = ContentScale.Fit,
                                        colorFilter = if (!selectedItem.isVideo) previewColorFilter else null,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .graphicsLayer(
                                                rotationZ = if (!selectedItem.isVideo) editState.rotationDegrees else 0f
                                            )
                                    )
                                    if (selectedItem.isVideo) {
                                        Button(
                                            onClick = {
                                                if (!openDocumentWithViewer(context, selectedItem.uriString, "video/*")) {
                                                    onFeedback("No video player app found to open this video.")
                                                }
                                            },
                                            modifier = Modifier.heightIn(min = 48.dp)
                                        ) {
                                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Play Video")
                                        }
                                    }
                                }

                                // Non-destructive photo editor controls
                                if (!selectedItem.isVideo) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        FilterChip(
                                            selected = editState.grayscale,
                                            onClick = { onUpdateEdit { it.copy(grayscale = !it.grayscale) } },
                                            label = { Text("B&W") },
                                            modifier = Modifier.heightIn(min = 48.dp)
                                        )
                                        FilterChip(
                                            selected = editState.warmTint,
                                            onClick = { onUpdateEdit { it.copy(warmTint = !it.warmTint) } },
                                            label = { Text("Warm") },
                                            modifier = Modifier.heightIn(min = 48.dp)
                                        )
                                        IconButton(
                                            onClick = {
                                                onUpdateEdit { it.copy(rotationDegrees = (it.rotationDegrees + 90f) % 360f) }
                                            },
                                            modifier = Modifier.testTag("media_rotate_button")
                                        ) {
                                            Icon(Icons.AutoMirrored.Filled.RotateRight, contentDescription = "Rotate 90 degrees")
                                        }
                                        IconButton(
                                            onClick = { onUpdateEdit { MediaEditState() } },
                                            modifier = Modifier.testTag("media_reset_button")
                                        ) {
                                            Icon(Icons.Filled.Restore, contentDescription = "Reset edits")
                                        }
                                    }

                                    Column {
                                        Text("Brightness", style = MaterialTheme.typography.labelMedium)
                                        Slider(
                                            value = editState.brightness,
                                            onValueChange = { v -> onUpdateEdit { it.copy(brightness = v) } },
                                            valueRange = -80f..80f
                                        )
                                    }
                                    Column {
                                        Text("Contrast", style = MaterialTheme.typography.labelMedium)
                                        Slider(
                                            value = editState.contrast,
                                            onValueChange = { v -> onUpdateEdit { it.copy(contrast = v) } },
                                            valueRange = 0.6f..1.6f
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Button(
                                            onClick = {
                                                savePhotoLauncher.launch("shekhar_bhai_edited_${System.currentTimeMillis()}.jpg")
                                            },
                                            modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("media_save_button")
                                        ) {
                                            Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Save Photo")
                                        }
                                        FilledTonalButton(
                                            onClick = { onAskAiAboutPhoto(Uri.parse(selectedItem.uriString)) },
                                            modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("media_ask_ai_button")
                                        ) {
                                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Ask AI")
                                        }
                                    }
                                } else {
                                    Button(
                                        onClick = {
                                            saveVideoLauncher.launch("shekhar_bhai_${selectedItem.displayName}")
                                        },
                                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                                    ) {
                                        Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Save Video Copy")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Privacy note: Removing an item here only clears it from SHEKHAR BHAI after your confirmation. Screenshots and normal device downloads are never blocked.",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }

    pendingDelete?.let { item ->
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text("Remove from list?") },
            text = { Text("Remove \"${item.displayName}\" from SHEKHAR BHAI? Your original file on your phone will NOT be deleted.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        pendingDelete = null
                        onDeleteMedia(item.id)
                    }
                ) { Text("Remove", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { pendingDelete = null }) { Text("Cancel") }
            }
        )
    }
}

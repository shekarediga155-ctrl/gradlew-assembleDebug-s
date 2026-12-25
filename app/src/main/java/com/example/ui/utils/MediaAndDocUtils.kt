package com.example.ui.utils

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Log
import com.example.model.MediaEditState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.math.max

private const val TAG = "MediaAndDocUtils"

data class DocumentMeta(
    val displayName: String,
    val sizeBytes: Long,
    val mimeType: String
)

fun openOfficialUrl(context: Context, url: String): Boolean {
    return try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
        true
    } catch (e: Exception) {
        Log.e(TAG, "Failed to open URL: $url", e)
        false
    }
}

fun dialEmergencyNumber(context: Context, number: String): Boolean {
    return try {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
        true
    } catch (e: Exception) {
        Log.e(TAG, "Failed to launch dialer for $number", e)
        false
    }
}

fun openDocumentWithViewer(context: Context, uriString: String, mimeType: String): Boolean {
    return try {
        val uri = Uri.parse(uriString)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, mimeType.ifBlank { "*/*" })
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
        true
    } catch (e: Exception) {
        Log.e(TAG, "No viewer available for $uriString ($mimeType)", e)
        false
    }
}

fun queryDocumentMeta(context: Context, uri: Uri): DocumentMeta {
    var name = "Document"
    var size = 0L
    val mime = context.contentResolver.getType(uri) ?: "application/octet-stream"
    try {
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val nameIdx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIdx = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (nameIdx >= 0) {
                    name = cursor.getString(nameIdx) ?: name
                }
                if (sizeIdx >= 0 && !cursor.isNull(sizeIdx)) {
                    size = cursor.getLong(sizeIdx)
                }
            }
        }
    } catch (e: Exception) {
        Log.w(TAG, "Could not query document meta for $uri", e)
    }
    return DocumentMeta(displayName = name, sizeBytes = size, mimeType = mime)
}

fun tryTakePersistableReadPermission(context: Context, uri: Uri) {
    try {
        context.contentResolver.takePersistableUriPermission(
            uri,
            Intent.FLAG_GRANT_READ_URI_PERMISSION
        )
    } catch (e: Exception) {
        // Photo Picker or temporary providers may not support persistable grants — safe to ignore.
        Log.d(TAG, "Non-persistable URI grant (expected for some providers): $uri")
    }
}

fun formatFileSize(bytes: Long): String {
    if (bytes <= 0L) return "Unknown size"
    val kb = bytes / 1024.0
    if (kb < 1024.0) return String.format("%.1f KB", kb)
    val mb = kb / 1024.0
    return String.format("%.2f MB", mb)
}

suspend fun loadScaledBitmap(context: Context, uri: Uri, maxDimPx: Int = 1024): Bitmap? =
    withContext(Dispatchers.IO) {
        try {
            val boundsOpts = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, boundsOpts)
            }
            val largest = max(boundsOpts.outWidth, boundsOpts.outHeight)
            var sampleSize = 1
            while (largest / sampleSize > maxDimPx) {
                sampleSize *= 2
            }
            val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, decodeOpts)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load bitmap from $uri", e)
            null
        }
    }

suspend fun exportEditedImageToUri(
    context: Context,
    sourceUri: Uri,
    destinationUri: Uri,
    editState: MediaEditState
): Boolean = withContext(Dispatchers.IO) {
    try {
        val original = loadScaledBitmap(context, sourceUri, maxDimPx = 1920) ?: return@withContext false
        val rotated = if (editState.rotationDegrees % 360f != 0f) {
            val matrix = Matrix().apply { postRotate(editState.rotationDegrees) }
            Bitmap.createBitmap(original, 0, 0, original.width, original.height, matrix, true)
        } else original

        val output = Bitmap.createBitmap(rotated.width, rotated.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            colorFilter = ColorMatrixColorFilter(buildColorMatrix(editState))
        }
        canvas.drawBitmap(rotated, 0f, 0f, paint)

        context.contentResolver.openOutputStream(destinationUri)?.use { out ->
            output.compress(Bitmap.CompressFormat.JPEG, 92, out)
        } ?: return@withContext false

        if (rotated !== original) rotated.recycle()
        original.recycle()
        output.recycle()
        true
    } catch (e: Exception) {
        Log.e(TAG, "Failed to export edited image", e)
        false
    }
}

fun buildColorMatrix(editState: MediaEditState): ColorMatrix {
    val result = ColorMatrix()
    if (editState.grayscale) {
        val sat = ColorMatrix().apply { setSaturation(0f) }
        result.postConcat(sat)
    }
    if (editState.warmTint) {
        val warm = ColorMatrix(
            floatArrayOf(
                1.08f, 0f, 0f, 0f, 8f,
                0f, 1.02f, 0f, 0f, 2f,
                0f, 0f, 0.90f, 0f, -6f,
                0f, 0f, 0f, 1f, 0f
            )
        )
        result.postConcat(warm)
    }
    val c = editState.contrast
    val b = editState.brightness
    val translate = (-0.5f * c + 0.5f) * 255f + b
    val bc = ColorMatrix(
        floatArrayOf(
            c, 0f, 0f, 0f, translate,
            0f, c, 0f, 0f, translate,
            0f, 0f, c, 0f, translate,
            0f, 0f, 0f, 1f, 0f
        )
    )
    result.postConcat(bc)
    return result
}

suspend fun copyDocumentToUri(
    context: Context,
    sourceUri: Uri,
    destinationUri: Uri
): Boolean = withContext(Dispatchers.IO) {
    try {
        context.contentResolver.openInputStream(sourceUri)?.use { input ->
            context.contentResolver.openOutputStream(destinationUri)?.use { output ->
                input.copyTo(output)
            } ?: return@withContext false
        } ?: return@withContext false
        true
    } catch (e: Exception) {
        Log.e(TAG, "Failed to export document", e)
        false
    }
}

suspend fun readTextPreviewFromUri(
    context: Context,
    uri: Uri,
    maxChars: Int = 4000
): String? = withContext(Dispatchers.IO) {
    try {
        context.contentResolver.openInputStream(uri)?.use { stream ->
            BufferedReader(InputStreamReader(stream)).use { reader ->
                val sb = StringBuilder()
                val buffer = CharArray(512)
                while (sb.length < maxChars) {
                    val read = reader.read(buffer)
                    if (read <= 0) break
                    sb.append(buffer, 0, read)
                }
                sb.toString().take(maxChars)
            }
        }
    } catch (e: Exception) {
        Log.w(TAG, "Could not read text preview from $uri", e)
        null
    }
}

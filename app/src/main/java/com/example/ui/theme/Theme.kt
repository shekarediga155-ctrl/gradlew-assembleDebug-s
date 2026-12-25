package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage

private val LightColorScheme = lightColorScheme(
    primary = SapphirePrimary,
    onPrimary = Color.White,
    primaryContainer = SapphireContainer,
    onPrimaryContainer = OnSapphireContainer,
    secondary = SaffronSecondary,
    onSecondary = Color.White,
    secondaryContainer = SaffronContainer,
    onSecondaryContainer = OnSaffronContainer,
    tertiary = PeacockTeal,
    onTertiary = Color.White,
    tertiaryContainer = PeacockTealContainer,
    onTertiaryContainer = OnPeacockTealContainer,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    error = SafetyCoral,
    onError = Color.White,
    errorContainer = SafetyCoralContainer,
    onErrorContainer = OnSafetyCoralContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9EC5F8),
    onPrimary = Color(0xFF042044),
    primaryContainer = SapphireLight,
    onPrimaryContainer = Color(0xFFE1EEFF),
    secondary = SaffronBright,
    onSecondary = Color(0xFF3E1C00),
    secondaryContainer = Color(0xFF5C2F08),
    onSecondaryContainer = Color(0xFFFFE5CC),
    tertiary = Color(0xFF6AD5D9),
    onTertiary = Color(0xFF003638),
    tertiaryContainer = Color(0xFF0C4F52),
    onTertiaryContainer = Color(0xFFD2EFEF),
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF7B1F1F),
    onErrorContainer = Color(0xFFFFDAD6)
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ShekharBhaiTheme(
    language: AppLanguage = AppLanguage.ENGLISH,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val fontFamily = when (language) {
        AppLanguage.ENGLISH -> PlusJakartaSansFamily
        AppLanguage.TELUGU -> NotoTeluguFamily
        AppLanguage.HINDI -> NotoDevanagariFamily
        AppLanguage.KANNADA -> NotoKannadaFamily
    }
    // Intentionally keep our cohesive brand color scheme across Android versions so
    // the Indian sapphire/saffron/teal identity remains unmistakable and high-contrast.
    val _api = Build.VERSION.SDK_INT

    MaterialTheme(
        colorScheme = colorScheme,
        typography = buildAppTypography(fontFamily),
        shapes = AppShapes,
        content = content
    )
}

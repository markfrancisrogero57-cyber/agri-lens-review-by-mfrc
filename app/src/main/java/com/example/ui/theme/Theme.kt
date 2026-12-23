package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class ThemeContrastMode(val displayName: String, val tagalogName: String) {
    LIGHT("Light (Ivory)", "Maliwanag (Ivory)"),
    DARK("Dark (Forest)", "Madilim (Forest)"),
    YELLOW_ON_BLACK("Yellow on Black", "Dilaw sa Itim"),
    WHITE_ON_BLACK("White on Black", "Puti sa Itim")
}

@Immutable
data class AgriExtraColors(
    val isHighContrast: Boolean,
    val cardBorderWidth: Dp,
    val cardBorderColor: Color,
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val wrong: Color,
    val wrongContainer: Color,
    val onWrongContainer: Color,
    val gold: Color,
    val goldContainer: Color,
    val onGoldContainer: Color,
    val subjectColors: Map<String, Color>,
    val subjectTints: Map<String, Color>,
    val heroGradientStart: Color,
    val heroGradientEnd: Color
)

val LocalAgriColors = staticCompositionLocalOf {
    LightAgriExtraColors
}

private val LightAgriExtraColors = AgriExtraColors(
    isHighContrast = false,
    cardBorderWidth = 1.dp,
    cardBorderColor = IvoryOutlineVariant,
    success = CorrectGreen,
    successContainer = CorrectGreenContainer,
    onSuccessContainer = Color(0xFF0A3A0E),
    wrong = WrongRed,
    wrongContainer = WrongRedContainer,
    onWrongContainer = Color(0xFF410E0B),
    gold = HarvestGold,
    goldContainer = HarvestGoldContainer,
    onGoldContainer = OnHarvestGoldContainer,
    subjectColors = mapOf(
        "crop_science" to CropScienceColor,
        "soil_science" to SoilScienceColor,
        "crop_protection" to CropProtectionColor,
        "animal_science" to AnimalScienceColor,
        "agri_economics" to AgriEconColor,
        "agri_extension" to AgriExtColor
    ),
    subjectTints = mapOf(
        "crop_science" to CropScienceTint,
        "soil_science" to SoilScienceTint,
        "crop_protection" to CropProtectionTint,
        "animal_science" to AnimalScienceTint,
        "agri_economics" to AgriEconTint,
        "agri_extension" to AgriExtTint
    ),
    heroGradientStart = Color(0xFFEBF4D8),
    heroGradientEnd = Color(0xFFFFF4D6)
)

private val DarkAgriExtraColors = AgriExtraColors(
    isHighContrast = false,
    cardBorderWidth = 1.dp,
    cardBorderColor = ForestOutline,
    success = Color(0xFF7FD986),
    successContainer = Color(0xFF17381B),
    onSuccessContainer = Color(0xFFC8F7CC),
    wrong = Color(0xFFFF8F87),
    wrongContainer = Color(0xFF4A1916),
    onWrongContainer = Color(0xFFFFDAD6),
    gold = ForestGold,
    goldContainer = ForestGoldContainer,
    onGoldContainer = Color(0xFFFFE5A0),
    subjectColors = mapOf(
        "crop_science" to CropScienceColorDark,
        "soil_science" to SoilScienceColorDark,
        "crop_protection" to CropProtectionColorDark,
        "animal_science" to AnimalScienceColorDark,
        "agri_economics" to AgriEconColorDark,
        "agri_extension" to AgriExtColorDark
    ),
    subjectTints = mapOf(
        "crop_science" to Color(0xFF1B331E),
        "soil_science" to Color(0xFF362417),
        "crop_protection" to Color(0xFF3D1F1B),
        "animal_science" to Color(0xFF302420),
        "agri_economics" to Color(0xFF382C0D),
        "agri_extension" to Color(0xFF143134)
    ),
    heroGradientStart = Color(0xFF213314),
    heroGradientEnd = Color(0xFF2F2811)
)

private val YellowBlackExtraColors = AgriExtraColors(
    isHighContrast = true,
    cardBorderWidth = 2.dp,
    cardBorderColor = HCYellow,
    success = Color(0xFF76FF03),
    successContainer = Color(0xFF122600),
    onSuccessContainer = Color(0xFFCCFF90),
    wrong = Color(0xFFFF6E6E),
    wrongContainer = Color(0xFF330000),
    onWrongContainer = Color(0xFFFFCDD2),
    gold = HCYellow,
    goldContainer = Color(0xFF2B2700),
    onGoldContainer = HCYellow,
    subjectColors = mapOf(
        "crop_science" to HCYellow,
        "soil_science" to HCYellow,
        "crop_protection" to HCYellow,
        "animal_science" to HCYellow,
        "agri_economics" to HCYellow,
        "agri_extension" to HCYellow
    ),
    subjectTints = mapOf(
        "crop_science" to HCYellowContainer,
        "soil_science" to HCYellowContainer,
        "crop_protection" to HCYellowContainer,
        "animal_science" to HCYellowContainer,
        "agri_economics" to HCYellowContainer,
        "agri_extension" to HCYellowContainer
    ),
    heroGradientStart = HCBlack,
    heroGradientEnd = Color(0xFF1B1900)
)

private val WhiteBlackExtraColors = AgriExtraColors(
    isHighContrast = true,
    cardBorderWidth = 2.dp,
    cardBorderColor = HCWhite,
    success = Color(0xFFB9F6CA),
    successContainer = Color(0xFF16261B),
    onSuccessContainer = Color(0xFFFFFFFF),
    wrong = Color(0xFFFF8A80),
    wrongContainer = Color(0xFF361515),
    onWrongContainer = Color(0xFFFFFFFF),
    gold = HCWhite,
    goldContainer = Color(0xFF242424),
    onGoldContainer = HCWhite,
    subjectColors = mapOf(
        "crop_science" to HCWhite,
        "soil_science" to HCWhite,
        "crop_protection" to HCWhite,
        "animal_science" to HCWhite,
        "agri_economics" to HCWhite,
        "agri_extension" to HCWhite
    ),
    subjectTints = mapOf(
        "crop_science" to HCWhiteContainer,
        "soil_science" to HCWhiteContainer,
        "crop_protection" to HCWhiteContainer,
        "animal_science" to HCWhiteContainer,
        "agri_economics" to HCWhiteContainer,
        "agri_extension" to HCWhiteContainer
    ),
    heroGradientStart = HCBlack,
    heroGradientEnd = Color(0xFF161616)
)

private val LightColors = lightColorScheme(
    primary = OlivePrimary,
    onPrimary = Color.White,
    primaryContainer = OliveContainer,
    onPrimaryContainer = OnOliveContainer,
    secondary = HarvestGold,
    onSecondary = Color.White,
    secondaryContainer = HarvestGoldContainer,
    onSecondaryContainer = OnHarvestGoldContainer,
    tertiary = AgriExtColor,
    onTertiary = Color.White,
    tertiaryContainer = AgriExtTint,
    onTertiaryContainer = Color(0xFF0A3236),
    background = IvoryBackground,
    onBackground = InkOnIvory,
    surface = IvorySurface,
    onSurface = InkOnIvory,
    surfaceVariant = IvorySurfaceVariant,
    onSurfaceVariant = MutedInk,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF8F6EC),
    surfaceContainer = IvorySurfaceVariant,
    surfaceContainerHigh = IvorySurfaceHigh,
    surfaceContainerHighest = Color(0xFFE0DDC8),
    outline = IvoryOutline,
    outlineVariant = IvoryOutlineVariant,
    error = WrongRed,
    onError = Color.White,
    errorContainer = WrongRedContainer,
    onErrorContainer = Color(0xFF410E0B)
)

private val DarkColors = darkColorScheme(
    primary = ForestPrimary,
    onPrimary = ForestOnPrimary,
    primaryContainer = ForestPrimaryContainer,
    onPrimaryContainer = Color(0xFFD8F5AE),
    secondary = ForestGold,
    onSecondary = Color(0xFF3E2900),
    secondaryContainer = ForestGoldContainer,
    onSecondaryContainer = Color(0xFFFFE5A0),
    tertiary = AgriExtColorDark,
    onTertiary = Color(0xFF00363A),
    tertiaryContainer = Color(0xFF13484D),
    onTertiaryContainer = Color(0xFFB3F0F5),
    background = ForestBackground,
    onBackground = InkOnForest,
    surface = ForestSurface,
    onSurface = InkOnForest,
    surfaceVariant = ForestSurfaceVariant,
    onSurfaceVariant = MutedOnForest,
    surfaceContainerLowest = Color(0xFF0C1009),
    surfaceContainerLow = ForestSurface,
    surfaceContainer = ForestSurfaceVariant,
    surfaceContainerHigh = ForestSurfaceHigh,
    surfaceContainerHighest = Color(0xFF374430),
    outline = ForestOutline,
    outlineVariant = Color(0xFF303929),
    error = Color(0xFFFF8F87),
    onError = Color(0xFF5A0A05),
    errorContainer = Color(0xFF4A1916),
    onErrorContainer = Color(0xFFFFDAD6)
)

private val YellowBlackColors = darkColorScheme(
    primary = HCYellow,
    onPrimary = HCBlack,
    primaryContainer = HCYellowContainer,
    onPrimaryContainer = HCYellow,
    secondary = HCYellowSoft,
    onSecondary = HCBlack,
    secondaryContainer = HCYellowContainer,
    onSecondaryContainer = HCYellow,
    tertiary = HCYellow,
    onTertiary = HCBlack,
    tertiaryContainer = HCYellowContainer,
    onTertiaryContainer = HCYellow,
    background = HCBlack,
    onBackground = HCYellow,
    surface = HCBlack,
    onSurface = HCYellow,
    surfaceVariant = Color(0xFF141300),
    onSurfaceVariant = HCYellowSoft,
    surfaceContainerLowest = HCBlack,
    surfaceContainerLow = Color(0xFF0E0D00),
    surfaceContainer = Color(0xFF161400),
    surfaceContainerHigh = Color(0xFF211E00),
    surfaceContainerHighest = Color(0xFF2B2700),
    outline = HCYellow,
    outlineVariant = HCYellowSoft,
    error = Color(0xFFFF6E6E),
    onError = HCBlack,
    errorContainer = Color(0xFF330000),
    onErrorContainer = Color(0xFFFFCDD2)
)

private val WhiteBlackColors = darkColorScheme(
    primary = HCWhite,
    onPrimary = HCBlack,
    primaryContainer = HCWhiteContainer,
    onPrimaryContainer = HCWhite,
    secondary = HCWhiteSoft,
    onSecondary = HCBlack,
    secondaryContainer = HCWhiteContainer,
    onSecondaryContainer = HCWhite,
    tertiary = HCWhite,
    onTertiary = HCBlack,
    tertiaryContainer = HCWhiteContainer,
    onTertiaryContainer = HCWhite,
    background = HCBlack,
    onBackground = HCWhite,
    surface = HCBlack,
    onSurface = HCWhite,
    surfaceVariant = Color(0xFF161616),
    onSurfaceVariant = HCWhiteSoft,
    surfaceContainerLowest = HCBlack,
    surfaceContainerLow = Color(0xFF0F0F0F),
    surfaceContainer = Color(0xFF181818),
    surfaceContainerHigh = Color(0xFF222222),
    surfaceContainerHighest = Color(0xFF2E2E2E),
    outline = HCWhite,
    outlineVariant = HCWhiteSoft,
    error = Color(0xFFFF8A80),
    onError = HCBlack,
    errorContainer = Color(0xFF361515),
    onErrorContainer = Color(0xFFFFDAD6)
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AgriLensTheme(
    contrastMode: ThemeContrastMode = ThemeContrastMode.LIGHT,
    textScaleFactor: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val _sysDark = isSystemInDarkTheme()
    val colorScheme = when (contrastMode) {
        ThemeContrastMode.LIGHT -> LightColors
        ThemeContrastMode.DARK -> DarkColors
        ThemeContrastMode.YELLOW_ON_BLACK -> YellowBlackColors
        ThemeContrastMode.WHITE_ON_BLACK -> WhiteBlackColors
    }
    val extraColors = when (contrastMode) {
        ThemeContrastMode.LIGHT -> LightAgriExtraColors
        ThemeContrastMode.DARK -> DarkAgriExtraColors
        ThemeContrastMode.YELLOW_ON_BLACK -> YellowBlackExtraColors
        ThemeContrastMode.WHITE_ON_BLACK -> WhiteBlackExtraColors
    }
    val baseDensity = LocalDensity.current
    val scaledDensity = Density(
        density = baseDensity.density,
        fontScale = (baseDensity.fontScale * textScaleFactor).coerceIn(0.85f, 2.0f)
    )

    CompositionLocalProvider(
        LocalAgriColors provides extraColors,
        LocalDensity provides scaledDensity
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}

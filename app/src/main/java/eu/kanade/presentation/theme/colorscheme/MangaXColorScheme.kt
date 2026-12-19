package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * SY-specific file
 * Colors for the MangaX brand theme.
 */
internal object MangaXColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFB2C2),
        onPrimary = Color(0xFF5F001C),
        primaryContainer = Color(0xFFA11037),
        onPrimaryContainer = Color(0xFFFFFFFF),
        secondary = Color(0xFFFFB2C2),
        onSecondary = Color(0xFF5F001C),
        secondaryContainer = Color(0xFF84102F),
        onSecondaryContainer = Color(0xFFFFFFFF),
        tertiary = Color(0xFFE8C08E),
        onTertiary = Color(0xFF3D260F),
        tertiaryContainer = Color(0xFF59402A),
        onTertiaryContainer = Color(0xFFFFE0C0),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        background = Color(0xFF241116),
        onBackground = Color(0xFFFADDE4),
        surface = Color(0xFF241116),
        onSurface = Color(0xFFFADDE4),
        surfaceVariant = Color(0xFF3E252E),
        onSurfaceVariant = Color(0xFFE7C4CE),
        outline = Color(0xFFAE8A96),
        outlineVariant = Color(0xFF5C3F49),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFFFADDE4),
        inverseOnSurface = Color(0xFF3E252E),
        inversePrimary = Color(0xFFA11037),
        surfaceDim = Color(0xFF1F0D12),
        surfaceBright = Color(0xFF3E2830),
        surfaceContainerLowest = Color(0xFF19070B),
        surfaceContainerLow = Color(0xFF2A141B),
        surfaceContainer = Color(0xFF2E1820),
        surfaceContainerHigh = Color(0xFF3B212B),
        surfaceContainerHighest = Color(0xFF472B36),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFA11037),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFF3C7D0),
        onPrimaryContainer = Color(0xFF41000F),
        secondary = Color(0xFFA11037),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFF3C7D0),
        onSecondaryContainer = Color(0xFF41000F),
        tertiary = Color(0xFF7A4A2B),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFC9A27A),
        onTertiaryContainer = Color(0xFF2C1505),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        background = Color(0xFFFFF8F9),
        onBackground = Color(0xFF2A1119),
        surface = Color(0xFFFFF8F9),
        onSurface = Color(0xFF2A1119),
        surfaceVariant = Color(0xFFF3DDE2),
        onSurfaceVariant = Color(0xFF594047),
        outline = Color(0xFF8C6E77),
        outlineVariant = Color(0xFFE1C2CB),
        scrim = Color(0xFF000000),
        inverseSurface = Color(0xFF3D222C),
        inverseOnSurface = Color(0xFFFFF0F3),
        inversePrimary = Color(0xFFFFB2C2),
        surfaceDim = Color(0xFFF0DADD),
        surfaceBright = Color(0xFFFFFFFF),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFF0F2),
        surfaceContainer = Color(0xFFFFEDF0),
        surfaceContainerHigh = Color(0xFFFCE4E9),
        surfaceContainerHighest = Color(0xFFF7D6DE),
    )
}

package luamrfernandes.com.github.agrosat.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val AgroSatColorScheme = lightColorScheme(
    primary = GreenMedium,
    onPrimary = White,
    primaryContainer = CardGreen,
    onPrimaryContainer = GreenDark,
    secondary = SatelliteBlue,
    onSecondary = White,
    background = SurfaceLight,
    onBackground = TextDark,
    surface = White,
    onSurface = TextDark,
    error = AlertRed,
    onError = White
)

@Composable
fun AgroSatTheme(content: @Composable () -> Unit) {
    val colorScheme = AgroSatColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = GreenDark.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

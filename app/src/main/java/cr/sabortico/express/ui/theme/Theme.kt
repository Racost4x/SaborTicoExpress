package cr.sabortico.express.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SaborTicoColors = lightColorScheme(
    primary = Color(0xFFB45309),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFEDD5),
    onPrimaryContainer = Color(0xFF431407),
    secondary = Color(0xFF166534),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCFCE7),
    onSecondaryContainer = Color(0xFF052E16),
    background = Color(0xFFFFFBF5),
    surface = Color(0xFFFFFBF5)
)

@Composable
fun SaborTicoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = SaborTicoColors, content = content)
}

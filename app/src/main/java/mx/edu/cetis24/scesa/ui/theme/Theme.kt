// app/src/main/java/mx/edu/cetis24/scesa/ui/theme/Theme.kt
package mx.edu.cetis24.scesa.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary          = AzulPrimario,
    onPrimary        = Blanco,
    primaryContainer = AzulClaro,
    secondary        = AzulSecundario,
    onSecondary      = Blanco,
    background       = GrisFondo,
    onBackground     = Negro,
    surface          = Blanco,
    onSurface        = Negro,
    outline          = GrisBorde,
)

@Composable
fun ScesaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography  = AppTypography,
        content     = content
    )
}

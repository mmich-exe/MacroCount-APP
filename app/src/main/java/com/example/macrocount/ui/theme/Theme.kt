package com.example.macrocount.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaMacroCount = lightColorScheme(
    primary = Color(0xFF00796B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFB2DFDB),
    onPrimaryContainer = Color(0xFF00352F),
    secondary = Color(0xFFE65100),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE0B2),
    onSecondaryContainer = Color(0xFF5D2400),
    background = Color(0xFFF2FAF8),
    surface = Color(0xFFF2FAF8)
)

// Colores de cada macro (se usan en las cards y en el resumen)
val ColorProteina = Color(0xFF1565C0)
val ColorCarbo = Color(0xFFEF6C00)
val ColorGrasa = Color(0xFFC62828)

/** Tema claro de MacroCount (verde azulado). */
@Composable
fun MacroCountTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = EsquemaMacroCount, content = content)
}

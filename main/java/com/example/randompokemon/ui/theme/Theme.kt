package com.example.randompokemon.ui.theme

// ALL IMPORTS ARE NOW AT THE TOP

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// --- COLOR DEFINITIONS ---
val PokemonRed = Color(0xFFCC0000)
val PokemonBlue = Color(0xFF3B4CCA)


// --- LIGHT THEME COLOR SCHEME (REFORMATTED) ---
private val LightColorScheme = lightColorScheme(
    primary = PokemonRed,
    secondary = PokemonBlue,
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
)

// --- DARK THEME COLOR SCHEME (REFORMATTED) ---
private val DarkColorScheme = darkColorScheme(
    primary = PokemonRed,
    secondary = PokemonBlue,
    background = Color(0xFF212121),
    surface = Color(0xFF212121),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFE0E0E0),
    onSurface = Color(0xFFE0E0E0),
)

// --- TYPOGRAPHY DEFINITION ---
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)

// --- THEME COMPOSABLE ---

@Composable
fun RandomPokemonTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    // 1. Declare a variable to hold the chosen color scheme.
    //    Let's name it clearly, like "colorScheme".
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    // 2. Pass that specific variable to the MaterialTheme.
    MaterialTheme(
        colorScheme = colorScheme, // Use the variable you just created
        typography = Typography,
        content = content
    )
}



/* Other default colors to override
background = Color(0xFFFFFBFE),
surface = Color(0xFFFFFBFE),
onPrimary = Color.White,
onSecondary = Color.White,
onTertiary = Color.White,
onBackground = Color(0xFF1C1B1F),
onSurface = Color(0xFF1C1B1F),
*/




package com.example.shoppinglist.ui.theme

<<<<<<< HEAD
=======
import android.app.Activity
>>>>>>> 101c03bced65e9a9ea46f596242ac64c9f1cad4e
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
<<<<<<< HEAD
    primary = TealDark,
    onPrimary = TealOn,
    primaryContainer = TealDarkPrimaryContainer,
    onPrimaryContainer = TealDarkOnPrimaryContainer,
    secondary = TealSecondary,
    secondaryContainer = TealDarkSecondaryContainer,
    onSecondaryContainer = TealDarkOnSecondaryContainer,
    background = TealDarkBackground,
    onBackground = TealDarkOnBackground,
    surface = TealSurfaceDark,
    onSurface = TealOnSurfaceDark
)

private val LightColorScheme = lightColorScheme(
    primary = TealLight,
    onPrimary = TealOn,
    primaryContainer = TealPrimaryContainer,
    onPrimaryContainer = TealOnPrimaryContainer,
    secondary = TealSecondary,
    secondaryContainer = TealSecondaryContainer,
    onSecondaryContainer = TealOnSecondaryContainer,
    background = TealBackground,
    onBackground = TealOnBackground,
    surface = TealSurface,
    onSurface = TealOnSurface
=======
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
>>>>>>> 101c03bced65e9a9ea46f596242ac64c9f1cad4e
)

@Composable
fun ShoppingListTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
<<<<<<< HEAD
    dynamicColor: Boolean = false,
=======
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
>>>>>>> 101c03bced65e9a9ea46f596242ac64c9f1cad4e
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
<<<<<<< HEAD
=======

>>>>>>> 101c03bced65e9a9ea46f596242ac64c9f1cad4e
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
<<<<<<< HEAD
        shapes = Shapes,
        content = content
    )
}
=======
        content = content
    )
}
>>>>>>> 101c03bced65e9a9ea46f596242ac64c9f1cad4e

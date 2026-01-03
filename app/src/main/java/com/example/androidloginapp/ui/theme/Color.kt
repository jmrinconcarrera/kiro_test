package com.example.androidloginapp.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Legacy colors (keeping for compatibility)
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Green color scheme for the app
val Green80 = Color(0xFF66BB6A)
val GreenGrey80 = Color(0xFFA5D6A7)
val LightGreen80 = Color(0xFFC8E6C9)

val Green40 = Color(0xFF2E7D32)
val GreenGrey40 = Color(0xFF388E3C)
val LightGreen40 = Color(0xFF4CAF50)

/**
 * AppColors object with comprehensive green color scheme
 * Following Facebook-inspired design with green tones
 */
object AppColors {
    val Primary = Color(0xFF2E7D32)        // Verde oscuro
    val PrimaryVariant = Color(0xFF1B5E20)  // Verde muy oscuro
    val Secondary = Color(0xFF66BB6A)       // Verde medio
    val SecondaryVariant = Color(0xFF4CAF50) // Verde claro
    val Background = Color(0xFFF1F8E9)      // Verde muy claro
    val Surface = Color(0xFFFFFFFF)         // Blanco
    val OnPrimary = Color(0xFFFFFFFF)       // Blanco sobre verde
    val OnSecondary = Color(0xFF000000)     // Negro sobre verde claro
    val OnBackground = Color(0xFF1B5E20)    // Verde oscuro sobre fondo
    val OnSurface = Color(0xFF2E2E2E)       // Gris oscuro sobre superficie
    val Error = Color(0xFFD32F2F)           // Rojo para errores
}

/**
 * Facebook-inspired design constants
 * Defines spacing, sizing, and styling constants for consistent UI
 */
object FacebookStyleElements {
    val CardElevation = 4.dp
    val CardCornerRadius = 12.dp
    val ButtonCornerRadius = 8.dp
    val AvatarSize = 80.dp
    val PostImageCornerRadius = 8.dp
    val StandardPadding = 16.dp
    val SmallPadding = 8.dp
    val LargePadding = 24.dp
}
package com.gestionu.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily

private val RobotoFontFamily = FontFamily.SansSerif

val AppTypography = Typography(
    displayLarge = Typography().displayLarge.copy(fontFamily = RobotoFontFamily),
    displayMedium = Typography().displayMedium.copy(fontFamily = RobotoFontFamily),
    displaySmall = Typography().displaySmall.copy(fontFamily = RobotoFontFamily),
    headlineLarge = Typography().headlineLarge.copy(fontFamily = RobotoFontFamily),
    headlineMedium = Typography().headlineMedium.copy(fontFamily = RobotoFontFamily),
    headlineSmall = Typography().headlineSmall.copy(fontFamily = RobotoFontFamily),
    titleLarge = Typography().titleLarge.copy(fontFamily = RobotoFontFamily),
    titleMedium = Typography().titleMedium.copy(fontFamily = RobotoFontFamily),
    titleSmall = Typography().titleSmall.copy(fontFamily = RobotoFontFamily),
    bodyLarge = Typography().bodyLarge.copy(fontFamily = RobotoFontFamily),
    bodyMedium = Typography().bodyMedium.copy(fontFamily = RobotoFontFamily),
    bodySmall = Typography().bodySmall.copy(fontFamily = RobotoFontFamily),
    labelLarge = Typography().labelLarge.copy(fontFamily = RobotoFontFamily),
    labelMedium = Typography().labelMedium.copy(fontFamily = RobotoFontFamily),
    labelSmall = Typography().labelSmall.copy(fontFamily = RobotoFontFamily)
)

package com.qapp.quizzine.core.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import quizzine.composeapp.generated.resources.Montserrat_Black
import quizzine.composeapp.generated.resources.Montserrat_BlackItalic
import quizzine.composeapp.generated.resources.Montserrat_Bold
import quizzine.composeapp.generated.resources.Montserrat_BoldItalic
import quizzine.composeapp.generated.resources.Montserrat_ExtraBold
import quizzine.composeapp.generated.resources.Montserrat_ExtraBoldItalic
import quizzine.composeapp.generated.resources.Montserrat_ExtraLight
import quizzine.composeapp.generated.resources.Montserrat_ExtraLightItalic
import quizzine.composeapp.generated.resources.Montserrat_Italic
import quizzine.composeapp.generated.resources.Montserrat_Light
import quizzine.composeapp.generated.resources.Montserrat_LightItalic
import quizzine.composeapp.generated.resources.Montserrat_Medium
import quizzine.composeapp.generated.resources.Montserrat_MediumItalic
import quizzine.composeapp.generated.resources.Montserrat_Regular
import quizzine.composeapp.generated.resources.Montserrat_SemiBold
import quizzine.composeapp.generated.resources.Montserrat_SemiBoldItalic
import quizzine.composeapp.generated.resources.Montserrat_Thin
import quizzine.composeapp.generated.resources.Montserrat_ThinItalic
import quizzine.composeapp.generated.resources.Res

/**
 * Montserrat Font Family with all weights and styles
 * Includes 18 font variants (9 weights x 2 styles: regular + italic)
 * Production-ready typography system following Material Design 3 guidelines
 */

@Composable
fun getMontserratFontFamily(): FontFamily {
    return FontFamily(
        // Thin (100)
        Font(resource = Res.font.Montserrat_Thin, weight = FontWeight.Thin, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_ThinItalic, weight = FontWeight.Thin, style = FontStyle.Italic),

        // ExtraLight (200)
        Font(resource = Res.font.Montserrat_ExtraLight, weight = FontWeight.ExtraLight, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_ExtraLightItalic, weight = FontWeight.ExtraLight, style = FontStyle.Italic),

        // Light (300)
        Font(resource = Res.font.Montserrat_Light, weight = FontWeight.Light, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_LightItalic, weight = FontWeight.Light, style = FontStyle.Italic),

        // Normal/Regular (400)
        Font(resource = Res.font.Montserrat_Regular, weight = FontWeight.Normal, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_Italic, weight = FontWeight.Normal, style = FontStyle.Italic),

        // Medium (500)
        Font(resource = Res.font.Montserrat_Medium, weight = FontWeight.Medium, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_MediumItalic, weight = FontWeight.Medium, style = FontStyle.Italic),

        // SemiBold (600)
        Font(resource = Res.font.Montserrat_SemiBold, weight = FontWeight.SemiBold, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_SemiBoldItalic, weight = FontWeight.SemiBold, style = FontStyle.Italic),

        // Bold (700)
        Font(resource = Res.font.Montserrat_Bold, weight = FontWeight.Bold, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_BoldItalic, weight = FontWeight.Bold, style = FontStyle.Italic),

        // ExtraBold (800)
        Font(resource = Res.font.Montserrat_ExtraBold, weight = FontWeight.ExtraBold, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_ExtraBoldItalic, weight = FontWeight.ExtraBold, style = FontStyle.Italic),

        // Black (900)
        Font(resource = Res.font.Montserrat_Black, weight = FontWeight.Black, style = FontStyle.Normal),
        Font(resource = Res.font.Montserrat_BlackItalic, weight = FontWeight.Black, style = FontStyle.Italic),
    )
}

@Composable
fun appTypography(): Typography {
    val montserratFontFamily = getMontserratFontFamily()

    return Typography(
        // Display Styles - Largest text for prominent headlines
        displayLarge = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = FontSizes.displayLarge,
            lineHeight = 64.sp,
            letterSpacing = (-0.25).sp,
        ),
        displayMedium = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = FontSizes.displayMedium,
            lineHeight = 52.sp,
            letterSpacing = 0.sp,
        ),
        displaySmall = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = FontSizes.displaySmall,
            lineHeight = 44.sp,
            letterSpacing = 0.sp,
        ),

        // Headline Styles - For prominent section headers
        headlineLarge = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = FontSizes.headlineLarge,
            lineHeight = 40.sp,
            letterSpacing = 0.sp,
        ),
        headlineMedium = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = FontSizes.headlineMedium,
            lineHeight = 36.sp,
            letterSpacing = 0.sp,
        ),
        headlineSmall = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = FontSizes.headlineSmall,
            lineHeight = 32.sp,
            letterSpacing = 0.sp,
        ),

        // Title Styles - For section titles and important text
        titleLarge = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = FontSizes.titleLarge,
            lineHeight = 28.sp,
            letterSpacing = 0.sp,
        ),
        titleMedium = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize =  FontSizes.titleMedium,
            lineHeight = 24.sp,
            letterSpacing = 0.15.sp,
        ),
        titleSmall = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = FontSizes.titleSmall,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp,
        ),

        // Body Styles - Main content text
        bodyLarge = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = FontSizes.bodyLarge,
            lineHeight = 24.sp,
            letterSpacing = 0.5.sp,
        ),
        bodyMedium = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = FontSizes.bodyMedium,
            lineHeight = 20.sp,
            letterSpacing = 0.25.sp,
        ),
        bodySmall = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = FontSizes.bodySmall,
            lineHeight = 16.sp,
            letterSpacing = 0.4.sp,
        ),

        // Label Styles - For labels, badges, buttons, and tags
        labelLarge = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = FontSizes.labelLarge,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp,
        ),
        labelMedium = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = FontSizes.labelMedium,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp,
        ),
        labelSmall = TextStyle(
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = FontSizes.labelSmall,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp,
        ),
    )

}

package me.rerere.rikkahub.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import me.rerere.rikkahub.R

val Emoji17SafeFontFamily = FontFamily(
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.Thin),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.ExtraLight),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.Light),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.Normal),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.Medium),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.SemiBold),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.Bold),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.ExtraBold),
    Font(resId = R.font.noto_emoji_17_safe, weight = FontWeight.Black),
)

val base = Typography()
val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = Emoji17SafeFontFamily),
    displayMedium = base.displayMedium.copy(fontFamily = Emoji17SafeFontFamily),
    displaySmall = base.displaySmall.copy(fontFamily = Emoji17SafeFontFamily),
    headlineLarge = base.headlineLarge.copy(fontFamily = Emoji17SafeFontFamily),
    headlineMedium = base.headlineMedium.copy(fontFamily = Emoji17SafeFontFamily),
    headlineSmall = base.headlineSmall.copy(fontFamily = Emoji17SafeFontFamily),
    titleLarge = base.titleLarge.copy(fontFamily = Emoji17SafeFontFamily),
    titleMedium = base.titleMedium.copy(fontFamily = Emoji17SafeFontFamily),
    titleSmall = base.titleSmall.copy(fontFamily = Emoji17SafeFontFamily),
    bodyLarge = base.bodyLarge.copy(fontFamily = Emoji17SafeFontFamily),
    bodyMedium = base.bodyMedium.copy(fontFamily = Emoji17SafeFontFamily),
    bodySmall = base.bodySmall.copy(fontFamily = Emoji17SafeFontFamily),
    labelLarge = base.labelLarge.copy(fontFamily = Emoji17SafeFontFamily),
    labelMedium = base.labelMedium.copy(fontFamily = Emoji17SafeFontFamily),
    labelSmall = base.labelSmall.copy(fontFamily = Emoji17SafeFontFamily),
    displayLargeEmphasized = base.displayLargeEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    displayMediumEmphasized = base.displayMediumEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    displaySmallEmphasized = base.displaySmallEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    headlineLargeEmphasized = base.headlineLargeEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    headlineMediumEmphasized = base.headlineMediumEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    headlineSmallEmphasized = base.headlineSmallEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    titleLargeEmphasized = base.titleLargeEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    titleMediumEmphasized = base.titleMediumEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    titleSmallEmphasized = base.titleSmallEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    bodyLargeEmphasized = base.bodyLargeEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    bodyMediumEmphasized = base.bodyMediumEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    bodySmallEmphasized = base.bodySmallEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    labelLargeEmphasized = base.labelLargeEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    labelMediumEmphasized = base.labelMediumEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
    labelSmallEmphasized = base.labelSmallEmphasized.copy(fontFamily = Emoji17SafeFontFamily),
)

// Set of Material typography styles to start with
//val Typography = Typography(
//    displayLargeEmphasized = base.displayLargeEmphasized.copy(
//        fontFamily = GoogleSansFlex.Display.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    displayMediumEmphasized = base.displayMediumEmphasized.copy(
//        fontFamily = GoogleSansFlex.Display.Emphasized.Medium,
//        fontWeight = FontWeight.Bold
//    ),
//    displaySmallEmphasized = base.displaySmallEmphasized.copy(
//        fontFamily = GoogleSansFlex.Display.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    headlineLargeEmphasized = base.headlineLargeEmphasized.copy(
//        fontFamily = GoogleSansFlex.Headline.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    headlineMediumEmphasized = base.headlineMediumEmphasized.copy(
//        fontFamily = GoogleSansFlex.Headline.Emphasized.Medium,
//        fontWeight = FontWeight.Bold
//    ),
//    headlineSmallEmphasized = base.headlineSmallEmphasized.copy(
//        fontFamily = GoogleSansFlex.Headline.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    titleLargeEmphasized = base.titleLargeEmphasized.copy(
//        fontFamily = GoogleSansFlex.Title.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    titleMediumEmphasized = base.titleMediumEmphasized.copy(
//        fontFamily = GoogleSansFlex.Title.Emphasized.Medium,
//        fontWeight = FontWeight.Bold
//    ),
//    titleSmallEmphasized = base.titleSmallEmphasized.copy(
//        fontFamily = GoogleSansFlex.Title.Emphasized.Small,
//        fontWeight = FontWeight.Bold
//    ),
//    bodyLargeEmphasized = base.bodyLargeEmphasized.copy(
//        fontFamily = GoogleSansFlex.Body.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    bodyMediumEmphasized = base.bodyMediumEmphasized.copy(
//        fontFamily = GoogleSansFlex.Body.Emphasized.Medium,
//        fontWeight = FontWeight.Bold
//    ),
//    bodySmallEmphasized = base.bodySmallEmphasized.copy(
//        fontFamily = GoogleSansFlex.Body.Emphasized.Small,
//        fontWeight = FontWeight.Bold
//    ),
//    labelLargeEmphasized = base.labelLargeEmphasized.copy(
//        fontFamily = GoogleSansFlex.Label.Emphasized.Large,
//        fontWeight = FontWeight.Bold
//    ),
//    labelMediumEmphasized = base.labelMediumEmphasized.copy(
//        fontFamily = GoogleSansFlex.Label.Emphasized.Medium,
//        fontWeight = FontWeight.Bold
//    ),
//    labelSmallEmphasized = base.labelSmallEmphasized.copy(
//        fontFamily = GoogleSansFlex.Label.Emphasized.Small,
//        fontWeight = FontWeight.Bold
//    ),
//)

@OptIn(ExperimentalTextApi::class)
val JetbrainsMono = FontFamily(
    Font(
        resId = R.font.jetbrains_mono,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(FontWeight.Normal.weight),
        )
    )
)

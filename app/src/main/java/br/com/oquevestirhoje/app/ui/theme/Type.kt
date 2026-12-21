package br.com.oquevestirhoje.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import br.com.oquevestirhoje.app.R


val Fraunces = FontFamily(
    Font(R.font.fraunces_semibold, FontWeight.SemiBold)
)

val Inter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold)
)

private val padrao = Typography()

val Typography = Typography(
    displayLarge = padrao.displayLarge.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    displayMedium = padrao.displayMedium.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    displaySmall = padrao.displaySmall.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    headlineLarge = padrao.headlineLarge.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    headlineMedium = padrao.headlineMedium.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    headlineSmall = padrao.headlineSmall.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    titleLarge = padrao.titleLarge.copy(fontFamily = Fraunces, fontWeight = FontWeight.SemiBold),
    titleMedium = padrao.titleMedium.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold),
    titleSmall = padrao.titleSmall.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold),
    bodyLarge = padrao.bodyLarge.copy(fontFamily = Inter),
    bodyMedium = padrao.bodyMedium.copy(fontFamily = Inter),
    bodySmall = padrao.bodySmall.copy(fontFamily = Inter),
    labelLarge = padrao.labelLarge.copy(fontFamily = Inter, fontWeight = FontWeight.Medium),
    labelMedium = padrao.labelMedium.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold),
    labelSmall = padrao.labelSmall.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold)
)
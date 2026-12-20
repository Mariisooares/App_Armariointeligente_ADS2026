package br.com.oquevestirhoje.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CoresClaras = lightColorScheme(
    primary = Roxo,
    onPrimary = Color.White,
    background = FundoClaro,
    onBackground = TextoClaro,
    surface = FundoClaro,
    onSurface = TextoClaro,
    surfaceContainer = CardClaro,
    surfaceContainerHighest = CardClaro,
    error = ErroClaro
)

private val CoresEscuras = darkColorScheme(
    primary = RoxoEscuro,
    onPrimary = FundoEscuro,
    background = FundoEscuro,
    onBackground = TextoEscuro,
    surface = FundoEscuro,
    onSurface = TextoEscuro,
    surfaceContainer = CardEscuro,
    surfaceContainerHighest = CardEscuro,
    error = ErroEscuro
)

@Composable
fun OQueVestirHojeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) CoresEscuras else CoresClaras,
        typography = Typography,
        content = content
    )
}

// Cores do selo "Limpa" e "Suja", que o Material não tem
@Composable
fun corLimpa(): Color = if (isSystemInDarkTheme()) LimpaEscuro else LimpaClaro

@Composable
fun corSuja(): Color = if (isSystemInDarkTheme()) SujaEscuro else SujaClaro
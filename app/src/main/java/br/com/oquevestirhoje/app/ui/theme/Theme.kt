package br.com.oquevestirhoje.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import br.com.oquevestirhoje.app.modelo.Clima

private val CoresClaras = lightColorScheme(
    primary = Roxo,
    onPrimary = Color.White,
    secondaryContainer = DestaqueSuaveClaro,
    onSecondaryContainer = Roxo,
    background = FundoClaro,
    onBackground = TextoClaro,
    surface = FundoClaro,
    onSurface = TextoClaro,
    surfaceVariant = Card2Claro,
    onSurfaceVariant = TextoSuaveClaro,
    surfaceContainer = CardClaro,
    surfaceContainerHigh = CardClaro,
    surfaceContainerHighest = CardClaro,
    outlineVariant = BordaClara,
    error = ErroClaro
)

private val CoresEscuras = darkColorScheme(
    primary = RoxoEscuro,
    onPrimary = FundoEscuro,
    secondaryContainer = DestaqueSuaveEscuro,
    onSecondaryContainer = RoxoEscuro,
    background = FundoEscuro,
    onBackground = TextoEscuro,
    surface = FundoEscuro,
    onSurface = TextoEscuro,
    surfaceVariant = Card2Escuro,
    onSurfaceVariant = TextoSuaveEscuro,
    surfaceContainer = CardEscuro,
    surfaceContainerHigh = CardEscuro,
    surfaceContainerHighest = CardEscuro,
    outlineVariant = BordaEscura,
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

// Cores dos selos "Limpa" e "Suja", que o Material não tem
@Composable
fun corLimpa(): Color = if (isSystemInDarkTheme()) LimpaEscuro else LimpaClaro

@Composable
fun fundoLimpa(): Color = if (isSystemInDarkTheme()) LimpaSuaveEscuro else LimpaSuaveClaro

@Composable
fun corSuja(): Color = if (isSystemInDarkTheme()) SujaEscuro else SujaClaro

@Composable
fun fundoSuja(): Color = if (isSystemInDarkTheme()) SujaSuaveEscuro else SujaSuaveClaro

@Composable
fun corFrio(): Color = if (isSystemInDarkTheme()) FrioEscuro else FrioClaro

// Cor do texto e do fundo da etiqueta de clima. "Qualquer" não tem cor própria.
@Composable
fun coresDoClima(clima: Clima): Pair<Color, Color>? {
    val escuro = isSystemInDarkTheme()
    return when (clima) {
        Clima.FRIO -> if (escuro) FrioEscuro to FrioSuaveEscuro else FrioClaro to FrioSuaveClaro
        Clima.AMENO -> if (escuro) AmenoEscuro to AmenoSuaveEscuro else AmenoClaro to AmenoSuaveClaro
        Clima.QUENTE -> if (escuro) QuenteEscuro to QuenteSuaveEscuro else QuenteClaro to QuenteSuaveClaro
        Clima.QUALQUER -> null
    }
}
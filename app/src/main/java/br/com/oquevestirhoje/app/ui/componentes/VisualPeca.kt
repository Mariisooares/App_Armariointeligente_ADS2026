package br.com.oquevestirhoje.app.ui.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableChipColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.ui.theme.corFrio
import br.com.oquevestirhoje.app.ui.theme.corLimpa
import br.com.oquevestirhoje.app.ui.theme.corSuja
import br.com.oquevestirhoje.app.ui.theme.coresDoClima
import br.com.oquevestirhoje.app.ui.theme.fundoLimpa
import br.com.oquevestirhoje.app.ui.theme.fundoSuja
import coil3.compose.AsyncImage
import java.io.File


private val coresConhecidas = mapOf(
    "branco" to 0xFFF4F2EE, "branca" to 0xFFF4F2EE,
    "preto" to 0xFF232323, "preta" to 0xFF232323,
    "cinza" to 0xFF8D8D8D, "bege" to 0xFFD9C7A7,
    "caramelo" to 0xFFB5803F, "marrom" to 0xFF6B4630,
    "azul" to 0xFF3D6FB6, "jeans" to 0xFF4A6A8F,
    "azul-marinho" to 0xFF1F2F52, "azul marinho" to 0xFF1F2F52,
    "vermelho" to 0xFFB8322F, "vermelha" to 0xFFB8322F,
    "vinho" to 0xFF6D1F2C, "rosa" to 0xFFE39BB0,
    "verde" to 0xFF4F7D4A,
    "amarelo" to 0xFFE2B93B, "amarela" to 0xFFE2B93B,
    "laranja" to 0xFFE07A3A,
    "roxo" to 0xFF7A4FA0, "roxa" to 0xFF7A4FA0,
    "lilás" to 0xFFB9A2D6, "lilas" to 0xFFB9A2D6,
    "creme" to 0xFFEFE6CF
)

// "Azul claro" usa o azul: se o nome inteiro não for conhecido, tenta a primeira palavra
fun corDaPeca(cor: String): Color? {
    val texto = cor.trim().lowercase()
    val valor = coresConhecidas[texto] ?: coresConhecidas[texto.substringBefore(" ")]
    return valor?.let { Color(it) }
}


private fun tintaSobre(fundo: Color): Color {
    val claridade = 0.299f * fundo.red + 0.587f * fundo.green + 0.114f * fundo.blue
    return if (claridade > 0.6f) Color(0xFF3A3530) else Color.White
}

@Composable
fun VisualPeca(
    peca: Peca,
    modifier: Modifier = Modifier,
    tamanhoIcone: Dp = 48.dp,
    mostrarEstado: Boolean = true,
    mostrarChuva: Boolean = peca.podeChuva
) {
    val corPeca = corDaPeca(peca.cor)
    val fundo = corPeca ?: MaterialTheme.colorScheme.surfaceVariant
    val tinta = if (corPeca != null) tintaSobre(corPeca) else MaterialTheme.colorScheme.onSurfaceVariant

    Box(modifier.background(fundo), contentAlignment = Alignment.Center) {
        val foto = peca.fotoCaminho
        if (foto != null) {
            AsyncImage(
                model = File(foto),
                contentDescription = "Foto da peça",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Icon(
                iconeDoTipo(peca.tipo),
                contentDescription = null,
                tint = tinta,
                modifier = Modifier.size(tamanhoIcone)
            )
        }
        if (mostrarEstado) {
            SeloEstado(peca.limpa, Modifier.align(Alignment.TopStart).padding(10.dp))
        }
        if (mostrarChuva) {
            EtiquetaChuva(Modifier.align(Alignment.TopEnd).padding(10.dp))
        }
    }
}

@Composable
fun SeloEstado(limpa: Boolean, modifier: Modifier = Modifier) {
    val cor = if (limpa) corLimpa() else corSuja()
    val fundo = if (limpa) fundoLimpa() else fundoSuja()
    Row(
        modifier
            .background(fundo, CircleShape)
            .padding(horizontal = 9.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(Modifier.size(7.dp).background(cor, CircleShape))
        Text(if (limpa) "Limpa" else "Suja", color = cor, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun EtiquetaChuva(modifier: Modifier = Modifier) {
    val cor = corFrio()
    Row(
        modifier
            .background(MaterialTheme.colorScheme.surfaceContainerHighest, CircleShape)
            .padding(horizontal = 7.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(IconeGota, contentDescription = null, tint = cor, modifier = Modifier.size(10.dp))
        Text("chuva", color = cor, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
fun Etiqueta(texto: String, cor: Color, fundo: Color, comBorda: Boolean = false) {
    var forma = Modifier.background(fundo, CircleShape)
    if (comBorda) forma = forma.border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
    Text(
        texto,
        color = cor,
        style = MaterialTheme.typography.labelMedium,
        modifier = forma.padding(horizontal = 9.dp, vertical = 2.dp)
    )
}

@Composable
fun EtiquetaOcasiao(ocasiao: Ocasiao) {
    Etiqueta(
        ocasiao.rotulo,
        MaterialTheme.colorScheme.onSurfaceVariant,
        MaterialTheme.colorScheme.surfaceVariant,
        comBorda = true
    )
}

@Composable
fun EtiquetaClima(clima: Clima) {
    val cores = coresDoClima(clima)
    if (cores == null) {
        Etiqueta(
            "Qualquer clima",
            MaterialTheme.colorScheme.onSurfaceVariant,
            MaterialTheme.colorScheme.surfaceVariant,
            comBorda = true
        )
    } else {
        Etiqueta(clima.rotulo, cores.first, cores.second)
    }
}

// Bolinha com a cor da peça, ao lado do tipo
@Composable
fun AmostraCor(cor: String) {
    Box(
        Modifier
            .size(12.dp)
            .background(corDaPeca(cor) ?: MaterialTheme.colorScheme.surfaceVariant, CircleShape)
            .border(1.dp, Color.Black.copy(alpha = 0.15f), CircleShape)
    )
}


@Composable
fun bordaCartao(): BorderStroke = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)

// Chip escolhido: roxo cheio com texto branco
@Composable
fun coresDoChip(): SelectableChipColors = FilterChipDefaults.filterChipColors(
    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
    selectedContainerColor = MaterialTheme.colorScheme.primary,
    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
)


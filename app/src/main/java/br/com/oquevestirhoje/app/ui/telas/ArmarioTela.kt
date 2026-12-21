package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.dominio.estaEsquecida
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.componentes.AmostraCor
import br.com.oquevestirhoje.app.ui.componentes.EtiquetaClima
import br.com.oquevestirhoje.app.ui.componentes.EtiquetaOcasiao
import br.com.oquevestirhoje.app.ui.componentes.VisualPeca
import br.com.oquevestirhoje.app.ui.componentes.bordaCartao
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme

enum class FiltroArmario(val rotulo: String) {
    TODAS("Todas"), LIMPAS("Limpas"), SUJAS("Sujas"), ESQUECIDAS("Esquecidas")
}

@Composable
fun ArmarioTela(
    pecas: List<Peca>,
    onNovaPeca: () -> Unit,
    onAbrirPeca: (Long) -> Unit
) {
    var filtro by rememberSaveable { mutableStateOf(FiltroArmario.TODAS) }

    val visiveis = when (filtro) {
        FiltroArmario.TODAS -> pecas
        FiltroArmario.LIMPAS -> pecas.filter { it.limpa }
        FiltroArmario.SUJAS -> pecas.filter { !it.limpa }
        FiltroArmario.ESQUECIDAS -> pecas.filter { it.estaEsquecida() }
    }
    val limpas = pecas.count { it.limpa }
    val sujas = pecas.size - limpas

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Cabeçalho: título e resumo à esquerda, botão de nova peça à direita
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Column(Modifier.weight(1f)) {
                Text("Meu armário", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "${plural(pecas.size, "peça", "peças")}, ${plural(limpas, "limpa", "limpas")} e ${plural(sujas, "suja", "sujas")}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(onClick = onNovaPeca) { Text("+ Nova peça") }
        }

        Box(Modifier.padding(vertical = 12.dp)) {
            Opcoes(FiltroArmario.entries, filtro, { it.rotulo }) { filtro = it }
        }

        if (visiveis.isEmpty()) {
            Text(
                "Nenhuma peça por aqui.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 24.dp)
            )
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(visiveis, key = { it.id }) { peca ->
                    CartaoPeca(peca, onClick = { onAbrirPeca(peca.id) })
                }
            }
        }
    }
}

@Composable
private fun CartaoPeca(peca: Peca, onClick: () -> Unit) {
    Card(onClick = onClick, border = bordaCartao(), modifier = Modifier.fillMaxWidth()) {
        VisualPeca(
            peca,
            Modifier
                .fillMaxWidth()
                .height(110.dp)
        )
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                peca.nome,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                AmostraCor(peca.cor)
                Text(
                    "${peca.tipo.rotulo} · ${peca.cor}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                peca.ocasioes.sortedBy { it.ordinal }.forEach { EtiquetaOcasiao(it) }
                EtiquetaClima(peca.climaIdeal)
            }
        }
    }
}

private fun plural(quantidade: Int, singular: String, plural: String): String =
    if (quantidade == 1) "$quantidade $singular" else "$quantidade $plural"

@Preview(showBackground = true)
@Composable
private fun ArmarioTelaPreview() {
    OQueVestirHojeTheme {
        ArmarioTela(pecasDeExemplo, onNovaPeca = {}, onAbrirPeca = {})
    }
}
package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.dominio.estaEsquecida
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.componentes.FotoPeca
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme
import br.com.oquevestirhoje.app.ui.theme.corLimpa
import br.com.oquevestirhoje.app.ui.theme.corSuja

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

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.padding(horizontal = 16.dp)) {
            Text(
                "Meu armário",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                "${plural(pecas.size, "peça", "peças")}, ${plural(limpas, "limpa", "limpas")} e ${plural(sujas, "suja", "sujas")}",
                style = MaterialTheme.typography.bodyMedium
            )

            Box(Modifier.padding(vertical = 12.dp)) {
                Opcoes(FiltroArmario.entries, filtro, { it.rotulo }) { filtro = it }
            }

            if (visiveis.isEmpty()) {
                Text("Nenhuma peça por aqui.", modifier = Modifier.padding(top = 24.dp))
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 88.dp)
                ) {
                    items(visiveis, key = { it.id }) { peca ->
                        CartaoPeca(peca, onClick = { onAbrirPeca(peca.id) })
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onNovaPeca,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Text("+", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Composable
private fun CartaoPeca(peca: Peca, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            val foto = peca.fotoCaminho
            if (foto != null) {
                FotoPeca(foto, Modifier.size(56.dp))
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(peca.nome, style = MaterialTheme.typography.titleMedium)
                Text("${peca.tipo.rotulo} · ${peca.cor}", style = MaterialTheme.typography.bodySmall)
            }
            SeloEstado(peca.limpa)
        }
    }
}

@Composable
private fun SeloEstado(limpa: Boolean) {
    val cor = if (limpa) corLimpa() else corSuja()
    Surface(shape = RoundedCornerShape(50), color = cor.copy(alpha = 0.15f)) {
        Text(
            if (limpa) "Limpa" else "Suja",
            color = cor,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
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
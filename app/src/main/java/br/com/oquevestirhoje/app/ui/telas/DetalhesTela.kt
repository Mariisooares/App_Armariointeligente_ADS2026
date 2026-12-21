package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.componentes.VisualPeca
import br.com.oquevestirhoje.app.ui.componentes.bordaCartao
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun DetalhesTela(
    peca: Peca,
    onVoltar: () -> Unit,
    onEditar: () -> Unit,
    onExcluir: () -> Unit,
    onAlternarLimpeza: () -> Unit
) {
    var confirmarExclusao by rememberSaveable { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }

        Text(peca.nome, style = MaterialTheme.typography.headlineMedium)

        VisualPeca(
            peca,
            Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(12.dp)),
            tamanhoIcone = 72.dp
        )

        Card(Modifier.fillMaxWidth(), border = bordaCartao()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Linha("Tipo", peca.tipo.rotulo)
                Linha("Cor", peca.cor)
                Linha("Ocasiões", peca.ocasioes.sortedBy { it.ordinal }.joinToString(", ") { it.rotulo })
                Linha("Clima ideal", peca.climaIdeal.rotulo)
                Linha("Serve para chuva", if (peca.podeChuva) "Sim" else "Não")
                Linha("Estado", if (peca.limpa) "Limpa" else "Suja")
                Linha("Último uso", peca.ultimoUsoEm?.let { formatarData(it) } ?: "Ainda não usada")
            }
        }

        Button(onClick = onAlternarLimpeza, modifier = Modifier.fillMaxWidth()) {
            Text(if (peca.limpa) "Marcar como suja" else "Marcar como limpa")
        }
        OutlinedButton(onClick = onEditar, modifier = Modifier.fillMaxWidth()) {
            Text("Editar")
        }
        TextButton(
            onClick = { confirmarExclusao = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Excluir peça")
        }
    }

    if (confirmarExclusao) {
        AlertDialog(
            onDismissRequest = { confirmarExclusao = false },
            title = { Text("Excluir peça?") },
            text = { Text("\"${peca.nome}\" será removida do armário. Essa ação não pode ser desfeita.") },
            confirmButton = {
                TextButton(onClick = {
                    confirmarExclusao = false
                    onExcluir()
                }) {
                    Text("Excluir", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmarExclusao = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun Linha(rotulo: String, valor: String) {
    Row {
        Text(
            rotulo,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(valor, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}

private fun formatarData(millis: Long): String =
    Instant.ofEpochMilli(millis)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()
        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))

@Preview(showBackground = true)
@Composable
private fun DetalhesTelaPreview() {
    OQueVestirHojeTheme {
        DetalhesTela(pecasDeExemplo[2], {}, {}, {}, {})
    }
}
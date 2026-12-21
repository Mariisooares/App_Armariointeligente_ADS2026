package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.TipoPeca
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme

@Composable
fun CadastroTela(
    peca: Peca?,
    onSalvar: (Peca) -> Unit,
    onVoltar: () -> Unit
) {
    var nome by rememberSaveable { mutableStateOf(peca?.nome ?: "") }
    var cor by rememberSaveable { mutableStateOf(peca?.cor ?: "") }
    var tipo by rememberSaveable { mutableStateOf(peca?.tipo ?: TipoPeca.BLUSA) }
    var ocasioes by rememberSaveable { mutableStateOf(peca?.ocasioes ?: setOf(Ocasiao.CASUAL)) }
    var clima by rememberSaveable { mutableStateOf(peca?.climaIdeal ?: Clima.QUALQUER) }
    var podeChuva by rememberSaveable { mutableStateOf(peca?.podeChuva ?: false) }
    var tentouSalvar by rememberSaveable { mutableStateOf(false) }

    val erroNome = if (tentouSalvar && nome.isBlank()) "Informe o nome da peça" else null
    val erroCor = if (tentouSalvar && cor.isBlank()) "Informe a cor da peça" else null
    val erroOcasiao = if (tentouSalvar && ocasioes.isEmpty()) "Escolha pelo menos uma ocasião" else null

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }

        Text(
            if (peca == null) "Nova peça" else "Editar peça",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome *") },
            isError = erroNome != null,
            supportingText = { if (erroNome != null) Text(erroNome) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Tipo", style = MaterialTheme.typography.labelLarge)
        Opcoes(TipoPeca.entries, tipo, { it.rotulo }) { tipo = it }

        OutlinedTextField(
            value = cor,
            onValueChange = { cor = it },
            label = { Text("Cor *") },
            isError = erroCor != null,
            supportingText = { if (erroCor != null) Text(erroCor) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Ocasião (pode escolher mais de uma)", style = MaterialTheme.typography.labelLarge)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Ocasiao.entries.forEach { opcao ->
                FilterChip(
                    selected = opcao in ocasioes,
                    onClick = {
                        ocasioes = if (opcao in ocasioes) ocasioes - opcao else ocasioes + opcao
                    },
                    label = { Text(opcao.rotulo) }
                )
            }
        }
        if (erroOcasiao != null) {
            Text(erroOcasiao, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Text("Clima ideal", style = MaterialTheme.typography.labelLarge)
        Opcoes(Clima.entries, clima, { it.rotulo }) { clima = it }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Serve para dia de chuva", Modifier.weight(1f))
            Switch(checked = podeChuva, onCheckedChange = { podeChuva = it })
        }

        Button(
            onClick = {
                tentouSalvar = true
                if (nome.isNotBlank() && cor.isNotBlank() && ocasioes.isNotEmpty()) {
                    val base = peca ?: Peca(nome = "", tipo = tipo, cor = "")
                    onSalvar(
                        base.copy(
                            nome = nome.trim(),
                            cor = cor.trim(),
                            tipo = tipo,
                            ocasioes = ocasioes,
                            climaIdeal = clima,
                            podeChuva = podeChuva
                        )
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar")
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun <T> Opcoes(
    opcoes: List<T>,
    selecionada: T,
    rotulo: (T) -> String,
    onEscolher: (T) -> Unit
) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        opcoes.forEach { opcao ->
            FilterChip(
                selected = opcao == selecionada,
                onClick = { onEscolher(opcao) },
                label = { Text(rotulo(opcao)) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CadastroTelaPreview() {
    OQueVestirHojeTheme {
        CadastroTela(peca = null, onSalvar = {}, onVoltar = {})
    }
}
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
import br.com.oquevestirhoje.app.modelo.Look
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.componentes.FotoPeca
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val climasDoDia = listOf(Clima.FRIO, Clima.AMENO, Clima.QUENTE)

@Composable
fun HojeTela(
    look: Look?,
    onSugerir: (saida: Clima, volta: Clima, ocasiao: Ocasiao, chuva: Boolean) -> Unit,
    onUsarLook: () -> Unit
) {
    var saida by rememberSaveable { mutableStateOf(Clima.AMENO) }
    var volta by rememberSaveable { mutableStateOf(Clima.AMENO) }
    var ocasiao by rememberSaveable { mutableStateOf(Ocasiao.CASUAL) }
    var chuva by rememberSaveable { mutableStateOf(false) }
    var lookUsado by rememberSaveable { mutableStateOf(false) }

    val rolagem = rememberScrollState()
    // Quando chega um look novo, rola a tela até ele
    LaunchedEffect(look) {
        if (look != null) rolagem.animateScrollTo(rolagem.maxValue)
    }

    val hoje = LocalDate.now().format(
        DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", Locale.forLanguageTag("pt-BR"))
    )
    val sugerir = {
        lookUsado = false
        onSugerir(saida, volta, ocasiao, chuva)
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rolagem)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "O que vestir hoje?",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(hoje.replaceFirstChar { it.uppercase() }, style = MaterialTheme.typography.bodyMedium)

        Text("Na saída", style = MaterialTheme.typography.labelLarge)
        Opcoes(climasDoDia, saida, { it.rotulo }) { saida = it }

        Text("Na volta", style = MaterialTheme.typography.labelLarge)
        Opcoes(climasDoDia, volta, { it.rotulo }) { volta = it }

        Text("Ocasião", style = MaterialTheme.typography.labelLarge)
        Opcoes(Ocasiao.entries, ocasiao, { it.rotulo }) { ocasiao = it }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Vai chover?", Modifier.weight(1f))
            Switch(checked = chuva, onCheckedChange = { chuva = it })
        }

        Button(onClick = sugerir, modifier = Modifier.fillMaxWidth()) {
            Text("Sugerir look")
        }

        if (look == null && lookUsado) {
            Text(
                "Pronto! As peças desse look foram marcadas como sujas e só voltam às sugestões quando você marcá-las como limpas.",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        if (look != null) {
            HorizontalDivider(Modifier.padding(vertical = 4.dp))

            Text(
                "Seu look",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            look.avisos.forEach { aviso ->
                Text(
                    aviso,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            val itens = listOf(
                "Blusa" to look.blusa,
                "Calça" to look.calca,
                "Calçado" to look.calcado,
                "Acessório" to look.acessorio,
                "Casaco" to look.casaco
            ).filter { it.second != null }

            if (itens.isEmpty()) {
                Text("Não encontrei peças limpas para esse dia. Que tal cadastrar mais peças ou marcar alguma como limpa?")
            } else {
                itens.forEach { (rotulo, peca) -> CartaoItemLook(rotulo, peca!!) }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = sugerir, modifier = Modifier.weight(1f)) {
                        Text("Outra sugestão")
                    }
                    Button(
                        onClick = {
                            lookUsado = true
                            onUsarLook()
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Usei esse look")
                    }
                }
            }
        }
    }
}

@Composable
private fun CartaoItemLook(rotulo: String, peca: Peca) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                rotulo,
                modifier = Modifier.width(88.dp),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            val foto = peca.fotoCaminho
            if (foto != null) {
                FotoPeca(foto, Modifier.size(44.dp))
                Spacer(Modifier.width(12.dp))
            }

            Column {
                Text(peca.nome, style = MaterialTheme.typography.titleMedium)
                Text(peca.cor, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 1100)
@Composable
private fun HojeTelaPreview() {
    val exemplo = Look(
        blusa = pecasDeExemplo[0],
        calca = pecasDeExemplo[1],
        calcado = pecasDeExemplo[3],
        acessorio = null,
        casaco = pecasDeExemplo[4],
        avisos = listOf("Saída fria e volta quente: casaco para as temperaturas mais frias.")
    )
    OQueVestirHojeTheme {
        HojeTela(look = exemplo, onSugerir = { _, _, _, _ -> }, onUsarLook = {})
    }
}
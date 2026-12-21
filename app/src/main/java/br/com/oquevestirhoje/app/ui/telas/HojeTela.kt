package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Look
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.TipoPeca
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.componentes.AmostraCor
import br.com.oquevestirhoje.app.ui.componentes.EtiquetaClima
import br.com.oquevestirhoje.app.ui.componentes.IconeChuva
import br.com.oquevestirhoje.app.ui.componentes.IconeEmbaralhar
import br.com.oquevestirhoje.app.ui.componentes.IconeGota
import br.com.oquevestirhoje.app.ui.componentes.IconeLocal
import br.com.oquevestirhoje.app.ui.componentes.IconeNuvem
import br.com.oquevestirhoje.app.ui.componentes.IconeOutro
import br.com.oquevestirhoje.app.ui.componentes.IconeSol
import br.com.oquevestirhoje.app.ui.componentes.Segmentado
import br.com.oquevestirhoje.app.ui.componentes.VisualPeca
import br.com.oquevestirhoje.app.ui.componentes.bordaCartao
import br.com.oquevestirhoje.app.ui.componentes.iconeDoTipo
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme
import br.com.oquevestirhoje.app.ui.theme.corFrio
import br.com.oquevestirhoje.app.ui.theme.coresDoClima
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val climasDoDia = listOf(Clima.FRIO, Clima.AMENO, Clima.QUENTE)


private val ocasioesDoDia: List<Ocasiao?> = listOf<Ocasiao?>(null) + Ocasiao.entries

private data class ParteDoLook(val nome: String, val tipo: TipoPeca, val peca: Peca?)

@Composable
fun HojeTela(
    nome: String,
    cidade: String,
    armarioVazio: Boolean,
    look: Look?,
    onSugerir: (manha: Clima, tarde: Clima, ocasiao: Ocasiao?, chuva: Boolean) -> Unit,
    onUsarLook: () -> Unit,
    onCadastrarPeca: () -> Unit,
    onSair: () -> Unit
) {
    var manha by rememberSaveable { mutableStateOf(Clima.AMENO) }
    var tarde by rememberSaveable { mutableStateOf(Clima.AMENO) }
    var ocasiao by rememberSaveable { mutableStateOf<Ocasiao?>(Ocasiao.CASUAL) }
    var chuva by rememberSaveable { mutableStateOf(false) }
    var lookUsado by rememberSaveable { mutableStateOf(false) }
    var ocasiaoDoLook by rememberSaveable { mutableStateOf<Ocasiao?>(null) }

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
        ocasiaoDoLook = ocasiao
        onSugerir(manha, tarde, ocasiao, chuva)
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rolagem)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        var confirmarSaida by rememberSaveable { mutableStateOf(false) }


        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (cidade.isNotBlank()) {
                Row(
                    Modifier
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        IconeLocal,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        cidade,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (nome.isNotBlank()) {
                Box(
                    Modifier
                        .size(32.dp)
                        .background(MaterialTheme.colorScheme.secondaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        nome.take(1).uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
            TextButton(onClick = { confirmarSaida = true }) { Text("Sair") }
        }

        if (confirmarSaida) {
            AlertDialog(
                onDismissRequest = { confirmarSaida = false },
                title = { Text("Sair?") },
                text = { Text("Seu nome e sua cidade serão apagados deste celular e o app volta para a tela inicial. Suas peças continuam salvas.") },
                confirmButton = {
                    TextButton(onClick = {
                        confirmarSaida = false
                        onSair()
                    }) { Text("Sair") }
                },
                dismissButton = {
                    TextButton(onClick = { confirmarSaida = false }) { Text("Cancelar") }
                }
            )
        }


        Column {
            Text(
                hoje.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                if (nome.isNotBlank()) "Oi, $nome! O que vestir hoje?" else "O que vestir hoje?",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        CartaoClima(cidade,manha, tarde, chuva)

        if (armarioVazio) {
            EstadoVazio(onCadastrarPeca)
        } else {
            Card(Modifier.fillMaxWidth(), border = bordaCartao()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("De manhã", style = MaterialTheme.typography.labelLarge)
                        Segmentado(climasDoDia, manha, { it.rotulo }, coresDoClima(manha)!!.first) { manha = it }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("À tarde e à noite", style = MaterialTheme.typography.labelLarge)
                        Segmentado(climasDoDia, tarde, { it.rotulo }, coresDoClima(tarde)!!.first) { tarde = it }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Ocasião", style = MaterialTheme.typography.labelLarge)
                        Opcoes(ocasioesDoDia, ocasiao, { it?.rotulo ?: "Qualquer" }) { ocasiao = it }
                    }

                    Row(
                        Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(IconeGota, contentDescription = null, tint = corFrio(), modifier = Modifier.size(16.dp))
                        Text("Vai chover?", Modifier.weight(1f))
                        Switch(checked = chuva, onCheckedChange = { chuva = it })
                    }

                    Button(onClick = sugerir, modifier = Modifier.fillMaxWidth()) {
                        Icon(IconeEmbaralhar, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Sugerir look")
                    }
                }
            }
        }

        if (look == null && lookUsado) {
            Text(
                "Pronto! As peças desse look foram marcadas como sujas e só voltam às sugestões quando você marcá-las como limpas.",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        if (look != null) {
            HorizontalDivider(Modifier.padding(vertical = 4.dp))

            val partes = listOf(
                ParteDoLook("Blusa", TipoPeca.BLUSA, look.blusa),
                ParteDoLook("Calça", TipoPeca.CALCA, look.calca),
                ParteDoLook("Calçado", TipoPeca.CALCADO, look.calcado),
                ParteDoLook("Acessório", TipoPeca.ACESSORIO, look.acessorio),
                ParteDoLook("Casaco", TipoPeca.CASACO, look.casaco)
            )
            val encontradas = partes.count { it.peca != null }

            Column {
                Text("Look sugerido", style = MaterialTheme.typography.titleLarge)
                if (encontradas > 0) {
                    Text(
                        resumoDoLook(encontradas, ocasiaoDoLook),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            look.avisos.forEach { aviso ->
                Text(
                    aviso,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (encontradas == 0) {
                Text("Não encontrei peças limpas para esse dia. Que tal cadastrar mais peças ou marcar alguma como limpa?")
            } else {
                // Sem casaco e sem aviso de "Nenhum casaco limpo" = o dia não pede casaco
                val faltouCasaco = look.avisos.any { it.startsWith("Nenhum casaco") }

                partes.chunked(2).forEach { linha ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        linha.forEach { parte ->
                            CartaoParte(
                                parte = parte,
                                chuva = chuva,
                                casacoDispensado = !faltouCasaco,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (linha.size == 1) Spacer(Modifier.weight(1f))
                    }
                }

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
private fun CartaoClima(cidade: String, manha: Clima, tarde: Clima, chuva: Boolean) {
    val coresManha = coresDoClima(manha)!!
    val coresTarde = coresDoClima(tarde)!!
    val maisQuente = maxOf(manha, tarde)

    val fundo = if (manha == tarde) {
        Brush.linearGradient(listOf(coresManha.second, MaterialTheme.colorScheme.surfaceContainerHighest))
    } else {
        Brush.linearGradient(listOf(coresManha.second, coresTarde.second))
    }
    val icone = when {
        chuva -> IconeChuva
        maisQuente == Clima.QUENTE -> IconeSol
        else -> IconeNuvem
    }
    val corIcone = if (chuva) corFrio() else coresDoClima(maisQuente)!!.first
    val destaque = if (manha == tarde) manha.rotulo else "${manha.rotulo} e ${tarde.rotulo.lowercase()}"
    val detalhe = if (manha == tarde) {
        "De manhã e à tarde"
    } else {
        "${manha.rotulo} de manhã, ${tarde.rotulo.lowercase()} à tarde"
    }

    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(fundo)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        if (cidade.isNotBlank()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(IconeLocal, contentDescription = null, modifier = Modifier.size(14.dp))
                Text(cidade, style = MaterialTheme.typography.labelLarge)
            }
        } else {
            Text(
                "Como vai estar o dia",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(icone, contentDescription = null, tint = corIcone, modifier = Modifier.size(56.dp))
            Column {
                Text(destaque, style = MaterialTheme.typography.headlineLarge)
                Text(
                    detalhe,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            EtiquetaClima(manha)
            if (tarde != manha) EtiquetaClima(tarde)
            if (chuva) EtiquetaChuvaDoDia()
        }
        Text(fraseDoDia(manha, tarde, chuva), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun EtiquetaChuvaDoDia() {
    val (cor, fundo) = coresDoClima(Clima.FRIO)!!
    Row(
        Modifier
            .background(fundo, CircleShape)
            .padding(horizontal = 9.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(IconeGota, contentDescription = null, tint = cor, modifier = Modifier.size(11.dp))
        Text("Chuva", color = cor, style = MaterialTheme.typography.labelMedium)
    }
}


@Composable
private fun EstadoVazio(onCadastrarPeca: () -> Unit) {
    Card(Modifier.fillMaxWidth(), border = bordaCartao()) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                IconeOutro,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(44.dp)
            )
            Text(
                "Seu armário ainda está vazio",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Text(
                "Cadastre algumas peças para receber sugestões de look. Uma blusa, uma calça e um calçado já rendem um look.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Button(onClick = onCadastrarPeca, modifier = Modifier.padding(top = 6.dp)) {
                Text("+ Cadastrar primeira peça")
            }
        }
    }
}

private fun resumoDoLook(quantidade: Int, ocasiao: Ocasiao?): String {
    val pecas = if (quantidade == 1) "1 peça limpa" else "$quantidade peças limpas"
    val complemento = ocasiao?.let { " para a ocasião ${it.rotulo}" } ?: ""
    return "Montado com $pecas$complemento."
}


private fun fraseDoDia(manha: Clima, tarde: Clima, chuva: Boolean): String {
    val maisFrio = minOf(manha, tarde)
    return when {
        maisFrio == Clima.FRIO && chuva -> "Frio e chuva: vá de casaco e prefira peças que aguentam molhar."
        manha != tarde -> "O tempo muda ao longo do dia: o look inclui um casaco para a parte mais fria."
        manha == Clima.FRIO -> "Dia frio: o look inclui um casaco."
        chuva && manha == Clima.AMENO -> "Vai chover: o look inclui um casaco e prioriza peças que podem molhar."
        chuva -> "Quente com chuva: peças leves, de preferência que possam molhar."
        manha == Clima.QUENTE -> "Dia quente: peças leves e frescas."
        else -> "Temperatura agradável: dá para usar quase tudo."
    }
}

@Composable
private fun CartaoParte(
    parte: ParteDoLook,
    chuva: Boolean,
    casacoDispensado: Boolean,
    modifier: Modifier = Modifier
) {
    val peca = parte.peca
    Card(
        modifier = modifier,
        border = bordaCartao(),
        colors = if (peca == null) {
            CardDefaults.cardColors(containerColor = Color.Transparent)
        } else {
            CardDefaults.cardColors()
        }
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                parte.nome.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 0.8.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (peca != null) {
                VisualPeca(
                    peca,
                    Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    tamanhoIcone = 52.dp,
                    mostrarEstado = false,
                    mostrarChuva = chuva && peca.podeChuva
                )
                Text(
                    peca.nome,
                    style = MaterialTheme.typography.titleSmall,
                    minLines = 2,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AmostraCor(peca.cor)
                    Text(
                        peca.cor,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            } else {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                        .alpha(0.5f),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        iconeDoTipo(parte.tipo),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(52.dp)
                    )
                }
                Text(
                    if (parte.tipo == TipoPeca.CASACO && casacoDispensado) "Não precisa hoje" else "Nada disponível",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    minLines = 2,
                    maxLines = 2
                )
                // Ocupa o lugar da linha da cor, para os quadros ficarem da mesma altura
                Text("", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 1600)
@Composable
private fun HojeTelaPreview() {
    val exemplo = Look(
        blusa = pecasDeExemplo[0],
        calca = pecasDeExemplo[1],
        calcado = pecasDeExemplo[3],
        acessorio = null,
        casaco = pecasDeExemplo[4],
        avisos = listOf("Frio de manhã e quente à tarde: casaco para a parte mais fria do dia.")
    )
    OQueVestirHojeTheme {
        HojeTela(
            nome = "Ana",
            cidade = "Recife",
            armarioVazio = false,
            look = exemplo,
            onSugerir = { _, _, _, _ -> },
            onUsarLook = {},
            onCadastrarPeca = {},
            onSair = {}
        )
    }
}
package br.com.oquevestirhoje.app.dominio

import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Look
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.TipoPeca
import kotlin.random.Random

fun sugerirLook(
    pecas: List<Peca>,
    saida: Clima,
    volta: Clima,
    ocasiao: Ocasiao?,
    chuva: Boolean,
    sorteio: Random = Random.Default
): Look {
    val limpas = pecas.filter { it.limpa }
    val elegiveis = if (ocasiao == null) {
        limpas
    } else {
        limpas.filter { it.ocasiao == ocasiao }
    }

    val maisQuente = maxOf(saida, volta)
    val maisFrio = minOf(saida, volta)

    val blusa = escolher(elegiveis, TipoPeca.BLUSA, maisQuente, chuva, sorteio)
    val calca = escolher(elegiveis, TipoPeca.CALCA, maisQuente, chuva, sorteio)
    val calcado = escolher(elegiveis, TipoPeca.CALCADO, maisQuente, chuva, sorteio)
    val acessorio = escolher(elegiveis, TipoPeca.ACESSORIO, maisQuente, chuva, sorteio)

    val incluirCasaco = !(saida == Clima.QUENTE && volta == Clima.QUENTE) &&
        (saida != volta ||
            maisFrio == Clima.FRIO ||
            (chuva && maisFrio == Clima.AMENO))

    val casaco = if (incluirCasaco) {
        escolher(elegiveis, TipoPeca.CASACO, maisFrio, chuva, sorteio)
    } else {
        null
    }

    val avisos = mutableListOf<String>()
    if (casaco != null) {
        if (saida != volta) {
            avisos.add("Saída ${saida.rotulo.lowercase()} e volta ${volta.rotulo.lowercase()}: casaco para as temperaturas mais frias.")
        } else if (maisFrio == Clima.FRIO) {
            avisos.add("O dia fica frio: leve um casaco.")
        } else if (chuva && maisFrio == Clima.AMENO) {
            avisos.add("Como está ameno e vai chover, leve um casaco.")
        }
    }

    if (blusa == null) avisos.add("Nenhuma blusa limpa disponível.")
    if (calca == null) avisos.add("Nenhuma calça limpa disponível.")
    if (calcado == null) avisos.add("Nenhum calçado limpo disponível.")
    if (acessorio == null) avisos.add("Nenhum acessório limpo disponível.")
    if (incluirCasaco && casaco == null) {
        avisos.add("Nenhum casaco limpo disponível.")
    }

    return Look(
        blusa = blusa,
        calca = calca,
        calcado = calcado,
        acessorio = acessorio,
        casaco = casaco,
        avisos = avisos
    )
}

private fun escolher(
    pecas: List<Peca>,
    tipo: TipoPeca,
    clima: Clima,
    chuva: Boolean,
    sorteio: Random
): Peca? {
    val candidatas = pecas.filter { peca ->
        peca.tipo == tipo &&
            (peca.climaIdeal == clima || peca.climaIdeal == Clima.QUALQUER)
    }

    if (candidatas.isEmpty()) return null

    val prioritarias = if (chuva) candidatas.filter { it.podeChuva } else emptyList()
    return (prioritarias.ifEmpty { candidatas }).randomOrNull(sorteio)
}

package br.com.oquevestirhoje.app.dominio

import br.com.oquevestirhoje.app.modelo.Peca

const val DIAS_ESQUECIDA = 90

fun Peca.estaEsquecida(
    agora: Long = System.currentTimeMillis()
): Boolean {
    val referencia = ultimoUsoEm ?: criadaEm
    val limite = DIAS_ESQUECIDA * 24L * 60L * 60L * 1000L
    return agora - referencia >= limite
}

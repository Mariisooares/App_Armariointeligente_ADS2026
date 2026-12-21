package br.com.oquevestirhoje.app.dominio

import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.TipoPeca
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EsquecidasTest {
    private val dia = 24L * 60L * 60L * 1000L

    @Test
    fun `89 dias nao esquecimento`() {
        val agora = 1000L * dia
        val peca = peca(criadaEm = agora - 89L * dia)
        assertFalse(peca.estaEsquecida(agora))
    }

    @Test
    fun `90 dias conta como esquecimento`() {
        val agora = 1000L * dia
        val peca = peca(criadaEm = agora - 90L * dia)
        assertTrue(peca.estaEsquecida(agora))
    }

    @Test
    fun `peca nunca usada conta pelo cadastro`() {
        val agora = 1000L * dia
        val peca = peca(criadaEm = agora - 91L * dia, ultimoUsoEm = null)
        assertTrue(peca.estaEsquecida(agora))
    }

    @Test
    fun `peca usada ontem nao esta esquecida`() {
        val agora = 1000L * dia
        val peca = peca(criadaEm = agora - 180L * dia, ultimoUsoEm = agora - dia)
        assertFalse(peca.estaEsquecida(agora))
    }

    private fun peca(
        criadaEm: Long,
        ultimoUsoEm: Long? = null
    ) = Peca(
        nome = "Peça",
        tipo = TipoPeca.BLUSA,
        cor = "Branca",
        ocasioes = setOf(Ocasiao.CASUAL),
        climaIdeal = Clima.QUALQUER,
        criadaEm = criadaEm,
        ultimoUsoEm = ultimoUsoEm
    )
}

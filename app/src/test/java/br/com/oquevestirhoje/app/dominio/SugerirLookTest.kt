package br.com.oquevestirhoje.app.dominio

import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.TipoPeca
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class SugerirLookTest {
    private val sorteio = Random(42)

    @Test
    fun `so ha blusa suja`() {
        val look = sugerirLook(
            pecas = listOf(peca(TipoPeca.BLUSA, limpa = false)),
            saida = Clima.AMENO,
            volta = Clima.AMENO,
            ocasiao = null,
            chuva = false,
            sorteio = sorteio
        )

        assertNull(look.blusa)
        assertTrue(look.avisos.any { it.contains("blusa", ignoreCase = true) })
    }

    @Test
    fun `saida fria volta quente inclui casaco`() {
        val look = sugerirLook(
            pecas = listOf(
                peca(TipoPeca.BLUSA, clima = Clima.QUENTE),
                peca(TipoPeca.CASACO, clima = Clima.FRIO)
            ),
            saida = Clima.FRIO,
            volta = Clima.QUENTE,
            ocasiao = null,
            chuva = false,
            sorteio = sorteio
        )

        assertEquals(Clima.QUENTE, look.blusa?.climaIdeal)
        assertTrue(look.casaco != null)
    }

    @Test
    fun `dia todo quente sem chuva nao inclui casaco`() {
        val look = sugerirLook(
            pecas = listOf(peca(TipoPeca.CASACO, clima = Clima.QUALQUER)),
            saida = Clima.QUENTE,
            volta = Clima.QUENTE,
            ocasiao = null,
            chuva = false,
            sorteio = sorteio
        )

        assertNull(look.casaco)
        assertFalse(look.avisos.any { it.contains("casaco", ignoreCase = true) })
    }

    @Test
    fun `dia todo quente com chuva nao inclui casaco`() {
        val look = sugerirLook(
            pecas = listOf(peca(TipoPeca.CASACO, clima = Clima.QUALQUER)),
            saida = Clima.QUENTE,
            volta = Clima.QUENTE,
            ocasiao = null,
            chuva = true,
            sorteio = sorteio
        )

        assertNull(look.casaco)
        assertFalse(look.avisos.any { it.contains("casaco", ignoreCase = true) })
    }

    @Test
    fun `amenos com chuva incluem casaco`() {
        val look = sugerirLook(
            pecas = listOf(peca(TipoPeca.CASACO, clima = Clima.AMENO)),
            saida = Clima.AMENO,
            volta = Clima.AMENO,
            ocasiao = null,
            chuva = true,
            sorteio = sorteio
        )

        assertTrue(look.casaco != null)
    }

    @Test
    fun `chuva prefere blusa que pode molhar`() {
        val molha = peca(TipoPeca.BLUSA, nome = "Protegida", clima = Clima.QUALQUER, podeChuva = true)
        val normal = peca(TipoPeca.BLUSA, nome = "Normal", clima = Clima.QUALQUER, podeChuva = false)

        val look = sugerirLook(
            pecas = listOf(normal, molha),
            saida = Clima.AMENO,
            volta = Clima.AMENO,
            ocasiao = null,
            chuva = true,
            sorteio = sorteio
        )

        assertEquals("Protegida", look.blusa?.nome)
    }

    @Test
    fun `ocasiao trabalho exclui outras ocasioes`() {
        val trabalho = peca(TipoPeca.BLUSA, nome = "Social", ocasiao = Ocasiao.TRABALHO)
        val casual = peca(TipoPeca.BLUSA, nome = "Casual", ocasiao = Ocasiao.CASUAL)

        val look = sugerirLook(
            pecas = listOf(casual, trabalho),
            saida = Clima.AMENO,
            volta = Clima.AMENO,
            ocasiao = Ocasiao.TRABALHO,
            chuva = false,
            sorteio = sorteio
        )

        assertEquals(setOf(Ocasiao.TRABALHO), look.blusa?.ocasioes)
    }

    @Test
    fun `armario vazio nao quebra`() {
        val look = sugerirLook(
            pecas = emptyList(),
            saida = Clima.FRIO,
            volta = Clima.QUENTE,
            ocasiao = null,
            chuva = true,
            sorteio = sorteio
        )

        assertNull(look.blusa)
        assertNull(look.calca)
        assertNull(look.calcado)
        assertNull(look.acessorio)
        assertTrue(look.avisos.isNotEmpty())
    }

    @Test
    fun `peca com varias ocasioes aparece em qualquer uma delas`() {
        val jeans = peca(TipoPeca.CALCA, nome = "Jeans").copy(
            ocasioes = setOf(Ocasiao.CASUAL, Ocasiao.TRABALHO)
        )

        val look = sugerirLook(
            pecas = listOf(jeans),
            saida = Clima.AMENO,
            volta = Clima.AMENO,
            ocasiao = Ocasiao.TRABALHO,
            chuva = false
        )

        assertEquals("Jeans", look.calca?.nome)
    }

    private fun peca(
        tipo: TipoPeca,
        nome: String = tipo.rotulo,
        clima: Clima = Clima.QUALQUER,
        limpa: Boolean = true,
        podeChuva: Boolean = false,
        ocasiao: Ocasiao = Ocasiao.CASUAL
    ) = Peca(
        nome = nome,
        tipo = tipo,
        cor = "Fictícia",
        ocasioes = setOf(ocasiao),
        climaIdeal = clima,
        podeChuva = podeChuva,
        limpa = limpa
    )
}

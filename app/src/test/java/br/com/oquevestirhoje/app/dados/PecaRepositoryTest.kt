package br.com.oquevestirhoje.app.dados

import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Look
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.Peca
import br.com.oquevestirhoje.app.modelo.TipoPeca
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class PecaRepositoryTest {
    @Test
    fun `usar look registra ids e data`() = runBlocking {
        val dao = DaoFake()
        val repository = PecaRepository(dao)
        val blusa = peca(10L, TipoPeca.BLUSA)
        val calca = peca(20L, TipoPeca.CALCA)
        val look = Look(
            blusa = blusa,
            calca = calca,
            calcado = null,
            acessorio = null,
            casaco = null,
            avisos = emptyList()
        )

        repository.usarLook(look, agora = 123456L)

        assertEquals(listOf(10L, 20L), dao.idsRegistrados)
        assertEquals(123456L, dao.dataUso)
    }

    private fun peca(id: Long, tipo: TipoPeca) = Peca(
        id = id,
        nome = tipo.rotulo,
        tipo = tipo,
        cor = "Fictícia",
        ocasioes = setOf(Ocasiao.CASUAL),
        climaIdeal = Clima.QUALQUER
    )

    private class DaoFake : PecaDao {
        var idsRegistrados: List<Long> = emptyList()
        var dataUso: Long? = null

        override fun observarTodas(): Flow<List<Peca>> = flowOf(emptyList())

        override fun observarPorId(id: Long): Flow<Peca?> = flowOf(null)

        override suspend fun salvar(peca: Peca) = Unit

        override suspend fun excluir(peca: Peca) = Unit

        override suspend fun registrarUso(ids: List<Long>, agora: Long) {
            idsRegistrados = ids
            dataUso = agora
        }
    }
}

package br.com.oquevestirhoje.app.dados

import br.com.oquevestirhoje.app.modelo.Look
import br.com.oquevestirhoje.app.modelo.Peca
import kotlinx.coroutines.flow.Flow

class PecaRepository(private val dao: PecaDao) {
    fun observarTodas(): Flow<List<Peca>> = dao.observarTodas()

    fun observarPorId(id: Long): Flow<Peca?> = dao.observarPorId(id)

    suspend fun salvar(peca: Peca) {
        dao.salvar(peca)
    }

    suspend fun excluir(peca: Peca) {
        dao.excluir(peca)
    }

    suspend fun registrarUso(ids: List<Long>, agora: Long) {
        if (ids.isNotEmpty()) dao.registrarUso(ids.distinct(), agora)
    }

    suspend fun usarLook(look: Look, agora: Long = System.currentTimeMillis()) {
        val ids = listOfNotNull(
            look.blusa?.id,
            look.calca?.id,
            look.calcado?.id,
            look.acessorio?.id,
            look.casaco?.id
        )
        registrarUso(ids, agora)
    }
}

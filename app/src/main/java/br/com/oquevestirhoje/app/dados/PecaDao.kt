package br.com.oquevestirhoje.app.dados

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import br.com.oquevestirhoje.app.modelo.Peca
import kotlinx.coroutines.flow.Flow

@Dao
interface PecaDao {
    @Query("SELECT * FROM pecas ORDER BY nome")
    fun observarTodas(): Flow<List<Peca>>

    @Query("SELECT * FROM pecas WHERE id = :id")
    fun observarPorId(id: Long): Flow<Peca?>

    @Upsert
    suspend fun salvar(peca: Peca)

    @Delete
    suspend fun excluir(peca: Peca)

    @Query("UPDATE pecas SET limpa = 0, ultimoUsoEm = :agora WHERE id IN (:ids)")
    suspend fun registrarUso(ids: List<Long>, agora: Long)
}

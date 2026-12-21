package br.com.oquevestirhoje.app.modelo

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TipoPeca(val rotulo: String) {
    BLUSA("Blusa"), CALCA("Calça"), CASACO("Casaco"),
    CALCADO("Calçado"), ACESSORIO("Acessório"), OUTRO("Outro")
}

enum class Clima(val rotulo: String) {
    FRIO("Frio"), AMENO("Ameno"), QUENTE("Quente"), QUALQUER("Qualquer")
}

enum class Ocasiao(val rotulo: String) {
    CASUAL("Casual"), TRABALHO("Trabalho"), FESTA("Festa"), ESPORTE("Esporte")
}

@Entity(tableName = "pecas")
data class Peca(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nome: String,
    val tipo: TipoPeca,
    val cor: String,
    val ocasioes: Set<Ocasiao> = setOf(Ocasiao.CASUAL),
    val climaIdeal: Clima = Clima.QUALQUER,
    val podeChuva: Boolean = false,
    val limpa: Boolean = true,
    val criadaEm: Long = System.currentTimeMillis(),
    val ultimoUsoEm: Long? = null,
    val fotoCaminho: String? = null
)

data class Look(
    val blusa: Peca?,
    val calca: Peca?,
    val calcado: Peca?,
    val acessorio: Peca?,
    val casaco: Peca?,
    val avisos: List<String>
)
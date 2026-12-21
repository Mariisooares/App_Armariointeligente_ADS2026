package br.com.oquevestirhoje.app.dados

import androidx.room.TypeConverter
import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Ocasiao
import br.com.oquevestirhoje.app.modelo.TipoPeca

class Converters {
    @TypeConverter
    fun tipoParaTexto(tipo: TipoPeca): String = tipo.name

    @TypeConverter
    fun textoParaTipo(texto: String): TipoPeca = TipoPeca.valueOf(texto)

    @TypeConverter
    fun climaParaTexto(clima: Clima): String = clima.name

    @TypeConverter
    fun textoParaClima(texto: String): Clima = Clima.valueOf(texto)

    @TypeConverter
    fun ocasioesParaTexto(ocasioes: Set<Ocasiao>): String =
        ocasioes.joinToString(",") { it.name }

    @TypeConverter
    fun textoParaOcasioes(texto: String): Set<Ocasiao> =
        texto.split(",").filter { it.isNotBlank() }.map { Ocasiao.valueOf(it) }.toSet()
}

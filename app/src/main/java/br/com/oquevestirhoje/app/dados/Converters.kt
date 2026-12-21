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
    fun ocasiaoParaTexto(ocasiao: Ocasiao): String = ocasiao.name

    @TypeConverter
    fun textoParaOcasiao(texto: String): Ocasiao = Ocasiao.valueOf(texto)
}

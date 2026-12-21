package br.com.oquevestirhoje.app.ui.componentes

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.modelo.TipoPeca


private fun iconeDeLinha(nome: String, desenho: String): ImageVector =
    ImageVector.Builder(nome, 24.dp, 24.dp, 24f, 24f)
        .addPath(
            pathData = addPathNodes(desenho),
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 1.5f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round
        )
        .build()

val IconeBlusa = iconeDeLinha(
    "blusa",
    "M8.5 3.5 3 6.5l2 4.2 3-1.2v11h8v-11l3 1.2 2-4.2-5.5-3c-.4 1.6-1.8 2.6-3.5 2.6S8.9 5.1 8.5 3.5Z"
)

val IconeCalca = iconeDeLinha(
    "calca",
    "M6.5 3.5h11l1 17h-4.2L12 10.5l-2.3 10H5.5l1-17Zm0 3h11"
)

val IconeCasaco = iconeDeLinha(
    "casaco",
    "M9 3.5 4 6v14.5h4.5M15 3.5 20 6v14.5h-4.5M9 3.5 12 8l3-4.5M12 8v12.5M8.5 20.5V11M15.5 20.5V11M8.5 20.5h7"
)

val IconeCalcado = iconeDeLinha(
    "calcado",
    "M3 17.5V9.5h4.5l2.5 3 4 1 5.5 1.2c1.2.3 1.5 1.1 1.5 2v.8H3Zm0 2h18M9 12.2l1.2-1.2M11 13l1.2-1.2"
)

val IconeAcessorio = iconeDeLinha(
    "acessorio",
    "M5 9h14l-1.2 11.5H6.2L5 9Zm4 0V7a3 3 0 0 1 6 0v2"
)

val IconeOutro = iconeDeLinha(
    "outro",
    "M10 6a2 2 0 1 1 2.8 1.8c-.5.3-.8.7-.8 1.2v1L21 16.5c.6.4.3 1.5-.5 1.5H3.5c-.8 0-1.1-1.1-.5-1.5L12 10"
)

// A gota da etiqueta "chuva" é preenchida, não é de linha
val IconeGota: ImageVector = ImageVector.Builder("gota", 24.dp, 24.dp, 24f, 24f)
    .addPath(
        pathData = addPathNodes("M12 3s-6 6.7-6 11a6 6 0 0 0 12 0c0-4.3-6-11-6-11Z"),
        fill = SolidColor(Color.Black)
    )
    .build()

fun iconeDoTipo(tipo: TipoPeca): ImageVector = when (tipo) {
    TipoPeca.BLUSA -> IconeBlusa
    TipoPeca.CALCA -> IconeCalca
    TipoPeca.CASACO -> IconeCasaco
    TipoPeca.CALCADO -> IconeCalcado
    TipoPeca.ACESSORIO -> IconeAcessorio
    TipoPeca.OUTRO -> IconeOutro
}


val IconeSol = iconeDeLinha(
    "sol",
    "M16.2 12a4.2 4.2 0 1 1-8.4 0a4.2 4.2 0 1 1 8.4 0ZM12 2.5v2M12 19.5v2M2.5 12h2M19.5 12h2M5.3 5.3l1.4 1.4M17.3 17.3l1.4 1.4M5.3 18.7l1.4-1.4M17.3 6.7l1.4-1.4"
)

val IconeNuvem = iconeDeLinha(
    "nuvem",
    "M7 18.5h10.5a4 4 0 0 0 .4-8 5.5 5.5 0 0 0-10.6-1A4.5 4.5 0 0 0 7 18.5Z"
)

val IconeChuva = iconeDeLinha(
    "chuva",
    "M7 15h10.5a4 4 0 0 0 .4-8 5.5 5.5 0 0 0-10.6-1A4.5 4.5 0 0 0 7 15ZM8 18l-1 2.5M12 18l-1 2.5M16 18l-1 2.5"
)

val IconeEmbaralhar = iconeDeLinha(
    "embaralhar",
    "M3 7h3.5c2.5 0 4 1.5 5.5 5s3 5 5.5 5H21m0 0-2.5-2.5M21 17l-2.5 2.5M3 17h3.5c1.2 0 2.2-.4 3-1M21 7h-3.5c-1.2 0-2.2.4-3 1M21 7l-2.5-2.5M21 7l-2.5 2.5"
)

val IconeLocal = iconeDeLinha(
    "local",
    "M12 21s7-6.2 7-11.5a7 7 0 0 0-14 0C5 14.8 12 21 12 21ZM14.5 9.5a2.5 2.5 0 1 1-5 0a2.5 2.5 0 1 1 5 0Z"
)


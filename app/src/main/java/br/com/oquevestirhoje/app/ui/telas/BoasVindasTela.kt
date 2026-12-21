package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.ui.componentes.IconeOutro
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme
import br.com.oquevestirhoje.app.ui.theme.Roxo


private val Arara: ImageVector = ImageVector.Builder("arara", 400.dp, 260.dp, 400f, 260f)
    .addPath(
        pathData = addPathNodes("M20 30h360"),
        stroke = SolidColor(Color.White),
        strokeAlpha = 0.6f,
        strokeLineWidth = 4f,
        strokeLineCap = StrokeCap.Round
    )
    .addPath(
        pathData = addPathNodes("M80 30v12l-38 22h76zM180 30v12l-38 22h76zM290 30v12l-38 22h76z"),
        stroke = SolidColor(Color.White),
        strokeAlpha = 0.55f,
        strokeLineWidth = 2.5f
    )
    .addPath(
        pathData = addPathNodes("M48 64h64l10 30-14 4v120H52V98l-14-4z"),
        fill = SolidColor(Color(0xFFF1EAF7))
    )
    .addPath(
        pathData = addPathNodes("M146 64h68l4 150h-28l-6-100-6 100h-28z"),
        fill = SolidColor(Color(0xFF4A6A8F))
    )
    .addPath(
        pathData = addPathNodes("M254 64h72l12 26-12 6v126h-72V96l-12-6z"),
        fill = SolidColor(Color(0xFFD9C7A7))
    )
    .addPath(
        pathData = addPathNodes("M290 64v158"),
        stroke = SolidColor(Color.Black),
        strokeAlpha = 0.15f,
        strokeLineWidth = 2f
    )
    .build()

@Composable
fun BoasVindasTela(onComecar: () -> Unit) {

    val fundo = if (isSystemInDarkTheme()) Color(0xFF3A2F46) else Roxo

    Column(
        Modifier
            .fillMaxSize()
            .background(fundo)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                Modifier
                    .size(36.dp)
                    .background(Color.White.copy(alpha = 0.18f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(IconeOutro, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Text("Armário inteligente", color = Color.White, style = MaterialTheme.typography.titleMedium)
        }

        Text(
            "O que vestir hoje?",
            color = Color.White,
            style = MaterialTheme.typography.displaySmall
        )
        Text(
            "Cadastre suas peças uma vez. Todo dia, conte como vai estar o tempo e o app monta um look com o que está limpo.",
            color = Color.White.copy(alpha = 0.85f),
            style = MaterialTheme.typography.bodyLarge
        )

        Image(
            Arara,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(400f / 260f)
        )

        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Passo(1, "Cadastre peças com tipo, cor, ocasião e clima ideal")
            Passo(2, "Diga como vai estar o tempo de manhã e à tarde")
            Passo(3, "Receba o look do dia, só com o que está limpo")
        }

        Button(
            onClick = onComecar,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Roxo)
        ) {
            Text("Começar")
        }
    }
}

@Composable
private fun Passo(numero: Int, texto: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            Modifier
                .size(28.dp)
                .background(Color.White.copy(alpha = 0.18f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("$numero", color = Color.White, style = MaterialTheme.typography.labelLarge)
        }
        Text(texto, color = Color.White, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}

@Preview(heightDp = 900)
@Composable
private fun BoasVindasTelaPreview() {
    OQueVestirHojeTheme {
        BoasVindasTela(onComecar = {})
    }
}


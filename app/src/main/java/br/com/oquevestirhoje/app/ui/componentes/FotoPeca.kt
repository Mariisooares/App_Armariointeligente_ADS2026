package br.com.oquevestirhoje.app.ui.componentes

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import java.io.File

@Composable
fun FotoPeca(caminho: String, modifier: Modifier = Modifier) {
    AsyncImage(
        model = File(caminho),
        contentDescription = "Foto da peça",
        contentScale = ContentScale.Crop,
        modifier = modifier.clip(RoundedCornerShape(12.dp))
    )
}
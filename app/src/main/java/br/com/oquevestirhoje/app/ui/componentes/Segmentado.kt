package br.com.oquevestirhoje.app.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp


@Composable
fun <T> Segmentado(
    opcoes: List<T>,
    selecionada: T,
    rotulo: (T) -> String,
    corEscolhida: Color,
    onEscolher: (T) -> Unit
) {
    val formaFora = RoundedCornerShape(8.dp)
    val formaDentro = RoundedCornerShape(6.dp)

    Row(
        Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, formaFora)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, formaFora)
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        opcoes.forEach { opcao ->
            val escolhida = opcao == selecionada
            Box(
                Modifier
                    .weight(1f)
                    .then(if (escolhida) Modifier.shadow(1.dp, formaDentro) else Modifier)
                    .clip(formaDentro)
                    .background(if (escolhida) MaterialTheme.colorScheme.surfaceContainerHighest else Color.Transparent)
                    .selectable(selected = escolhida, role = Role.Tab, onClick = { onEscolher(opcao) })
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    rotulo(opcao),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (escolhida) corEscolhida else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


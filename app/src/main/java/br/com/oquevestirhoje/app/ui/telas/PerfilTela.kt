package br.com.oquevestirhoje.app.ui.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.oquevestirhoje.app.ui.componentes.IconeOutro
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme


@Composable
fun PerfilTela(
    onVoltar: () -> Unit,
    onContinuar: (nome: String, cidade: String) -> Unit
) {
    var nome by rememberSaveable { mutableStateOf("") }
    var cidade by rememberSaveable { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }

        Box(
            Modifier
                .size(48.dp)
                .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                IconeOutro,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(26.dp)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Como podemos te chamar?", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Assim o app te cumprimenta pelo nome e mostra a sua cidade na tela Hoje. Os dois campos são opcionais e ficam salvos só neste celular.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Seu nome") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cidade,
            onValueChange = { cidade = it },
            label = { Text("Sua cidade") },
            placeholder = { Text("Ex.: Curitiba") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onContinuar(nome.trim().substringBefore(" "), cidade.trim()) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        ) {
            Text("Continuar")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PerfilTelaPreview() {
    OQueVestirHojeTheme {
        PerfilTela(onVoltar = {}, onContinuar = { _, _ -> })
    }
}


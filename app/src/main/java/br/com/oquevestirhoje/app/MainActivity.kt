package br.com.oquevestirhoje.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.oquevestirhoje.app.ui.AppNavegacao
import br.com.oquevestirhoje.app.ui.theme.OQueVestirHojeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OQueVestirHojeTheme {
                AppNavegacao()
            }
        }
    }
}


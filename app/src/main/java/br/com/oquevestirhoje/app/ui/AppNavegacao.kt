package br.com.oquevestirhoje.app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import br.com.oquevestirhoje.app.R
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.telas.ArmarioTela

object Rotas {
    const val HOJE = "hoje"
    const val ARMARIO = "armario"
}

@Composable
fun AppNavegacao() {
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val rotaAtual = entrada?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = rotaAtual == Rotas.HOJE,
                    onClick = { irPara(navController, Rotas.HOJE) },
                    icon = { Icon(painterResource(R.drawable.ic_sol), contentDescription = null) },
                    label = { Text("Hoje") }
                )
                NavigationBarItem(
                    selected = rotaAtual == Rotas.ARMARIO,
                    onClick = { irPara(navController, Rotas.ARMARIO) },
                    icon = { Icon(painterResource(R.drawable.ic_cabide), contentDescription = null) },
                    label = { Text("Armário") }
                )
            }
        }
    ) { espaco ->
        NavHost(
            navController = navController,
            startDestination = Rotas.HOJE,
            modifier = Modifier.padding(espaco)
        ) {
            composable(Rotas.HOJE) { TelaProvisoria("Tela Hoje") }
            composable(Rotas.ARMARIO) {
                ArmarioTela(pecas = pecasDeExemplo, onNovaPeca = {}, onAbrirPeca = {})
            }
        }
    }
}

private fun irPara(navController: NavController, rota: String) {
    navController.navigate(rota) {
        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun TelaProvisoria(texto: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(texto)
    }
}
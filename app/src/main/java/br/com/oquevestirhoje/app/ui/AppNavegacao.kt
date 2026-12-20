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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.oquevestirhoje.app.R
import br.com.oquevestirhoje.app.modelo.pecasDeExemplo
import br.com.oquevestirhoje.app.ui.telas.ArmarioTela
import br.com.oquevestirhoje.app.ui.telas.CadastroTela
import br.com.oquevestirhoje.app.ui.telas.DetalhesTela

object Rotas {
    const val HOJE = "hoje"
    const val ARMARIO = "armario"
    const val CADASTRO = "cadastro"
    const val DETALHES = "detalhes"
}

@Composable
fun AppNavegacao() {
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val rotaAtual = entrada?.destination?.route

    // Provisório: lista na memória até o banco Room ficar pronto
    val pecas = remember { mutableStateListOf(*pecasDeExemplo.toTypedArray()) }

    Scaffold(
        bottomBar = {
            if (rotaAtual == Rotas.HOJE || rotaAtual == Rotas.ARMARIO) {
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
        }
    ) { espaco ->
        NavHost(
            navController = navController,
            startDestination = Rotas.HOJE,
            modifier = Modifier.padding(espaco)
        ) {
            composable(Rotas.HOJE) { TelaProvisoria("Tela Hoje") }

            composable(Rotas.ARMARIO) {
                ArmarioTela(
                    pecas = pecas,
                    onNovaPeca = { navController.navigate(Rotas.CADASTRO) },
                    onAbrirPeca = { id -> navController.navigate("${Rotas.DETALHES}/$id") }
                )
            }

            composable(
                route = "${Rotas.CADASTRO}?pecaId={pecaId}",
                arguments = listOf(navArgument("pecaId") {
                    type = NavType.LongType
                    defaultValue = 0L
                })
            ) { destino ->
                val pecaId = destino.arguments?.getLong("pecaId") ?: 0L
                CadastroTela(
                    peca = pecas.find { it.id == pecaId },
                    onSalvar = { salva ->
                        if (salva.id == 0L) {
                            val proximoId = (pecas.maxOfOrNull { it.id } ?: 0L) + 1
                            pecas.add(salva.copy(id = proximoId))
                        } else {
                            val i = pecas.indexOfFirst { it.id == salva.id }
                            if (i >= 0) pecas[i] = salva
                        }
                        navController.popBackStack()
                    },
                    onVoltar = { navController.popBackStack() }
                )
            }

            composable(
                route = "${Rotas.DETALHES}/{pecaId}",
                arguments = listOf(navArgument("pecaId") { type = NavType.LongType })
            ) { destino ->
                val pecaId = destino.arguments?.getLong("pecaId") ?: 0L
                val peca = pecas.find { it.id == pecaId }
                if (peca != null) {
                    DetalhesTela(
                        peca = peca,
                        onVoltar = { navController.popBackStack() },
                        onEditar = { navController.navigate("${Rotas.CADASTRO}?pecaId=$pecaId") },
                        onExcluir = {
                            pecas.removeAll { it.id == pecaId }
                            navController.popBackStack()
                        },
                        onAlternarLimpeza = {
                            val i = pecas.indexOfFirst { it.id == pecaId }
                            if (i >= 0) pecas[i] = peca.copy(limpa = !peca.limpa)
                        }
                    )
                }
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
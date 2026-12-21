package br.com.oquevestirhoje.app.ui

import android.content.Context
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.oquevestirhoje.app.ArmarioApp
import br.com.oquevestirhoje.app.R
import br.com.oquevestirhoje.app.ui.telas.ArmarioTela
import br.com.oquevestirhoje.app.ui.telas.BoasVindasTela
import br.com.oquevestirhoje.app.ui.telas.CadastroTela
import br.com.oquevestirhoje.app.ui.telas.DetalhesTela
import br.com.oquevestirhoje.app.ui.telas.HojeTela
import br.com.oquevestirhoje.app.ui.telas.PerfilTela
import br.com.oquevestirhoje.app.ui.viewmodels.ArmarioViewModel
import br.com.oquevestirhoje.app.ui.viewmodels.ArmarioViewModelFactory
import br.com.oquevestirhoje.app.ui.viewmodels.HojeViewModel
import br.com.oquevestirhoje.app.ui.viewmodels.HojeViewModelFactory
import br.com.oquevestirhoje.app.ui.viewmodels.PecaViewModel
import br.com.oquevestirhoje.app.ui.viewmodels.PecaViewModelFactory

object Rotas {
    const val BOAS_VINDAS = "boas_vindas"

    const val PERFIL = "perfil"
    const val HOJE = "hoje"
    const val ARMARIO = "armario"
    const val CADASTRO = "cadastro"
    const val DETALHES = "detalhes"
}

// Guarda no celular que a pessoa já viu a tela de boas-vindas
private const val CHAVE_BOAS_VINDAS = "boas_vindas_vista"

private const val CHAVE_NOME = "nome"

private const val CHAVE_CIDADE = "cidade"

@Composable
fun AppNavegacao() {
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val rotaAtual = entrada?.destination?.route
    val contexto = LocalContext.current
    val aplicacao = contexto.applicationContext as ArmarioApp
    val repositorio = aplicacao.repository

    val preferencias = remember { contexto.getSharedPreferences("preferencias", Context.MODE_PRIVATE) }
    val telaInicial = remember {
        if (preferencias.getBoolean(CHAVE_BOAS_VINDAS, false)) Rotas.HOJE else Rotas.BOAS_VINDAS
    }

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
            startDestination = telaInicial,
            // A boas-vindas pinta a tela inteira de roxo, então não leva o espaço do Scaffold
            modifier = if (rotaAtual == Rotas.BOAS_VINDAS) Modifier else Modifier.padding(espaco)
        ) {
            composable(Rotas.BOAS_VINDAS) {
                BoasVindasTela(onComecar = { navController.navigate(Rotas.PERFIL) })
            }

            composable(Rotas.PERFIL) {
                PerfilTela(
                    onVoltar = { navController.popBackStack() },
                    onContinuar = { nome, cidade ->
                        preferencias.edit()
                            .putString(CHAVE_NOME, nome)
                            .putString(CHAVE_CIDADE, cidade)
                            .putBoolean(CHAVE_BOAS_VINDAS, true)
                            .apply()
                        // Tira as duas telas de entrada da pilha: o "voltar" da Hoje fecha o app
                        navController.navigate(Rotas.HOJE) {
                            popUpTo(Rotas.BOAS_VINDAS) { inclusive = true }
                        }
                    }
                )
            }

            composable(Rotas.HOJE) {
                val hojeViewModel: HojeViewModel = viewModel(
                    factory = HojeViewModelFactory(repositorio)
                )
                val look by hojeViewModel.look.collectAsStateWithLifecycle()
                // null enquanto o banco ainda está carregando
                val todasAsPecas = remember { repositorio.observarTodas() }
                val pecas by todasAsPecas.collectAsStateWithLifecycle(initialValue = null)
                val nome = remember { preferencias.getString(CHAVE_NOME, "") ?: "" }
                val cidade = remember { preferencias.getString(CHAVE_CIDADE, "") ?: "" }

                HojeTela(
                    nome = nome,
                    cidade = cidade,
                    armarioVazio = pecas?.isEmpty() == true,
                    look = look,
                    onSugerir = { manha, tarde, ocasiao, chuva ->
                        hojeViewModel.sugerir(manha, tarde, ocasiao, chuva)
                    },
                    onUsarLook = { hojeViewModel.usarLook() },
                    onCadastrarPeca = { navController.navigate(Rotas.CADASTRO) },
                    onSair = {
                        // Apaga só o nome e a cidade. As peças continuam no celular.
                        preferencias.edit()
                            .remove(CHAVE_NOME)
                            .remove(CHAVE_CIDADE)
                            .putBoolean(CHAVE_BOAS_VINDAS, false)
                            .apply()
                        navController.navigate(Rotas.BOAS_VINDAS) {
                            popUpTo(Rotas.HOJE) { inclusive = true }
                        }
                    }
                )
            }

            composable(Rotas.ARMARIO) {
                val armarioViewModel: ArmarioViewModel = viewModel(
                    factory = ArmarioViewModelFactory(repositorio)
                )
                val pecas by armarioViewModel.pecas.collectAsStateWithLifecycle()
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
                val pecaViewModel: PecaViewModel = viewModel(
                    key = "cadastro-$pecaId",
                    factory = PecaViewModelFactory(repositorio, pecaId)
                )
                val pecaCarregada by pecaViewModel.peca.collectAsStateWithLifecycle()
                val peca = pecaCarregada
                // Na edição, só mostra o formulário depois que a peça chega do banco
                if (pecaId == 0L || peca != null) {
                    CadastroTela(
                        peca = if (pecaId == 0L) null else peca,
                        onSalvar = { salva ->
                            pecaViewModel.salvar(salva)
                            navController.popBackStack()
                        },
                        onVoltar = { navController.popBackStack() }
                    )
                }
            }

            composable(
                route = "${Rotas.DETALHES}/{pecaId}",
                arguments = listOf(navArgument("pecaId") { type = NavType.LongType })
            ) { destino ->
                val pecaId = destino.arguments?.getLong("pecaId") ?: 0L
                val pecaViewModel: PecaViewModel = viewModel(
                    key = "detalhes-$pecaId",
                    factory = PecaViewModelFactory(repositorio, pecaId)
                )
                val pecaCarregada by pecaViewModel.peca.collectAsStateWithLifecycle()
                val peca = pecaCarregada
                if (peca != null) {
                    DetalhesTela(
                        peca = peca,
                        onVoltar = { navController.popBackStack() },
                        onEditar = { navController.navigate("${Rotas.CADASTRO}?pecaId=$pecaId") },
                        onExcluir = {
                            pecaViewModel.excluir(peca)
                            navController.popBackStack()
                        },
                        onAlternarLimpeza = { pecaViewModel.alternarLimpeza(peca) }
                    )
                }
            }
        }
    }
}

// A Hoje fica sempre na base da pilha, então as abas voltam para ela
private fun irPara(navController: NavController, rota: String) {
    navController.navigate(rota) {
        popUpTo(Rotas.HOJE) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
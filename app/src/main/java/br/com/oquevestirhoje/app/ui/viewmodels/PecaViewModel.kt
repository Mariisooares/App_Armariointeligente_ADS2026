package br.com.oquevestirhoje.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.oquevestirhoje.app.dados.PecaRepository
import br.com.oquevestirhoje.app.modelo.Peca
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PecaViewModel(
    private val repository: PecaRepository,
    pecaId: Long?
) : ViewModel() {
    val peca: StateFlow<Peca?> = if (pecaId == null || pecaId == 0L) {
        kotlinx.coroutines.flow.flowOf(null)
    } else {
        repository.observarPorId(pecaId)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun salvar(peca: Peca) {
        viewModelScope.launch {
            repository.salvar(peca)
        }
    }

    fun alternarLimpeza(peca: Peca) {
        viewModelScope.launch {
            repository.salvar(peca.copy(limpa = !peca.limpa))
        }
    }

    fun excluir(peca: Peca) {
        viewModelScope.launch {
            repository.excluir(peca)
        }
    }
}

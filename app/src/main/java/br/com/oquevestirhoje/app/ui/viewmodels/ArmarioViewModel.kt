package br.com.oquevestirhoje.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.oquevestirhoje.app.dados.PecaRepository
import br.com.oquevestirhoje.app.modelo.Peca
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ArmarioViewModel(
    repository: PecaRepository
) : ViewModel() {
    val pecas: StateFlow<List<Peca>> = repository.observarTodas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}

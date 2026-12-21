package br.com.oquevestirhoje.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.oquevestirhoje.app.dados.PecaRepository
import br.com.oquevestirhoje.app.dominio.sugerirLook
import br.com.oquevestirhoje.app.modelo.Clima
import br.com.oquevestirhoje.app.modelo.Look
import br.com.oquevestirhoje.app.modelo.Ocasiao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class HojeViewModel(
    private val repository: PecaRepository
) : ViewModel() {
    private val _look = MutableStateFlow<Look?>(null)
    val look: StateFlow<Look?> = _look

    fun sugerir(
        saida: Clima,
        volta: Clima,
        ocasiao: Ocasiao?,
        chuva: Boolean
    ) {
        viewModelScope.launch {
            val pecas = repository.observarTodas().first()
            _look.value = sugerirLook(
                pecas = pecas,
                saida = saida,
                volta = volta,
                ocasiao = ocasiao,
                chuva = chuva
            )
        }
    }

    fun usarLook() {
        val lookAtual = _look.value ?: return
        viewModelScope.launch {
            repository.usarLook(lookAtual)
            _look.value = null
        }
    }
}

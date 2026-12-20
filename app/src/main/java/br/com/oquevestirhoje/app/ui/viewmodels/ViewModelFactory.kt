package br.com.oquevestirhoje.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import br.com.oquevestirhoje.app.dados.PecaRepository

class ArmarioViewModelFactory(
    private val repository: PecaRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        ArmarioViewModel(repository) as T
}

class PecaViewModelFactory(
    private val repository: PecaRepository,
    private val pecaId: Long?
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        PecaViewModel(repository, pecaId) as T
}

class HojeViewModelFactory(
    private val repository: PecaRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        HojeViewModel(repository) as T
}
